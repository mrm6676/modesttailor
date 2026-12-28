package com.example

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToIndex
import androidx.compose.ui.test.performScrollToKey
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.ai.TailorAiService
import com.example.data.ai.TryOnGenerator
import com.example.data.ai.TryOnMode
import com.example.data.ai.TryOnTarget
import com.example.data.ai.VirtualTryOnPromptBuilder
import com.example.data.ai.toTryOnTarget
import com.example.data.model.AiCuratedOutfit
import com.example.data.model.FashionCatalogConstants
import com.example.data.model.FeedbackVote
import com.example.data.model.InventoryItem
import com.example.data.model.OutfitFeedback
import com.example.data.model.SavedOutfit
import com.example.data.model.SavedTryOnLook
import com.example.data.model.StyleProfile
import com.example.data.model.TailoringMeasurements
import com.example.data.model.formattedSummary
import com.example.data.model.hasAnyValue
import com.example.data.model.outfitFeedbackDocId
import com.example.data.model.preferenceFingerprint
import com.example.ui.screens.BoutiqueInventoryScreen
import com.example.ui.screens.ClosetSubTab
import com.example.ui.screens.ModestyProfileScreen
import com.example.ui.screens.MyClosetScreen
import com.example.ui.screens.PlannerScreen
import com.example.ui.screens.StylistStudioScreen
import com.example.ui.screens.VirtualTryOnSheetContent
import com.example.ui.screens.formatCostPerWear
import com.example.ui.theme.ModestTailorTheme
import com.example.ui.viewmodel.DataUiState
import com.example.ui.viewmodel.GarmentScanUiState
import com.example.ui.viewmodel.StylistUiState
import com.example.ui.viewmodel.TryOnRenderState
import com.example.ui.viewmodel.VirtualTryOnSessionState
import com.example.ui.viewmodel.VirtualTryOnViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.util.AppCurrency
import com.example.util.AppCurrencyProvider
import com.example.util.AppLanguage
import com.example.util.AppLanguageProvider
import com.example.util.AtelierPlannerState
import com.example.util.BoutiquePromoDefaults
import com.example.util.InMemoryAppCurrencyStore
import com.example.util.InMemoryAppLanguageStore
import com.example.util.AtelierPlanningHelper
import com.example.util.ClosetAnalyticsHelper
import com.example.util.ClosetSearchHelper
import com.example.util.ClosetSearchHelper.deriveStyleTags
import com.example.util.ClosetSearchHelper.matchesClosetFilter
import com.example.util.ExactSizeStockAlertState
import com.example.util.ExactSizeStockAlertTracker
import com.example.util.InMemoryPlannerStore
import com.example.util.InMemoryStockAlertStore
import com.example.util.OutfitDesignArtworkHelper
import com.example.util.OutfitShareHelper
import com.example.util.PlannerActions
import com.example.util.PlannerStateController
import com.example.util.PromoDiscountHelper
import com.example.util.PromoStatusKind
import com.example.ui.components.ShoppingBagSheetContent
import com.example.util.BoutiqueFitChartHelper
import com.example.util.BoutiqueReservation
import com.example.util.FitChartFilter
import com.example.util.FitShareBucket
import com.example.util.InMemoryReservationStore
import com.example.util.InMemoryShoppingBagStore
import com.example.util.PickupSlotHelper
import com.example.util.ReservationActions
import com.example.util.ReservationController
import com.example.util.ReservationStatus
import com.example.util.SharedPreferencesPlannerStore
import com.example.util.SharedPreferencesReservationStore
import com.example.util.SharedPreferencesShoppingBagStore
import com.example.util.SharedPreferencesTryOnGalleryStore
import com.example.util.ShoppingBagActions
import com.example.util.ShoppingBagController
import com.example.util.ShoppingBagItem
import com.example.util.ShoppingBagState
import com.example.util.ShoppingChecklistItem
import com.example.util.SizeMatchingHelper
import com.example.util.SizeMatchingHelper.matchesExactSizes
import com.example.util.TravelCapsuleState
import com.example.util.TryOnImageCodec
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

  @Test
  fun `pricing breakdown uses matched inventory prices fallback estimates and owned zero`() {
    val inventory = listOf(
      InventoryItem(
        id = "inv_blouse",
        userId = "u1",
        name = "Silk Ivory Bishop-Sleeve Mock-Neck Blouse",
        category = "Top",
        audience = "Ladies",
        boutiqueName = "Atelier Noor",
        priceUsd = 118.0,
        sizeRange = "XS - XL",
        inStock = true
      ),
      InventoryItem(
        id = "inv_owned",
        userId = "u1",
        name = "Champagne Modal Crinkle Hijab",
        category = "Headwear & Accessory",
        audience = "Ladies",
        boutiqueName = "My Wardrobe",
        priceUsd = 0.0,
        sizeRange = "One Size",
        inStock = true
      )
    )
    val breakdown = AtelierPlanningHelper.estimateOutfitPriceBreakdown(
      pieces = listOf(
        "Silk Ivory Bishop-Sleeve Mock-Neck Blouse",
        "Champagne Modal Crinkle Hijab",
        "Tailored Pleated Maxi Skirt"
      ),
      boutiqueSources = listOf("Atelier Noor"),
      inventory = inventory
    )

    assertEquals(3, breakdown.pieces.size)
    assertFalse(breakdown.pieces[0].isEstimatedPrice)
    assertEquals(118.0, breakdown.pieces[0].priceUsd, 0.01)

    assertFalse(breakdown.pieces[1].isEstimatedPrice)
    assertTrue(breakdown.pieces[1].isOwnedOrCloset)
    assertEquals(0.0, breakdown.pieces[1].priceUsd, 0.01)

    assertTrue(breakdown.pieces[2].isEstimatedPrice)
    assertEquals(68.0, breakdown.pieces[2].priceUsd, 0.01)
    assertTrue(breakdown.hasEstimatedPrices)
    assertEquals(186.0, breakdown.totalUsd, 0.01)
  }

  @Test
  fun `fabric comfort guide scores chiffon as semi sheer denim as opaque and applies profile rules`() {
    val profile = StyleProfile(
      userId = "u1",
      necklineRule = "High Collar / Mock Neck",
      sleeveRule = "Full Wrist-Length"
    )
    val chiffonGuide = AtelierPlanningHelper.resolveFabricComfortGuide(
      text = "Airy Chiffon Tiered Maxi Dress",
      season = "Warm Summer",
      profile = profile
    )
    assertEquals(1, chiffonGuide.opacityScore)
    assertTrue(chiffonGuide.opacityLevel.contains("Semi-Sheer"))
    assertTrue(chiffonGuide.layeringAdvice.contains("High Collar / Mock Neck"))

    val structuredGuide = AtelierPlanningHelper.resolveFabricComfortGuide(
      text = "Structured Denim Trench & Medina Crepe Skirt",
      season = "Crisp Autumn",
      profile = profile
    )
    assertEquals(3, structuredGuide.opacityScore)
    assertEquals("Fully Opaque", structuredGuide.opacityLevel)
  }

  @Test
  fun `travel capsule packing list deduplicates outfits adds essentials and tracks custom packed state`() {
    val outfits = listOf(
      SavedOutfit(
        id = "cap_1",
        title = "Studio Linen Look",
        matchedPieces = listOf("Ivory Silk Blouse", "Sage Linen Trench")
      ),
      SavedOutfit(
        id = "cap_2",
        title = "Dinner Satin Look",
        matchedPieces = listOf("Ivory Silk Blouse", "Rosewood Satin Skirt")
      )
    )
    val capsule = TravelCapsuleState(
      tripName = "Istanbul Spring",
      daysCount = 4,
      climate = "Mild / All-Season",
      includedOutfitIds = setOf("cap_1", "cap_2"),
      customItems = listOf("Travel Steamer"),
      packedItemKeys = setOf("custom:travel steamer")
    )

    val list = AtelierPlanningHelper.buildPackingList(capsule, outfits)
    val blouse = list.firstOrNull { it.label == "Ivory Silk Blouse" }
    assertNotNull(blouse)
    assertEquals("Wear ×2", blouse!!.qtyHint)
    assertEquals(2, blouse.sourceOutfits.size)

    assertTrue(list.any { it.label == "Slip / layering tee" })
    assertTrue(list.any { it.label == "Hijab pins & undercap" })

    val steamer = list.firstOrNull { it.label == "Travel Steamer" }
    assertNotNull(steamer)
    assertTrue(steamer!!.isCustom)
    assertTrue(steamer.packed)
  }

  @Test
  fun `shared preferences planner store encodes and decodes full state round trip`() {
    val original = AtelierPlannerState(
      budgetCapUsd = 425.5,
      shoppingList = listOf(
        ShoppingChecklistItem(
          id = "item_1",
          name = "Sage Linen Trench",
          boutiqueName = "Atelier Noor",
          priceUsd = 145.0,
          sizeNote = "M",
          sourceOutfitTitle = "Work Edit",
          category = "Outerwear",
          purchased = true
        )
      ),
      capsule = TravelCapsuleState(
        tripName = "London Retreat",
        daysCount = 5,
        climate = "Crisp Autumn",
        includedOutfitIds = setOf("o1", "o2"),
        customItems = listOf("Umbrella"),
        packedItemKeys = setOf("custom:umbrella")
      )
    )

    val encoded = SharedPreferencesPlannerStore.encodeState(original)
    val decoded = SharedPreferencesPlannerStore.decodeState(encoded)
    assertEquals(425.5, decoded.budgetCapUsd, 0.01)
    assertEquals(1, decoded.shoppingList.size)
    assertEquals("Sage Linen Trench", decoded.shoppingList[0].name)
    assertTrue(decoded.shoppingList[0].purchased)
    assertEquals("London Retreat", decoded.capsule.tripName)
    assertEquals(5, decoded.capsule.daysCount)
    assertEquals("Crisp Autumn", decoded.capsule.climate)
    assertEquals(setOf("o1", "o2"), decoded.capsule.includedOutfitIds)
    assertEquals(listOf("Umbrella"), decoded.capsule.customItems)
    assertEquals(setOf("custom:umbrella"), decoded.capsule.packedItemKeys)
  }

  @Test
  fun `guest atelier view model planner actions manage budget shopping and travel capsule`() {
    val vm = com.example.ui.GuestAtelierViewModel(
      aiService = TailorAiService(),
      dailyOutfitCache = null,
      autoGenerateDailyEdit = false,
      stockAlertStore = InMemoryStockAlertStore(),
      plannerStore = InMemoryPlannerStore()
    )

    vm.plannerActions.onSetBudgetCap(500.0)
    assertEquals(500.0, vm.plannerState.value.budgetCapUsd, 0.01)

    val breakdown = AtelierPlanningHelper.estimateOutfitPriceBreakdown(
      pieces = listOf("Ivory Silk Blouse", "Modal Hijab"),
      boutiqueSources = listOf("Atelier Noor")
    )
    vm.plannerActions.onAddShoppingFromOutfit("Spring Studio Look", breakdown)
    assertEquals(2, vm.plannerState.value.shoppingList.size)

    // Duplicate add from same outfit should not duplicate entries
    vm.plannerActions.onAddShoppingFromOutfit("Spring Studio Look", breakdown)
    assertEquals(2, vm.plannerState.value.shoppingList.size)

    val firstId = vm.plannerState.value.shoppingList.first().id
    vm.plannerActions.onToggleShoppingPurchased(firstId)
    assertEquals(1, vm.plannerState.value.purchasedCount)

    vm.plannerActions.onClearPurchasedShopping()
    assertEquals(1, vm.plannerState.value.shoppingList.size)
    assertEquals(0, vm.plannerState.value.purchasedCount)

    vm.plannerActions.onToggleOutfitInCapsule("saved_1", "Saved Look")
    assertTrue("saved_1" in vm.plannerState.value.capsule.includedOutfitIds)
    vm.plannerActions.onToggleOutfitInCapsule("saved_1", "Saved Look")
    assertFalse("saved_1" in vm.plannerState.value.capsule.includedOutfitIds)
  }

  @Test
  fun `planner screen switches between budget shopping and travel capsule tabs`() {
    val sampleState = AtelierPlannerState(
      budgetCapUsd = 350.0,
      shoppingList = listOf(
        ShoppingChecklistItem(
          id = "s_ui_1",
          name = "Rosewood Satin Skirt",
          boutiqueName = "Atelier Noor",
          priceUsd = 95.0
        )
      ),
      capsule = TravelCapsuleState(tripName = "Weekend Escape", daysCount = 3)
    )
    composeTestRule.setContent {
      ModestTailorTheme {
        PlannerScreen(
          plannerState = sampleState,
          savedOutfits = listOf(
            SavedOutfit(id = "cap_ui", title = "Rosewood Edit", matchedPieces = listOf("Rosewood Satin Skirt"))
          ),
          plannerActions = com.example.util.PlannerActions()
        )
      }
    }

    composeTestRule.onNodeWithTag("planner_budget_overview_card").assertIsDisplayed()
    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToKey("s_ui_1")
    composeTestRule.onNodeWithTag("shopping_item_card_s_ui_1").assertIsDisplayed()

    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToIndex(0)
    composeTestRule.onNodeWithTag("planner_tab_capsule").performClick()
    composeTestRule.onNodeWithTag("planner_capsule_config_card").assertIsDisplayed()
    composeTestRule.onNodeWithTag("capsule_trip_name_input").assertIsDisplayed()
    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToIndex(3)
    composeTestRule.onNodeWithTag("capsule_outfit_toggle_cap_ui").assertIsDisplayed()
  }

  @Test
  fun `virtual try on prompt builder includes modesty charter hijab rule and custom tweak`() {
    val outfit = AiCuratedOutfit(
      title = "Sage Linen Trench & Ivory Pleats",
      audience = "Ladies",
      occasion = "Work & Studio",
      trendHighlight = "Quiet Luxury Linen",
      coverageVerification = "High collar, wrist sleeves, ankle length",
      matchedPieces = listOf("Sage Linen Trench", "Ivory Pleated Skirt"),
      boutiqueSources = listOf("Atelier Noor"),
      stylingNotes = "Keep trench belted loosely over crisp pleats."
    )
    val profile = StyleProfile(
      userId = "u1",
      necklineRule = "Mock Neck",
      sleeveRule = "Full Wrist-Length",
      hemlineRule = "Maxi / Floor-Length",
      fitRule = "Relaxed Loose Drape",
      hijabFriendly = true
    )

    val myPhotoPrompt = VirtualTryOnPromptBuilder.buildTryOnPrompt(
      target = outfit.toTryOnTarget(),
      mode = TryOnMode.MY_PHOTO,
      hasGarmentReference = true,
      profile = profile,
      customTweakNote = "Pair with neutral loafers"
    )
    assertTrue(myPhotoPrompt.contains("Preserve the exact person"))
    assertTrue(myPhotoPrompt.contains("second reference photo"))
    assertTrue(myPhotoPrompt.contains("Mock Neck"))
    assertTrue(myPhotoPrompt.contains("opaque matching hijab"))
    assertTrue(myPhotoPrompt.contains("Pair with neutral loafers"))

    val girlsTarget = outfit.copy(audience = "Girls").toTryOnTarget()
    val studioPrompt = VirtualTryOnPromptBuilder.buildTryOnPrompt(
      target = girlsTarget,
      mode = TryOnMode.STUDIO_MODEL,
      hasGarmentReference = false,
      profile = profile,
      customTweakNote = ""
    )
    assertTrue(studioPrompt.contains("young girl wearing age-appropriate modest fashion"))
    assertFalse(studioPrompt.contains("opaque matching hijab"))
  }

  @Test
  fun `virtual try on view model transitions success error and enforces photo requirement`() = runTest {
    val sampleBitmap = android.graphics.Bitmap.createBitmap(16, 16, android.graphics.Bitmap.Config.ARGB_8888)
    var shouldFail = false
    val fakeGenerator = object : TryOnGenerator {
      override suspend fun generateTryOn(
        target: TryOnTarget,
        mode: TryOnMode,
        userPhoto: android.graphics.Bitmap?,
        garmentReferencePhoto: android.graphics.Bitmap?,
        profile: StyleProfile?,
        customTweakNote: String
      ): android.graphics.Bitmap {
        if (shouldFail) throw IllegalStateException("Blaze billing required")
        return sampleBitmap
      }
    }

    val vm = VirtualTryOnViewModel(fakeGenerator)
    val item = InventoryItem(
      id = "inv_try_1",
      userId = "u1",
      name = "Rosewood Satin Abaya",
      category = "Dress & Abaya",
      audience = "Ladies"
    )
    vm.openTryOn(item.toTryOnTarget())
    assertTrue(vm.uiState.value.isSheetOpen)
    assertEquals(TryOnMode.STUDIO_MODEL, vm.uiState.value.mode)
    assertTrue(vm.uiState.value.canGenerate)

    vm.setMode(TryOnMode.MY_PHOTO)
    assertFalse(vm.uiState.value.canGenerate)

    vm.applyQuickTweak("Add ivory chiffon hijab")
    assertEquals("Add ivory chiffon hijab", vm.uiState.value.customTweakNote)

    vm.setMode(TryOnMode.STUDIO_MODEL)
    assertTrue(vm.uiState.value.canGenerate)

    vm.generate(StyleProfile(userId = "u1"))
    composeTestRule.waitForIdle()
    val successState = vm.uiState.value.renderState
    assertTrue(successState is TryOnRenderState.Success)
    assertEquals("Rosewood Satin Abaya", (successState as TryOnRenderState.Success).targetTitle)
    assertFalse(vm.uiState.value.savedCurrentRender)
    vm.markCurrentRenderSaved()
    assertTrue(vm.uiState.value.savedCurrentRender)

    shouldFail = true
    vm.generate(StyleProfile(userId = "u1"))
    composeTestRule.waitForIdle()
    val errorState = vm.uiState.value.renderState
    assertTrue(errorState is TryOnRenderState.Error)
    assertTrue((errorState as TryOnRenderState.Error).message.contains("Blaze billing required"))

    vm.closeTryOn()
    assertFalse(vm.uiState.value.isSheetOpen)
  }

  @Test
  fun `virtual try on sheet enables studio preview and renders before after result toggle`() {
    val photo = android.graphics.Bitmap.createBitmap(24, 24, android.graphics.Bitmap.Config.ARGB_8888)
    val rendered = android.graphics.Bitmap.createBitmap(24, 24, android.graphics.Bitmap.Config.ARGB_8888)
    val target = InventoryItem(
      id = "inv_ui_try",
      userId = "u1",
      name = "Sage Linen Trench",
      category = "Outerwear",
      audience = "Ladies",
      boutiqueName = "Atelier Noor"
    ).toTryOnTarget()

    val stateWithResult = VirtualTryOnSessionState(
      isSheetOpen = true,
      target = target,
      mode = TryOnMode.MY_PHOTO,
      userPhoto = photo,
      renderState = TryOnRenderState.Success(
        bitmap = rendered,
        targetTitle = target.title,
        mode = TryOnMode.MY_PHOTO
      )
    )

    composeTestRule.setContent {
      ModestTailorTheme {
        VirtualTryOnSheetContent(
          state = stateWithResult,
          styleProfile = StyleProfile(userId = "u1"),
          onDismiss = {},
          onModeChange = {},
          onUserPhotoSelected = {},
          onGarmentPhotoSelected = {},
          onTweakNoteChange = {},
          onApplyQuickTweak = {},
          onGenerate = {},
          onCancelGeneration = {},
          onShareResult = { _, _ -> }
        )
      }
    }

    composeTestRule.onNodeWithTag("try_on_target_card").assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_result_card").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_after_tab").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_before_tab").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("try_on_share_button").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `inventory card exposes try on button and triggers callback`() {
    val sample = InventoryItem(
      id = "inv_btn_try",
      userId = "u1",
      name = "Espresso Open Abaya",
      category = "Dress & Abaya",
      audience = "Ladies",
      boutiqueName = "Atelier Noor",
      sizeRange = "52 - 58",
      inStock = true
    )
    var triedOn: InventoryItem? = null
    composeTestRule.setContent {
      ModestTailorTheme {
        BoutiqueInventoryScreen(
          inventoryState = DataUiState.Success(listOf(sample)),
          garmentScanState = GarmentScanUiState.Idle,
          defaultDistrict = "Oakbrook",
          onAddItem = {},
          onToggleStock = { _, _ -> },
          onDeleteItem = {},
          onSeedStarterInventory = {},
          onAnalyzeGarmentBitmap = {},
          onClearGarmentScan = {},
          onTryOnItem = { triedOn = it }
        )
      }
    }

    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("inv_btn_try")
    composeTestRule.onNodeWithTag("inventory_try_on_inv_btn_try").performClick()
    assertEquals("Espresso Open Abaya", triedOn?.name)
  }

  @Test
  fun `try on image codec and shared prefs gallery store round trip`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val bmp = android.graphics.Bitmap.createBitmap(32, 48, android.graphics.Bitmap.Config.ARGB_8888)
    bmp.eraseColor(android.graphics.Color.rgb(110, 59, 73))
    val encoded = TryOnImageCodec.encodeBitmapToBase64(bmp)
    assertTrue(encoded.isNotBlank())
    val decoded = TryOnImageCodec.decodeBase64ToBitmap(encoded)
    assertNotNull(decoded)

    val store = SharedPreferencesTryOnGalleryStore(context, "test_gallery_roundtrip")
    val look = SavedTryOnLook(
      id = "look_1",
      userId = "guest",
      title = "Rosewood Satin Studio Look",
      audience = "Ladies",
      mode = TryOnMode.STUDIO_MODEL.name,
      tweakNote = "Pair with champagne modal hijab",
      imageBase64 = encoded,
      createdAt = com.google.firebase.Timestamp(java.util.Date(1700000000000L))
    )
    store.save(listOf(look))
    val loaded = store.load()
    assertEquals(1, loaded.size)
    assertEquals("Rosewood Satin Studio Look", loaded.first().title)
    assertEquals(TryOnMode.STUDIO_MODEL.name, loaded.first().mode)
  }

  @Test
  fun `inventory screen toggles wishlist filters wishlist and updates edited price`() {
    val items = listOf(
      InventoryItem(
        id = "inv_wish_1",
        userId = "u1",
        name = "Sage Linen Trench",
        category = "Outerwear",
        audience = "Ladies",
        boutiqueName = "Atelier Noor",
        priceUsd = 135.0,
        sizeRange = "S - L",
        inStock = false,
        wishlist = true,
        desiredSizeNote = "M / 54 in"
      ),
      InventoryItem(
        id = "inv_plain_2",
        userId = "u1",
        name = "Ivory Mock-Neck Blouse",
        category = "Top",
        audience = "Ladies",
        boutiqueName = "Olive & Loom",
        priceUsd = 74.0,
        sizeRange = "S - XL",
        inStock = true,
        wishlist = false
      )
    )
    var toggledWishlist: Pair<String, Boolean>? = null
    var updatedItem: InventoryItem? = null

    composeTestRule.setContent {
      ModestTailorTheme {
        BoutiqueInventoryScreen(
          inventoryState = DataUiState.Success(items),
          garmentScanState = GarmentScanUiState.Idle,
          defaultDistrict = "Oakbrook",
          onAddItem = {},
          onToggleStock = { _, _ -> },
          onToggleWishlist = { id, flag -> toggledWishlist = id to flag },
          onUpdateItem = { updatedItem = it },
          onDeleteItem = {},
          onSeedStarterInventory = {},
          onAnalyzeGarmentBitmap = {},
          onClearGarmentScan = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("inventory_filter_wishlist").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("inv_wish_1")
    composeTestRule.onNodeWithTag("wishlist_badge_inv_wish_1").assertIsDisplayed()
    composeTestRule.onNodeWithTag("wishlist_inventory_inv_wish_1").performClick()
    assertEquals("inv_wish_1" to false, toggledWishlist)

    composeTestRule.onNodeWithTag("edit_inventory_inv_wish_1").performClick()
    composeTestRule.onNodeWithTag("edit_garment_price_input").assertIsDisplayed()
    composeTestRule.onNodeWithTag("confirm_edit_garment_button").performClick()
    assertEquals("inv_wish_1", updatedItem?.id)
    assertEquals(135.0, updatedItem?.priceUsd ?: 0.0, 0.01)
    assertEquals("M / 54 in", updatedItem?.desiredSizeNote)
  }

  @Test
  fun `my closet screen switches to try on gallery and renders saved look`() {
    val bmp = android.graphics.Bitmap.createBitmap(16, 16, android.graphics.Bitmap.Config.ARGB_8888)
    val encoded = TryOnImageCodec.encodeBitmapToBase64(bmp)
    val look = SavedTryOnLook(
      id = "look_saved_1",
      userId = "guest",
      title = "Champagne Abaya Preview",
      audience = "Ladies",
      mode = TryOnMode.STUDIO_MODEL.name,
      imageBase64 = encoded,
      createdAt = com.google.firebase.Timestamp(java.util.Date(1700000000000L))
    )

    composeTestRule.setContent {
      ModestTailorTheme {
        MyClosetScreen(
          savedOutfitsState = DataUiState.Success(emptyList()),
          tryOnLooksState = DataUiState.Success(listOf(look)),
          styleProfile = StyleProfile(userId = "guest"),
          initialTab = ClosetSubTab.OUTFITS,
          onToggleFavorite = { _, _ -> },
          onUpdateOutfitNotes = { _, _, _, _ -> },
          onDeleteOutfit = {},
          onShareOutfit = {},
          onNavigateToStylist = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("closet_tab_gallery").performClick()
    composeTestRule.onNodeWithTag("try_on_gallery_grid").assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_look_card_look_saved_1").assertIsDisplayed()
  }

  @Test
  fun `virtual try on sheet displays save to gallery button and triggers callback`() {
    val rendered = android.graphics.Bitmap.createBitmap(24, 24, android.graphics.Bitmap.Config.ARGB_8888)
    val target = InventoryItem(
      id = "inv_save_try",
      userId = "u1",
      name = "Sage Satin Abaya",
      category = "Dress & Abaya",
      audience = "Ladies"
    ).toTryOnTarget()

    var saveClicks = 0
    composeTestRule.setContent {
      ModestTailorTheme {
        VirtualTryOnSheetContent(
          state = VirtualTryOnSessionState(
            isSheetOpen = true,
            target = target,
            mode = TryOnMode.STUDIO_MODEL,
            renderState = TryOnRenderState.Success(
              bitmap = rendered,
              targetTitle = target.title,
              mode = TryOnMode.STUDIO_MODEL
            )
          ),
          styleProfile = StyleProfile(userId = "u1"),
          onDismiss = {},
          onModeChange = {},
          onUserPhotoSelected = {},
          onGarmentPhotoSelected = {},
          onTweakNoteChange = {},
          onApplyQuickTweak = {},
          onGenerate = {},
          onCancelGeneration = {},
          onShareResult = { _, _ -> },
          onSaveToGallery = { _ -> saveClicks += 1 }
        )
      }
    }

    composeTestRule.onNodeWithTag("try_on_save_gallery_button").performScrollTo().performClick()
    assertEquals(1, saveClicks)
  }

  @Test
  fun `tailoring measurements summary formats units and profile screen renders save button`() {
    assertFalse(TailoringMeasurements().hasAnyValue())
    assertEquals("", TailoringMeasurements().formattedSummary())

    val inches = TailoringMeasurements(
      unit = "in",
      bust = "36",
      waist = "29",
      hips = "40",
      hollowToHem = "55"
    )
    assertTrue(inches.hasAnyValue())
    assertEquals("Bust 36in • Waist 29in • Hips 40in • Hem 55in", inches.formattedSummary())

    val metric = TailoringMeasurements(
      unit = "cm",
      shoulderWidth = "40",
      sleeveLength = "60",
      inseam = "78"
    )
    assertEquals("Shoulder 40cm • Sleeve 60cm • Inseam 78cm", metric.formattedSummary())

    var savedProfile: StyleProfile? = null
    composeTestRule.setContent {
      ModestTailorTheme {
        ModestyProfileScreen(
          profileState = DataUiState.Success(
            StyleProfile(
              userId = "u1",
              displayName = "Amina",
              measurements = inches
            )
          ),
          userEmail = "amina@example.com",
          onSaveProfile = { profile, onSaved ->
            savedProfile = profile
            onSaved()
          },
          onSignOut = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("tailoring_measurements_section").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("save_measurements_button").performScrollTo().performClick()
    assertNotNull(savedProfile)
    assertEquals("36", savedProfile!!.measurements.bust)
    assertEquals("in", savedProfile!!.measurements.unit)
  }

  @Test
  fun `inventory screen displays alteration badges notes and filters by alterations`() {
    val items = listOf(
      InventoryItem(
        id = "inv_alt_1",
        userId = "u1",
        name = "Espresso Open Abaya",
        category = "Dress & Abaya",
        audience = "Ladies",
        boutiqueName = "Atelier Noor",
        priceUsd = 140.0,
        sizeRange = "52 - 58 Length",
        inStock = true,
        alterationStatus = "At Tailor",
        alterationNote = "Hem 1.5 in and add wrist snap"
      ),
      InventoryItem(
        id = "inv_clean_2",
        userId = "u1",
        name = "Ivory Linen Blouse",
        category = "Top",
        audience = "Ladies",
        boutiqueName = "Olive & Loom",
        priceUsd = 72.0,
        sizeRange = "S - XL",
        inStock = true,
        alterationStatus = "None",
        alterationNote = ""
      )
    )

    composeTestRule.setContent {
      ModestTailorTheme {
        BoutiqueInventoryScreen(
          inventoryState = DataUiState.Success(items),
          garmentScanState = GarmentScanUiState.Idle,
          defaultDistrict = "Oakbrook",
          onAddItem = {},
          onToggleStock = { _, _ -> },
          onDeleteItem = {},
          onSeedStarterInventory = {},
          onAnalyzeGarmentBitmap = {},
          onClearGarmentScan = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("inventory_filter_row").performScrollToKey("Alterations")
    composeTestRule.onNodeWithTag("inventory_filter_alterations").performClick()
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("inv_alt_1")
    composeTestRule.onNodeWithTag("alteration_badge_inv_alt_1", useUnmergedTree = true).assertIsDisplayed()
    composeTestRule.onNodeWithTag("alteration_note_inv_alt_1", useUnmergedTree = true).assertIsDisplayed()
    composeTestRule.onNodeWithTag("alteration_badge_inv_clean_2", useUnmergedTree = true).assertDoesNotExist()
  }

  @Test
  fun `my closet screen displays cost per wear pill and triggers log wear callback`() {
    assertNull(formatCostPerWear(180.0, 0))
    assertEquals("$60 / wear", formatCostPerWear(180.0, 3))
    assertEquals("$45.50 / wear", formatCostPerWear(91.0, 2))

    val inventory = listOf(
      InventoryItem(
        id = "inv_cpw_1",
        userId = "u1",
        name = "Sage Linen Trench",
        category = "Outerwear",
        audience = "Ladies",
        boutiqueName = "Atelier Noor",
        priceUsd = 150.0,
        sizeRange = "S - XXL",
        inStock = true
      )
    )
    val outfit = SavedOutfit(
      id = "cpw_outfit_1",
      title = "Studio Sage Trench Look",
      audience = "Ladies",
      occasion = "Work & Studio",
      matchedPieces = listOf("Sage Linen Trench"),
      boutiqueSources = listOf("Atelier Noor"),
      wearCount = 3,
      lastWornAt = com.google.firebase.Timestamp(java.util.Date(1700000000000L))
    )

    var loggedOutfitId: String? = null
    composeTestRule.setContent {
      ModestTailorTheme {
        MyClosetScreen(
          savedOutfitsState = DataUiState.Success(listOf(outfit)),
          styleProfile = StyleProfile(userId = "u1"),
          inventoryItems = inventory,
          onToggleFavorite = { _, _ -> },
          onUpdateOutfitNotes = { _, _, _, _ -> },
          onLogOutfitWear = { loggedOutfitId = it },
          onDeleteOutfit = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("my_closet_grid").performScrollToKey("cpw_outfit_1")
    composeTestRule.onNodeWithTag("outfit_wear_pill_cpw_outfit_1", useUnmergedTree = true).assertExists()
    composeTestRule.onNodeWithTag("log_wear_button_cpw_outfit_1").performScrollTo().performClick()
    assertEquals("cpw_outfit_1", loggedOutfitId)
  }

  @Test
  fun `try on gallery filters by mode and audience and resets via clear filters`() {
    val bmp = android.graphics.Bitmap.createBitmap(12, 12, android.graphics.Bitmap.Config.ARGB_8888)
    val encoded = TryOnImageCodec.encodeBitmapToBase64(bmp)
    val studioLadies = SavedTryOnLook(
      id = "look_studio_ladies",
      userId = "guest",
      title = "Champagne Abaya Studio",
      audience = "Ladies",
      mode = TryOnMode.STUDIO_MODEL.name,
      imageBase64 = encoded
    )
    val photoLadies = SavedTryOnLook(
      id = "look_photo_ladies",
      userId = "guest",
      title = "Silk Trench My Photo",
      audience = "Ladies",
      mode = TryOnMode.MY_PHOTO.name,
      imageBase64 = encoded
    )

    composeTestRule.setContent {
      ModestTailorTheme {
        MyClosetScreen(
          savedOutfitsState = DataUiState.Success(emptyList()),
          tryOnLooksState = DataUiState.Success(listOf(studioLadies, photoLadies)),
          styleProfile = StyleProfile(userId = "guest"),
          initialTab = ClosetSubTab.TRY_ON_GALLERY,
          onToggleFavorite = { _, _ -> },
          onUpdateOutfitNotes = { _, _, _, _ -> },
          onDeleteOutfit = {}
        )
      }
    }

    composeTestRule.onNodeWithTag("try_on_look_card_look_studio_ladies").assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_look_card_look_photo_ladies").assertIsDisplayed()

    composeTestRule.onNodeWithTag("gallery_filter_mode_my_photo").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("try_on_look_card_look_photo_ladies").assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_look_card_look_studio_ladies").assertDoesNotExist()

    composeTestRule.onNodeWithTag("gallery_filter_audience_girls").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("try_on_gallery_filtered_empty").assertIsDisplayed()
    composeTestRule.onNodeWithTag("gallery_clear_filters_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("try_on_gallery_filtered_empty").assertDoesNotExist()

    composeTestRule.onNodeWithTag("try_on_gallery_grid").performScrollToKey("look_studio_ladies")
    composeTestRule.onNodeWithTag("try_on_look_card_look_studio_ladies").assertIsDisplayed()
    composeTestRule.onNodeWithTag("try_on_gallery_grid").performScrollToKey("look_photo_ladies")
    composeTestRule.onNodeWithTag("try_on_look_card_look_photo_ladies").assertIsDisplayed()
  }

  @Test
  fun `app language enum parses tags resolves RTL direction and persists selection`() {
    assertEquals(AppLanguage.ENGLISH, AppLanguage.fromTag(null))
    assertEquals(AppLanguage.ENGLISH, AppLanguage.fromTag("unknown"))
    assertEquals(AppLanguage.ARABIC, AppLanguage.fromTag("ar"))
    assertEquals(AppLanguage.ARABIC, AppLanguage.fromTag("ar-SA"))
    assertEquals(AppLanguage.FRENCH, AppLanguage.fromTag("fr-FR"))
    assertEquals(AppLanguage.TURKISH, AppLanguage.fromTag("tr"))
    assertEquals(AppLanguage.URDU, AppLanguage.fromTag("ur-PK"))

    assertTrue(AppLanguage.ARABIC.isRtl)
    assertTrue(AppLanguage.URDU.isRtl)
    assertFalse(AppLanguage.ENGLISH.isRtl)
    assertFalse(AppLanguage.FRENCH.isRtl)
    assertFalse(AppLanguage.TURKISH.isRtl)

    val store = InMemoryAppLanguageStore(AppLanguage.ENGLISH)
    assertEquals(AppLanguage.ENGLISH, store.load())
    store.save(AppLanguage.ARABIC)
    assertEquals(AppLanguage.ARABIC, store.load())
  }

  @Test
  fun `language picker dialog switches studio UI language and RTL direction immediately`() {
    val store = InMemoryAppLanguageStore(AppLanguage.ENGLISH)
    var observedDirection: androidx.compose.ui.unit.LayoutDirection? = null
    var observedTitle: String? = null

    composeTestRule.setContent {
      AppLanguageProvider(store = store) {
        observedDirection = androidx.compose.ui.platform.LocalLayoutDirection.current
        observedTitle = androidx.compose.ui.res.stringResource(R.string.atelier_header_title)
        ModestTailorTheme {
          StylistStudioScreen(
            profileState = DataUiState.Success(StyleProfile(userId = "guest")),
            inventoryState = DataUiState.Success(emptyList()),
            stylistState = StylistUiState.Idle,
            savedLookTitles = emptySet(),
            onGenerateOutfits = { _, _, _ -> },
            onSaveOutfit = {},
            onSeedStarterInventory = {},
            onNavigateToProfile = {}
          )
        }
      }
    }

    assertEquals(androidx.compose.ui.unit.LayoutDirection.Ltr, observedDirection)
    assertEquals("Modest Tailor Studio", observedTitle)

    composeTestRule.onNodeWithTag("language_mode_button").performClick()
    composeTestRule.onNodeWithTag("language_picker_dialog").assertIsDisplayed()
    composeTestRule.onNodeWithTag("language_option_ar").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    assertEquals(AppLanguage.ARABIC, store.load())
    assertEquals(androidx.compose.ui.unit.LayoutDirection.Rtl, observedDirection)
    assertEquals("استوديو الخياط المحتشم", observedTitle)

    composeTestRule.onNodeWithTag("language_mode_button").performClick()
    composeTestRule.onNodeWithTag("language_option_fr").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    assertEquals(AppLanguage.FRENCH, store.load())
    assertEquals(androidx.compose.ui.unit.LayoutDirection.Ltr, observedDirection)
    assertEquals("Studio Modest Tailor", observedTitle)
  }

  @Test
  fun `app currency conversion formatting and persistence work accurately`() {
    assertEquals(com.example.util.AppCurrency.USD, com.example.util.AppCurrency.fromCode(null))
    assertEquals(com.example.util.AppCurrency.EUR, com.example.util.AppCurrency.fromCode("eur"))
    assertEquals(com.example.util.AppCurrency.SAR, com.example.util.AppCurrency.fromCode(" SAR "))
    assertEquals(com.example.util.AppCurrency.USD, com.example.util.AppCurrency.fromCode("XYZ"))

    assertEquals("$100", com.example.util.AppCurrency.USD.formatFromUsd(100.0))
    assertEquals("€92", com.example.util.AppCurrency.EUR.formatFromUsd(100.0))
    assertEquals("£79", com.example.util.AppCurrency.GBP.formatFromUsd(100.0))
    assertEquals("AED 367", com.example.util.AppCurrency.AED.formatFromUsd(100.0))
    assertEquals("PKR 27,800", com.example.util.AppCurrency.PKR.formatFromUsd(100.0))
    assertEquals("-€9.20", com.example.util.AppCurrency.EUR.formatFromUsd(-10.0))
    assertEquals("€9.20 / wear", formatCostPerWear(100.0, 10, com.example.util.AppCurrency.EUR))

    val store = com.example.util.InMemoryAppCurrencyStore(com.example.util.AppCurrency.USD)
    assertEquals(com.example.util.AppCurrency.USD, store.load())
    store.save(com.example.util.AppCurrency.GBP)
    assertEquals(com.example.util.AppCurrency.GBP, store.load())
  }

  @Test
  fun `currency picker dialog switches planner budgets and persists selection immediately`() {
    val store = com.example.util.InMemoryAppCurrencyStore(com.example.util.AppCurrency.USD)
    var observedCurrency: com.example.util.AppCurrency? = null
    val sampleState = AtelierPlannerState(
      budgetCapUsd = 100.0,
      shoppingList = listOf(
        ShoppingChecklistItem(
          id = "curr_s_1",
          name = "Satin Abaya",
          boutiqueName = "Atelier Noor",
          priceUsd = 100.0
        )
      )
    )

    composeTestRule.setContent {
      com.example.util.AppCurrencyProvider(store = store) {
        observedCurrency = com.example.util.LocalAppCurrency.current.currentCurrency
        ModestTailorTheme {
          PlannerScreen(
            plannerState = sampleState,
            savedOutfits = emptyList(),
            plannerActions = com.example.util.PlannerActions()
          )
        }
      }
    }

    assertEquals(com.example.util.AppCurrency.USD, observedCurrency)
    composeTestRule.onNodeWithText("Budget Cap: $100").assertIsDisplayed()

    composeTestRule.onNodeWithTag("currency_mode_button").performClick()
    composeTestRule.onNodeWithTag("currency_picker_dialog").assertIsDisplayed()
    composeTestRule.onNodeWithTag("currency_option_eur").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    assertEquals(com.example.util.AppCurrency.EUR, store.load())
    assertEquals(com.example.util.AppCurrency.EUR, observedCurrency)
    composeTestRule.onNodeWithText("Budget Cap: €92").assertIsDisplayed()

    composeTestRule.onNodeWithTag("currency_mode_button").performClick()
    composeTestRule.onNodeWithTag("currency_option_sar").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    assertEquals(com.example.util.AppCurrency.SAR, store.load())
    assertEquals(com.example.util.AppCurrency.SAR, observedCurrency)
    composeTestRule.onNodeWithText("Budget Cap: SAR 375").assertIsDisplayed()
  }

  @Test
  fun `boutique promo store encodes and decodes offers round trip`() {
    val custom = com.example.util.BoutiquePromoDefaults.createCustomPromo(
      title = "Eid Silk Capsule",
      boutiqueName = "Atelier Noor",
      code = "eid 25",
      discountLabel = "25% off",
      minSpendUsd = 140.0,
      tone = com.example.util.PromoTone.BRASS
    )
    assertEquals("EID25", custom.code)
    assertEquals("25% OFF", custom.discountLabel)

    val original = com.example.util.BoutiquePromoState(
      promos = listOf(custom),
      bannerDismissed = true
    )
    val encoded = com.example.util.SharedPreferencesBoutiquePromoStore.encodeState(original)
    val decoded = com.example.util.SharedPreferencesBoutiquePromoStore.decodeState(encoded)
    assertTrue(decoded.bannerDismissed)
    assertEquals(1, decoded.promos.size)
    assertEquals("EID25", decoded.promos.first().code)
    assertEquals(140.0, decoded.promos.first().minSpendUsd, 0.01)
    assertEquals(com.example.util.PromoTone.BRASS, decoded.promos.first().tone)
  }

  @Test
  fun `studio promo banner rotates offers dismisses restores and converts min spend currency`() {
    val promoStore = com.example.util.InMemoryBoutiquePromoStore()
    val currencyStore = com.example.util.InMemoryAppCurrencyStore(com.example.util.AppCurrency.USD)

    composeTestRule.setContent {
      com.example.util.AppCurrencyProvider(store = currencyStore) {
        ModestTailorTheme {
          StylistStudioScreen(
            profileState = DataUiState.Success(StyleProfile(userId = "guest")),
            inventoryState = DataUiState.Success(emptyList()),
            stylistState = StylistUiState.Idle,
            savedLookTitles = emptySet(),
            onGenerateOutfits = { _, _, _ -> },
            onSaveOutfit = {},
            onSeedStarterInventory = {},
            onNavigateToProfile = {},
            promoStore = promoStore,
            autoRotatePromos = false
          )
        }
      }
    }

    composeTestRule.onNodeWithTag("studio_promo_banner").assertIsDisplayed()
    composeTestRule.onNodeWithText("NOOR20").assertIsDisplayed()
    composeTestRule.onNodeWithText("Atelier Noor • Min $120 • Seasonal offer").assertIsDisplayed()

    // Rotate next
    composeTestRule.onNodeWithTag("promo_banner_next_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("OLIVE15").assertIsDisplayed()

    // Switch currency -> banner min-spend updates live
    composeTestRule.onNodeWithTag("currency_mode_button").performClick()
    composeTestRule.onNodeWithTag("currency_option_eur").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Olive & Loom Boutique • Min €78.20 • Limited run").assertIsDisplayed()

    // Copy code button feedback
    composeTestRule.onNodeWithTag("promo_copy_code_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Copied!").assertIsDisplayed()

    // Dismiss & restore
    composeTestRule.onNodeWithTag("promo_banner_dismiss_button").performClick()
    composeTestRule.waitForIdle()
    assertTrue(promoStore.load().bannerDismissed)
    composeTestRule.onNodeWithTag("promo_banner_restore_button").assertIsDisplayed()

    composeTestRule.onNodeWithTag("promo_banner_restore_button").performClick()
    composeTestRule.waitForIdle()
    assertFalse(promoStore.load().bannerDismissed)
    composeTestRule.onNodeWithTag("studio_promo_banner").assertIsDisplayed()
  }

  @Test
  fun `promo discount helper computes percent flat boutique scoped and min spend results`() {
    val promos = BoutiquePromoDefaults.SAMPLE_PROMOS + BoutiquePromoDefaults.createCustomPromo(
      title = "Flat Storewide Credit",
      boutiqueName = "All Boutiques",
      code = "SAVE25",
      discountLabel = "$25 OFF",
      minSpendUsd = 50.0
    )
    val noorItems = listOf(
      ShoppingChecklistItem(id = "s1", name = "Winter Abaya", boutiqueName = "Atelier Noor", priceUsd = 150.0),
      ShoppingChecklistItem(id = "s2", name = "Modal Slip", boutiqueName = "Olive & Loom Boutique", priceUsd = 50.0)
    )

    // Boutique-scoped 20% off Atelier Noor only ($150 * 0.20 = $30 -> net $170)
    val noorEval = com.example.util.PromoDiscountHelper.evaluate("noor20", promos, noorItems)
    assertTrue(noorEval.isEligible)
    assertEquals(com.example.util.PromoStatusKind.APPLIED, noorEval.statusKind)
    assertEquals(150.0, noorEval.eligibleSubtotalUsd, 0.001)
    assertEquals(30.0, noorEval.discountUsd, 0.001)
    assertEquals(170.0, noorEval.netTotalUsd, 0.001)

    // Min spend shortfall on Olive & Loom ($50 < $85 -> shortfall $35)
    val oliveEval = com.example.util.PromoDiscountHelper.evaluate("OLIVE15", promos, noorItems)
    assertFalse(oliveEval.isEligible)
    assertEquals(com.example.util.PromoStatusKind.MIN_SPEND_NOT_MET, oliveEval.statusKind)
    assertEquals(35.0, oliveEval.minSpendShortfallUsd, 0.001)

    // No boutique match for Cedar
    val cedarEval = com.example.util.PromoDiscountHelper.evaluate("CEDAR10", promos, noorItems)
    assertFalse(cedarEval.isEligible)
    assertEquals(com.example.util.PromoStatusKind.BOUTIQUE_NO_MATCH, cedarEval.statusKind)

    // Flat storewide credit
    val flatEval = com.example.util.PromoDiscountHelper.evaluate("SAVE25", promos, noorItems)
    assertTrue(flatEval.isEligible)
    assertEquals(25.0, flatEval.discountUsd, 0.001)
    assertEquals(175.0, flatEval.netTotalUsd, 0.001)

    // Unknown code
    val badEval = com.example.util.PromoDiscountHelper.evaluate("UNKNOWN99", promos, noorItems)
    assertFalse(badEval.isEligible)
    assertEquals(com.example.util.PromoStatusKind.INVALID_CODE, badEval.statusKind)
  }

  @Test
  fun `planner state controller applies clears and round trips promo code with cloud callback`() {
    val store = InMemoryPlannerStore()
    val cloudSnapshots = mutableListOf<AtelierPlannerState>()
    val messages = mutableListOf<String>()
    val controller = PlannerStateController(
      store = store,
      onStatusMessage = { messages += it },
      onStateChanged = { cloudSnapshots += it }
    )

    controller.addCustomShoppingItem("Nidha Abaya", "Atelier Noor", 150.0)
    controller.applyPromoCode("  noor20 ")
    assertEquals("NOOR20", controller.state.value.appliedPromoCode)
    assertEquals("NOOR20", store.load().appliedPromoCode)
    assertEquals("NOOR20", cloudSnapshots.last().appliedPromoCode)

    val encoded = SharedPreferencesPlannerStore.encodeState(controller.state.value)
    val decoded = SharedPreferencesPlannerStore.decodeState(encoded)
    assertEquals("NOOR20", decoded.appliedPromoCode)
    assertEquals(1, decoded.shoppingList.size)

    controller.clearPromoCode()
    assertEquals("", controller.state.value.appliedPromoCode)
    assertEquals("", store.load().appliedPromoCode)
  }

  @Test
  fun `planner screen applies studio promo code displays savings breakdown and clears it`() {
    val initialPlanner = AtelierPlannerState(
      budgetCapUsd = 200.0,
      shoppingList = listOf(
        ShoppingChecklistItem(
          id = "p_noor_1",
          name = "Espresso Trench Abaya",
          boutiqueName = "Atelier Noor",
          priceUsd = 150.0
        )
      )
    )
    val store = InMemoryPlannerStore(initialPlanner)
    val controller = PlannerStateController(store = store, onStatusMessage = {})

    composeTestRule.setContent {
      AppLanguageProvider(store = InMemoryAppLanguageStore(AppLanguage.ENGLISH)) {
        AppCurrencyProvider(store = InMemoryAppCurrencyStore(AppCurrency.USD)) {
          ModestTailorTheme {
            val plannerState by controller.state.collectAsState()
            PlannerScreen(
              plannerState = plannerState,
              savedOutfits = emptyList(),
              plannerActions = PlannerActions(
                onApplyPromoCode = controller::applyPromoCode,
                onClearPromoCode = controller::clearPromoCode
              ),
              availablePromos = BoutiquePromoDefaults.SAMPLE_PROMOS,
              isAuthenticated = true,
              isSyncedToCloud = true
            )
          }
        }
      }
    }

    composeTestRule.onNodeWithTag("planner_sync_badge", useUnmergedTree = true).assertIsDisplayed()
    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToIndex(3)
    composeTestRule.onNodeWithTag("planner_promo_chip_NOOR20").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertEquals("NOOR20", controller.state.value.appliedPromoCode)

    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToIndex(2)
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("planner_discount_breakdown").assertIsDisplayed()
    composeTestRule.onNodeWithText("-$30").assertIsDisplayed()
    composeTestRule.onNodeWithText("$120").assertIsDisplayed() // Net planned
    composeTestRule.onNodeWithText("$80").assertIsDisplayed()  // Remaining budget ($200 - $120)

    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToIndex(3)
    composeTestRule.onNodeWithTag("planner_promo_remove_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertEquals("", controller.state.value.appliedPromoCode)
    composeTestRule.onNodeWithTag("planner_lazy_list").performScrollToIndex(2)
    composeTestRule.onNodeWithTag("planner_discount_breakdown").assertDoesNotExist()
  }

  @Test
  fun `color palette filter helper matches canonical aliases and discovers custom hues`() {
    assertTrue(ClosetAnalyticsHelper.matchesColorFilter("Rosewood", "Rosewood"))
    assertTrue(ClosetAnalyticsHelper.matchesColorFilter("Deep Olive Linen", "Sage Olive"))
    assertTrue(ClosetAnalyticsHelper.matchesColorFilter("Cream Silk", "Silk Ivory"))
    assertFalse(ClosetAnalyticsHelper.matchesColorFilter("Espresso", "Rosewood"))
    assertTrue(ClosetAnalyticsHelper.matchesAnyColor("Espresso", emptyList()))
    assertTrue(ClosetAnalyticsHelper.matchesAnyColor("Espresso", listOf("Rosewood", "Espresso")))
    assertFalse(ClosetAnalyticsHelper.matchesAnyColor("Espresso", listOf("Rosewood", "Sage Olive")))

    val items = listOf(
      InventoryItem(id = "c1", name = "Rose Abaya", color = "Rosewood"),
      InventoryItem(id = "c2", name = "Emerald Kaftan", color = "Emerald Green"),
      InventoryItem(id = "c3", name = "Olive Trench", color = "Olive")
    )
    val options = ClosetAnalyticsHelper.buildInventoryColorOptions(items)
    assertTrue(options.contains("Rosewood"))
    assertTrue(options.contains("Emerald Green"))
    // "Olive" maps to canonical "Sage Olive" and should not duplicate
    assertFalse(options.contains("Olive"))
  }

  @Test
  fun `inventory screen color palette filter bar filters garments multi selects and clears`() {
    val sampleItems = listOf(
      InventoryItem(
        id = "col_1",
        name = "Rosewood Trench Abaya",
        audience = "Ladies",
        category = "Outerwear",
        sizeRange = "M",
        color = "Rosewood",
        priceUsd = 140.0,
        boutiqueName = "Atelier Noor",
        inStock = true
      ),
      InventoryItem(
        id = "col_2",
        name = "Sage Knit Co-ord",
        audience = "Ladies",
        category = "Co-ord Set",
        sizeRange = "M",
        color = "Sage Olive",
        priceUsd = 98.0,
        boutiqueName = "Olive & Loom",
        inStock = true
      ),
      InventoryItem(
        id = "col_3",
        name = "Ivory Silk Maxi",
        audience = "Ladies",
        category = "Dress",
        sizeRange = "M",
        color = "Silk Ivory",
        priceUsd = 165.0,
        boutiqueName = "Dar Al-Harir",
        inStock = true
      )
    )

    composeTestRule.setContent {
      AppLanguageProvider(store = InMemoryAppLanguageStore(AppLanguage.ENGLISH)) {
        AppCurrencyProvider(store = InMemoryAppCurrencyStore(AppCurrency.USD)) {
          ModestTailorTheme {
            BoutiqueInventoryScreen(
              inventoryState = DataUiState.Success(sampleItems),
              garmentScanState = GarmentScanUiState.Idle,
              defaultDistrict = "Midtown",
              onAddItem = {},
              onToggleStock = { _, _ -> },
              onDeleteItem = {},
              onSeedStarterInventory = {},
              onAnalyzeGarmentBitmap = {},
              onClearGarmentScan = {}
            )
          }
        }
      }
    }

    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToIndex(2)
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("inventory_color_filter_bar").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("inventory_color_swatch_row").performScrollToKey("rosewood")
    composeTestRule.onNodeWithTag("inventory_color_chip_rosewood").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("col_1")
    composeTestRule.onNodeWithTag("inventory_item_card_col_1").assertIsDisplayed()
    composeTestRule.onNodeWithTag("inventory_item_card_col_2").assertDoesNotExist()
    composeTestRule.onNodeWithTag("inventory_item_card_col_3").assertDoesNotExist()

    // Select a hue with zero matches on its own, combined with Rosewood -> still shows Rosewood
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToIndex(2)
    composeTestRule.onNodeWithTag("inventory_color_swatch_row").performScrollToKey("espresso")
    composeTestRule.onNodeWithTag("inventory_color_chip_espresso").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("col_1")
    composeTestRule.onNodeWithTag("inventory_item_card_col_1").assertIsDisplayed()

    // Deselect Rosewood so only Espresso (0 matches) remains -> shows filtered empty state with Clear Filters
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToIndex(2)
    composeTestRule.onNodeWithTag("inventory_color_swatch_row").performScrollToKey("rosewood")
    composeTestRule.onNodeWithTag("inventory_color_chip_rosewood").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToIndex(3)
    composeTestRule.onNodeWithTag("inventory_clear_all_filters_button").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("inventory_lazy_list").performScrollToKey("col_1")
    composeTestRule.onNodeWithTag("inventory_item_card_col_1").assertIsDisplayed()
  }

  @Test
  fun `shopping bag controller manages quantities promo discounts cloud sync and planner import`() {
    val store = InMemoryShoppingBagStore()
    val cloudSnapshots = mutableListOf<ShoppingBagState>()
    val controller = ShoppingBagController(
      store = store,
      onStatusMessage = {},
      onStateChanged = { cloudSnapshots += it }
    )

    val abaya = InventoryItem(
      id = "inv_bag_1",
      name = "Espresso Trench Abaya",
      boutiqueName = "Atelier Noor",
      category = "Outerwear",
      color = "Espresso",
      sizeRange = "M",
      priceUsd = 150.0,
      inStock = true
    )

    controller.addFromInventory(abaya)
    assertEquals(1, controller.state.value.totalQuantity)
    assertEquals(150.0, controller.state.value.subtotalUsd, 0.01)
    assertEquals(1, cloudSnapshots.size)

    // Re-adding the same inventory garment increments quantity instead of duplicating
    controller.addFromInventory(abaya)
    assertEquals(1, controller.state.value.distinctCount)
    assertEquals(2, controller.state.value.totalQuantity)
    assertEquals(300.0, controller.state.value.subtotalUsd, 0.01)
    assertEquals(2, cloudSnapshots.size)

    val bagItemId = controller.state.value.items.first().id
    controller.decrement(bagItemId)
    assertEquals(1, controller.state.value.totalQuantity)

    controller.applyPromoCode("noor20")
    assertEquals("NOOR20", controller.state.value.appliedPromoCode)
    val eval = controller.state.value.evaluatePromo(BoutiquePromoDefaults.SAMPLE_PROMOS)
    assertTrue(eval.hasDiscount)
    assertEquals(30.0, eval.discountUsd, 0.01)
    assertEquals(120.0, eval.netTotalUsd, 0.01)

    // Moving bag to Planner preserves line totals and carries over the applied promo code
    val plannerController = PlannerStateController(store = InMemoryPlannerStore(), onStatusMessage = {})
    plannerController.importShoppingBagItems(controller.state.value)
    assertEquals(1, plannerController.state.value.shoppingList.size)
    assertEquals(150.0, plannerController.state.value.shoppingList.first().priceUsd, 0.01)
    assertEquals("NOOR20", plannerController.state.value.appliedPromoCode)

    // Cloud snapshot replacement updates state/store without echoing back to onStateChanged
    val snapshotsBeforeCloud = cloudSnapshots.size
    val cloudState = ShoppingBagState(
      items = listOf(
        ShoppingBagItem(
          id = "cloud_1",
          inventoryItemId = "inv_cloud",
          name = "Cloud Silk Hijab",
          boutiqueName = "Safa Silk House",
          unitPriceUsd = 35.0,
          quantity = 3
        )
      ),
      appliedPromoCode = "SAFA15"
    )
    controller.replaceStateFromCloud(cloudState)
    assertEquals(snapshotsBeforeCloud, cloudSnapshots.size)
    assertEquals(3, controller.state.value.totalQuantity)
    assertEquals("SAFA15", store.load().appliedPromoCode)

    controller.clearBag()
    assertTrue(controller.state.value.isEmpty)
    assertEquals("", controller.state.value.appliedPromoCode)
  }

  @Test
  fun `shared preferences shopping bag store round trips items and promo code`() {
    val original = ShoppingBagState(
      items = listOf(
        ShoppingBagItem(
          id = "bag_rt_1",
          inventoryItemId = "inv_rt_1",
          name = "Rosewood Satin Skirt",
          boutiqueName = "Atelier Noor",
          color = "Rosewood",
          sizeLabel = "S - L",
          category = "Bottom",
          unitPriceUsd = 98.5,
          quantity = 2,
          inStock = true
        )
      ),
      appliedPromoCode = "noor20"
    )

    val encoded = SharedPreferencesShoppingBagStore.encodeState(original)
    val decoded = SharedPreferencesShoppingBagStore.decodeState(encoded)
    assertEquals("NOOR20", decoded.appliedPromoCode)
    assertEquals(1, decoded.items.size)
    assertEquals("Rosewood Satin Skirt", decoded.items[0].name)
    assertEquals("Rosewood", decoded.items[0].color)
    assertEquals("S - L", decoded.items[0].sizeLabel)
    assertEquals(98.5, decoded.items[0].unitPriceUsd, 0.01)
    assertEquals(2, decoded.items[0].quantity)
    assertEquals(197.0, decoded.subtotalUsd, 0.01)
  }

  @Test
  fun `shopping bag sheet content updates quantity applies promo displays receipt and moves to planner`() {
    val item = ShoppingBagItem(
      id = "ui_bag_1",
      inventoryItemId = "inv_ui_1",
      name = "Espresso Trench Abaya",
      boutiqueName = "Atelier Noor",
      color = "Espresso",
      sizeLabel = "M",
      unitPriceUsd = 150.0,
      quantity = 1,
      inStock = true
    )
    val controller = ShoppingBagController(
      store = InMemoryShoppingBagStore(ShoppingBagState(items = listOf(item))),
      onStatusMessage = {}
    )
    var sharedSummary = ""
    var movedToPlanner = false

    composeTestRule.setContent {
      AppLanguageProvider(store = InMemoryAppLanguageStore(AppLanguage.ENGLISH)) {
        AppCurrencyProvider(store = InMemoryAppCurrencyStore(AppCurrency.USD)) {
          ModestTailorTheme {
            val bagState by controller.state.collectAsState()
            ShoppingBagSheetContent(
              bagState = bagState,
              availablePromos = BoutiquePromoDefaults.SAMPLE_PROMOS,
              isAuthenticated = true,
              isSyncedToCloud = true,
              actions = ShoppingBagActions(
                onIncrement = controller::increment,
                onDecrement = controller::decrement,
                onRemoveItem = controller::removeItem,
                onClearBag = controller::clearBag,
                onApplyPromoCode = controller::applyPromoCode,
                onClearPromoCode = controller::clearPromoCode,
                onMoveToPlanner = { movedToPlanner = true }
              ),
              onShareSummary = { sharedSummary = it },
              onBrowseBoutique = {},
              onClose = {}
            )
          }
        }
      }
    }

    composeTestRule.onNodeWithTag("bag_sync_badge", useUnmergedTree = true).assertIsDisplayed()
    composeTestRule.onNodeWithTag("bag_qty_inc_ui_bag_1").performClick()
    composeTestRule.waitForIdle()
    assertEquals(2, controller.state.value.totalQuantity)
    composeTestRule.onNodeWithTag("bag_total_amount").assertTextEquals("$300")

    composeTestRule.onNodeWithTag("bag_items_list").performScrollToKey("bag_promo_card")
    composeTestRule.onNodeWithTag("bag_promo_chip_NOOR20").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertEquals("NOOR20", controller.state.value.appliedPromoCode)

    composeTestRule.onNodeWithTag("bag_discount_row").assertIsDisplayed()
    composeTestRule.onNodeWithText("-$60").assertIsDisplayed()
    composeTestRule.onNodeWithTag("bag_total_amount").assertTextEquals("$240")

    composeTestRule.onNodeWithTag("bag_reserve_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("bag_receipt_card").assertIsDisplayed()
    composeTestRule.onNodeWithTag("bag_share_summary_button").performClick()
    assertTrue(sharedSummary.contains("Espresso Trench Abaya"))
    assertTrue(sharedSummary.contains("NOOR20"))

    composeTestRule.onNodeWithTag("bag_done_clear_button").assertIsDisplayed()
    composeTestRule.onNodeWithText("Back to Bag").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("bag_move_to_planner_button").performClick()
    assertTrue(movedToPlanner)
  }

  @Test
  fun `reservation controller and store persist alteration costs promos status progression and guard cloud echo`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val upserts = mutableListOf<BoutiqueReservation>()
    val deletes = mutableListOf<String>()
    val store = SharedPreferencesReservationStore(context, "test_res_scope")
    val controller = ReservationController(
      store = store,
      onStatusMessage = {},
      onUpsertCloud = { upserts.add(it) },
      onDeleteCloud = { deletes.add(it) }
    )
    controller.replaceFromCloud(emptyList())
    assertTrue(upserts.isEmpty())

    val item = ShoppingBagItem(
      id = "bag_alt_1",
      inventoryItemId = "inv_alt_1",
      name = "Pleated Linen Abaya",
      boutiqueName = "Atelier Noor",
      color = "Sand",
      sizeLabel = "M",
      unitPriceUsd = 150.0,
      alterationCostUsd = 20.0,
      quantity = 2,
      inStock = true
    )
    val bagState = ShoppingBagState(items = listOf(item), appliedPromoCode = "NOOR20")
    val created = controller.createFromBag(
      bagState = bagState,
      promos = BoutiquePromoDefaults.SAMPLE_PROMOS,
      pickupNotes = "Friday pickup after 3pm"
    )
    assertNotNull(created)
    requireNotNull(created)
    assertEquals(300.0, created.subtotalUsd, 0.01)
    assertEquals(60.0, created.discountUsd, 0.01)
    assertEquals(40.0, created.alterationCostUsd, 0.01)
    // Garment promo applies to garment subtotal only: (300 - 60) + 40 tailoring = 280
    assertEquals(280.0, created.netTotalUsd, 0.01)
    assertEquals("NOOR20", created.appliedPromoCode)
    assertEquals("Friday pickup after 3pm", created.pickupNotes)
    assertEquals(1, upserts.size)

    // Reload from SharedPreferences to verify round-trip encoding/decoding
    val reloaded = SharedPreferencesReservationStore(context, "test_res_scope").load()
    assertEquals(1, reloaded.size)
    assertEquals(40.0, reloaded[0].alterationCostUsd, 0.01)
    assertEquals(280.0, reloaded[0].netTotalUsd, 0.01)

    // Status progression persists and triggers cloud upsert
    controller.updateStatus(created.id, ReservationStatus.READY)
    assertEquals(ReservationStatus.READY, controller.reservations.value.first().status)
    assertEquals(2, upserts.size)

    // Cloud echo guard: replaceFromCloud must NOT trigger upsert or delete
    controller.replaceFromCloud(listOf(created.copy(status = ReservationStatus.CONFIRMED)))
    assertEquals(ReservationStatus.CONFIRMED, controller.reservations.value.first().status)
    assertEquals(2, upserts.size)
    assertTrue(deletes.isEmpty())

    // Planner import carries alterationCostUsd into netPlannedTotalUsd
    val plannerController = PlannerStateController(
      store = InMemoryPlannerStore(),
      onStatusMessage = {}
    )
    plannerController.importShoppingBagItems(bagState)
    val plannerState = plannerController.state.value
    assertEquals(300.0, plannerState.plannedTotalUsd, 0.01)
    assertEquals(40.0, plannerState.alterationTotalUsd, 0.01)
    assertEquals(340.0, plannerState.plannedTotalWithAlterationsUsd, 0.01)
    assertEquals(280.0, plannerState.netPlannedTotalUsd(BoutiquePromoDefaults.SAMPLE_PROMOS), 0.01)

    controller.deleteReservation(created.id)
    assertTrue(controller.reservations.value.isEmpty())
    assertEquals(listOf(created.id), deletes)
  }

  @Test
  fun `boutique fit chart helper analyzes buckets and filters by size share and rule gap`() {
    val profile = StyleProfile(
      audience = "Ladies",
      topSize = "M",
      bottomSize = "M",
      necklineRule = "High Neck",
      sleeveRule = "Full Wrist Sleeve",
      hemlineRule = "Ankle / Maxi",
      hijabFriendly = true
    )
    val fullFit = InventoryItem(
      id = "fit_1",
      name = "Modest Silk Abaya",
      boutiqueName = "Atelier Noor",
      category = "Dress & Abaya",
      sizeRange = "S-L",
      inStock = true,
      coverageSummary = "High neck, full wrist sleeve, maxi length"
    )
    val sleeveGap = InventoryItem(
      id = "fit_2",
      name = "Short Sleeve Tunic",
      boutiqueName = "Atelier Noor",
      category = "Top",
      sizeRange = "M",
      inStock = true,
      coverageSummary = "High neck, short sleeve"
    )
    val otherSize = InventoryItem(
      id = "fit_3",
      name = "XS Coat",
      boutiqueName = "Atelier Noor",
      category = "Outerwear",
      sizeRange = "XS",
      inStock = true,
      coverageSummary = "High neck, full sleeve, maxi length"
    )
    val outOfStock = InventoryItem(
      id = "fit_4",
      name = "Sold Out Dress",
      boutiqueName = "Atelier Noor",
      category = "Dress & Abaya",
      sizeRange = "XL",
      inStock = false,
      coverageSummary = "High neck, full sleeve, maxi length"
    )
    val items = listOf(fullFit, sleeveGap, otherSize, outOfStock)
    val summary = BoutiqueFitChartHelper.analyze(items, profile)
    assertEquals(4, summary.totalCount)
    assertEquals(3, summary.inStockCount)
    assertEquals(1, summary.fullFitCount)
    assertEquals(1, summary.sizeGapCount)
    assertEquals(1, summary.otherSizeCount)
    assertEquals(1, summary.unavailableCount)

    val bySizeM = items.filter { BoutiqueFitChartHelper.matchesFilter(it, profile, FitChartFilter.SizeBucket("M", "M")) }
    assertEquals(setOf("fit_1", "fit_2"), bySizeM.map { it.id }.toSet())

    val byFullFit = items.filter { BoutiqueFitChartHelper.matchesFilter(it, profile, FitChartFilter.ShareCategory(FitShareBucket.FULL_FIT, "Full Fit")) }
    assertEquals(listOf("fit_1"), byFullFit.map { it.id })

    val bySleeveGap = items.filter { BoutiqueFitChartHelper.matchesFilter(it, profile, FitChartFilter.RuleGap("sleeves", "Sleeves Gap")) }
    assertEquals(listOf("fit_2"), bySleeveGap.map { it.id })
  }

  @Test
  fun `shopping bag sheet saves reservation with alteration costs switches tab updates status and deletes`() {
    val item = ShoppingBagItem(
      id = "ui_res_1",
      inventoryItemId = "inv_res_1",
      name = "Emerald Silk Kaftan",
      boutiqueName = "Atelier Noor",
      color = "Emerald",
      sizeLabel = "M",
      unitPriceUsd = 100.0,
      alterationCostUsd = 15.0,
      quantity = 1,
      inStock = true
    )
    val bagController = ShoppingBagController(
      store = InMemoryShoppingBagStore(ShoppingBagState(items = listOf(item))),
      onStatusMessage = {}
    )
    val resController = ReservationController(
      store = InMemoryReservationStore(),
      onStatusMessage = {}
    )

    composeTestRule.setContent {
      AppLanguageProvider(store = InMemoryAppLanguageStore(AppLanguage.ENGLISH)) {
        AppCurrencyProvider(store = InMemoryAppCurrencyStore(AppCurrency.USD)) {
          ModestTailorTheme {
            val bagState by bagController.state.collectAsState()
            val reservations by resController.reservations.collectAsState()
            ShoppingBagSheetContent(
              bagState = bagState,
              availablePromos = BoutiquePromoDefaults.SAMPLE_PROMOS,
              isAuthenticated = true,
              isSyncedToCloud = true,
              actions = ShoppingBagActions(
                onIncrement = bagController::increment,
                onDecrement = bagController::decrement,
                onRemoveItem = bagController::removeItem,
                onClearBag = bagController::clearBag,
                onApplyPromoCode = bagController::applyPromoCode,
                onClearPromoCode = bagController::clearPromoCode,
                onMoveToPlanner = {}
              ),
              reservations = reservations,
              reservationsSynced = true,
              reservationActions = ReservationActions(
                onSaveFromBag = { notes, pickupSlotMs ->
                  val saved = resController.createFromBag(
                    bagState = bagController.state.value,
                    promos = BoutiquePromoDefaults.SAMPLE_PROMOS,
                    pickupNotes = notes,
                    pickupSlotMs = pickupSlotMs
                  )
                  if (saved != null) bagController.clearBag()
                },
                onUpdateStatus = resController::updateStatus,
                onUpdatePickupSlot = resController::updatePickupSlot,
                onDelete = resController::deleteReservation
              ),
              onShareSummary = {},
              onBrowseBoutique = {},
              onClose = {}
            )
          }
        }
      }
    }

    composeTestRule.onNodeWithTag("bag_alterations_row").assertIsDisplayed()
    composeTestRule.onNodeWithTag("bag_total_amount").assertTextEquals("$115")

    composeTestRule.onNodeWithTag("bag_reserve_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("bag_pickup_slot_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pickup_slot_date_dialog").assertIsDisplayed()
    composeTestRule.onNodeWithTag("pickup_slot_date_next_button").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pickup_slot_time_dialog").assertIsDisplayed()
    composeTestRule.onNodeWithTag("pickup_slot_time_confirm_button").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("bag_pickup_notes_input").performScrollTo().performTextInput("Collect Saturday")
    composeTestRule.onNodeWithTag("bag_save_reservation_button").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    assertTrue(bagController.state.value.items.isEmpty())
    assertEquals(1, resController.reservations.value.size)
    val savedRes = resController.reservations.value.first()
    val savedId = savedRes.id
    assertNotNull(savedRes.pickupSlotMs)
    assertTrue(savedRes.buildShareableText(AppCurrency.USD).contains("Pickup Slot:"))
    composeTestRule.onNodeWithTag("reservation_card_$savedId").assertIsDisplayed()
    composeTestRule.onNodeWithTag("reservation_status_${savedId}_ready").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertEquals(ReservationStatus.READY, resController.reservations.value.first().status)

    composeTestRule.onNodeWithTag("reservation_pickup_slot_$savedId").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("reservation_pickup_slot_clear_$savedId").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertNull(resController.reservations.value.first().pickupSlotMs)
    composeTestRule.onNodeWithText("Pickup notes: Collect Saturday").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("reservation_delete_$savedId").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    assertTrue(resController.reservations.value.isEmpty())
    composeTestRule.onNodeWithTag("reservations_empty_state").assertIsDisplayed()
  }

  @Test
  fun `pickup slot helper round trips date time across utc and persists via reservation store`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val todayUtc = PickupSlotHelper.todayStartUtcMs()
    val tomorrowUtc = todayUtc + 86_400_000L
    val combinedMs = PickupSlotHelper.combineDateAndTime(tomorrowUtc, hour = 15, minute = 45)
    assertEquals(tomorrowUtc, PickupSlotHelper.dateUtcMsFromSlot(combinedMs))
    assertEquals(15 to 45, PickupSlotHelper.hourAndMinuteFromSlot(combinedMs))
    assertTrue(PickupSlotHelper.formatSlot(combinedMs).isNotBlank())

    val store = SharedPreferencesReservationStore(context, "test_slot_scope")
    val upserts = mutableListOf<BoutiqueReservation>()
    val controller = ReservationController(
      store = store,
      onStatusMessage = {},
      onUpsertCloud = { upserts.add(it) }
    )
    controller.replaceFromCloud(emptyList())
    val bagState = ShoppingBagState(
      items = listOf(
        ShoppingBagItem(
          id = "slot_bag_1",
          inventoryItemId = "inv_slot_1",
          name = "Satin Evening Abaya",
          boutiqueName = "Atelier Noor",
          color = "Plum",
          sizeLabel = "M",
          unitPriceUsd = 140.0,
          quantity = 1,
          inStock = true
        )
      )
    )
    val created = controller.createFromBag(bagState, emptyList(), "Call on arrival", combinedMs)
    assertNotNull(created)
    requireNotNull(created)
    assertEquals(combinedMs, created.pickupSlotMs)

    val reloaded = SharedPreferencesReservationStore(context, "test_slot_scope").load()
    assertEquals(1, reloaded.size)
    assertEquals(combinedMs, reloaded.first().pickupSlotMs)

    val rescheduledMs = PickupSlotHelper.combineDateAndTime(tomorrowUtc + 86_400_000L, hour = 11, minute = 15)
    controller.updatePickupSlot(created.id, rescheduledMs)
    assertEquals(rescheduledMs, controller.reservations.value.first().pickupSlotMs)
    assertEquals(2, upserts.size)

    controller.updatePickupSlot(created.id, null)
    assertNull(controller.reservations.value.first().pickupSlotMs)
    assertEquals(3, upserts.size)
  }
}



