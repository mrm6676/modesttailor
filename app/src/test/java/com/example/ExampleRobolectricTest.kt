package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performScrollToKey
import androidx.test.core.app.ApplicationProvider
import com.example.data.ai.TailorAiService
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.FashionCatalogConstants
import com.example.data.model.FeedbackVote
import com.example.data.model.InventoryItem
import com.example.data.model.OutfitFeedback
import com.example.data.model.SavedOutfit
import com.example.data.model.StyleProfile
import com.example.data.model.outfitFeedbackDocId
import com.example.data.model.preferenceFingerprint
import com.example.ui.screens.BoutiqueInventoryScreen
import com.example.ui.screens.MyClosetScreen
import com.example.ui.screens.StylistStudioScreen
import com.example.ui.theme.ModestTailorTheme
import com.example.ui.viewmodel.DataUiState
import com.example.ui.viewmodel.GarmentScanUiState
import com.example.ui.viewmodel.StylistUiState
import com.example.util.ClosetAnalyticsHelper
import com.example.util.ClosetSearchHelper
import com.example.util.ClosetSearchHelper.deriveStyleTags
import com.example.util.ClosetSearchHelper.matchesClosetFilter
import com.example.util.ExactSizeStockAlertState
import com.example.util.ExactSizeStockAlertTracker
import com.example.util.InMemoryStockAlertStore
import com.example.util.OutfitDesignArtworkHelper
import com.example.util.OutfitShareHelper
import com.example.util.SizeMatchingHelper
import com.example.util.SizeMatchingHelper.matchesExactSizes
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Modest Tailor", appName)
  }

  @Test
  fun `outfit deep link round trip preserves all outfit details`() {
    val sample = AiCuratedOutfit(
      title = "Rosewood Silk Maxi & Linen Trench",
      audience = "Ladies",
      occasion = "Evening Gathering",
      trendHighlight = "Architectural longline drape",
      coverageVerification = "High collarbone, wrist-length cuff sleeves, ankle-length skirt",
      matchedPieces = listOf("Silk Maxi Dress", "Linen Trench Coat", "Chiffon Hijab"),
      boutiqueSources = listOf("Noor Atelier", "Safa Silk House"),
      stylingNotes = "Pin chiffon softly with brass brooch for warm evening polish."
    )

    val uri = OutfitShareHelper.buildOutfitDeepLink(sample)
    assertEquals("modesttailor", uri.scheme)
    assertEquals("outfit", uri.host)

    val parsed = OutfitShareHelper.parseOutfitDeepLink(uri)
    assertNotNull(parsed)
    assertEquals(sample.title, parsed!!.title)
    assertEquals(sample.audience, parsed.audience)
    assertEquals(sample.occasion, parsed.occasion)
    assertEquals(sample.coverageVerification, parsed.coverageVerification)
    assertEquals(sample.matchedPieces, parsed.matchedPieces)
    assertEquals(sample.boutiqueSources, parsed.boutiqueSources)
    assertEquals(sample.stylingNotes, parsed.stylingNotes)
    assertNull(OutfitShareHelper.parseOutfitDeepLink(Uri.parse("https://example.com/outfit")))
  }

  @Test
  fun `createShareIntent generates lookbook PNG and chooser intent`() = runTest {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val sample = AiCuratedOutfit(
      title = "Sage Pleated Tunic Edit",
      audience = "Girls",
      occasion = "Family Eid Brunch",
      trendHighlight = "Soft sage pleated layers",
      coverageVerification = "Full arm sleeves and midi-below-knee tunic",
      matchedPieces = listOf("Pleated Sage Tunic", "Ivory Wide-Leg Trousers"),
      boutiqueSources = listOf("Bloom Modest"),
      stylingNotes = "Pair with ivory flats and lightweight cotton scarf."
    )

    val chooser = OutfitShareHelper.createShareIntent(context, sample)
    assertEquals(Intent.ACTION_CHOOSER, chooser.action)

    @Suppress("DEPRECATION")
    val innerSend = chooser.getParcelableExtra<Intent>(Intent.EXTRA_INTENT)
    assertNotNull(innerSend)
    assertEquals(Intent.ACTION_SEND, innerSend!!.action)
    assertEquals("image/png", innerSend.type)
    assertTrue(
      innerSend.getStringExtra(Intent.EXTRA_TEXT).orEmpty().contains("modesttailor://outfit")
    )

    @Suppress("DEPRECATION")
    val streamUri = innerSend.getParcelableExtra<Uri>(Intent.EXTRA_STREAM)
    assertNotNull(streamUri)
    assertEquals("${context.packageName}.fileprovider", streamUri!!.authority)
  }

  @Test
  fun `closet tag search filters saved outfits by summer formal work and custom hashtags`() {
    val summerOutfit = SavedOutfit(
      id = "o1",
      title = "Breezy Linen Maxi Co-ord",
      audience = "Ladies",
      occasion = "Breezy Summer Linen",
      trendHighlight = "Quiet Luxury Linen",
      coverageVerification = "Full wrist sleeves and ankle drape",
      stylingNotes = "Lightweight chiffon wrap #brunch",
      matchedPieces = listOf("Ivory Linen Dress")
    )
    val formalOutfit = SavedOutfit(
      id = "o2",
      title = "Rosewood Silk Satin Kaftan",
      audience = "Ladies",
      occasion = "Evening Celebration",
      trendHighlight = "Pleated Satin Movement",
      coverageVerification = "Opaque double-lined floor hem",
      stylingNotes = "Champagne brooch styling",
      matchedPieces = listOf("Rosewood Satin Dress")
    )
    val workOutfit = SavedOutfit(
      id = "o3",
      title = "Sage Belted Trench & Mock Neck",
      audience = "Ladies",
      occasion = "Work & Studio",
      trendHighlight = "Structured Loose Tailoring",
      coverageVerification = "High collar and full cuffs",
      stylingNotes = "Ideal for office presentations",
      matchedPieces = listOf("Sage Linen Trench")
    )

    assertTrue("Summer" in summerOutfit.deriveStyleTags())
    assertTrue("brunch" in summerOutfit.deriveStyleTags())
    assertTrue("Formal" in formalOutfit.deriveStyleTags())
    assertTrue("Work" in workOutfit.deriveStyleTags())

    assertTrue(summerOutfit.matchesClosetFilter("All", "summer"))
    assertFalse(formalOutfit.matchesClosetFilter("All", "summer"))

    assertTrue(formalOutfit.matchesClosetFilter("All", "#formal"))
    assertFalse(workOutfit.matchesClosetFilter("All", "#formal"))

    assertTrue(workOutfit.matchesClosetFilter("All", "work"))
    assertTrue(workOutfit.matchesClosetFilter("All", "work summer"))
    assertFalse(summerOutfit.matchesClosetFilter("All", "work"))

    val toggledOn = ClosetSearchHelper.toggleTagInQuery("", "Summer")
    assertEquals("summer", toggledOn)
    val toggledOff = ClosetSearchHelper.toggleTagInQuery("summer formal", "Summer")
    assertEquals("formal", toggledOff)
  }

  @Test
  fun `daily outfit feedback generates rules-valid id and feeds AI preference learning block`() {
    val docId = outfitFeedbackDocId("2026-11-23", "Monday Sage Linen & Ivory Silk Edit!")
    assertTrue(docId.matches(Regex("^[a-zA-Z0-9_\\-]{1,128}$")))
    assertEquals(FeedbackVote.UP, FeedbackVote.fromRaw("up"))
    assertEquals(FeedbackVote.DOWN, FeedbackVote.fromRaw("DOWN"))
    assertNull(FeedbackVote.fromRaw("invalid"))

    val service = TailorAiService()
    val block = service.buildFeedbackLearningBlock(
      listOf(
        OutfitFeedback(
          outfitTitle = "Sage Linen Trench Co-ord",
          vote = FeedbackVote.UP.name,
          audience = "Ladies",
          trendHighlight = "Quiet Luxury Linen",
          matchedPieces = listOf("Sage Linen Trench")
        ),
        OutfitFeedback(
          outfitTitle = "Heavy Velvet Evening Abaya",
          vote = FeedbackVote.DOWN.name,
          audience = "Ladies",
          trendHighlight = "Velvet Drape",
          matchedPieces = listOf("Heavy Velvet Abaya")
        )
      )
    )
    assertTrue(block.contains("Liked Looks (Thumbs Up"))
    assertTrue(block.contains("Sage Linen Trench Co-ord"))
    assertTrue(block.contains("Disliked Looks (Thumbs Down"))
    assertTrue(block.contains("Heavy Velvet Evening Abaya"))
  }

  @Test
  fun `clothing size filter partitions boutique inventory and invalidates fingerprint`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")

    val baseProfile = StyleProfile(
      userId = "u1",
      audience = "Ladies & Girls",
      topSize = "M",
      bottomSize = "M",
      dressAbayaLength = "54",
      girlsSize = "Girls 10-12"
    )
    val xxlTallLadiesProfile = baseProfile.copy(
      audience = "Ladies",
      topSize = "XXL",
      bottomSize = "XS",
      dressAbayaLength = "60",
      girlsSize = "Not Needed"
    )

    assertNotEquals(
      baseProfile.preferenceFingerprint(),
      xxlTallLadiesProfile.preferenceFingerprint()
    )

    val allMatchedForDefault = SizeMatchingHelper.partitionInventoryBySize(starter, baseProfile)
    assertTrue(allMatchedForDefault.matchingItems.any { it.name.contains("Silk Ivory Bishop-Sleeve") })
    assertTrue(allMatchedForDefault.matchingItems.any { it.name.contains("Espresso Satin-Trimmed Open Abaya") })
    assertTrue(allMatchedForDefault.matchingItems.any { it.name.contains("Girls' Chambray") })

    val filtered = SizeMatchingHelper.partitionInventoryBySize(starter, xxlTallLadiesProfile)
    val matchedNames = filtered.matchingItems.map { it.name }
    val excludedNames = filtered.excludedItems.map { it.name }

    // Trench ("S - XXL") & Skirt ("XS - XXL") & One Size Hijab match top=XXL, bottom=XS
    assertTrue(matchedNames.any { it.contains("Sage Belted Longline Linen Trench Coat") })
    assertTrue(matchedNames.any { it.contains("Rosewood Sunburst Pleated Satin Maxi Skirt") })
    assertTrue(matchedNames.any { it.contains("Champagne Modal Crinkle Hijab") })

    // Blouse ("XS - XL") excludes XXL top, Abaya ("52 - 58 Length") excludes 60", Girls/Teens excluded
    assertTrue(excludedNames.any { it.contains("Silk Ivory Bishop-Sleeve Mock-Neck Blouse") })
    assertTrue(excludedNames.any { it.contains("Espresso Satin-Trimmed Open Abaya") })
    assertTrue(excludedNames.any { it.contains("Girls' Chambray") })

    val aiPromptBlock = TailorAiService().buildSizeFilteredInventoryBlock(xxlTallLadiesProfile, starter)
    assertTrue(aiPromptBlock.contains("SIZE-MATCHED IN-STOCK PIECES"))
    assertTrue(aiPromptBlock.contains("EXCLUDED (OUT OF SIZE RANGE"))
    assertTrue(aiPromptBlock.contains("Silk Ivory Bishop-Sleeve Mock-Neck Blouse [XS - XL]"))

    val compactDailyBlock = TailorAiService().buildCompactDailyInventoryBlock(xxlTallLadiesProfile, starter)
    assertTrue(compactDailyBlock.contains("Sage Belted Longline Linen Trench Coat"))
    assertFalse(compactDailyBlock.contains("Silk Ivory Bishop-Sleeve Mock-Neck Blouse"))
  }

  @Test
  fun `youth size filter accurately matches girls and teens ranges`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val girls14Profile = StyleProfile(
      userId = "u1",
      audience = "Girls",
      girlsSize = "Girls 14"
    )
    val filtered = SizeMatchingHelper.partitionInventoryBySize(starter, girls14Profile)
    val matchedNames = filtered.matchingItems.map { it.name }

    // Cardigan is Girls 6 - 14 (matches 14), Dress is Girls 6 - 12 (excludes 14)
    assertTrue(matchedNames.any { it.contains("Dusty Rose Pointelle Long-Sleeve Cardigan") })
    assertFalse(matchedNames.any { it.contains("Chambray Peter-Pan Collar Tiered Maxi Dress") })
  }

  @Test
  fun `guest atelier session works immediately with starter inventory bookmarks and sizes`() = runTest {
    val vm = com.example.ui.GuestAtelierViewModel(
      aiService = TailorAiService(),
      dailyOutfitCache = null,
      autoGenerateDailyEdit = false
    )

    val initialProfile = (vm.profileState.first() as com.example.ui.viewmodel.DataUiState.Success).data
    assertEquals("Guest Stylist", initialProfile.displayName)
    assertEquals("guest", initialProfile.userId)

    val initialInventory = (vm.inventoryState.first() as com.example.ui.viewmodel.DataUiState.Success).data
    assertTrue(initialInventory.isNotEmpty())

    val sampleLook = AiCuratedOutfit(
      title = "Linen Trench & Pleated Skirt",
      audience = "Ladies",
      occasion = "Work & Studio",
      trendHighlight = "Quiet Luxury Linen",
      coverageVerification = "Full wrist cuffs and ankle drape",
      matchedPieces = listOf("Sage Linen Trench"),
      boutiqueSources = listOf("Noor Atelier"),
      stylingNotes = "Effortless tailored layering."
    )
    vm.toggleClosetBookmark(sampleLook)
    assertTrue("Linen Trench & Pleated Skirt" in vm.savedLookTitles.first())
    assertEquals(1, vm.savedOutfitsCount.first())

    vm.submitDailyOutfitFeedback(sampleLook, FeedbackVote.UP, "2026-11-23")
    assertEquals(
      FeedbackVote.UP,
      vm.dailyFeedbackVotes.first()["2026-11-23|Linen Trench & Pleated Skirt"]
    )

    var callbackFired = false
    var updatedDraft: StyleProfile? = null
    vm.saveProfile(
      profile = initialProfile.copy(topSize = "XL", cityOrArea = "Downtown"),
      onSaved = { callbackFired = true },
      onProfileChanged = { updatedDraft = it }
    )
    assertTrue(callbackFired)
    assertEquals("XL", updatedDraft?.topSize)
    assertEquals("Downtown", updatedDraft?.cityOrArea)
  }

  @Test
  fun `size and coverage partition accurately reflects hijab and hemline requirements`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val strictFloorNoHijab = StyleProfile(
      userId = "u1",
      audience = "Ladies",
      hemlineRule = "Maxi / Floor-Length",
      hijabFriendly = false,
      topSize = "M",
      bottomSize = "M",
      dressAbayaLength = "54"
    )
    val result = SizeMatchingHelper.partitionInventoryBySizeAndCoverage(starter, strictFloorNoHijab)
    val matchedNames = result.matchingItems.map { it.name }
    val excludedNames = result.excludedItems.map { it.name }

    // Floor-length Ladies skirt, blouse, and abaya match; hijab & calf-skimming duster & girls/teens excluded
    assertTrue(matchedNames.any { it.contains("Rosewood Sunburst Pleated Satin Maxi Skirt") })
    assertTrue(matchedNames.any { it.contains("Espresso Satin-Trimmed Open Abaya") })
    assertTrue(excludedNames.any { it.contains("Champagne Modal Crinkle Hijab") })
    assertTrue(excludedNames.any { it.contains("Sage Belted Longline Linen Trench") })
  }

  @Test
  fun `my closet exact size matching isolates compatible outfits by catalog range length and explicit tags`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val xxlTallLadies = StyleProfile(
      userId = "u1",
      audience = "Ladies",
      topSize = "XXL",
      bottomSize = "XS",
      dressAbayaLength = "60",
      girlsSize = "Not Needed"
    )

    val matchingTrenchLook = SavedOutfit(
      id = "fit_trench",
      title = "Sage Trench & Sunburst Satin Look",
      audience = "Ladies",
      occasion = "Work & Studio",
      matchedPieces = listOf(
        "Sage Belted Longline Linen Trench Coat",
        "Rosewood Sunburst Pleated Satin Maxi Skirt",
        "Champagne Modal Crinkle Hijab & Shawl Set"
      )
    )
    val blouseTooSmallLook = SavedOutfit(
      id = "no_fit_blouse",
      title = "Ivory Silk Mock-Neck Studio Edit",
      audience = "Ladies",
      occasion = "Work & Studio",
      matchedPieces = listOf("Silk Ivory Bishop-Sleeve Mock-Neck Blouse")
    )
    val shortAbayaLook = SavedOutfit(
      id = "no_fit_abaya",
      title = "Espresso Open Abaya Evening Edit",
      audience = "Ladies",
      occasion = "Festive & Celebration",
      matchedPieces = listOf("Espresso Satin-Trimmed Open Abaya (54\" Length)")
    )
    val girlsLook = SavedOutfit(
      id = "no_fit_girls",
      title = "Girls Chambray Garden Look",
      audience = "Girls",
      occasion = "Weekend Garden Brunch",
      matchedPieces = listOf("Girls' Chambray Peter-Pan Collar Tiered Maxi Dress")
    )

    assertTrue(matchingTrenchLook.matchesExactSizes(xxlTallLadies, starter))
    assertFalse(blouseTooSmallLook.matchesExactSizes(xxlTallLadies, starter))
    assertFalse(shortAbayaLook.matchesExactSizes(xxlTallLadies, starter))
    assertFalse(girlsLook.matchesExactSizes(xxlTallLadies, starter))

    assertTrue(matchingTrenchLook.matchesClosetFilter("All", "", true, xxlTallLadies, starter))
    assertFalse(blouseTooSmallLook.matchesClosetFilter("All", "", true, xxlTallLadies, starter))
  }

  @Test
  fun `my closet screen exact size filter toggle isolates matching outfits in UI`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val profile = StyleProfile(
      userId = "u1",
      audience = "Ladies",
      topSize = "XXL",
      bottomSize = "XS",
      dressAbayaLength = "60",
      girlsSize = "Not Needed"
    )
    val outfits = listOf(
      SavedOutfit(
        id = "o_fit",
        title = "Sage Trench & Pleated Skirt",
        audience = "Ladies",
        occasion = "Work & Studio",
        matchedPieces = listOf(
          "Sage Belted Longline Linen Trench Coat",
          "Rosewood Sunburst Pleated Satin Maxi Skirt"
        )
      ),
      SavedOutfit(
        id = "o_blouse",
        title = "Ivory Bishop-Sleeve Look",
        audience = "Ladies",
        occasion = "Work & Studio",
        matchedPieces = listOf("Silk Ivory Bishop-Sleeve Mock-Neck Blouse")
      ),
      SavedOutfit(
        id = "o_girls",
        title = "Chambray Garden Dress",
        audience = "Girls",
        occasion = "Weekend Garden Brunch",
        matchedPieces = listOf("Girls' Chambray Peter-Pan Collar Tiered Maxi Dress")
      )
    )

    composeTestRule.setContent {
      ModestTailorTheme {
        MyClosetScreen(
          savedOutfitsState = DataUiState.Success(outfits),
          styleProfile = profile,
          inventoryItems = starter,
          onToggleFavorite = { _, _ -> },
          onUpdateOutfitNotes = { _, _, _, _ -> },
          onDeleteOutfit = {}
        )
      }
    }

    // Initially all 3 saved outfits exist (scroll grid as needed for smaller test viewport)
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("o_fit")
    composeTestRule.onNodeWithTag("saved_outfit_card_o_fit").assertIsDisplayed()
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("o_blouse")
    composeTestRule.onNodeWithTag("saved_outfit_card_o_blouse").assertIsDisplayed()
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("o_girls")
    composeTestRule.onNodeWithTag("saved_outfit_card_o_girls").assertIsDisplayed()

    // Scroll back to controls and toggle Exact Size Match ON
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToIndex(0)
    composeTestRule.onNodeWithTag("closet_exact_size_toggle").performScrollTo().performClick()

    // Only the outfit fitting Top XXL & Bottom XS remains displayed
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("o_fit")
    composeTestRule.onNodeWithTag("saved_outfit_card_o_fit").assertIsDisplayed()
    composeTestRule.onNodeWithTag("saved_outfit_card_o_blouse").assertDoesNotExist()
    composeTestRule.onNodeWithTag("saved_outfit_card_o_girls").assertDoesNotExist()

    // Toggle Exact Size Match back OFF and verify all looks return
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToIndex(0)
    composeTestRule.onNodeWithTag("closet_exact_size_toggle").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("o_blouse")
    composeTestRule.onNodeWithTag("saved_outfit_card_o_blouse").assertIsDisplayed()
    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("o_girls")
    composeTestRule.onNodeWithTag("saved_outfit_card_o_girls").assertIsDisplayed()
  }

  @Test
  fun `closet analytics helper computes color distribution and favorite boutique breakdown`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val outfits = listOf(
      SavedOutfit(
        id = "a1",
        title = "Rosewood Satin Studio Look",
        audience = "Ladies",
        occasion = "Work & Studio",
        matchedPieces = listOf(
          "Rosewood Sunburst Pleated Satin Maxi Skirt",
          "Silk Ivory Bishop-Sleeve Mock-Neck Blouse"
        ),
        boutiqueSources = listOf("Atelier Noor", "Atelier Noor"),
        favorite = true
      ),
      SavedOutfit(
        id = "a2",
        title = "Sage Trench Layer",
        audience = "Ladies",
        occasion = "Everyday Chic",
        matchedPieces = listOf("Sage Belted Longline Linen Trench Coat"),
        boutiqueSources = listOf("Olive & Loom Boutique"),
        favorite = false
      ),
      SavedOutfit(
        id = "a3",
        title = "Rosewood Evening Abaya",
        audience = "Ladies",
        occasion = "Festive & Celebration",
        matchedPieces = listOf("Espresso Satin-Trimmed Open Abaya"),
        boutiqueSources = listOf("Atelier Noor", "Dar Al-Harir"),
        favorite = true
      )
    )

    val summary = ClosetAnalyticsHelper.analyzeCloset(outfits, starter)
    assertEquals("Rosewood", summary.topColor)
    assertEquals("Atelier Noor", summary.topFavoriteBoutique)

    val rosewood = summary.colorDistribution.firstOrNull { it.colorName == "Rosewood" }
    assertNotNull(rosewood)
    assertEquals(2, rosewood!!.count)

    val noor = summary.boutiqueBreakdown.firstOrNull { it.boutiqueName == "Atelier Noor" }
    assertNotNull(noor)
    assertEquals(2, noor!!.favoriteCount)
    assertEquals(0, noor.otherCount)
    assertEquals(2, noor.totalCount)

    val olive = summary.boutiqueBreakdown.firstOrNull { it.boutiqueName == "Olive & Loom Boutique" }
    assertNotNull(olive)
    assertEquals(0, olive!!.favoriteCount)
    assertEquals(1, olive.otherCount)
  }

  @Test
  fun `my closet screen displays wardrobe color and boutique charts and supports collapsing`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val outfits = listOf(
      SavedOutfit(
        id = "c1",
        title = "Rosewood Satin Edit",
        audience = "Ladies",
        occasion = "Work & Studio",
        matchedPieces = listOf("Rosewood Sunburst Pleated Satin Maxi Skirt"),
        boutiqueSources = listOf("Atelier Noor"),
        favorite = true
      ),
      SavedOutfit(
        id = "c2",
        title = "Sage Linen Trench",
        audience = "Ladies",
        occasion = "Everyday Chic",
        matchedPieces = listOf("Sage Belted Longline Linen Trench Coat"),
        boutiqueSources = listOf("Olive & Loom Boutique"),
        favorite = false
      )
    )

    composeTestRule.setContent {
      ModestTailorTheme {
        MyClosetScreen(
          savedOutfitsState = DataUiState.Success(outfits),
          styleProfile = StyleProfile(userId = "u1"),
          inventoryItems = starter,
          onToggleFavorite = { _, _ -> },
          onUpdateOutfitNotes = { _, _, _, _ -> },
          onDeleteOutfit = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("closet_analytics")
    composeTestRule.onNodeWithTag("closet_analytics_card").assertIsDisplayed()
    composeTestRule.onNodeWithTag("closet_color_distribution_chart").assertIsDisplayed()
    composeTestRule.onNodeWithTag("closet_boutique_breakdown_chart").assertIsDisplayed()

    composeTestRule.onNodeWithTag("closet_analytics_toggle").performClick()
    composeTestRule.onNodeWithTag("closet_color_distribution_chart").assertDoesNotExist()
    composeTestRule.onNodeWithTag("closet_analytics_toggle").performClick()
    composeTestRule.onNodeWithTag("closet_color_distribution_chart").assertIsDisplayed()
  }

  @Test
  fun `scroll up and down buttons are displayed and scroll screen content`() {
    val starter = FashionCatalogConstants.starterBoutiqueItems("u1", "Oakbrook")
    val manyOutfits = (1..8).map { idx ->
      SavedOutfit(
        id = "scroll_$idx",
        title = "Rosewood Modest Ensemble $idx",
        audience = "Ladies",
        occasion = "Work & Studio",
        matchedPieces = listOf("Rosewood Sunburst Pleated Satin Maxi Skirt"),
        boutiqueSources = listOf("Atelier Noor"),
        favorite = idx % 2 == 0
      )
    }

    composeTestRule.setContent {
      ModestTailorTheme {
        MyClosetScreen(
          savedOutfitsState = DataUiState.Success(manyOutfits),
          styleProfile = StyleProfile(userId = "u1"),
          inventoryItems = starter,
          onToggleFavorite = { _, _ -> },
          onUpdateOutfitNotes = { _, _, _, _ -> },
          onDeleteOutfit = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("scroll_controls_dock").assertIsDisplayed()
    composeTestRule.onNodeWithTag("scroll_up_button").assertIsNotEnabled()
    composeTestRule.onNodeWithTag("scroll_down_button").assertIsEnabled()

    composeTestRule.onNodeWithTag("scroll_down_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("scroll_up_button").assertIsEnabled()

    composeTestRule.onNodeWithTag("scroll_up_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("scroll_up_button").assertIsNotEnabled()
  }

  @Test
  fun `artwork helper resolves new note-driven images and deduplicates across cards`() {
    val neutralOutfit = AiCuratedOutfit(
      title = "Studio Modest Ensemble",
      audience = "Ladies",
      occasion = "Work & Studio",
      trendHighlight = "Bespoke Edit",
      coverageVerification = "High collarbone neckline & full sleeves",
      matchedPieces = listOf("Longline Layer", "Wide-Leg Trousers"),
      boutiqueSources = listOf("Atelier Noor"),
      stylingNotes = "Bespoke tailored layering."
    )

    assertEquals(
      R.drawable.camel_wool_coat_1797421691661,
      OutfitDesignArtworkHelper.resolveOutfitImage(neutralOutfit, customNote = "Warm camel wool coat")
    )
    assertEquals(
      R.drawable.monochrome_ivory_1797421691478,
      OutfitDesignArtworkHelper.resolveOutfitImage(neutralOutfit, customNote = "Quiet luxury monochrome ivory linen")
    )
    assertEquals(
      R.drawable.dusty_mauve_pleats_1797421691701,
      OutfitDesignArtworkHelper.resolveOutfitImage(neutralOutfit, customNote = "Dusty mauve pleated chiffon look")
    )
    assertEquals(
      R.drawable.champagne_kaftan_1797421692630,
      OutfitDesignArtworkHelper.resolveOutfitImage(neutralOutfit, customNote = "Champagne pearl celebration kaftan")
    )
    assertEquals(
      R.drawable.winter_knit_coat_1797421706604,
      OutfitDesignArtworkHelper.resolveOutfitImage(neutralOutfit, customNote = "Cozy winter cable-knit layers")
    )

    val girlsOutfit = neutralOutfit.copy(audience = "Girls", occasion = "Weekend Garden Brunch")
    assertEquals(
      R.drawable.girls_pastel_spring_1797421692893,
      OutfitDesignArtworkHelper.resolveOutfitImage(girlsOutfit, customNote = "Pastel floral spring tiered dress")
    )

    val threeSimilarLooks = listOf(
      neutralOutfit.copy(title = "Look One"),
      neutralOutfit.copy(title = "Look Two"),
      neutralOutfit.copy(title = "Look Three")
    )
    val resolvedList = OutfitDesignArtworkHelper.resolveOutfitImagesForList(
      outfits = threeSimilarLooks,
      customNote = "Warm camel autumn layers",
      preferBespokeNonSample = true
    )
    assertEquals(3, resolvedList.size)
    assertEquals(3, resolvedList.toSet().size)
    assertEquals(R.drawable.camel_wool_coat_1797421691661, resolvedList.first())
  }

  @Test
  fun `exact size stock alert tracker alerts on matching additions and restocks and clears on acknowledge`() {
    val profile = StyleProfile(
      userId = "u1",
      audience = "Ladies",
      topSize = "M",
      bottomSize = "M",
      dressAbayaLength = "54",
      girlsSize = "Not Needed"
    )
    val initialSkirt = InventoryItem(
      id = "inv_skirt",
      userId = "u1",
      name = "Rosewood Sunburst Pleated Satin Maxi Skirt",
      category = "Bottom",
      audience = "Ladies",
      sizeRange = "XS - XXL",
      inStock = true
    )
    val nonMatchingOutOfSizeBlouse = InventoryItem(
      id = "inv_xs_only",
      userId = "u1",
      name = "Petite Silk Mock-Neck Blouse",
      category = "Top",
      audience = "Ladies",
      sizeRange = "XS - S",
      inStock = true
    )
    val newExactMatchBlouse = InventoryItem(
      id = "inv_m_blouse",
      userId = "u1",
      name = "Ivory Bishop-Sleeve Linen Tunic",
      category = "Top",
      audience = "Ladies",
      sizeRange = "S - L",
      inStock = true
    )

    val tracker = ExactSizeStockAlertTracker(InMemoryStockAlertStore())

    // 1. Baseline boot: existing stock becomes baseline so no false alert fires
    val baseline = tracker.evaluate(listOf(initialSkirt), profile)
    assertEquals(0, baseline.unreadCount)

    // 2. Adding an out-of-size item (XS-S for M user) does NOT alert
    val afterNonMatch = tracker.evaluate(listOf(initialSkirt, nonMatchingOutOfSizeBlouse), profile)
    assertEquals(0, afterNonMatch.unreadCount)

    // 3. Adding an exact-size matching item triggers unread notification alert
    val afterExactMatch = tracker.evaluate(
      listOf(initialSkirt, nonMatchingOutOfSizeBlouse, newExactMatchBlouse),
      profile
    )
    assertEquals(1, afterExactMatch.unreadCount)
    assertEquals(setOf("inv_m_blouse"), afterExactMatch.newItemIds)

    // 4. Marking all seen acknowledges current items and clears badge
    val afterAck = tracker.acknowledgeAll(
      listOf(initialSkirt, nonMatchingOutOfSizeBlouse, newExactMatchBlouse)
    )
    assertEquals(0, afterAck.unreadCount)

    // 5. Going out of stock then restocking triggers a fresh restock alert
    tracker.evaluate(
      listOf(initialSkirt.copy(inStock = false), nonMatchingOutOfSizeBlouse, newExactMatchBlouse),
      profile
    )
    val afterRestock = tracker.evaluate(
      listOf(initialSkirt.copy(inStock = true), nonMatchingOutOfSizeBlouse, newExactMatchBlouse),
      profile
    )
    assertEquals(1, afterRestock.unreadCount)
    assertEquals(setOf("inv_skirt"), afterRestock.newItemIds)
  }

  @Test
  fun `guest atelier view model updates size match alert state when items arrive or restock`() = runTest {
    val vm = com.example.ui.GuestAtelierViewModel(
      aiService = TailorAiService(),
      dailyOutfitCache = null,
      autoGenerateDailyEdit = false,
      stockAlertStore = InMemoryStockAlertStore()
    )

    assertEquals(0, vm.sizeMatchAlertState.value.unreadCount)

    val matchingNewArrival = InventoryItem(
      id = "arrival_1",
      userId = "guest",
      name = "Emerald Longline Silk Trench",
      category = "Outerwear",
      audience = "Ladies",
      boutiqueName = "Atelier Noor",
      sizeRange = "M - XL",
      inStock = true
    )
    val nonMatchingArrival = InventoryItem(
      id = "arrival_xs",
      userId = "guest",
      name = "Petite Linen Skirt",
      category = "Bottom",
      audience = "Ladies",
      boutiqueName = "Atelier Noor",
      sizeRange = "XS - S",
      inStock = true
    )

    vm.addInventoryItem(nonMatchingArrival)
    composeTestRule.waitForIdle()
    assertEquals(0, vm.sizeMatchAlertState.value.unreadCount)

    vm.addInventoryItem(matchingNewArrival)
    composeTestRule.waitForIdle()
    assertEquals(1, vm.sizeMatchAlertState.value.unreadCount)
    assertTrue(
      vm.sizeMatchAlertState.value.newMatchingItems.any { it.name == "Emerald Longline Silk Trench" }
    )

    vm.acknowledgeSizeMatchAlerts()
    assertEquals(0, vm.sizeMatchAlertState.value.unreadCount)

    // Restock an existing Ladies M item -> triggers alert again
    vm.toggleInventoryStock("guest_starter_0", false)
    composeTestRule.waitForIdle()
    vm.toggleInventoryStock("guest_starter_0", true)
    composeTestRule.waitForIdle()
    assertEquals(1, vm.sizeMatchAlertState.value.unreadCount)
    assertTrue("guest_starter_0" in vm.sizeMatchAlertState.value.newItemIds)
  }

  @Test
  fun `studio and inventory screens display exact size alert badges banners and support dismissal`() {
    val profile = StyleProfile(
      userId = "u1",
      audience = "Ladies",
      topSize = "M",
      bottomSize = "M",
      dressAbayaLength = "54"
    )
    val newArrival = InventoryItem(
      id = "new_m_tunic",
      userId = "u1",
      name = "Sage Silk Mock-Neck Tunic",
      category = "Top",
      audience = "Ladies",
      boutiqueName = "Atelier Noor",
      sizeRange = "S - L",
      inStock = true
    )
    val alertState = ExactSizeStockAlertState(
      newMatchingItems = listOf(newArrival),
      unreadCount = 1,
      newItemIds = setOf("new_m_tunic")
    )

    var studioDismissed = false
    var navigatedToInventory = false
    composeTestRule.setContent {
      ModestTailorTheme {
        StylistStudioScreen(
          profileState = DataUiState.Success(profile),
          inventoryState = DataUiState.Success(listOf(newArrival)),
          stylistState = StylistUiState.Idle,
          savedLookTitles = emptySet(),
          sizeMatchAlertState = alertState,
          onGenerateOutfits = { _, _, _ -> },
          onSaveOutfit = {},
          onAcknowledgeSizeMatchAlerts = { studioDismissed = true },
          onSeedStarterInventory = {},
          onNavigateToProfile = {},
          onNavigateToInventory = { navigatedToInventory = true }
        )
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("studio_stock_alert_badge", useUnmergedTree = true).assertIsDisplayed()
    composeTestRule.onNodeWithTag("studio_exact_size_alert_banner").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("studio_view_stock_alert_button").performScrollTo().performClick()
    assertTrue(navigatedToInventory)
    composeTestRule.onNodeWithTag("studio_dismiss_stock_alert_button").performScrollTo().performClick()
    assertTrue(studioDismissed)
  }

  @Test
  fun `inventory screen displays exact size alert banner and new fit card badge`() {
    val newArrival = InventoryItem(
      id = "new_m_skirt",
      userId = "u1",
      name = "Rosewood Satin Accordion Skirt",
      category = "Bottom",
      audience = "Ladies",
      boutiqueName = "Atelier Noor",
      sizeRange = "M - XL",
      inStock = true
    )
    val alertState = ExactSizeStockAlertState(
      newMatchingItems = listOf(newArrival),
      unreadCount = 1,
      newItemIds = setOf("new_m_skirt")
    )
    var dismissed = false
    composeTestRule.setContent {
      ModestTailorTheme {
        BoutiqueInventoryScreen(
          inventoryState = DataUiState.Success(listOf(newArrival)),
          garmentScanState = GarmentScanUiState.Idle,
          defaultDistrict = "Oakbrook",
          sizeMatchAlertState = alertState,
          onAcknowledgeSizeMatchAlerts = { dismissed = true },
          onAddItem = {},
          onToggleStock = { _, _ -> },
          onDeleteItem = {},
          onSeedStarterInventory = {},
          onAnalyzeGarmentBitmap = {},
          onClearGarmentScan = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("inventory_exact_size_alert_banner").assertIsDisplayed()
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("new_m_skirt")
    composeTestRule.onNodeWithTag("new_fit_badge_new_m_skirt").assertIsDisplayed()
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToIndex(0)
    composeTestRule.onNodeWithTag("dismiss_stock_alert_button").performClick()
    assertTrue(dismissed)
  }
}



