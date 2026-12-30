const STORAGE_KEYS = {
  profile: "modest_tailor_profile_v1",
  closet: "modest_tailor_closet_v1",
  feedback: "modest_tailor_feedback_v1",
  inventory: "modest_tailor_inventory_v1",
  stockAlerts: "modest_tailor_stock_alerts_v1",
  planner: "modest_tailor_planner_v1",
  shoppingBag: "modest_tailor_shopping_bag_v1",
  reservations: "modest_tailor_reservations_v1"
};

const CATALOG = {
  audiences: ["Ladies", "Girls", "Teens", "Ladies & Girls"],
  necklines: [
    "High Crew / Mock Neck",
    "Boat / Collar Neckline",
    "Hijab-Friendly High Neck"
  ],
  sleeves: [
    "Full Wrist-Length",
    "Three-Quarter (3/4) Sleeve",
    "Layered Long Sleeve"
  ],
  hemlines: [
    "Maxi / Floor-Length",
    "Ankle-Length",
    "Midi Below-Knee"
  ],
  fits: [
    "Flowy & Relaxed Drape",
    "Structured Loose Tailoring",
    "A-Line Tiered Silhouette"
  ],
  trendTags: [
    "Quiet Luxury Linen",
    "Pleated Satin Movement",
    "Tiered Cottagecore",
    "Utility Longline Trench",
    "Monochrome Minimal",
    "Soft Pastel Co-ords",
    "Occasion Abaya & Kaftan",
    "Modest Campus Denim"
  ],
  colors: [
    { name: "Rosewood", hex: "#6e3b49" },
    { name: "Silk Ivory", hex: "#faf7f2" },
    { name: "Sage Olive", hex: "#4c6455" },
    { name: "Warm Camel", hex: "#c29b6f" },
    { name: "Dusty Mauve", hex: "#b88a95" },
    { name: "Chambray Blue", hex: "#6c87a3" },
    { name: "Espresso", hex: "#4a342e" },
    { name: "Champagne Gold", hex: "#dec395" }
  ],
  occasions: [
    "Everyday Chic",
    "Work & Studio",
    "School & Campus",
    "Festive & Celebration",
    "Weekend Garden Brunch"
  ],
  seasons: [
    "Crisp Autumn Layering",
    "Warm Sunlit Spring",
    "Breezy Summer Linen",
    "Cozy Winter Wool & Knit"
  ],
  ladiesSizes: ["XS", "S", "M", "L", "XL", "XXL", "Plus 1X-3X"],
  abayaLengths: ["50", "52", "54", "56", "58", "60"],
  girlsTeensSizes: [
    "Not Needed",
    "Girls 4-6",
    "Girls 7-8",
    "Girls 10-12",
    "Girls 14",
    "Teens XS",
    "Teens S",
    "Teens M",
    "Teens L"
  ],
  closetFilters: ["All", "Favorites", "Ladies", "Girls", "Teens"],
  inventoryFilters: ["All", "Exact Size Match", "Wishlist", "Alterations", "Ladies", "Girls", "Teens"],
  alterationStatuses: ["None", "Needed", "At Tailor", "Done"],
  garmentCategories: [
    "Top",
    "Bottom",
    "Dress & Abaya",
    "Outerwear",
    "Set & Co-ord",
    "Headwear & Accessory"
  ],
  quickStyleTags: [
    "Summer",
    "Formal",
    "Work",
    "Casual",
    "Festive",
    "Spring",
    "Autumn",
    "Winter",
    "Hijab-Friendly"
  ],
  tripClimates: [
    "Mild / All-Season",
    "Warm & Breezy",
    "Crisp Autumn",
    "Cool Winter Layering",
    "Humid Coastal"
  ]
};

const STARTER_BOUTIQUE_ITEMS = [
  {
    id: "inv-1",
    name: "Rosewood Sunburst Pleated Satin Maxi Skirt",
    category: "Bottom",
    audience: "Ladies",
    boutiqueName: "Atelier Noor",
    priceUsd: 88,
    color: "Rosewood",
    sizeRange: "XS - XXL",
    coverageSummary: "Full ankle-length opaque satin lining, non-cling fluid pleats, high elastic back waist",
    trendTag: "Pleated Satin Movement",
    occasions: ["Work & Studio", "Festive & Celebration", "Weekend Garden Brunch"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring"]
  },
  {
    id: "inv-2",
    name: "Silk Ivory Bishop-Sleeve Mock-Neck Blouse",
    category: "Top",
    audience: "Ladies",
    boutiqueName: "Atelier Noor",
    priceUsd: 74,
    color: "Silk Ivory",
    sizeRange: "XS - XL",
    coverageSummary: "High mock collar, full wrist-buttoned bishop sleeves, double-lined bodice",
    trendTag: "Quiet Luxury Linen",
    occasions: ["Everyday Chic", "Work & Studio", "Festive & Celebration"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring", "Breezy Summer Linen"]
  },
  {
    id: "inv-3",
    name: "Sage Belted Longline Linen Trench Coat",
    category: "Outerwear",
    audience: "Ladies",
    boutiqueName: "Olive & Loom Boutique",
    priceUsd: 135,
    color: "Sage Olive",
    sizeRange: "S - XXL",
    coverageSummary: "Calf-skimming relaxed duster cut, full storm cuffs, breathable heavyweight flax linen",
    trendTag: "Utility Longline Trench",
    occasions: ["Work & Studio", "Everyday Chic", "Weekend Garden Brunch"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring", "Breezy Summer Linen"]
  },
  {
    id: "inv-4",
    name: "Champagne Modal Crinkle Hijab & Shawl Set",
    category: "Headwear & Accessory",
    audience: "Ladies",
    boutiqueName: "Atelier Noor",
    priceUsd: 28,
    color: "Champagne Gold",
    sizeRange: "One Size (190x75cm)",
    coverageSummary: "Generous chest and shoulder drape, non-slip breathable modal weave",
    trendTag: "Monochrome Minimal",
    occasions: ["Everyday Chic", "Work & Studio", "Festive & Celebration", "Weekend Garden Brunch"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring", "Breezy Summer Linen", "Cozy Winter Wool & Knit"]
  },
  {
    id: "inv-5",
    name: "Girls' Chambray Peter-Pan Collar Tiered Maxi Dress",
    category: "Dress & Abaya",
    audience: "Girls",
    boutiqueName: "Little Cedar Modest Kids",
    priceUsd: 54,
    color: "Chambray Blue",
    sizeRange: "Girls 6 - 12",
    coverageSummary: "High rounded Peter-Pan collar, elasticated full wrist puff sleeves, ankle-length cotton tiers",
    trendTag: "Tiered Cottagecore",
    occasions: ["Weekend Garden Brunch", "Everyday Chic", "School & Campus"],
    seasons: ["Warm Sunlit Spring", "Breezy Summer Linen"]
  },
  {
    id: "inv-6",
    name: "Girls' Dusty Rose Pointelle Long-Sleeve Cardigan",
    category: "Outerwear",
    audience: "Girls",
    boutiqueName: "Little Cedar Modest Kids",
    priceUsd: 38,
    color: "Dusty Mauve",
    sizeRange: "Girls 6 - 14",
    coverageSummary: "Soft combed cotton layer, hip-covering length, full rib-knit cuffs, pearl buttons",
    trendTag: "Soft Pastel Co-ords",
    occasions: ["School & Campus", "Weekend Garden Brunch", "Festive & Celebration"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring", "Cozy Winter Wool & Knit"]
  },
  {
    id: "inv-7",
    name: "Teens' Relaxed Denim Long Tunic & Wide-Leg Co-ord",
    category: "Set & Co-ord",
    audience: "Teens",
    boutiqueName: "Olive & Loom Boutique",
    priceUsd: 92,
    color: "Chambray Blue",
    sizeRange: "Teens XS - L",
    coverageSummary: "Mid-thigh tunic shirt over loose full-length wide-leg trousers, high crew collar",
    trendTag: "Modest Campus Denim",
    occasions: ["School & Campus", "Everyday Chic"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring", "Cozy Winter Wool & Knit"]
  },
  {
    id: "inv-8",
    name: "Espresso Satin-Trimmed Open Abaya & Slip Dress",
    category: "Dress & Abaya",
    audience: "Ladies",
    boutiqueName: "Dar Al-Harir",
    priceUsd: 148,
    color: "Espresso",
    sizeRange: "52 - 58 Length",
    coverageSummary: "Floor-skimming opaque crepe inner dress paired with flowing kimono-sleeve outer abaya",
    trendTag: "Occasion Abaya & Kaftan",
    occasions: ["Festive & Celebration", "Work & Studio", "Everyday Chic"],
    seasons: ["Crisp Autumn Layering", "Cozy Winter Wool & Knit", "Warm Sunlit Spring"]
  },
  {
    id: "inv-9",
    name: "Girls' 2-Piece Camel Cable-Knit & Plaid Maxi Skirt Set",
    category: "Set & Co-ord",
    audience: "Girls",
    boutiqueName: "Little Cedar Modest Kids",
    priceUsd: 78,
    color: "Warm Camel",
    sizeRange: "Girls 6 - 14",
    coverageSummary: "Cozy high-neck cable-knit sweater with full wrist cuffs paired with lined ankle-length wool-blend pleated plaid skirt",
    trendTag: "Cozy Winter Knit Co-ord",
    occasions: ["School & Campus", "Everyday Chic", "Weekend Garden Brunch"],
    seasons: ["Cozy Winter Wool & Knit", "Crisp Autumn Layering"]
  },
  {
    id: "inv-10",
    name: "Girls' 2-Piece Dusty Mauve Ribbed Knit & Corduroy Skirt Set",
    category: "Set & Co-ord",
    audience: "Girls",
    boutiqueName: "Little Cedar Modest Kids",
    priceUsd: 72,
    color: "Dusty Mauve",
    sizeRange: "Girls 4 - 12",
    coverageSummary: "Soft mock-neck ribbed knit pullover paired with a tiered ankle-length brushed rosewood corduroy maxi skirt",
    trendTag: "Winter Velvet & Corduroy",
    occasions: ["School & Campus", "Festive & Celebration", "Weekend Garden Brunch"],
    seasons: ["Cozy Winter Wool & Knit", "Crisp Autumn Layering"]
  },
  {
    id: "inv-11",
    name: "Sage Olive Velvet-Cuff Crepe Closed Abaya",
    category: "Dress & Abaya",
    audience: "Ladies",
    boutiqueName: "Dar Al-Harir",
    priceUsd: 164,
    color: "Sage Olive",
    sizeRange: "52 - 58 Length",
    coverageSummary: "Opaque heavyweight crepe floor-length A-line abaya with plush velvet wrist cuffs and draped champagne modal hijab",
    trendTag: "Occasion Abaya & Kaftan",
    occasions: ["Festive & Celebration", "Everyday Chic", "Work & Studio"],
    seasons: ["Cozy Winter Wool & Knit", "Crisp Autumn Layering", "Warm Sunlit Spring"]
  },
  {
    id: "inv-12",
    name: "Taupe-Espresso Pearl-Cuff Open Bisht Abaya Set",
    category: "Dress & Abaya",
    audience: "Ladies",
    boutiqueName: "Dar Al-Harir",
    priceUsd: 186,
    color: "Espresso",
    sizeRange: "52 - 60 Length",
    coverageSummary: "Flowing matte satin-crepe bisht abaya with delicate champagne pearl cuff beading over an opaque ivory slip dress",
    trendTag: "Occasion Abaya & Kaftan",
    occasions: ["Festive & Celebration", "Weekend Garden Brunch"],
    seasons: ["Cozy Winter Wool & Knit", "Crisp Autumn Layering", "Warm Sunlit Spring"]
  },
  {
    id: "inv-13",
    name: "Dusty Mauve Satin Bishop Blouse & Pleated Maxi Set",
    category: "Set & Co-ord",
    audience: "Ladies",
    boutiqueName: "Atelier Noor",
    priceUsd: 142,
    color: "Dusty Mauve",
    sizeRange: "XS - XXL",
    coverageSummary: "Gathered high-neck satin blouse with buttoned bishop cuffs paired with opaque accordion-pleated maxi skirt and matching chiffon hijab",
    trendTag: "Pleated Satin Movement",
    occasions: ["Work & Studio", "Festive & Celebration", "Weekend Garden Brunch"],
    seasons: ["Crisp Autumn Layering", "Warm Sunlit Spring", "Cozy Winter Wool & Knit"]
  }
];

const DEFAULT_PROFILE = {
  audience: "Ladies & Girls",
  cityOrArea: "Oakbrook & Promenade",
  necklineRule: "High Crew / Mock Neck",
  sleeveRule: "Full Wrist-Length",
  hemlineRule: "Maxi / Ankle-Length",
  fitRule: "Flowy & Relaxed Drape",
  hijabFriendly: true,
  topSize: "M",
  bottomSize: "M",
  dressAbayaLength: "54",
  girlsSize: "Girls 10-12",
  favoriteColors: ["Rosewood", "Silk Ivory", "Sage Olive"],
  trendTags: ["Quiet Luxury Linen", "Pleated Satin Movement", "Tiered Cottagecore"],
  measurements: {
    unit: "in",
    bust: "",
    waist: "",
    hips: "",
    shoulderWidth: "",
    sleeveLength: "",
    hollowToHem: "",
    inseam: "",
    tailoringNotes: ""
  }
};

const DEFAULT_SAVED_OUTFITS = [
  {
    id: "saved-starter-1",
    title: "Rosewood Pleated Satin & Ivory Studio Look",
    audience: "Ladies",
    occasion: "Work & Studio",
    trendHighlight: "Pleated Satin Movement",
    coverageVerification: "High mock neckline, wrist-buttoned bishop sleeves, and full ankle-length opaque satin lining.",
    stylingNotes: "Pair with soft champagne modal drape for structured boardroom confidence. #work #formal #hijab-friendly",
    matchedPieces: [
      "Rosewood Sunburst Pleated Satin Maxi Skirt",
      "Silk Ivory Bishop-Sleeve Mock-Neck Blouse",
      "Champagne Modal Crinkle Hijab & Shawl Set"
    ],
    boutiqueSources: ["Atelier Noor"],
    favorite: true
  },
  {
    id: "saved-starter-2",
    title: "Chambray Tiered Garden & Pointelle Layer",
    audience: "Girls",
    occasion: "Weekend Garden Brunch",
    trendHighlight: "Tiered Cottagecore",
    coverageVerification: "Rounded Peter-Pan collar, full-wrist puff cuffs, and opaque cotton tiers layered with pointelle knit.",
    stylingNotes: "Breathable modest cotton tiers ideal for family picnics and spring gatherings. #summer #spring #casual",
    matchedPieces: [
      "Girls' Chambray Peter-Pan Collar Tiered Maxi Dress",
      "Girls' Dusty Rose Pointelle Long-Sleeve Cardigan"
    ],
    boutiqueSources: ["Little Cedar Modest Kids"],
    favorite: false
  }
];

const LETTER_SIZE_RANK = {
  XXS: 0, XS: 1, S: 2, SM: 2, M: 3, MD: 3, L: 4, LG: 4,
  XL: 5, XXL: 6, "2XL": 6, XXXL: 7, "3XL": 7, "1X": 5, "2X": 6, "3X": 7
};

const TAG_KEYWORD_RULES = [
  ["Summer", ["summer", "linen", "breezy", "sunlit", "warm", "cotton", "chiffon", "resort"]],
  ["Formal", ["formal", "evening", "gala", "festive", "celebration", "abaya", "kaftan", "satin", "silk", "eid", "wedding", "occasion"]],
  ["Work", ["work", "office", "studio", "tailoring", "tailored", "blazer", "trench", "structured", "professional", "meeting"]],
  ["Casual", ["casual", "everyday", "weekend", "denim", "campus", "school", "brunch", "relaxed", "cottagecore"]],
  ["Festive", ["festive", "celebration", "eid", "party", "champagne", "embellished", "gold"]],
  ["Spring", ["spring", "floral", "pastel", "garden", "blossom"]],
  ["Autumn", ["autumn", "fall", "crisp", "layering", "camel", "espresso"]],
  ["Winter", ["winter", "wool", "knit", "cozy", "velvet", "sweater"]],
  ["Hijab-Friendly", ["hijab", "headscarf", "shawl", "scarf", "wrap"]]
];

const DEFAULT_PLANNER_STATE = {
  budgetCapUsd: 350,
  appliedPromoCode: "",
  shoppingList: [],
  capsule: {
    tripName: "Weekend Getaway",
    daysCount: 3,
    climate: "Mild / All-Season",
    includedOutfitIds: [],
    customItems: [],
    packedItemKeys: []
  }
};

const state = {
  activeView: "studio",
  profile: loadProfile(),
  closet: loadCloset(),
  feedback: loadFeedback(),
  inventory: loadInventory(),
  stockAlerts: { newMatchingItems: [], unreadCount: 0, newItemIds: new Set() },
  dailyRotationSeed: 0,
  dailyEdit: null,
  selectedOccasion: CATALOG.occasions[0],
  selectedSeason: CATALOG.seasons[0],
  customNote: "",
  composerResult: null,
  inventoryFilter: "All",
  inventoryColors: [],
  inventoryFitChartExpanded: true,
  inventoryFitFilter: null,
  inventoryFilterDirection: 1,
  inventoryAnimateCards: false,
  closetFilter: "All",
  closetSearch: "",
  closetExactSizeOnly: false,
  closetAnalyticsExpanded: true,
  planner: loadPlanner(),
  plannerSection: "shopping",
  shoppingBag: loadShoppingBag(),
  reservations: loadReservations(),
  bagDrawerOpen: false,
  bagDrawerTab: "bag",
  bagShowReceipt: false,
  activeDetailOutfitId: null,
  activeDetailOutfit: null,
  editingOutfitId: null,
  editingInventoryId: null,
  draftColors: [],
  draftTrends: []
};

let toastTimer = null;
let rechartsClosetRoot = null;
let rechartsInventoryFitRoot = null;
let inventoryFilterTimer = null;
let inventoryTransitionToken = 0;

function normalizeProfile(raw) {
  const base = raw && typeof raw === "object" ? raw : {};
  const m = base.measurements && typeof base.measurements === "object" ? base.measurements : {};
  return {
    ...DEFAULT_PROFILE,
    ...base,
    measurements: {
      unit: m.unit === "cm" ? "cm" : "in",
      bust: String(m.bust || ""),
      waist: String(m.waist || ""),
      hips: String(m.hips || ""),
      shoulderWidth: String(m.shoulderWidth || ""),
      sleeveLength: String(m.sleeveLength || ""),
      hollowToHem: String(m.hollowToHem || ""),
      inseam: String(m.inseam || ""),
      tailoringNotes: String(m.tailoringNotes || "")
    }
  };
}

function formatMeasurementsSummary(measurements) {
  if (!measurements) return "";
  const u = measurements.unit === "cm" ? "cm" : "in";
  const parts = [];
  if (measurements.bust) parts.push(`Bust ${measurements.bust}${u}`);
  if (measurements.waist) parts.push(`Waist ${measurements.waist}${u}`);
  if (measurements.hips) parts.push(`Hips ${measurements.hips}${u}`);
  if (measurements.shoulderWidth) parts.push(`Shoulder ${measurements.shoulderWidth}${u}`);
  if (measurements.sleeveLength) parts.push(`Sleeve ${measurements.sleeveLength}${u}`);
  if (measurements.hollowToHem) parts.push(`Hem ${measurements.hollowToHem}${u}`);
  if (measurements.inseam) parts.push(`Inseam ${measurements.inseam}${u}`);
  return parts.join(" \u2022 ");
}

function formatCostPerWear(totalUsd, wearCount) {
  const count = Number(wearCount) || 0;
  const total = Number(totalUsd) || 0;
  if (count <= 0 || total <= 0) return "";
  return `${formatUsd(total / count)} / wear`;
}

function formatLastWornDate(ms) {
  const num = Number(ms);
  if (!num) return "";
  try {
    return new Date(num).toLocaleDateString(undefined, { month: "short", day: "numeric" });
  } catch {
    return "";
  }
}

function loadProfile() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.profile);
    if (!raw) return normalizeProfile(null);
    return normalizeProfile(JSON.parse(raw));
  } catch {
    return normalizeProfile(null);
  }
}

function saveProfileToStorage(profile) {
  try {
    localStorage.setItem(STORAGE_KEYS.profile, JSON.stringify(profile));
  } catch {
    // ignore storage quota errors
  }
}

function loadCloset() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.closet);
    if (raw === null) return DEFAULT_SAVED_OUTFITS.map((item) => ({ ...item, wearCount: 0, lastWornAtMs: null }));
    const parsed = JSON.parse(raw);
    return Array.isArray(parsed)
      ? parsed.map((item) => ({
          ...item,
          wearCount: Math.max(0, Math.min(9999, Number(item.wearCount) || 0)),
          lastWornAtMs: item.lastWornAtMs ? Number(item.lastWornAtMs) : null
        }))
      : [];
  } catch {
    return DEFAULT_SAVED_OUTFITS.map((item) => ({ ...item, wearCount: 0, lastWornAtMs: null }));
  }
}

function saveClosetToStorage(closet) {
  try {
    localStorage.setItem(STORAGE_KEYS.closet, JSON.stringify(closet));
  } catch {
    // ignore storage quota errors
  }
}

function loadFeedback() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.feedback);
    if (!raw) return {};
    const parsed = JSON.parse(raw);
    return parsed && typeof parsed === "object" ? parsed : {};
  } catch {
    return {};
  }
}

function saveFeedbackToStorage(feedback) {
  try {
    localStorage.setItem(STORAGE_KEYS.feedback, JSON.stringify(feedback));
  } catch {
    // ignore
  }
}

function loadInventory() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.inventory);
    if (raw === null) {
      return STARTER_BOUTIQUE_ITEMS.map((item) => ({
        ...item,
        inStock: true,
        wishlist: false,
        desiredSizeNote: "",
        alterationStatus: "None",
        alterationNote: "",
        alterationCostUsd: 0
      }));
    }
    const parsed = JSON.parse(raw);
    const normalized = Array.isArray(parsed)
      ? parsed.map((item) => ({
          ...item,
          inStock: item.inStock !== false,
          wishlist: Boolean(item.wishlist),
          desiredSizeNote: String(item.desiredSizeNote || ""),
          alterationStatus: CATALOG.alterationStatuses.includes(item.alterationStatus) ? item.alterationStatus : "None",
          alterationNote: String(item.alterationNote || ""),
          alterationCostUsd: Math.min(5000, Math.max(0, Number(item.alterationCostUsd) || 0))
        }))
      : [];
    const migrationKey = "modest_tailor_catalog_mauve_set_v2";
    if (!localStorage.getItem(migrationKey)) {
      const existingIds = new Set(normalized.map((item) => item.id));
      const additions = STARTER_BOUTIQUE_ITEMS
        .filter((item) => ["inv-9", "inv-10", "inv-11", "inv-12", "inv-13"].includes(item.id) && !existingIds.has(item.id))
        .map((item) => ({
          ...item,
          inStock: true,
          wishlist: false,
          desiredSizeNote: "",
          alterationStatus: "None",
          alterationNote: "",
          alterationCostUsd: 0
        }));
      localStorage.setItem(migrationKey, "1");
      if (additions.length) {
        const merged = [...normalized, ...additions];
        saveInventoryToStorage(merged);
        return merged;
      }
    }
    return normalized;
  } catch {
    return STARTER_BOUTIQUE_ITEMS.map((item) => ({
      ...item,
      inStock: true,
      wishlist: false,
      desiredSizeNote: "",
      alterationStatus: "None",
      alterationNote: "",
      alterationCostUsd: 0
    }));
  }
}

function saveInventoryToStorage(inventory) {
  try {
    localStorage.setItem(STORAGE_KEYS.inventory, JSON.stringify(inventory));
  } catch {
    // ignore storage quota errors
  }
}

function loadStockAlertSnapshot() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.stockAlerts);
    if (!raw) return { initialized: false, acknowledgedIds: [], pendingAlertIds: [] };
    const parsed = JSON.parse(raw);
    return {
      initialized: Boolean(parsed?.initialized),
      acknowledgedIds: Array.isArray(parsed?.acknowledgedIds) ? parsed.acknowledgedIds : [],
      pendingAlertIds: Array.isArray(parsed?.pendingAlertIds) ? parsed.pendingAlertIds : []
    };
  } catch {
    return { initialized: false, acknowledgedIds: [], pendingAlertIds: [] };
  }
}

function saveStockAlertSnapshot(snapshot) {
  try {
    localStorage.setItem(STORAGE_KEYS.stockAlerts, JSON.stringify(snapshot));
  } catch {
    // ignore
  }
}

/* Size Matching Helper (JS port of SizeMatchingHelper.kt) */
function resolveTargetRanks(savedSizeRaw) {
  const upper = String(savedSizeRaw || "").toUpperCase().trim();
  if (upper.includes("PLUS") || upper.includes("1X") || upper.includes("2X") || upper.includes("3X")) {
    return new Set([6, 7]);
  }
  if (LETTER_SIZE_RANK[upper] !== undefined) {
    return new Set([LETTER_SIZE_RANK[upper]]);
  }
  const match = upper.match(/([A-Z0-9]+)\s*(?:-|TO|–|—)\s*([A-Z0-9]+)/);
  if (match) {
    const s = LETTER_SIZE_RANK[match[1]];
    const e = LETTER_SIZE_RANK[match[2]];
    if (s !== undefined && e !== undefined) {
      const set = new Set();
      for (let i = Math.min(s, e); i <= Math.max(s, e); i += 1) set.add(i);
      return set;
    }
  }
  return new Set();
}

function matchesLadiesSize(rawRange, savedSizeRaw) {
  const targetRanks = resolveTargetRanks(savedSizeRaw);
  if (targetRanks.size === 0) return true;
  const cleaned = String(rawRange || "")
    .toUpperCase()
    .replace(/TEENS/g, "")
    .replace(/LADIES/g, "")
    .trim();
  const rangeMatch = cleaned.match(/([A-Z0-9]+)\s*(?:-|TO|–|—)\s*([A-Z0-9]+)/);
  if (rangeMatch) {
    const s = LETTER_SIZE_RANK[rangeMatch[1]];
    const e = LETTER_SIZE_RANK[rangeMatch[2]];
    if (s !== undefined && e !== undefined) {
      const low = Math.min(s, e);
      const high = Math.max(s, e);
      for (const r of targetRanks) {
        if (r >= low && r <= high) return true;
      }
      return false;
    }
  }
  const tokens = cleaned.match(/[A-Z0-9]+/g) || [];
  const itemRanks = tokens.map((t) => LETTER_SIZE_RANK[t]).filter((v) => v !== undefined);
  if (itemRanks.length > 0) {
    return itemRanks.some((r) => targetRanks.has(r));
  }
  return false;
}

function matchesYouthSize(rawRange, savedYouthSize) {
  const savedNums = (String(savedYouthSize || "").match(/\d+/g) || []).map(Number);
  const rangeMatch = String(rawRange || "").match(/(\d+)\s*(?:-|to|–|—)\s*(\d+)/i);
  if (savedNums.length > 0 && rangeMatch) {
    const itemMin = Math.min(Number(rangeMatch[1]), Number(rangeMatch[2]));
    const itemMax = Math.max(Number(rangeMatch[1]), Number(rangeMatch[2]));
    const savedMin = Math.min(...savedNums);
    const savedMax = Math.max(...savedNums);
    return savedMax >= itemMin && savedMin <= itemMax;
  }
  const itemNums = (String(rawRange || "").match(/\d+/g) || []).map(Number);
  if (savedNums.length > 0 && itemNums.length > 0) {
    return savedNums.some((n) => itemNums.includes(n));
  }
  return false;
}

function matchesItemSavedSizes(item, profile) {
  const rawRange = (item.sizeRange || "").trim();
  if (!rawRange) return true;
  const lower = rawRange.toLowerCase();
  if (lower.includes("one size") || lower.includes("free size") || lower.includes("all sizes") || lower === "os") {
    return true;
  }
  const itemAudience = (item.audience || "").trim();
  const profileAudience = (profile.audience || "").trim();
  const girlsPref = (profile.girlsSize || "").trim();
  const hasYouthPref = Boolean(girlsPref) && girlsPref.toLowerCase() !== "not needed";

  if (itemAudience.toLowerCase() === "girls") {
    if (!hasYouthPref) return false;
    if (girlsPref.toLowerCase().startsWith("teens") && lower.includes("girls")) return false;
    return matchesYouthSize(rawRange, girlsPref);
  }
  if (itemAudience.toLowerCase() === "teens") {
    if (girlsPref.toLowerCase().startsWith("teens")) {
      return matchesLadiesSize(rawRange, girlsPref.replace(/^teens/i, "").trim());
    }
    if (profileAudience.toLowerCase() === "teens") {
      return matchesLadiesSize(rawRange, profile.topSize) || matchesLadiesSize(rawRange, profile.bottomSize);
    }
    if (!hasYouthPref && profileAudience.toLowerCase() === "ladies") return false;
    return matchesYouthSize(rawRange, girlsPref) || matchesLadiesSize(rawRange, profile.topSize);
  }
  if (profileAudience.toLowerCase() === "girls") return false;

  if (lower.includes("length") || lower.includes('"')) {
    const targetLen = Number((profile.dressAbayaLength || "").match(/\d+/)?.[0] || 0);
    if (!targetLen) return true;
    const lenMatch = rawRange.match(/(\d+)\s*(?:-|to|–|—)\s*(\d+)/i);
    if (lenMatch) {
      const low = Math.min(Number(lenMatch[1]), Number(lenMatch[2]));
      const high = Math.max(Number(lenMatch[1]), Number(lenMatch[2]));
      return targetLen >= low && targetLen <= high;
    }
    return true;
  }
  if (item.category === "Bottom") return matchesLadiesSize(rawRange, profile.bottomSize);
  if (item.category === "Top" || item.category === "Outerwear") return matchesLadiesSize(rawRange, profile.topSize);
  if (item.category === "Set & Co-ord" || item.category === "Dress & Abaya") {
    return matchesLadiesSize(rawRange, profile.topSize) || matchesLadiesSize(rawRange, profile.bottomSize);
  }
  return true;
}

function matchesItemCoverageRequirements(item, profile) {
  const cat = (item.category || "").trim();
  if (cat.toLowerCase() === "headwear & accessory") {
    return Boolean(profile.hijabFriendly);
  }

  const summary = (item.coverageSummary || "").trim().toLowerCase();
  if (!summary) return true;

  const neckPref = (profile.necklineRule || "").toLowerCase();
  if (neckPref.includes("high") || neckPref.includes("mock") || neckPref.includes("crew")) {
    if (/(low neck|v-neck|plunge|strapless)/.test(summary)) return false;
  }

  const sleevePref = (profile.sleeveRule || "").toLowerCase();
  if (sleevePref.includes("full") || sleevePref.includes("wrist") || sleevePref.includes("long")) {
    if (/(sleeveless|short sleeve|cap sleeve)/.test(summary)) return false;
  }

  if (["Bottom", "Dress & Abaya", "Set & Co-ord", "Outerwear"].includes(cat)) {
    const hemPref = (profile.hemlineRule || "").toLowerCase();
    const isFloorOnly = hemPref.includes("floor") && !hemPref.includes("ankle");
    if (isFloorOnly) {
      if (/(midi|knee)/.test(summary)) return false;
      const meetsFloorOrMaxi = /(floor|maxi|full-length)/.test(summary);
      if (!meetsFloorOrMaxi && /(calf|mid-thigh)/.test(summary)) return false;
    } else if (hemPref.includes("ankle") || hemPref.includes("maxi")) {
      if (summary.includes("above knee") || summary.includes("mini ")) return false;
      if (summary.includes("midi") && !summary.includes("maxi") && !summary.includes("ankle")) return false;
    }
  }

  return true;
}

function getInStockInventory() {
  return (state.inventory || []).filter((item) => item.inStock !== false);
}

function getSizeMatchedInventory(profile) {
  return getInStockInventory().filter(
    (item) => matchesItemSavedSizes(item, profile) && matchesItemCoverageRequirements(item, profile)
  );
}

function evaluateExactSizeStockAlerts(inventoryItems = state.inventory, profile = state.profile) {
  const snapshot = loadStockAlertSnapshot();
  const inStockItems = (inventoryItems || []).filter((item) => item.inStock !== false && item.id);
  const inStockIds = inStockItems.map((item) => item.id);
  const inStockIdSet = new Set(inStockIds);

  const exactSizeMatchingItems = inStockItems.filter((item) => matchesItemSavedSizes(item, profile));
  const exactSizeMatchIds = new Set(exactSizeMatchingItems.map((item) => item.id));

  if (!snapshot.initialized) {
    if (inStockIds.length === 0) {
      saveStockAlertSnapshot({
        initialized: true,
        acknowledgedIds: [],
        pendingAlertIds: []
      });
      return { newMatchingItems: [], unreadCount: 0, newItemIds: new Set() };
    }
    saveStockAlertSnapshot({
      initialized: true,
      acknowledgedIds: inStockIds,
      pendingAlertIds: []
    });
    return { newMatchingItems: [], unreadCount: 0, newItemIds: new Set() };
  }

  // Keep only IDs that remain in stock so restocking an item triggers a fresh alert
  const activeAcknowledged = snapshot.acknowledgedIds.filter((id) => inStockIdSet.has(id));
  const activeAcknowledgedSet = new Set(activeAcknowledged);

  const existingPending = snapshot.pendingAlertIds.filter((id) => exactSizeMatchIds.has(id));
  const newlyEnteredIds = exactSizeMatchingItems
    .map((item) => item.id)
    .filter((id) => !activeAcknowledgedSet.has(id) && !existingPending.includes(id));

  const combinedPending = [...existingPending, ...newlyEnteredIds];
  saveStockAlertSnapshot({
    initialized: true,
    acknowledgedIds: activeAcknowledged,
    pendingAlertIds: combinedPending
  });

  const combinedPendingSet = new Set(combinedPending);
  const alertedItems = exactSizeMatchingItems.filter((item) => combinedPendingSet.has(item.id));
  return {
    newMatchingItems: alertedItems,
    unreadCount: alertedItems.length,
    newItemIds: new Set(alertedItems.map((item) => item.id))
  };
}

function acknowledgeExactSizeStockAlerts() {
  const snapshot = loadStockAlertSnapshot();
  const inStockIds = getInStockInventory().map((item) => item.id).filter(Boolean);
  const nextAck = Array.from(new Set([...snapshot.acknowledgedIds, ...snapshot.pendingAlertIds, ...inStockIds]));
  saveStockAlertSnapshot({
    initialized: true,
    acknowledgedIds: nextAck,
    pendingAlertIds: []
  });
  renderAll();
  showToast("Marked exact-size stock notifications as seen.");
}

function formatSizeSummary(profile) {
  const parts = [
    `Top ${profile.topSize}`,
    `Bottom ${profile.bottomSize}`,
    `Length ${profile.dressAbayaLength}"`
  ];
  if (profile.girlsSize && profile.girlsSize !== "Not Needed") {
    parts.push(`Youth: ${profile.girlsSize}`);
  }
  return parts.join(" \u2022 ");
}

/* Outfit Personalization Engine (Respects Charter, Sizes, Occasion, Season, & Thumbs Feedback) */
function todayDateKey() {
  const d = new Date();
  const y = d.getFullYear();
  const m = String(d.getMonth() + 1).padStart(2, "0");
  const day = String(d.getDate()).padStart(2, "0");
  return `${y}-${m}-${day}`;
}

function todayDisplayLabel() {
  return new Date().toLocaleDateString(undefined, {
    weekday: "long",
    month: "short",
    day: "numeric"
  });
}

function scoreOutfitWithFeedbackAndProfile(outfit, profile, feedbackMap) {
  let score = 0;
  const corpus = `${outfit.title} ${outfit.audience} ${outfit.trendHighlight} ${outfit.matchedPieces.join(" ")}`.toLowerCase();

  for (const color of profile.favoriteColors || []) {
    if (corpus.includes(color.toLowerCase().split(" ")[0])) score += 3;
  }
  for (const trend of profile.trendTags || []) {
    if (corpus.includes(trend.toLowerCase().split(" ")[0])) score += 3;
  }
  if (profile.hijabFriendly && corpus.includes("hijab")) score += 2;

  Object.values(feedbackMap || {}).forEach((entry) => {
    if (!entry || !entry.vote) return;
    const sameTrend = entry.trendHighlight && outfit.trendHighlight === entry.trendHighlight;
    const sameAudience = entry.audience && outfit.audience === entry.audience;
    const sameTitle = entry.outfitTitle && entry.outfitTitle === outfit.title;
    if (entry.vote === "UP") {
      if (sameTitle) score += 4;
      if (sameTrend) score += 3;
      if (sameAudience) score += 1;
    } else if (entry.vote === "DOWN") {
      if (sameTitle) score -= 8;
      if (sameTrend) score -= 4;
    }
  });
  return score;
}

function detectAudienceForNote(profile, customNote) {
  const noteLower = String(customNote || "").toLowerCase();
  if (/\b(girls|girl|daughter|youth|kid|children)\b/.test(noteLower)) return "Girls";
  if (/\b(teen|teens|campus|college|high school)\b/.test(noteLower)) return "Teens";
  const pref = (profile.audience || "Ladies & Girls").toLowerCase();
  if (pref === "girls") return "Girls";
  if (pref === "teens") return "Teens";
  return "Ladies";
}

function buildCustomNoteEnsemble(profile, occasion, season, customNote) {
  const note = String(customNote || "").trim();
  if (!note) return null;

  const lower = note.toLowerCase();
  const audience = detectAudienceForNote(profile, note);
  const topSize = profile.topSize;
  const bottomSize = profile.bottomSize;
  const lengthIn = profile.dressAbayaLength;
  const youthSize = profile.girlsSize !== "Not Needed" ? profile.girlsSize : "Girls 10-12";
  const hijabPiece = profile.hijabFriendly ? "Tonal Modal & Chiffon Hijab Wrap" : null;
  const district = profile.cityOrArea || "Oakbrook & Promenade";

  if (audience === "Girls" || /(pastel|floral|tiered|flower)/.test(lower)) {
    return {
      title: `Atelier Note Edit: Pastel Floral Spring Look`,
      audience: "Girls",
      occasion: occasion || "Weekend Garden Brunch",
      trendHighlight: "Custom Note • Pastel Tiered",
      coverageVerification: `Full wrist sleeves, high ruffled neckline, and ankle-length opaque tiers sized for ${youthSize} (${profile.hemlineRule}).`,
      stylingNotes: `Crafted directly from your styling note ("${note}") for ${season || "Warm Sunlit Spring"} around ${district}.`,
      matchedPieces: [
        `Soft Sage & Blush Floral Tiered Maxi Dress (${youthSize})`,
        `Ivory Soft Knit Modest Cardy Layer (${youthSize})`
      ],
      boutiqueSources: ["Little Cedar Modest Kids"]
    };
  }

  if (/(champagne|gold|pearl|kaftan|eid|festive|wedding|gala|celebration)/.test(lower)) {
    return {
      title: `Atelier Note Edit: Champagne Pearl Celebration Kaftan`,
      audience,
      occasion: occasion || "Festive & Celebration",
      trendHighlight: "Custom Note • Champagne Silk",
      coverageVerification: `${lengthIn}" floor-sweeping silk slip beneath a draped pearl-cuff kaftan honoring ${profile.necklineRule} & ${profile.sleeveRule}.`,
      stylingNotes: `Tailored around your styling note ("${note}") for shimmering yet fluid ${occasion || "Festive & Celebration"} movement.`,
      matchedPieces: [
        `Champagne Pearl-Embroidered Silk Kaftan (${lengthIn}" Length)`,
        ...(hijabPiece ? [`Pearl Ivory Silk Headscarf`] : [])
      ],
      boutiqueSources: ["Dar Al-Harir"]
    };
  }

  if (/(mauve|blush|lilac|pink|plum|accordion|romantic)/.test(lower)) {
    return {
      title: `Atelier Note Edit: Dusty Mauve Pleats & Draped Silk`,
      audience,
      occasion: occasion || "Work & Studio",
      trendHighlight: "Custom Note • Dusty Mauve Satin",
      coverageVerification: `High-drape rosewood-mauve bishop sleeves (${topSize}) paired with opaque accordion pleats (${bottomSize}) and ${profile.fitRule} ease.`,
      stylingNotes: `Bespoke colorway pairing tailored to your note ("${note}") for ${season || "Crisp Autumn Layering"}.`,
      matchedPieces: [
        `Dusty Mauve Accordion Pleated Maxi Skirt (${bottomSize})`,
        `Soft Mauve Bishop-Sleeve Silk Blouse (${topSize})`,
        ...(hijabPiece ? ["Mauve Chiffon Hijab Wrap"] : [])
      ],
      boutiqueSources: ["Atelier Noor"]
    };
  }

  if (/(monochrome|ivory|cream|linen|quiet luxury|minimal|palazzo)/.test(lower)) {
    return {
      title: `Atelier Note Edit: Quiet Luxury Ivory Linen Co-ord`,
      audience,
      occasion: occasion || "Everyday Chic",
      trendHighlight: "Custom Note • Monochrome Ivory",
      coverageVerification: `Opaque lined silk-ivory longline tunic (${topSize}) with wide-leg palazzo drape (${bottomSize}) meeting ${profile.necklineRule}.`,
      stylingNotes: `Monochrome minimalism composed from your note ("${note}") for sunlit effortless drape around ${district}.`,
      matchedPieces: [
        `Monochrome Silk Ivory Longline Linen Tunic (${topSize})`,
        `Ivory Wide-Leg Palazzo Trousers (${bottomSize})`,
        ...(hijabPiece ? ["Cream Modal Headscarf"] : [])
      ],
      boutiqueSources: ["Olive & Loom Boutique", "Atelier Noor"]
    };
  }

  if (/(winter|knit|cable|cashmere|cozy|sweater|cold)/.test(lower)) {
    return {
      title: `Atelier Note Edit: Cozy Winter Cable-Knit Layers`,
      audience,
      occasion: occasion || "Everyday Chic",
      trendHighlight: "Custom Note • Cozy Winter Knit",
      coverageVerification: `Longline taupe cable-knit overcoat (${topSize}) over an opaque ribbed cream wool column skirt (${bottomSize}) at ${profile.hemlineRule}.`,
      stylingNotes: `Insulated modest layering built around your note ("${note}") for ${season || "Cozy Winter Layers"}.`,
      matchedPieces: [
        `Espresso-Taupe Chunky Cable-Knit Longline Cardigan (${topSize})`,
        `Cream Ribbed Wool Column Maxi Skirt (${bottomSize})`,
        ...(hijabPiece ? ["Oatmeal Cashmere Scarf Wrap"] : [])
      ],
      boutiqueSources: ["Olive & Loom Boutique"]
    };
  }

  return {
    title: `Atelier Note Edit: Warm Camel Tailored Overcoat`,
    audience,
    occasion: occasion || "Work & Studio",
    trendHighlight: "Custom Note • Tailored Camel",
    coverageVerification: `Tailored ${topSize} warm camel wool overcoat layered over a high mock-neck knit (${profile.necklineRule}) and ${bottomSize} wide trousers.`,
    stylingNotes: `Bespoke ensemble inspired by your note ("${note}") for ${occasion || "Work & Studio"} during ${season || "Crisp Autumn Layering"}.`,
    matchedPieces: [
      `Warm Camel Tailored Wool Longline Coat (${topSize})`,
      `Silk Ivory Ribbed Turtleneck & Pleated Trousers (${bottomSize})`,
      ...(hijabPiece ? ["Soft Sand Chiffon Hijab"] : [])
    ],
    boutiqueSources: ["Atelier Noor", "Olive & Loom Boutique"]
  };
}

function buildCuratedCandidatePool(profile, matchedInventory, occasion, season, customNote) {
  const hasItem = (id) => matchedInventory.some((i) => i.id === id);
  const topSize = profile.topSize;
  const bottomSize = profile.bottomSize;
  const lengthIn = profile.dressAbayaLength;
  const youthSize = profile.girlsSize !== "Not Needed" ? profile.girlsSize : "Girls 10-12";
  const district = profile.cityOrArea || "Oakbrook & Promenade";
  const hijabPiece = profile.hijabFriendly ? "Champagne Modal Crinkle Hijab & Shawl Set" : null;
  const customTag = customNote && customNote.trim() ? ` Tailored note: "${customNote.trim()}".` : "";

  const candidates = [
    // Bespoke Studio Ensembles beyond the 5 suggested starter samples
    {
      title: "Warm Camel Tailored Wool Coat & Ivory Knit Look",
      audience: "Ladies",
      occasion: occasion || "Work & Studio",
      trendHighlight: "Camel Tailored Wool",
      coverageVerification: `${profile.necklineRule} & ${profile.sleeveRule} met via opaque ivory ribbed turtleneck, tailored camel overcoat (${topSize}), and wide-leg trousers (${bottomSize}).`,
      stylingNotes: `Structured architectural camel layering tuned for ${season || "Crisp Autumn Layering"} around ${district}.${customTag}`,
      matchedPieces: [
        `Warm Camel Tailored Wool Longline Coat (${topSize})`,
        `Silk Ivory Ribbed Knit & Pleated Trousers (${bottomSize})`,
        ...(hijabPiece ? ["Soft Sand Chiffon Hijab"] : [])
      ],
      boutiqueSources: ["Atelier Noor", "Olive & Loom Boutique"]
    },
    {
      title: "Quiet Luxury Monochrome Silk Ivory Linen Edit",
      audience: "Ladies",
      occasion: occasion || "Everyday Chic",
      trendHighlight: "Monochrome Ivory Linen",
      coverageVerification: `Double-lined opaque ivory tunic (${topSize}) and ankle-skimming palazzo trousers (${bottomSize}) honoring ${profile.fitRule}.`,
      stylingNotes: `Head-to-toe warm cream minimalism curated for breathable sunlit studio days.${customTag}`,
      matchedPieces: [
        `Monochrome Silk Ivory Longline Linen Tunic (${topSize})`,
        `Ivory Wide-Leg Palazzo Trousers (${bottomSize})`,
        ...(hijabPiece ? ["Cream Modal Headscarf"] : [])
      ],
      boutiqueSources: ["Olive & Loom Boutique"]
    },
    {
      title: "Dusty Mauve Pleated Satin & Bishop Blouse Look",
      audience: "Ladies",
      occasion: occasion || "Work & Studio",
      trendHighlight: "Dusty Mauve Pleats",
      coverageVerification: `High softly-gathered neckline, full buttoned bishop cuffs (${topSize}), and flowing pleated maxi drape (${bottomSize}).`,
      stylingNotes: `Romantic tonal mauve silhouette with luminous satin sheen tailored to ${profile.hemlineRule}.${customTag}`,
      matchedPieces: [
        `Dusty Mauve Accordion Pleated Satin Skirt (${bottomSize})`,
        `Rosewood-Mauve Bishop Sleeve Silk Blouse (${topSize})`,
        ...(hijabPiece ? ["Dusty Mauve Chiffon Hijab"] : [])
      ],
      boutiqueSources: ["Atelier Noor"]
    },
    {
      title: "Champagne Gold Pearl-Cuff Celebration Kaftan",
      audience: "Ladies",
      occasion: occasion || "Festive & Celebration",
      trendHighlight: "Champagne Silk Kaftan",
      coverageVerification: `Custom ${lengthIn}" opaque silk slip under a modest pearl-embroidered celebration kaftan (${profile.sleeveRule}).`,
      stylingNotes: `Luminous champagne gold celebration piece proportioned cleanly for ${lengthIn}" length.${customTag}`,
      matchedPieces: [
        `Champagne Pearl-Embroidered Celebration Kaftan (${lengthIn}" Length)`,
        ...(hijabPiece ? ["Pearl Ivory Silk Headscarf"] : [])
      ],
      boutiqueSources: ["Dar Al-Harir"]
    },
    {
      title: "Cozy Winter Cable-Knit Longline & Column Knit Look",
      audience: "Ladies",
      occasion: occasion || "Everyday Chic",
      trendHighlight: "Winter Cable-Knit Layers",
      coverageVerification: `Espresso-taupe chunky knit coat (${topSize}) layered over an opaque cream ribbed wool skirt (${bottomSize}) with cashmere wrap.`,
      stylingNotes: `Warm cold-weather textures tailored for cozy layering without bulk.${customTag}`,
      matchedPieces: [
        `Espresso-Taupe Cable-Knit Longline Cardigan (${topSize})`,
        `Cream Ribbed Wool Column Maxi Skirt (${bottomSize})`,
        ...(hijabPiece ? ["Oatmeal Cashmere Scarf Wrap"] : [])
      ],
      boutiqueSources: ["Olive & Loom Boutique", "Atelier Noor"]
    },
    {
      title: "Girls' Pastel Floral Tiered Spring Maxi Dress",
      audience: "Girls",
      occasion: occasion || "Weekend Garden Brunch",
      trendHighlight: "Pastel Floral Tiered",
      coverageVerification: `High ruffled neckline, elastic modest cuffs, and ankle-length cotton tiers in ${youthSize}.`,
      stylingNotes: `Soft sage and blush botanical print made for joyful movement and spring gatherings.${customTag}`,
      matchedPieces: [
        `Girls' Sage & Blush Floral Tiered Maxi Dress (${youthSize})`,
        `Girls' Cream Soft-Knit Bolero Layer (${youthSize})`
      ],
      boutiqueSources: ["Little Cedar Modest Kids"]
    },

    // Starter Local Boutique Catalog Ensembles
    {
      title: "Rosewood Pleated Satin & Ivory Studio Look",
      audience: "Ladies",
      occasion: occasion || "Work & Studio",
      trendHighlight: "Pleated Satin Movement",
      coverageVerification: `${profile.necklineRule} & ${profile.sleeveRule} verified with opaque lined satin at ${profile.hemlineRule} (${bottomSize} skirt, ${topSize} blouse).`,
      stylingNotes: `Balances fluid movement with crisp tailoring for ${season || "Crisp Autumn Layering"} around ${district}.${customTag}`,
      matchedPieces: [
        hasItem("inv-1") ? `Rosewood Pleated Satin Maxi Skirt (${bottomSize})` : `Rosewood Pleated Satin Maxi Skirt`,
        hasItem("inv-2") ? `Silk Ivory Mock-Neck Blouse (${topSize})` : `Silk Ivory Mock-Neck Blouse`,
        ...(hijabPiece ? [hijabPiece] : [])
      ],
      boutiqueSources: ["Atelier Noor"]
    },
    {
      title: "Sage Linen Longline Trench & Ivory Layer",
      audience: "Ladies",
      occasion: occasion || "Everyday Chic",
      trendHighlight: "Utility Longline Trench",
      coverageVerification: `${profile.fitRule} duster coat with full storm cuffs and high collarbone ivory layering (${topSize}).`,
      stylingNotes: `Effortless quiet-luxury silhouette ideal for transitional weather and studio errands.${customTag}`,
      matchedPieces: [
        `Sage Belted Longline Linen Trench (${topSize})`,
        `Silk Ivory Bishop-Sleeve Mock-Neck Blouse (${topSize})`,
        ...(hijabPiece ? [hijabPiece] : [])
      ],
      boutiqueSources: ["Olive & Loom Boutique", "Atelier Noor"]
    },
    {
      title: "Espresso Satin-Trimmed Abaya Evening Edit",
      audience: "Ladies",
      occasion: occasion || "Festive & Celebration",
      trendHighlight: "Occasion Abaya & Kaftan",
      coverageVerification: `Floor-skimming ${lengthIn}" opaque crepe slip paired with flowing kimono-sleeve outer abaya (${profile.sleeveRule}).`,
      stylingNotes: `Celebration-ready drape tailored to your saved ${lengthIn}" length preference.${customTag}`,
      matchedPieces: [
        `Espresso Satin-Trimmed Open Abaya (${lengthIn}" Length)`,
        ...(hijabPiece ? [hijabPiece] : [])
      ],
      boutiqueSources: ["Dar Al-Harir"]
    },
    {
      title: "Chambray Tiered Garden & Pointelle Layer",
      audience: "Girls",
      occasion: occasion || "Weekend Garden Brunch",
      trendHighlight: "Tiered Cottagecore",
      coverageVerification: `High rounded Peter-Pan collar, full wrist puff cuffs, and ankle-length opaque tiers sized for ${youthSize}.`,
      stylingNotes: `Playful modest movement crafted in breathable cotton with soft rose knit layering.${customTag}`,
      matchedPieces: [
        `Girls' Chambray Tiered Maxi Dress (${youthSize})`,
        `Girls' Dusty Rose Pointelle Cardigan (${youthSize})`
      ],
      boutiqueSources: ["Little Cedar Modest Kids"]
    },
    {
      title: "Teens' Relaxed Chambray Tunic & Wide-Leg Co-ord",
      audience: "Teens",
      occasion: occasion || "School & Campus",
      trendHighlight: "Modest Campus Denim",
      coverageVerification: `Mid-thigh relaxed tunic over full-length wide-leg trousers with ${profile.necklineRule} finish.`,
      stylingNotes: `Campus-friendly drape balancing modern relaxed denim with full modest coverage.${customTag}`,
      matchedPieces: [
        `Teens' Relaxed Denim Tunic & Wide-Leg Co-ord`,
        ...(hijabPiece ? [hijabPiece] : [])
      ],
      boutiqueSources: ["Olive & Loom Boutique", "Atelier Noor"]
    }
  ];

  // Filter strictly by audience focus unless custom request widens it
  const audiencePref = (profile.audience || "Ladies & Girls").toLowerCase();
  const noteLower = (customNote || "").toLowerCase();
  const mentionsGirls = /\b(girls|girl|daughter)\b/.test(noteLower);
  const mentionsTeens = /\b(teens|teen|campus)\b/.test(noteLower);

  const filtered = candidates.filter((c) => {
    if (mentionsGirls && c.audience === "Girls") return true;
    if (mentionsTeens && c.audience === "Teens") return true;
    if (audiencePref === "ladies") return c.audience === "Ladies";
    if (audiencePref === "girls") return c.audience === "Girls";
    if (audiencePref === "teens") return c.audience === "Teens" || c.audience === "Ladies";
    return true;
  });

  return filtered.length > 0 ? filtered : candidates;
}

function generateDailyEdit(profile, feedbackMap, rotationOffset = 0) {
  const matchedInventory = getSizeMatchedInventory(profile);
  const pool = buildCuratedCandidatePool(profile, matchedInventory, "Everyday Chic", "Crisp Autumn Layering", "");
  const scored = pool
    .map((outfit, idx) => ({
      outfit,
      score: scoreOutfitWithFeedbackAndProfile(outfit, profile, feedbackMap),
      idx
    }))
    .sort((a, b) => (b.score - a.score) || ((a.idx + rotationOffset) % pool.length) - ((b.idx + rotationOffset) % pool.length));

  // Rotate tie-breakers smoothly on Refresh Edit
  const rotated = rotationOffset > 0 && scored.length > 1
    ? [...scored.slice(rotationOffset % scored.length), ...scored.slice(0, rotationOffset % scored.length)]
    : scored;

  const picked = rotated.slice(0, 3).map((entry) => entry.outfit);
  const likedCount = Object.values(feedbackMap || {}).filter((f) => f && f.vote === "UP").length;
  const feedbackSuffix = likedCount > 0
    ? ` Adapted from your ${likedCount} liked look${likedCount > 1 ? "s" : ""}.`
    : "";

  return {
    dateKey: todayDateKey(),
    dateDisplay: todayDisplayLabel(),
    dayTheme: `${profile.audience} Atelier Edit`,
    editorialSummary: `Filtered across ${matchedInventory.length} size-matched boutique pieces (${formatSizeSummary(profile)}) honoring ${profile.necklineRule} & ${profile.hemlineRule}.${feedbackSuffix}`,
    outfits: picked
  };
}

function generateBespokeRecommendation(profile, feedbackMap, occasion, season, customNote) {
  const matchedInventory = getSizeMatchedInventory(profile);
  const pool = buildCuratedCandidatePool(profile, matchedInventory, occasion, season, customNote);
  const customEnsemble = buildCustomNoteEnsemble(profile, occasion, season, customNote);
  const keywords = `${occasion} ${season} ${customNote}`.toLowerCase().split(/\s+/).filter(Boolean);

  const rankedPool = pool
    .map((outfit) => {
      let score = scoreOutfitWithFeedbackAndProfile(outfit, profile, feedbackMap);
      const text = `${outfit.title} ${outfit.trendHighlight} ${outfit.matchedPieces.join(" ")} ${outfit.stylingNotes}`.toLowerCase();
      keywords.forEach((kw) => {
        if (kw.length > 2 && text.includes(kw)) score += 5;
      });
      if (occasion === "Festive & Celebration" && (outfit.trendHighlight.includes("Abaya") || outfit.trendHighlight.includes("Kaftan"))) score += 7;
      if (occasion === "Work & Studio" && (outfit.trendHighlight.includes("Trench") || outfit.trendHighlight.includes("Pleat") || outfit.trendHighlight.includes("Camel") || outfit.trendHighlight.includes("Satin"))) score += 6;
      if (occasion === "Weekend Garden Brunch" && (outfit.trendHighlight.includes("Cottagecore") || outfit.trendHighlight.includes("Floral") || outfit.trendHighlight.includes("Mauve"))) score += 6;
      if (occasion === "School & Campus" && (outfit.trendHighlight.includes("Campus") || outfit.trendHighlight.includes("Linen"))) score += 6;
      if (season === "Cozy Winter Layers" && (outfit.trendHighlight.includes("Winter") || outfit.trendHighlight.includes("Camel"))) score += 6;
      if (season === "Breezy Summer Drape" && (outfit.trendHighlight.includes("Ivory") || outfit.trendHighlight.includes("Floral"))) score += 6;
      // Favor rich bespoke designs beyond the starter sample silhouettes
      if (!outfit.matchedPieces.some((p) => (state.inventory || []).some((s) => p.includes(s.name)))) {
        score += 3;
      }
      return { outfit, score };
    })
    .sort((a, b) => b.score - a.score)
    .map((r) => ({ ...r.outfit, occasion }));

  const chosen = [];
  const seenTrends = new Set();
  if (customEnsemble) {
    chosen.push(customEnsemble);
    seenTrends.add(customEnsemble.trendHighlight.toLowerCase());
  }
  for (const candidate of rankedPool) {
    if (chosen.length >= 3) break;
    const key = candidate.trendHighlight.toLowerCase();
    if (customEnsemble && (key.includes("camel") && seenTrends.has("custom note • tailored camel"))) continue;
    if (customEnsemble && (key.includes("ivory") && seenTrends.has("custom note • monochrome ivory"))) continue;
    if (customEnsemble && (key.includes("mauve") && seenTrends.has("custom note • dusty mauve satin"))) continue;
    if (customEnsemble && (key.includes("kaftan") && seenTrends.has("custom note • champagne silk"))) continue;
    if (customEnsemble && (key.includes("winter") && seenTrends.has("custom note • cozy winter knit"))) continue;
    if (customEnsemble && (key.includes("pastel") && seenTrends.has("custom note • pastel tiered"))) continue;
    chosen.push(candidate);
  }

  return {
    editorialSummary: customEnsemble
      ? `Curated ${chosen.length} bespoke modest ensembles honoring your styling note ("${customNote.trim()}") for ${occasion} (${season}) at ${formatSizeSummary(profile)}.`
      : `Curated ${chosen.length} fresh bespoke modest ensembles beyond starter samples for ${occasion} (${season}) matched to ${formatSizeSummary(profile)}.`,
    customNote: String(customNote || "").trim(),
    outfits: chosen
  };
}

/* Closet Search Helper (JS port of ClosetSearchHelper.kt) */
function extractCustomHashtags(outfit) {
  const raw = `${outfit.title || ""} ${outfit.stylingNotes || ""}`;
  const matches = raw.match(/#[A-Za-z0-9_-]{2,32}/g) || [];
  const seen = new Set();
  const out = [];
  matches.forEach((m) => {
    const clean = m.slice(1).trim();
    if (clean && !seen.has(clean.toLowerCase())) {
      seen.add(clean.toLowerCase());
      out.push(clean);
    }
  });
  return out;
}

function deriveStyleTags(outfit) {
  const tags = [];
  const seen = new Set();
  const addUnique = (tag) => {
    const clean = String(tag || "").trim();
    if (clean && !seen.has(clean.toLowerCase())) {
      seen.add(clean.toLowerCase());
      tags.push(clean);
    }
  };
  extractCustomHashtags(outfit).forEach(addUnique);

  const searchable = [
    outfit.title,
    outfit.occasion,
    outfit.trendHighlight,
    outfit.coverageVerification,
    outfit.stylingNotes,
    (outfit.matchedPieces || []).join(" "),
    outfit.audience
  ].join(" ").toLowerCase();

  TAG_KEYWORD_RULES.forEach(([displayTag, keywords]) => {
    if (keywords.some((kw) => new RegExp(`\\b${kw.replace(/[.*+?^${}()|[\]\\]/g, "\\$&")}\\b`, "i").test(searchable))) {
      addUnique(displayTag);
    }
  });
  return tags;
}

function collectAvailableTags(outfits) {
  const res = [];
  const seen = new Set();
  const push = (t) => {
    if (!seen.has(t.toLowerCase())) {
      seen.add(t.toLowerCase());
      res.push(t);
    }
  };
  CATALOG.quickStyleTags.forEach(push);
  outfits.forEach((o) => deriveStyleTags(o).forEach(push));
  return res;
}

function parseQueryTokens(query) {
  return String(query || "")
    .split(/[\s,]+/)
    .map((s) => s.trim().replace(/^#/, "").toLowerCase())
    .filter(Boolean)
    .filter((v, i, arr) => arr.indexOf(v) === i);
}

function toggleTagInQuery(currentQuery, tag) {
  const norm = tag.trim().replace(/^#/, "").toLowerCase();
  const tokens = parseQueryTokens(currentQuery);
  const updated = tokens.includes(norm)
    ? tokens.filter((t) => t !== norm)
    : [...tokens, norm];
  return updated.join(" ");
}

const STOP_PIECE_WORDS_JS = new Set(["set", "and", "with", "the", "for", "open", "long", "trim", "trimmed"]);

function tokenizePieceForMatch(input) {
  return String(input || "")
    .toLowerCase()
    .replace(/'/g, "")
    .split(/[^a-z0-9]+/)
    .filter((w) => w.length >= 3 && !STOP_PIECE_WORDS_JS.has(w));
}

function findMatchingInventoryItemForPiece(rawPiece) {
  const cleanPiece = String(rawPiece || "")
    .replace(/\([^)]*\)/g, " ")
    .replace(/\s+/g, " ")
    .trim();
  if (!cleanPiece) return null;
  const lowerPiece = cleanPiece.toLowerCase();
  const catalog = state.inventory || STARTER_BOUTIQUE_ITEMS;

  const exact = catalog.find((i) => i.name.trim().toLowerCase() === lowerPiece);
  if (exact) return exact;

  const substr = catalog.find((i) => {
    const li = i.name.trim().toLowerCase();
    return li && Math.min(li.length, lowerPiece.length) >= 8 && (li.includes(lowerPiece) || lowerPiece.includes(li));
  });
  if (substr) return substr;

  const pieceTokens = [...new Set(tokenizePieceForMatch(cleanPiece))];
  if (pieceTokens.length < 2) return null;

  let bestItem = null;
  let bestScore = 0;
  for (const item of catalog) {
    const itemTokens = new Set(tokenizePieceForMatch(item.name));
    const overlap = pieceTokens.filter((t) => itemTokens.has(t)).length;
    const minNeeded = pieceTokens.length <= 2 ? 2 : 3;
    const ratio = overlap / pieceTokens.length;
    if (overlap >= minNeeded && ratio >= 0.65 && overlap > bestScore) {
      bestScore = overlap;
      bestItem = item;
    }
  }
  return bestItem;
}

function evaluateLadiesSizeForHintJs(sizeExpr, roleHint) {
  const hint = String(roleHint || "").toLowerCase();
  if (/(skirt|bottom|trouser|pant)/.test(hint)) {
    return matchesLadiesSize(sizeExpr, state.profile.bottomSize);
  }
  if (/(blouse|top|shirt|tunic|coat|trench|cardigan|jacket|outerwear)/.test(hint)) {
    return matchesLadiesSize(sizeExpr, state.profile.topSize);
  }
  const item = hint ? findMatchingInventoryItemForPiece(hint) : null;
  if (item?.category === "Bottom") return matchesLadiesSize(sizeExpr, state.profile.bottomSize);
  if (item?.category === "Top" || item?.category === "Outerwear") return matchesLadiesSize(sizeExpr, state.profile.topSize);
  return matchesLadiesSize(sizeExpr, state.profile.topSize) || matchesLadiesSize(sizeExpr, state.profile.bottomSize);
}

function outfitMatchesExactSizes(outfit, profile) {
  const outfitAudience = (outfit.audience || "").trim().toLowerCase();
  const profileAudience = (profile.audience || "").trim().toLowerCase();
  const girlsPref = (profile.girlsSize || "").trim();
  const hasYouthPref = Boolean(girlsPref) && girlsPref.toLowerCase() !== "not needed";

  if (outfitAudience === "girls") {
    if (!hasYouthPref || girlsPref.toLowerCase().startsWith("teens")) return false;
  } else if (outfitAudience === "teens") {
    if (!hasYouthPref && profileAudience === "ladies") return false;
    if (profileAudience === "girls" && !girlsPref.toLowerCase().startsWith("teens")) return false;
  } else if (outfitAudience === "ladies") {
    if (profileAudience === "girls") return false;
  }

  const targetLen = Number((profile.dressAbayaLength || "").match(/\d+/)?.[0] || 0);
  const texts = [
    ...(outfit.matchedPieces || []).map((p) => ({ raw: p, ctx: p })),
    ...(outfit.coverageVerification ? [{ raw: outfit.coverageVerification, ctx: "" }] : [])
  ];

  for (const { raw, ctx } of texts) {
    const str = String(raw || "");
    const lenRangeRe = /\b(50|52|54|56|58|60)\s*[-–—]\s*(50|52|54|56|58|60)\s*(?:"|in(?:ch(?:es)?)?|length)\b/gi;
    let stripped = str;
    for (const m of str.matchAll(lenRangeRe)) {
      if (targetLen) {
        const low = Math.min(Number(m[1]), Number(m[2]));
        const high = Math.max(Number(m[1]), Number(m[2]));
        if (targetLen < low || targetLen > high) return false;
      }
      stripped = stripped.replace(m[0], " ");
    }

    const singleLenRe = /(?:\blength\s*:?\s*(50|52|54|56|58|60)\b|\b(50|52|54|56|58|60)\s*(?:"|inches\b|inch\b|in\.?\b|\s*length\b))/gi;
    for (const m of stripped.matchAll(singleLenRe)) {
      const len = Number(m[1] || m[2]);
      if (targetLen && len && len !== targetLen) return false;
    }

    for (const m of str.matchAll(/\bgirls\s+(\d+(?:\s*[-–—]\s*\d+)?)\b/gi)) {
      if (!hasYouthPref || girlsPref.toLowerCase().startsWith("teens")) return false;
      if (!matchesYouthSize(m[0], girlsPref)) return false;
    }

    for (const m of str.matchAll(/\bteens\s+(XXS|XS|S|M|L|XL|XXL|\d+(?:\s*[-–—]\s*\d+)?)\b/gi)) {
      const token = m[1];
      let ok = false;
      if (girlsPref.toLowerCase().startsWith("teens")) {
        ok = matchesLadiesSize(token, girlsPref.replace(/^teens/i, "").trim());
      } else if (profileAudience === "teens") {
        ok = matchesLadiesSize(token, profile.topSize) || matchesLadiesSize(token, profile.bottomSize);
      } else if (profileAudience.includes("girls") && hasYouthPref) {
        ok = matchesYouthSize(token, girlsPref);
      }
      if (!ok) return false;
    }

    for (const pm of str.matchAll(/\(([^)]+)\)/g)) {
      const inner = pm[1];
      const lowerInner = inner.toLowerCase();
      if (lowerInner.includes("cm") || lowerInner.includes("one size") || lowerInner.includes("girls")) continue;
      const cleanedInner = inner.replace(/\bteens\s+(XXS|XS|S|M|L|XL|XXL|\d+(?:\s*[-–—]\s*\d+)?)\b/gi, " ");
      const clauseRe = /(?:^|[\s,/;])((?:Plus\s*)?(?:XXS|XS|S|M|L|XL|XXL|2XL|3XL|1X|2X|3X)(?:\s*[-–—]\s*(?:XXS|XS|S|M|L|XL|XXL|2XL|3XL|1X|2X|3X))?)(?:\s+(top|blouse|shirt|tunic|outerwear|coat|trench|cardigan|jacket|skirt|bottom|trouser|pants|dress|abaya|kaftan|co-ord|set))?(?=$|[\s,/;])/gi;
      for (const cm of cleanedInner.matchAll(clauseRe)) {
        const sizeExpr = cm[1].trim();
        if (!sizeExpr) continue;
        const roleHint = cm[2] || ctx;
        if (!evaluateLadiesSizeForHintJs(sizeExpr, roleHint)) return false;
      }
    }
  }

  for (const piece of outfit.matchedPieces || []) {
    const matchedItem = findMatchingInventoryItemForPiece(piece);
    if (matchedItem && !matchesItemSavedSizes(matchedItem, profile)) {
      return false;
    }
  }

  return true;
}

function matchesClosetFilter(outfit, filterChip, searchQuery, exactSizeOnly = false, profile = state.profile) {
  if (exactSizeOnly && !outfitMatchesExactSizes(outfit, profile)) return false;
  if (filterChip === "Favorites" && !outfit.favorite) return false;
  if (filterChip === "Ladies" && !(outfit.audience || "").toLowerCase().includes("ladies")) return false;
  if (filterChip === "Girls" && !(outfit.audience || "").toLowerCase().includes("girls")) return false;
  if (filterChip === "Teens" && !(outfit.audience || "").toLowerCase().includes("teens")) return false;

  const tokens = parseQueryTokens(searchQuery);
  if (tokens.length === 0) return true;

  const derivedLower = deriveStyleTags(outfit).map((t) => t.toLowerCase());
  const corpus = [
    outfit.title,
    outfit.audience,
    outfit.occasion,
    outfit.trendHighlight,
    outfit.coverageVerification,
    outfit.stylingNotes,
    (outfit.matchedPieces || []).join(" "),
    (outfit.boutiqueSources || []).join(" "),
    derivedLower.join(" ")
  ].join(" ").toLowerCase();

  return tokens.every((tok) => derivedLower.some((t) => t.includes(tok)) || corpus.includes(tok));
}

/* Closet Analytics Helper (Feeds Recharts PieChart & BarChart) */
const ANALYTICS_COLOR_RULES = [
  { name: "Rosewood", fill: "#6e3b49", keywords: ["rosewood", "burgundy", "plum", "wine", "berry"] },
  { name: "Silk Ivory", fill: "#e6dfd4", keywords: ["ivory", "cream", "pearl", "ecru", "off-white", "milk"] },
  { name: "Sage Olive", fill: "#4c6455", keywords: ["sage", "olive", "moss", "forest", "mint", "emerald"] },
  { name: "Warm Camel", fill: "#c29b6f", keywords: ["camel", "sand", "beige", "taupe", "oat", "khaki", "tan"] },
  { name: "Dusty Mauve", fill: "#b88a95", keywords: ["mauve", "dusty rose", "blush", "pink", "rose", "lilac"] },
  { name: "Chambray Blue", fill: "#6c87a3", keywords: ["chambray", "blue", "denim", "navy", "slate", "indigo", "sky"] },
  { name: "Espresso", fill: "#4a342e", keywords: ["espresso", "chocolate", "mocha", "cocoa", "walnut", "brown"] },
  { name: "Champagne Gold", fill: "#dec395", keywords: ["champagne", "gold", "brass", "shimmer", "amber"] }
];

function extractOutfitPaletteColors(outfit) {
  const colors = new Set();

  (outfit.matchedPieces || []).forEach((piece) => {
    const matched = findMatchingInventoryItemForPiece(piece);
    if (matched && matched.color) {
      const rule = ANALYTICS_COLOR_RULES.find((r) => r.name.toLowerCase() === matched.color.toLowerCase());
      colors.add(rule ? rule.name : matched.color);
    }
  });

  const corpus = [
    outfit.title,
    outfit.trendHighlight,
    outfit.stylingNotes,
    (outfit.matchedPieces || []).join(" ")
  ].join(" ").toLowerCase();

  ANALYTICS_COLOR_RULES.forEach((rule) => {
    if (rule.keywords.some((kw) => new RegExp(`\\b${kw.replace(/[.*+?^${}()|[\]\\]/g, "\\$&")}\\b`, "i").test(corpus))) {
      colors.add(rule.name);
    }
  });

  if (colors.size === 0) {
    colors.add("Warm Neutrals");
  }
  return Array.from(colors);
}

function getAnalyticsColorFill(colorName) {
  const rule = ANALYTICS_COLOR_RULES.find((r) => r.name.toLowerCase() === String(colorName || "").toLowerCase());
  return rule ? rule.fill : "#8c7a7e";
}

function analyzeClosetForCharts(outfits) {
  if (!outfits || outfits.length === 0) {
    return { colorDistribution: [], boutiqueBreakdown: [], topColor: null };
  }

  const colorCounts = new Map();
  outfits.forEach((outfit) => {
    extractOutfitPaletteColors(outfit).forEach((color) => {
      colorCounts.set(color, (colorCounts.get(color) || 0) + 1);
    });
  });

  const totalMentions = Array.from(colorCounts.values()).reduce((acc, v) => acc + v, 0) || 1;
  const colorDistribution = Array.from(colorCounts.entries())
    .sort((a, b) => (b[1] - a[1]) || a[0].localeCompare(b[0]))
    .slice(0, 6)
    .map(([name, value]) => ({
      name,
      value,
      percent: Math.round((value / totalMentions) * 100),
      fill: getAnalyticsColorFill(name)
    }));

  const boutiqueMap = new Map();
  outfits.forEach((outfit) => {
    const rawSources = (outfit.boutiqueSources || []).map((s) => String(s || "").trim()).filter(Boolean);
    const uniqueSources = rawSources.length > 0 ? Array.from(new Set(rawSources)) : ["Local Atelier"];
    uniqueSources.forEach((boutique) => {
      const prev = boutiqueMap.get(boutique) || { favorite: 0, other: 0 };
      if (outfit.favorite) {
        prev.favorite += 1;
      } else {
        prev.other += 1;
      }
      boutiqueMap.set(boutique, prev);
    });
  });

  const boutiqueBreakdown = Array.from(boutiqueMap.entries())
    .map(([boutique, counts]) => ({
      boutique,
      shortName: boutique.length > 18 ? `${boutique.slice(0, 16)}…` : boutique,
      favorite: counts.favorite,
      other: counts.other,
      total: counts.favorite + counts.other
    }))
    .sort((a, b) => (b.favorite - a.favorite) || (b.total - a.total) || a.boutique.localeCompare(b.boutique))
    .slice(0, 6);

  return {
    colorDistribution,
    boutiqueBreakdown,
    topColor: colorDistribution.length > 0 ? colorDistribution[0].name : null
  };
}

function renderClosetAnalytics(outfits) {
  const panel = document.getElementById("closet-analytics-panel");
  const summaryEl = document.getElementById("closet-analytics-summary");
  const toggleBtn = document.getElementById("closet-analytics-toggle-btn");
  const rootEl = document.getElementById("recharts-closet-root");
  if (!panel || !rootEl) return;

  if (!outfits || outfits.length === 0) {
    panel.classList.add("hidden");
    return;
  }
  panel.classList.remove("hidden");

  const analytics = analyzeClosetForCharts(outfits);
  if (summaryEl) {
    const parts = [`${outfits.length} look${outfits.length === 1 ? "" : "s"}`];
    if (analytics.topColor) parts.push(`Top color: ${analytics.topColor}`);
    if (analytics.boutiqueBreakdown.length > 0) {
      parts.push(`${analytics.boutiqueBreakdown.length} boutique${analytics.boutiqueBreakdown.length === 1 ? "" : "s"}`);
    }
    summaryEl.textContent = parts.join(" \u2022 ");
  }

  const expanded = Boolean(state.closetAnalyticsExpanded);
  if (toggleBtn) {
    toggleBtn.textContent = expanded ? "Hide Charts" : "Show Charts";
    toggleBtn.setAttribute("aria-expanded", expanded ? "true" : "false");
  }
  rootEl.classList.toggle("hidden", !expanded);
  if (!expanded) return;

  const React = window.React;
  const ReactDOM = window.ReactDOM;
  const Recharts = window.Recharts;
  if (!React || !ReactDOM || !Recharts) {
    rootEl.textContent = "Recharts is loading or unavailable offline.";
    return;
  }

  const h = React.createElement;
  const {
    ResponsiveContainer,
    PieChart,
    Pie,
    Cell,
    Tooltip,
    BarChart,
    Bar,
    XAxis,
    YAxis,
    CartesianGrid
  } = Recharts;

  const colorChartCard = h(
    "div",
    { className: "chart-card" },
    h(
      "div",
      { className: "chart-card-head" },
      h("h3", { className: "chart-card-title" }, "Color Distribution"),
      h(
        "span",
        { className: "small muted" },
        `${analytics.colorDistribution.length} palette tone${analytics.colorDistribution.length === 1 ? "" : "s"}`
      )
    ),
    analytics.colorDistribution.length === 0
      ? h("p", { className: "chart-empty-note" }, "Save looks to see color distribution.")
      : h(
          "div",
          { className: "chart-body-split" },
          h(
            "div",
            { className: "chart-donut-wrap" },
            h(
              ResponsiveContainer,
              { width: "100%", height: 170 },
              h(
                PieChart,
                null,
                h(
                  Pie,
                  {
                    data: analytics.colorDistribution,
                    dataKey: "value",
                    nameKey: "name",
                    cx: "50%",
                    cy: "50%",
                    innerRadius: 40,
                    outerRadius: 68,
                    paddingAngle: 3,
                    stroke: "#d5c2c5",
                    strokeWidth: 1
                  },
                  analytics.colorDistribution.map((entry) =>
                    h(Cell, { key: entry.name, fill: entry.fill })
                  )
                ),
                h(Tooltip, {
                  formatter: (value, name, props) => [`${value} look(s) (${props?.payload?.percent ?? 0}%)`, name],
                  contentStyle: {
                    borderRadius: "12px",
                    border: "1px solid #d5c2c5",
                    backgroundColor: "#ffffff",
                    fontSize: "12px"
                  }
                })
              )
            )
          ),
          h(
            "div",
            { className: "color-legend-list" },
            analytics.colorDistribution.map((entry) =>
              h(
                "div",
                { className: "color-legend-item", key: entry.name },
                h(
                  "span",
                  { className: "color-legend-label" },
                  h("span", { className: "color-legend-dot", style: { backgroundColor: entry.fill } }),
                  h("span", { className: "color-legend-name" }, entry.name)
                ),
                h("span", { className: "color-legend-pct" }, `${entry.percent}%`)
              )
            )
          )
        )
  );

  const boutiqueChartCard = h(
    "div",
    { className: "chart-card" },
    h(
      "div",
      { className: "chart-card-head" },
      h("h3", { className: "chart-card-title" }, "Favorite Boutique Breakdown"),
      h(
        "div",
        { className: "chart-legend-inline" },
        h(
          "span",
          { className: "chart-legend-pill" },
          h("span", { className: "chart-legend-swatch", style: { backgroundColor: "#6e3b49" } }),
          "Pinned"
        ),
        h(
          "span",
          { className: "chart-legend-pill" },
          h("span", { className: "chart-legend-swatch", style: { backgroundColor: "#4c6455" } }),
          "Saved"
        )
      )
    ),
    analytics.boutiqueBreakdown.length === 0
      ? h("p", { className: "chart-empty-note" }, "No boutique sources found yet.")
      : h(
          "div",
          { className: "chart-bar-wrap" },
          h(
            ResponsiveContainer,
            { width: "100%", height: 210 },
            h(
              BarChart,
              {
                data: analytics.boutiqueBreakdown,
                layout: "vertical",
                margin: { top: 4, right: 16, left: 6, bottom: 4 }
              },
              h(CartesianGrid, { strokeDasharray: "3 3", stroke: "#eadfe1", horizontal: false }),
              h(XAxis, {
                type: "number",
                allowDecimals: false,
                tick: { fontSize: 11, fill: "#59484b" },
                axisLine: { stroke: "#d5c2c5" }
              }),
              h(YAxis, {
                type: "category",
                dataKey: "shortName",
                width: 118,
                tick: { fontSize: 11, fill: "#1f1a1b" },
                axisLine: false,
                tickLine: false
              }),
              h(Tooltip, {
                labelFormatter: (_label, payload) => payload?.[0]?.payload?.boutique || _label,
                contentStyle: {
                  borderRadius: "12px",
                  border: "1px solid #d5c2c5",
                  backgroundColor: "#ffffff",
                  fontSize: "12px"
                }
              }),
              h(Bar, {
                dataKey: "favorite",
                name: "Pinned Favorites",
                stackId: "boutique",
                fill: "#6e3b49",
                radius: [4, 0, 0, 4],
                barSize: 18
              }),
              h(Bar, {
                dataKey: "other",
                name: "Other Saved",
                stackId: "boutique",
                fill: "#4c6455",
                radius: [0, 4, 4, 0],
                barSize: 18
              })
            )
          )
        )
  );

  const tree = h("div", { className: "recharts-closet-grid" }, colorChartCard, boutiqueChartCard);
  if (!rechartsClosetRoot && typeof ReactDOM.createRoot === "function") {
    rechartsClosetRoot = ReactDOM.createRoot(rootEl);
  }
  if (rechartsClosetRoot) {
    rechartsClosetRoot.render(tree);
  } else if (typeof ReactDOM.render === "function") {
    ReactDOM.render(tree, rootEl);
  }
}

/* Pricing, Fabric Comfort Guide & Wardrobe Planner Helpers */
function loadPlanner() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.planner);
    if (!raw) return structuredCloneFallback(DEFAULT_PLANNER_STATE);
    const parsed = JSON.parse(raw);
    const cap = Number(parsed?.budgetCapUsd);
    const capsule = parsed?.capsule || {};
    return {
      budgetCapUsd: Number.isFinite(cap) && cap >= 10 ? cap : 350,
      appliedPromoCode: normalizePromoCodeJs(parsed?.appliedPromoCode || ""),
      shoppingList: Array.isArray(parsed?.shoppingList) ? parsed.shoppingList : [],
      capsule: {
        tripName: typeof capsule.tripName === "string" && capsule.tripName.trim() ? capsule.tripName.trim() : "Weekend Getaway",
        daysCount: Math.min(30, Math.max(1, Number(capsule.daysCount) || 3)),
        climate: typeof capsule.climate === "string" && capsule.climate.trim() ? capsule.climate.trim() : "Mild / All-Season",
        includedOutfitIds: Array.isArray(capsule.includedOutfitIds) ? capsule.includedOutfitIds : [],
        customItems: Array.isArray(capsule.customItems) ? capsule.customItems : [],
        packedItemKeys: Array.isArray(capsule.packedItemKeys) ? capsule.packedItemKeys : []
      }
    };
  } catch {
    return structuredCloneFallback(DEFAULT_PLANNER_STATE);
  }
}

function structuredCloneFallback(obj) {
  return JSON.parse(JSON.stringify(obj));
}

function savePlannerToStorage(planner) {
  try {
    localStorage.setItem(STORAGE_KEYS.planner, JSON.stringify(planner));
  } catch {
    // ignore storage quota errors
  }
}

function formatUsd(amount) {
  const meta = getCurrencyMeta(state.currency);
  const raw = Number.isFinite(Number(amount)) ? Number(amount) : 0;
  const converted = raw * meta.rate;
  const isNegative = converted < -0.005;
  const absVal = Math.abs(converted);
  const hasFraction = Math.abs(absVal - Math.round(absVal)) >= 0.005 && absVal < 100;
  const formatted = hasFraction
    ? absVal.toFixed(2)
    : Math.round(absVal).toLocaleString("en-US");
  return isNegative ? `-${meta.symbol}${formatted}` : `${meta.symbol}${formatted}`;
}

function inferPieceCategoryJs(pieceText) {
  const lower = String(pieceText || "").toLowerCase();
  if (/(hijab|shawl|scarf|wrap|headscarf|undercap|khimar|brooch|bag|tote|belt|shoe|loafer|flat|sandal|sneaker|boot)/.test(lower)) {
    return "Headwear & Accessory";
  }
  if (/(abaya|maxi dress|midi dress|dress|kaftan|gown|jumpsuit|sundress)/.test(lower)) {
    return "Dress & Abaya";
  }
  if (/(trench|coat|blazer|cardigan|jacket|kimono|duster|vest|outerwear|cape)/.test(lower)) {
    return "Outerwear";
  }
  if (/(co-ord|coord|two-piece|2-piece|matching set|\bset\b)/.test(lower)) {
    return "Set & Co-ord";
  }
  if (/(skirt|trouser|pant|culotte|palazzo|jean|denim|slack)/.test(lower)) {
    return "Bottom";
  }
  if (/(blouse|shirt|tunic|top|knit|sweater|pullover|tee|shell|camisole|slip)/.test(lower)) {
    return "Top";
  }
  return "General";
}

function estimateFallbackPriceUsdJs(category, pieceText = "") {
  const lower = String(pieceText || "").toLowerCase();
  if (/(shoe|loafer|boot|flat|sandal)/.test(lower)) return 74;
  if (/(bag|tote|crossbody)/.test(lower)) return 64;
  if (/(silk|velvet|cashmere)/.test(lower)) {
    if (category === "Dress & Abaya") return 158;
    if (category === "Outerwear") return 142;
    if (category === "Top") return 86;
    if (category === "Headwear & Accessory") return 42;
    return 98;
  }
  const map = {
    "Dress & Abaya": 125,
    Outerwear: 110,
    "Set & Co-ord": 88,
    Bottom: 68,
    Top: 58,
    "Headwear & Accessory": 28
  };
  return map[category] || 62;
}

function resolveFabricComfortGuideJs(text, season = "", profile = state.profile) {
  const lower = `${text || ""} ${season || ""}`.toLowerCase();
  const sleeveNote = profile?.sleeveRule ? ` (${profile.sleeveRule})` : "";
  const neckNote = profile?.necklineRule ? ` (${profile.necklineRule})` : "";

  let base;
  if (/(chiffon|georgette|organza|tulle|voile)/.test(lower)) {
    base = {
      fabricFamily: "Chiffon / Georgette",
      opacityLevel: "Semi-Sheer \u2014 Layer Slip",
      opacityScore: 1,
      layeringAdvice: `Pair with a breathable full-length cotton or bamboo slip plus an opaque under-top to keep coverage seamless${neckNote}.`,
      climateTip: "Airy and featherlight in warm weather; add a matte blazer or trench indoors.",
      careNote: "Hand wash cold or delicate bag; steam upright to keep drape crisp."
    };
  } else if (/(linen|chambray)/.test(lower)) {
    base = {
      fabricFamily: "Breathable Linen",
      opacityLevel: "Opaque (Light Weave)",
      opacityScore: 2,
      layeringAdvice: `Darker dyes are opaque; for ivory or cream linen, wear a nude seamless under-layer or camisole${sleeveNote}.`,
      climateTip: "Top airflow for sunlit spring and humid summer days; softens beautifully with wear.",
      careNote: "Wash cool on gentle cycle and hang dry slightly damp to reduce creases."
    };
  } else if (/(satin|silk|charmeuse)/.test(lower)) {
    base = {
      fabricFamily: "Silk / Satin Drape",
      opacityLevel: "Opaque (Fluid Drape)",
      opacityScore: 2,
      layeringAdvice: "Wear a smooth matte base shell beneath open collars and choose a relaxed cut so satin glides rather than clings.",
      climateTip: "Naturally temperature-balancing for evening events, formal dinners, and AC venues.",
      careNote: "Dry clean or cold hand wash with mild soap; steam from the reverse side."
    };
  } else if (/(wool|tweed|knit|ribbed|cashmere|fleece|corduroy|twill)/.test(lower)) {
    base = {
      fabricFamily: "Structured Knit / Wool",
      opacityLevel: "Fully Opaque",
      opacityScore: 3,
      layeringAdvice: "Thick weave provides reliable coverage on its own; add a thin cotton mock-neck beneath V-knits or open trenches.",
      climateTip: "Ideal insulation for crisp autumn commutes and cool winter layering.",
      careNote: "Air out between wears; fold knits flat instead of hanging to preserve shoulders."
    };
  } else if (/(denim|canvas|gabardine|trench)/.test(lower)) {
    base = {
      fabricFamily: "Cotton Twill / Denim",
      opacityLevel: "Fully Opaque",
      opacityScore: 3,
      layeringAdvice: "Zero sheer risk \u2014 use as your structured outer or bottom anchor over lighter blouses or modal tees.",
      climateTip: "Wind-resistant across shoulder seasons; pair with breathable inner layers.",
      careNote: "Wash inside out in cold water to preserve deep dyes and crisp structure."
    };
  } else if (/(crepe|nidha|medina|ponte|scuba)/.test(lower)) {
    base = {
      fabricFamily: "Medina Crepe / Nidha",
      opacityLevel: "Fully Opaque",
      opacityScore: 3,
      layeringAdvice: "Naturally matte and non-clingy; minimal under-layering needed for everyday modest wear.",
      climateTip: "All-season hero weave \u2014 wrinkle-resistant for workdays and suitcase travel.",
      careNote: "Machine wash cold delicate and hang on padded hangers; rarely needs ironing."
    };
  } else if (/(modal|jersey|viscose|rayon|bamboo)/.test(lower)) {
    base = {
      fabricFamily: "Modal / Soft Jersey",
      opacityLevel: "Opaque (Drape Layer)",
      opacityScore: 2,
      layeringAdvice: "Great breathable base or hijab; choose a slightly relaxed fit over light undergarments to prevent static cling.",
      climateTip: "Ultra-soft and moisture-wicking for full-day comfort and travel.",
      careNote: "Wash cold without fabric softener; lay flat or line dry in shade."
    };
  } else {
    base = {
      fabricFamily: "Cotton / Poplin Blend",
      opacityLevel: "Opaque (Everyday)",
      opacityScore: 3,
      layeringAdvice: `Crisp everyday coverage \u2014 add a cropped cardigan, vest, or longline topper if adjusting sleeve or neck coverage${sleeveNote}.`,
      climateTip: "Versatile year-round comfort; breathes well indoors and layers easily outdoors.",
      careNote: "Cold gentle wash and low tumble or hang dry to keep seams sharp."
    };
  }

  const lowerSeason = String(season || "").toLowerCase();
  if (/(winter|autumn)/.test(lowerSeason)) {
    base.climateTip += " Layer tip: keep a thermal cotton tee ready underneath for crisp air.";
  } else if (/(summer|warm)/.test(lowerSeason)) {
    base.climateTip += " Layer tip: choose breathable natural fibers for base layers.";
  }
  return base;
}

function estimateOutfitPriceBreakdownJs(outfit, season = "") {
  const rawPieces = Array.isArray(outfit?.matchedPieces) ? outfit.matchedPieces : [];
  const boutiqueSources = Array.isArray(outfit?.boutiqueSources) ? outfit.boutiqueSources : [];
  const pricedPieces = rawPieces.map((rawPiece, idx) => {
    const matched = findMatchingInventoryItemForPiece(rawPiece);
    const cleanLabel = String(rawPiece || "").replace(/\([^)]*\)/g, " ").replace(/\s+/g, " ").trim() || String(rawPiece || "");
    const category = matched?.category || inferPieceCategoryJs(cleanLabel);
    const isOwnedOrCloset = Boolean(matched && Number(matched.priceUsd) <= 0);
    const priceUsd = matched ? Math.max(0, Number(matched.priceUsd) || 0) : estimateFallbackPriceUsdJs(category, cleanLabel);
    const boutiqueName = matched?.boutiqueName || boutiqueSources[idx % Math.max(1, boutiqueSources.length)] || "Local Atelier";
    const comfortGuide = resolveFabricComfortGuideJs(
      [cleanLabel, matched?.name, matched?.coverageSummary, matched?.trendTag].filter(Boolean).join(" "),
      season || outfit?.occasion || ""
    );
    return {
      pieceLabel: rawPiece,
      matchedItem: matched,
      displayName: matched?.name || cleanLabel,
      priceUsd,
      isEstimatedPrice: !matched,
      isOwnedOrCloset,
      boutiqueName,
      inStock: matched ? matched.inStock !== false : true,
      sizeRange: matched?.sizeRange || "",
      category,
      comfortGuide
    };
  });

  const totalUsd = pricedPieces.reduce((sum, p) => sum + p.priceUsd, 0);
  const hasEstimatedPrices = pricedPieces.some((p) => p.isEstimatedPrice);
  const lowestOpacity = pricedPieces.reduce((acc, p) => (
    !acc || p.comfortGuide.opacityScore < acc.opacityScore ? p.comfortGuide : acc
  ), null);
  const comfortGuide = lowestOpacity && lowestOpacity.opacityScore === 1
    ? lowestOpacity
    : resolveFabricComfortGuideJs(
        [...rawPieces, outfit?.coverageVerification || "", outfit?.stylingNotes || ""].join(" "),
        season || outfit?.occasion || ""
      );

  const primaryBoutiques = Array.from(new Set(pricedPieces.map((p) => p.boutiqueName).filter(Boolean)));
  return {
    pieces: pricedPieces,
    totalUsd,
    hasEstimatedPrices,
    primaryBoutiques: primaryBoutiques.length > 0 ? primaryBoutiques : boutiqueSources,
    comfortGuide
  };
}

function buildPackingListJs(capsule, savedOutfits) {
  const includedSet = new Set(capsule?.includedOutfitIds || []);
  const selected = (savedOutfits || []).filter((o) => includedSet.has(o.id));
  const grouped = new Map();

  selected.forEach((outfit) => {
    (outfit.matchedPieces || []).forEach((raw) => {
      const clean = String(raw || "").replace(/\([^)]*\)/g, " ").replace(/\s+/g, " ").trim() || String(raw || "").trim();
      if (!clean) return;
      const key = `piece:${clean.toLowerCase()}`;
      if (!grouped.has(key)) grouped.set(key, { label: clean, sources: [] });
      const entry = grouped.get(key);
      if (!entry.sources.includes(outfit.title)) entry.sources.push(outfit.title);
    });
  });

  const packedSet = new Set(capsule?.packedItemKeys || []);
  const entries = [];
  grouped.forEach((val, key) => {
    entries.push({
      key,
      label: val.label,
      category: inferPieceCategoryJs(val.label),
      qtyHint: val.sources.length > 1 ? `Wear \u00D7${val.sources.length}` : "1 pc",
      sourceOutfits: val.sources,
      isCustom: false,
      packed: packedSet.has(key)
    });
  });

  (capsule?.customItems || []).forEach((item) => {
    const clean = String(item || "").trim();
    if (!clean) return;
    const key = `custom:${clean.toLowerCase()}`;
    entries.push({
      key,
      label: clean,
      category: inferPieceCategoryJs(clean),
      qtyHint: "Custom",
      sourceOutfits: [],
      isCustom: true,
      packed: packedSet.has(key)
    });
  });

  if (entries.length > 0 && !entries.some((e) => e.label.toLowerCase().includes("slip"))) {
    const slipCount = Math.max(1, Math.floor((Number(capsule?.daysCount) || 3) / 2));
    entries.push(
      {
        key: "essential:layering_slip",
        label: "Slip / layering tee",
        category: "Travel Essential",
        qtyHint: `${slipCount} pc${slipCount === 1 ? "" : "s"}`,
        sourceOutfits: [],
        isCustom: false,
        packed: packedSet.has("essential:layering_slip")
      },
      {
        key: "essential:hijab_kit",
        label: "Hijab pins & undercap",
        category: "Travel Essential",
        qtyHint: "Kit",
        sourceOutfits: [],
        isCustom: false,
        packed: packedSet.has("essential:hijab_kit")
      }
    );
  }

  return entries.sort((a, b) => Number(a.packed) - Number(b.packed) || a.label.localeCompare(b.label));
}

/* Safe DOM Helpers */
function el(tag, className, text) {
  const node = document.createElement(tag);
  if (className) node.className = className;
  if (text !== undefined && text !== null) node.textContent = text;
  return node;
}

function showToast(message) {
  const toast = document.getElementById("toast-banner");
  if (!toast) return;
  toast.textContent = message;
  toast.classList.remove("hidden");
  clearTimeout(toastTimer);
  toastTimer = setTimeout(() => toast.classList.add("hidden"), 2800);
}

function normalizeTitleKey(title) {
  return String(title || "").trim().slice(0, 120);
}

function isOutfitSaved(title) {
  const key = normalizeTitleKey(title);
  return state.closet.some((o) => normalizeTitleKey(o.title) === key);
}

function toggleSaveOutfit(outfit) {
  const key = normalizeTitleKey(outfit.title);
  const existing = state.closet.find((o) => normalizeTitleKey(o.title) === key);
  if (existing) {
    state.closet = state.closet.filter((o) => o.id !== existing.id);
    showToast(`Removed "${outfit.title}" from My Closet.`);
  } else {
    const newEntry = {
      id: `saved-${Date.now()}-${Math.random().toString(36).slice(2, 6)}`,
      title: outfit.title,
      audience: outfit.audience || "Ladies",
      occasion: outfit.occasion || "Curated Look",
      trendHighlight: outfit.trendHighlight || "",
      coverageVerification: outfit.coverageVerification || "",
      stylingNotes: outfit.stylingNotes || "",
      matchedPieces: Array.isArray(outfit.matchedPieces) ? [...outfit.matchedPieces] : [],
      boutiqueSources: Array.isArray(outfit.boutiqueSources) ? [...outfit.boutiqueSources] : ["Local Atelier"],
      favorite: false
    };
    state.closet = [newEntry, ...state.closet];
    showToast(`Saved "${outfit.title}" to My Closet.`);
  }
  saveClosetToStorage(state.closet);
  renderAll();
}

function shareOutfit(outfit) {
  const params = new URLSearchParams({
    title: outfit.title || "",
    audience: outfit.audience || "Ladies",
    occasion: outfit.occasion || "Curated Look",
    coverage: outfit.coverageVerification || "",
    notes: outfit.stylingNotes || "",
    pieces: (outfit.matchedPieces || []).join("|")
  });
  const shareUrl = `${window.location.origin}${window.location.pathname}?${params.toString()}`;
  if (navigator.share) {
    navigator.share({
      title: `Modest Tailor — ${outfit.title}`,
      text: `${outfit.title} (${outfit.audience})`,
      url: shareUrl
    }).catch(() => {});
    return;
  }
  if (navigator.clipboard && navigator.clipboard.writeText) {
    navigator.clipboard.writeText(shareUrl)
      .then(() => showToast("Copied shareable Modest Look link."))
      .catch(() => showToast("Share link ready in your browser URL."));
  } else {
    showToast("Share link ready.");
  }
}

function feedbackKey(dateKey, title) {
  return `${dateKey}|${normalizeTitleKey(title)}`;
}

function submitDailyFeedback(outfit, vote, dateKey) {
  const key = feedbackKey(dateKey, outfit.title);
  const current = state.feedback[key];
  if (current && current.vote === vote) {
    delete state.feedback[key];
    showToast(`Cleared rating for "${outfit.title}".`);
  } else {
    state.feedback[key] = {
      outfitTitle: outfit.title,
      audience: outfit.audience,
      trendHighlight: outfit.trendHighlight,
      vote,
      dateKey
    };
    showToast(
      vote === "UP"
        ? "Saved Thumbs Up! Future curations will prioritize styles like this."
        : "Saved Thumbs Down! Future curations will steer in another direction."
    );
  }
  saveFeedbackToStorage(state.feedback);
  renderDailyEdit();
}

const DESIGN_ARTWORK_CATALOG = [
  {
    src: "/assets/design-camel-wool-coat.jpg",
    isStarterSample: false,
    audienceTags: ["ladies", "teens"],
    primaryKeywords: ["camel", "warm camel", "wool", "overcoat", "wool coat", "tailored coat", "turtleneck", "tailored", "tan", "oat", "sand", "autumn", "crisp autumn"],
    secondaryKeywords: ["work", "studio", "office", "trousers", "wide-leg", "layer"]
  },
  {
    src: "/assets/design-monochrome-ivory.jpg",
    isStarterSample: false,
    audienceTags: ["ladies", "teens"],
    primaryKeywords: ["monochrome", "ivory", "silk ivory", "cream", "ecru", "off-white", "white", "linen", "palazzo", "quiet luxury", "minimalist", "co-ord", "tunic"],
    secondaryKeywords: ["summer", "sunlit", "spring", "breezy", "relaxed", "modal"]
  },
  {
    src: "/assets/design-dusty-mauve-pleats.jpg",
    isStarterSample: false,
    audienceTags: ["ladies", "teens"],
    primaryKeywords: ["mauve", "dusty mauve", "dusty rose", "blush", "lilac", "plum", "pink", "accordion", "bishop", "chiffon", "romantic", "flowy"],
    secondaryKeywords: ["pleated", "satin", "skirt", "blouse", "brunch", "tea", "spring"]
  },
  {
    src: "/assets/design-champagne-kaftan.jpg",
    isStarterSample: false,
    audienceTags: ["ladies"],
    primaryKeywords: ["champagne", "gold", "pearl", "kaftan", "festive", "celebration", "eid", "wedding", "gala", "ceremony", "embroidered", "shimmer", "evening"],
    secondaryKeywords: ["silk", "occasion", "draped", "formal", "party"]
  },
  {
    src: "/assets/design-winter-knit-coat.jpg",
    isStarterSample: false,
    audienceTags: ["ladies", "teens"],
    primaryKeywords: ["winter", "knit", "cable-knit", "chunky", "cashmere", "cozy", "taupe", "oatmeal", "ribbed", "sweater", "cardigan", "column", "cold"],
    secondaryKeywords: ["warm", "layered", "espresso", "cream", "wool"]
  },
  {
    src: "/assets/design-girls-pastel-spring.jpg",
    isStarterSample: false,
    audienceTags: ["girls", "teens"],
    primaryKeywords: ["girl", "girls", "pastel", "floral", "flower", "tiered", "ruffle", "blush", "spring", "sunday", "cotton", "playful", "youth", "daughter"],
    secondaryKeywords: ["sage", "maxi", "dress", "garden", "brunch", "long-sleeve"]
  },
  {
    src: "/assets/design-girls-winter-camel.jpg",
    isStarterSample: false,
    audienceTags: ["girls", "teens"],
    primaryKeywords: ["girls", "girl", "plaid", "tartan", "winter skirt", "skirt set", "2-piece", "two-piece", "cable-knit", "camel", "wool-blend", "cozy winter"],
    secondaryKeywords: ["winter", "sweater", "pleated", "maxi skirt", "warm", "school", "autumn"]
  },
  {
    src: "/assets/design-girls-winter-mauve.jpg",
    isStarterSample: false,
    audienceTags: ["girls", "teens"],
    primaryKeywords: ["girls", "girl", "corduroy", "berry", "dusty mauve", "ribbed knit", "winter skirt", "skirt set", "2-piece", "two-piece", "tiered"],
    secondaryKeywords: ["winter", "rosewood", "mauve", "cozy", "pullover", "maxi skirt", "warm"]
  },
  {
    src: "/assets/design-sage-velvet-abaya.jpg",
    isStarterSample: false,
    audienceTags: ["ladies", "teens"],
    primaryKeywords: ["velvet-cuff", "velvet abaya", "closed abaya", "sage olive abaya", "sage abaya", "olive abaya", "winter abaya", "crepe abaya"],
    secondaryKeywords: ["abaya", "sage", "olive", "velvet", "winter", "modest", "crepe", "eid"]
  },
  {
    src: "/assets/design-pearl-bisht-abaya.jpg",
    isStarterSample: false,
    audienceTags: ["ladies"],
    primaryKeywords: ["bisht", "pearl-cuff", "pearl abaya", "beaded abaya", "taupe-espresso", "evening abaya", "occasion abaya", "open bisht"],
    secondaryKeywords: ["abaya", "pearl", "champagne", "taupe", "espresso", "wedding", "eid", "festive"]
  },
  {
    src: "/assets/design-mauve-pleated-set.png",
    isStarterSample: false,
    audienceTags: ["ladies", "teens"],
    primaryKeywords: ["dusty mauve satin", "bishop blouse", "pleated maxi set", "accordion-pleated", "mauve set", "mauve satin"],
    secondaryKeywords: ["mauve", "rosewood", "pleated", "satin", "blouse", "skirt", "hijab", "studio"]
  },
  {
    src: "/assets/design-rosewood-satin.jpg",
    isStarterSample: true,
    audienceTags: ["ladies"],
    primaryKeywords: ["rosewood", "mock-neck", "burgundy", "wine", "atelier noor"],
    secondaryKeywords: ["satin", "pleated", "blouse", "skirt", "studio"]
  },
  {
    src: "/assets/design-sage-trench.jpg",
    isStarterSample: true,
    audienceTags: ["ladies"],
    primaryKeywords: ["sage trench", "sage belted", "olive & loom", "utility", "duster", "storm cuff", "olive", "khaki"],
    secondaryKeywords: ["trench", "sage", "linen", "everyday"]
  },
  {
    src: "/assets/design-espresso-abaya.jpg",
    isStarterSample: true,
    audienceTags: ["ladies"],
    primaryKeywords: ["espresso satin-trimmed", "open abaya", "dar al-harir", "kimono", "abaya", "crepe"],
    secondaryKeywords: ["espresso", "evening", "festive", "celebration"]
  },
  {
    src: "/assets/design-girls-garden.jpg",
    isStarterSample: true,
    audienceTags: ["girls"],
    primaryKeywords: ["peter-pan", "cottagecore", "pointelle", "little cedar", "chambray tiered"],
    secondaryKeywords: ["girls", "garden", "cardigan", "chambray", "brunch"]
  },
  {
    src: "/assets/design-teens-denim.jpg",
    isStarterSample: true,
    audienceTags: ["teens", "ladies"],
    primaryKeywords: ["teen", "teens", "denim", "campus", "school", "wide-leg co-ord"],
    secondaryKeywords: ["chambray", "tunic", "relaxed"]
  }
];

function resolveOutfitDesignImage(outfit, options = {}) {
  const {
    customNote = "",
    excludedSrcs = new Set(),
    preferBespokeNonSample = Boolean(customNote && String(customNote).trim())
  } = options;

  const noteLower = String(customNote || "").toLowerCase().trim();
  const outfitCorpus = [
    outfit?.title || "",
    outfit?.audience || "",
    outfit?.occasion || "",
    outfit?.trendHighlight || "",
    outfit?.stylingNotes || "",
    (outfit?.matchedPieces || []).join(" ")
  ].join(" ").toLowerCase();
  const combinedCorpus = `${noteLower} ${outfitCorpus}`.trim();
  const audienceLower = String(outfit?.audience || "").toLowerCase();

  const pool = DESIGN_ARTWORK_CATALOG.filter((item) => !excludedSrcs.has(item.src));
  const candidates = pool.length > 0 ? pool : DESIGN_ARTWORK_CATALOG;

  let best = candidates[0];
  let bestScore = -Infinity;

  candidates.forEach((tpl) => {
    let score = 0;

    if (noteLower) {
      tpl.primaryKeywords.forEach((kw) => {
        if (noteLower.includes(kw)) score += 9;
      });
      tpl.secondaryKeywords.forEach((kw) => {
        if (noteLower.includes(kw)) score += 4;
      });
    }

    tpl.primaryKeywords.forEach((kw) => {
      if (outfitCorpus.includes(kw)) score += 6;
    });
    tpl.secondaryKeywords.forEach((kw) => {
      if (outfitCorpus.includes(kw)) score += 3;
    });

    const matchesAud = tpl.audienceTags.some((tag) => audienceLower.includes(tag));
    if (matchesAud) {
      score += 6;
    } else if (audienceLower.includes("girls") && !tpl.audienceTags.includes("girls")) {
      score -= 10;
    } else if (audienceLower.includes("ladies") && tpl.audienceTags.length === 1 && tpl.audienceTags[0] === "girls") {
      score -= 8;
    }

    const explicitSampleMention = tpl.isStarterSample && tpl.primaryKeywords.some((kw) => combinedCorpus.includes(kw));
    if (preferBespokeNonSample && !tpl.isStarterSample) {
      score += 5;
    } else if (explicitSampleMention) {
      score += 4;
    }

    if (score > bestScore) {
      bestScore = score;
      best = tpl;
    }
  });

  return best.src;
}

function resolveOutfitDesignImagesForList(outfits, customNote = "", preferBespokeNonSample = true) {
  const used = new Set();
  return (outfits || []).map((outfit) => {
    const src = resolveOutfitDesignImage(outfit, {
      customNote,
      excludedSrcs: used,
      preferBespokeNonSample
    });
    used.add(src);
    return src;
  });
}

function resolveInventoryItemImage(item) {
  const nameLower = String(item?.name || "").toLowerCase().trim();
  if (nameLower.includes("rosewood") && (nameLower.includes("skirt") || nameLower.includes("satin"))) {
    return "/assets/design-rosewood-satin.jpg";
  }
  if (nameLower.includes("silk ivory") && nameLower.includes("blouse")) {
    return "/assets/design-monochrome-ivory.jpg";
  }
  if (nameLower.includes("sage") && nameLower.includes("trench")) {
    return "/assets/design-sage-trench.jpg";
  }
  if (nameLower.includes("champagne") && (nameLower.includes("hijab") || nameLower.includes("shawl"))) {
    return "/assets/design-champagne-kaftan.jpg";
  }
  if (nameLower.includes("chambray") && nameLower.includes("peter-pan")) {
    return "/assets/design-girls-garden.jpg";
  }
  if (nameLower.includes("girls") && (nameLower.includes("cardigan") || nameLower.includes("pointelle"))) {
    return "/assets/design-girls-pastel-spring.jpg";
  }
  if (nameLower.includes("teens") && nameLower.includes("denim")) {
    return "/assets/design-teens-denim.jpg";
  }
  if (nameLower.includes("espresso") && nameLower.includes("abaya") && !nameLower.includes("bisht") && !nameLower.includes("pearl")) {
    return "/assets/design-espresso-abaya.jpg";
  }
  if (nameLower.includes("girls") && nameLower.includes("plaid")) {
    return "/assets/design-girls-winter-camel.jpg";
  }
  if (nameLower.includes("girls") && nameLower.includes("corduroy")) {
    return "/assets/design-girls-winter-mauve.jpg";
  }
  if (nameLower.includes("sage olive") && nameLower.includes("abaya")) {
    return "/assets/design-sage-velvet-abaya.jpg";
  }
  if (nameLower.includes("bisht") && nameLower.includes("abaya")) {
    return "/assets/design-pearl-bisht-abaya.jpg";
  }
  if (nameLower.includes("dusty mauve") && nameLower.includes("bishop")) {
    return "/assets/design-mauve-pleated-set.png";
  }

  return resolveOutfitDesignImage(
    {
      title: item?.name || "",
      audience: item?.audience || "Ladies",
      occasion: item?.category || "",
      trendHighlight: item?.trendTag || "",
      stylingNotes: item?.coverageSummary || "",
      matchedPieces: [item?.category || "", item?.color || "", item?.boutiqueName || ""].filter(Boolean)
    },
    { preferBespokeNonSample: false }
  );
}

/* Reusable Curated Outfit Card Builder */
function buildOutfitCardElement(outfit, options = {}) {
  const { index = 0, total = 1, showFeedback = false, dateKey = "", imageSrc = "" } = options;
  const card = el("article", "outfit-card");

  const mediaWrap = el("div", "outfit-design-media");
  const img = el("img", "outfit-design-img");
  img.src = imageSrc || resolveOutfitDesignImage(outfit);
  img.alt = `${outfit.title || "Curated modest outfit"} design preview`;
  img.loading = "lazy";

  const scrim = el("div", "outfit-design-scrim");
  const head = el("div", "outfit-card-head");
  const audienceLabel = outfit.occasion
    ? `${outfit.audience || "Ladies"} \u2022 ${outfit.occasion}`
    : (outfit.audience || "Ladies");
  head.append(
    el("span", "pill pill-sage", audienceLabel),
    el("span", "pill pill-brass", `Look 0${index + 1}${total > 1 ? ` / 0${total}` : ""}`)
  );
  mediaWrap.append(img, scrim, head);
  const priceBreakdown = estimateOutfitPriceBreakdownJs(outfit, state.selectedSeason);
  const priceBadgeText = `${priceBreakdown.hasEstimatedPrices ? "~" : ""}${formatUsd(priceBreakdown.totalUsd)} est.`;
  mediaWrap.append(el("span", "outfit-price-badge", priceBadgeText));
  card.append(mediaWrap);

  const titleEl = el("h3", "serif-title outfit-title", outfit.title);
  card.append(titleEl);

  const cov = el("div", "coverage-pill", outfit.coverageVerification);
  card.append(cov);

  if (outfit.matchedPieces && outfit.matchedPieces.length > 0) {
    const piecesRow = el("div", "tag-row");
    outfit.matchedPieces.forEach((p) => piecesRow.append(el("span", "tag-chip", p)));
    card.append(piecesRow);
  }

  if (outfit.boutiqueSources && outfit.boutiqueSources.length > 0) {
    card.append(el("div", "boutique-source", `Boutiques: ${outfit.boutiqueSources.join(" \u2022 ")}`));
  }

  card.append(el("p", "outfit-notes", outfit.stylingNotes));

  if (showFeedback) {
    const key = feedbackKey(dateKey, outfit.title);
    const currentVote = state.feedback[key]?.vote || null;

    const fbRow = el("div", "feedback-row");
    const hintText = currentVote === "UP"
      ? "Liked \u2022 Guiding future edits"
      : currentVote === "DOWN"
        ? "Noted \u2022 Will adjust direction"
        : "Rate this daily look";
    const hintClass = currentVote === "UP"
      ? "feedback-hint liked"
      : currentVote === "DOWN"
        ? "feedback-hint disliked"
        : "feedback-hint";
    fbRow.append(el("span", hintClass, hintText));

    const btns = el("div", "feedback-btns");
    const upBtn = el("button", `thumb-btn ${currentVote === "UP" ? "active-up" : ""}`, "\uD83D\uDC4D");
    upBtn.type = "button";
    upBtn.setAttribute("aria-label", `Thumbs up for ${outfit.title}`);
    upBtn.addEventListener("click", () => submitDailyFeedback(outfit, "UP", dateKey));

    const downBtn = el("button", `thumb-btn ${currentVote === "DOWN" ? "active-down" : ""}`, "\uD83D\uDC4E");
    downBtn.type = "button";
    downBtn.setAttribute("aria-label", `Thumbs down for ${outfit.title}`);
    downBtn.addEventListener("click", () => submitDailyFeedback(outfit, "DOWN", dateKey));

    btns.append(upBtn, downBtn);
    fbRow.append(btns);
    card.append(fbRow);
  }

  const saved = isOutfitSaved(outfit.title);
  const actionsRow = el("div", "outfit-actions-row");

  const saveBtn = el(
    "button",
    `btn btn-sm ${saved ? "btn-tonal" : "btn-outline"}`,
    saved ? "\u2713 Saved in Closet" : "+ Save to Closet"
  );
  saveBtn.type = "button";
  saveBtn.addEventListener("click", () => toggleSaveOutfit(outfit));

  const detailsBtn = el("button", "btn btn-sm btn-outline", "Details");
  detailsBtn.type = "button";
  detailsBtn.addEventListener("click", () => openRichOutfitDetailModal(outfit, { isSavedCloset: false, imageSrc: img.src }));

  const shareBtn = el("button", "btn btn-sm btn-outline", "Share");
  shareBtn.type = "button";
  shareBtn.addEventListener("click", () => shareOutfit(outfit));

  actionsRow.append(saveBtn, detailsBtn, shareBtn);
  card.append(actionsRow);

  if (saved) {
    const viewRow = el("div", "view-closet-link-row");
    const viewBtn = el("button", "text-link-btn", "View in My Closet \u2192");
    viewBtn.type = "button";
    viewBtn.addEventListener("click", () => switchView("closet"));
    viewRow.append(viewBtn);
    card.append(viewRow);
  }

  return card;
}

/* Renderers */
function switchView(viewName) {
  state.activeView = viewName;
  const studioEl = document.getElementById("view-studio");
  const inventoryEl = document.getElementById("view-inventory");
  const closetEl = document.getElementById("view-closet");
  const plannerEl = document.getElementById("view-planner");
  const tabStudio = document.getElementById("nav-tab-studio");
  const tabInventory = document.getElementById("nav-tab-inventory");
  const tabCloset = document.getElementById("nav-tab-closet");
  const tabPlanner = document.getElementById("nav-tab-planner");

  studioEl.classList.toggle("hidden", viewName !== "studio");
  inventoryEl.classList.toggle("hidden", viewName !== "inventory");
  closetEl.classList.toggle("hidden", viewName !== "closet");
  if (plannerEl) plannerEl.classList.toggle("hidden", viewName !== "planner");

  tabStudio.classList.toggle("active", viewName === "studio");
  tabInventory.classList.toggle("active", viewName === "inventory");
  tabCloset.classList.toggle("active", viewName === "closet");
  if (tabPlanner) tabPlanner.classList.toggle("active", viewName === "planner");

  if (viewName === "closet") {
    // Re-render closet after unhiding so Recharts ResponsiveContainer measures non-zero bounds
    renderCloset();
  } else if (viewName === "inventory") {
    renderInventory();
  } else if (viewName === "planner") {
    renderPlanner();
  }
  window.scrollTo({ top: 0, behavior: "smooth" });
  requestAnimationFrame(updateScrollNavState);
}

function updateScrollNavState() {
  const dock = document.getElementById("scroll-nav-dock");
  const upBtn = document.getElementById("scroll-up-btn");
  const downBtn = document.getElementById("scroll-down-btn");
  if (!dock || !upBtn || !downBtn) return;

  const doc = document.documentElement;
  const maxScroll = Math.max(0, doc.scrollHeight - window.innerHeight);
  if (maxScroll <= 40) {
    dock.classList.add("hidden");
    return;
  }
  dock.classList.remove("hidden");
  const y = window.scrollY || doc.scrollTop || 0;
  upBtn.disabled = y <= 12;
  downBtn.disabled = y >= maxScroll - 12;
}

function renderStockAlertIndicators() {
  const alerts = state.stockAlerts || { newMatchingItems: [], unreadCount: 0, newItemIds: new Set() };
  const unread = alerts.unreadCount || 0;
  const newItems = alerts.newMatchingItems || [];
  const previewNames = newItems.slice(0, 2).map((i) => `${i.name} (${i.sizeRange})`).join(" \u2022 ");
  const extra = newItems.length > 2 ? ` +${newItems.length - 2} more` : "";
  const titleText = unread === 1
    ? "1 new item fits your exact sizes"
    : `${unread} new items fit your exact sizes`;
  const subtitleText = `${previewNames}${extra} \u2022 ${formatSizeSummary(state.profile)}`;

  const navBadge = document.getElementById("nav-stock-alert-badge");
  if (navBadge) {
    navBadge.textContent = unread > 99 ? "99+" : String(unread);
    navBadge.classList.toggle("hidden", unread <= 0);
  }

  const metricAlertPill = document.getElementById("metric-stock-alert-pill");
  if (metricAlertPill) {
    metricAlertPill.textContent = `${unread} new fit${unread === 1 ? "" : "s"}`;
    metricAlertPill.classList.toggle("hidden", unread <= 0);
  }

  const studioBanner = document.getElementById("studio-stock-alert-banner");
  if (studioBanner) {
    studioBanner.classList.toggle("hidden", unread <= 0);
    if (unread > 0) {
      document.getElementById("studio-stock-alert-title").textContent = titleText;
      document.getElementById("studio-stock-alert-subtitle").textContent = subtitleText;
    }
  }

  const invBanner = document.getElementById("inventory-stock-alert-banner");
  if (invBanner) {
    invBanner.classList.toggle("hidden", unread <= 0);
    if (unread > 0) {
      document.getElementById("inventory-stock-alert-title").textContent =
        unread === 1 ? "New Exact-Size Match" : `${unread} New Exact-Size Matches`;
      document.getElementById("inventory-stock-alert-subtitle").textContent = subtitleText;
    }
  }
}

function renderMastheadAndCharter() {
  const inStockItems = getInStockInventory();
  const matched = getSizeMatchedInventory(state.profile);
  const total = inStockItems.length;
  const matchPercent = total > 0 ? Math.round((matched.length / total) * 100) : 0;
  const savedCount = state.closet.length;

  document.getElementById("masthead-district").textContent = state.profile.cityOrArea || "Oakbrook & Promenade";
  document.getElementById("metric-size-match").textContent = `${matched.length}/${total} fit & coverage`;
  document.getElementById("metric-match-percent").textContent = `${matchPercent}%`;
  const progressFill = document.getElementById("metric-progress-fill");
  const progressTrack = document.getElementById("metric-progress-track");
  if (progressFill) {
    progressFill.style.width = `${matchPercent}%`;
  }
  if (progressTrack) {
    progressTrack.setAttribute("aria-valuenow", String(matchPercent));
  }
  document.getElementById("metric-closet-count").textContent = `${savedCount} curated`;
  document.getElementById("nav-closet-badge").textContent = String(savedCount);
  document.getElementById("qa-closet-sub").textContent = `${savedCount} saved look${savedCount === 1 ? "" : "s"}`;

  document.getElementById("hero-audience-pill").textContent = state.profile.audience;
  document.getElementById("hero-size-pill").textContent = `${matched.length}/${total} Size & Coverage Match (${matchPercent}%)`;
  document.getElementById("charter-rules-summary").textContent =
    `${state.profile.necklineRule} \u2022 ${state.profile.sleeveRule} \u2022 ${state.profile.hemlineRule} \u2022 ${state.profile.fitRule}`;
  document.getElementById("charter-sizes-summary").textContent =
    `Saved Sizes: ${formatSizeSummary(state.profile)}`;
  const measEl = document.getElementById("charter-measurements-summary");
  if (measEl) {
    const measSummary = formatMeasurementsSummary(state.profile.measurements);
    measEl.textContent = measSummary ? `Measurements: ${measSummary}` : "";
    measEl.classList.toggle("hidden", !measSummary);
  }

  const swatchRow = document.getElementById("charter-color-swatches");
  const chips = (state.profile.favoriteColors || []).slice(0, 5).map((name) => {
    const chip = el("span", "swatch-chip");
    const colorDef = CATALOG.colors.find((c) => c.name === name);
    const dot = el("span", "swatch-dot");
    dot.style.backgroundColor = colorDef ? colorDef.hex : "#6e3b49";
    chip.append(dot, document.createTextNode(name));
    return chip;
  });
  swatchRow.replaceChildren(...chips);
}

function renderDailyEdit() {
  state.dailyEdit = generateDailyEdit(state.profile, state.feedback, state.dailyRotationSeed);
  const rec = state.dailyEdit;

  document.getElementById("daily-theme-title").textContent = `${rec.dateDisplay} \u00B7 ${rec.dayTheme}`;
  document.getElementById("daily-editorial-summary").textContent = rec.editorialSummary;

  const grid = document.getElementById("daily-outfits-grid");
  const dailyImages = resolveOutfitDesignImagesForList(rec.outfits, "", false);
  const cards = rec.outfits.map((outfit, idx) =>
    buildOutfitCardElement(outfit, {
      index: idx,
      total: rec.outfits.length,
      showFeedback: true,
      dateKey: rec.dateKey,
      imageSrc: dailyImages[idx]
    })
  );
  grid.replaceChildren(...cards);
}

function renderComposerControls() {
  const occasionRow = document.getElementById("composer-occasion-chips");
  occasionRow.replaceChildren(
    ...CATALOG.occasions.map((occ) => {
      const btn = el("button", `filter-chip ${state.selectedOccasion === occ ? "active" : ""}`, occ);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.selectedOccasion = occ;
        renderComposerControls();
      });
      return btn;
    })
  );

  const seasonRow = document.getElementById("composer-season-chips");
  seasonRow.replaceChildren(
    ...CATALOG.seasons.map((season) => {
      const btn = el("button", `filter-chip ${state.selectedSeason === season ? "active" : ""}`, season);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.selectedSeason = season;
        renderComposerControls();
      });
      return btn;
    })
  );

  const noteInput = document.getElementById("composer-note-input");
  if (noteInput.value !== state.customNote) {
    noteInput.value = state.customNote;
  }
}

function renderComposerResults() {
  const wrap = document.getElementById("composer-results-wrap");
  if (!state.composerResult) {
    wrap.classList.add("hidden");
    return;
  }
  wrap.classList.remove("hidden");
  document.getElementById("composer-editorial-note").textContent = state.composerResult.editorialSummary;

  const list = document.getElementById("composer-outfits-list");
  const composerImages = resolveOutfitDesignImagesForList(
    state.composerResult.outfits,
    state.composerResult.customNote || state.customNote || "",
    true
  );
  list.replaceChildren(
    ...state.composerResult.outfits.map((outfit, idx) =>
      buildOutfitCardElement(outfit, {
        index: idx,
        total: state.composerResult.outfits.length,
        showFeedback: false,
        imageSrc: composerImages[idx]
      })
    )
  );
}

function renderCloset() {
  const outfits = state.closet;
  const favCount = outfits.filter((o) => o.favorite).length;
  document.getElementById("closet-stats-pill").textContent =
    `${outfits.length} Saved \u2022 ${favCount} Pinned`;

  renderClosetAnalytics(outfits);

  const searchInput = document.getElementById("closet-search-input");
  if (searchInput.value !== state.closetSearch) {
    searchInput.value = state.closetSearch;
  }
  document.getElementById("closet-search-clear").classList.toggle("hidden", !state.closetSearch);

  // Style tags row
  const activeTokens = parseQueryTokens(state.closetSearch);
  const availableTags = collectAvailableTags(outfits);
  const tagsRow = document.getElementById("closet-tag-chips");
  tagsRow.replaceChildren(
    ...availableTags.map((tag) => {
      const active = activeTokens.includes(tag.toLowerCase());
      const btn = el("button", `filter-chip ${active ? "active" : ""}`, `#${tag}`);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.closetSearch = toggleTagInQuery(state.closetSearch, tag);
        renderCloset();
      });
      return btn;
    })
  );

  // Audience/favorites filter chips
  const audienceRow = document.getElementById("closet-audience-chips");
  audienceRow.replaceChildren(
    ...CATALOG.closetFilters.map((filter) => {
      const btn = el("button", `filter-chip ${state.closetFilter === filter ? "active" : ""}`, filter);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.closetFilter = filter;
        renderCloset();
      });
      return btn;
    })
  );

  // Exact size filter toggle bar
  const exactSizeBar = document.getElementById("closet-exact-size-bar");
  const exactSizeCheckbox = document.getElementById("closet-exact-size-toggle");
  const exactSizeCountEl = document.getElementById("closet-exact-size-count");
  const exactSizeSummaryEl = document.getElementById("closet-exact-size-summary");
  const exactMatches = outfits.filter((o) => outfitMatchesExactSizes(o, state.profile)).length;

  if (exactSizeBar && exactSizeCheckbox) {
    exactSizeBar.classList.toggle("hidden", outfits.length === 0);
    exactSizeBar.classList.toggle("is-active", state.closetExactSizeOnly);
    exactSizeCheckbox.checked = Boolean(state.closetExactSizeOnly);
    exactSizeCountEl.textContent = `${exactMatches}/${outfits.length} fit`;
    exactSizeSummaryEl.textContent = state.closetExactSizeOnly
      ? `Strict match active \u2022 ${formatSizeSummary(state.profile)}`
      : `Isolate looks fitting ${formatSizeSummary(state.profile)}`;
  }

  const filtered = outfits.filter((o) =>
    matchesClosetFilter(o, state.closetFilter, state.closetSearch, state.closetExactSizeOnly, state.profile)
  );
  const hasFilters = state.closetExactSizeOnly || state.closetFilter !== "All" || activeTokens.length > 0;
  const matchBar = document.getElementById("closet-match-bar");
  matchBar.classList.toggle("hidden", !(hasFilters && outfits.length > 0));
  if (hasFilters) {
    document.getElementById("closet-match-count").textContent = state.closetExactSizeOnly
      ? `Showing ${filtered.length} of ${outfits.length} exact-size looks`
      : `Showing ${filtered.length} of ${outfits.length} saved looks`;
  }

  const grid = document.getElementById("closet-grid");
  const emptyEl = document.getElementById("closet-empty-state");
  const emptyMsg = document.getElementById("closet-empty-message");

  if (filtered.length === 0) {
    grid.replaceChildren();
    emptyEl.classList.remove("hidden");
    if (outfits.length === 0) {
      emptyMsg.textContent = "Bookmark curated ensembles from Modest Tailor Studio to keep your favorite modest looks and notes ready anytime.";
    } else if (state.closetExactSizeOnly && activeTokens.length === 0 && state.closetFilter === "All") {
      emptyMsg.textContent = `No saved outfits match your exact size requirements (${formatSizeSummary(state.profile)}).`;
    } else {
      emptyMsg.textContent = `No saved outfits match "${state.closetSearch.trim() || state.closetFilter}".`;
    }
    return;
  }

  emptyEl.classList.add("hidden");

  const cards = filtered.map((outfit) => {
    const card = el("article", "closet-card");

    const banner = el("div", "closet-card-banner");
    banner.addEventListener("click", (e) => {
      if (e.target.closest(".fav-heart-btn")) return;
      openClosetDetailModal(outfit.id);
    });

    const bannerImg = el("img", "closet-banner-img");
    bannerImg.src = resolveOutfitDesignImage(outfit);
    bannerImg.alt = `${outfit.title || "Saved modest outfit"} design preview`;
    bannerImg.loading = "lazy";

    const bannerScrim = el("div", "closet-banner-scrim");

    const bannerTop = el("div", "closet-banner-top");
    bannerTop.append(el("span", "closet-audience-tag", outfit.audience || "Ladies"));

    const favBtn = el(
      "button",
      `fav-heart-btn ${outfit.favorite ? "is-fav" : ""}`,
      outfit.favorite ? "\u2665" : "\u2661"
    );
    favBtn.type = "button";
    favBtn.setAttribute("aria-label", `Toggle favorite for ${outfit.title}`);
    favBtn.addEventListener("click", () => toggleClosetFavorite(outfit.id));
    bannerTop.append(favBtn);

    const occasionSpan = el("span", "small closet-banner-occasion", outfit.occasion || "Curated Look");
    const closetBreakdown = estimateOutfitPriceBreakdownJs(outfit);
    const closetPriceLabel = `${closetBreakdown.hasEstimatedPrices ? "~" : ""}${formatUsd(closetBreakdown.totalUsd)}`;
    banner.append(bannerImg, bannerScrim, bannerTop, occasionSpan, el("span", "closet-price-badge", closetPriceLabel));
    card.append(banner);

    const body = el("div", "closet-card-body");
    const titleEl = el("h3", "closet-card-title serif-title", outfit.title);
    titleEl.addEventListener("click", () => openClosetDetailModal(outfit.id));
    body.append(titleEl);

    const derived = deriveStyleTags(outfit).slice(0, 3);
    if (derived.length > 0) {
      const tagRow = el("div", "tag-row");
      derived.forEach((t) => tagRow.append(el("span", "tag-chip", `#${t.toLowerCase()}`)));
      body.append(tagRow);
    }

    body.append(
      el("div", "small muted", `${(outfit.matchedPieces || []).length} matched pieces`),
      el("div", "boutique-source", (outfit.boutiqueSources || ["Local Atelier"])[0])
    );

    const wearCount = Number(outfit.wearCount) || 0;
    if (wearCount > 0) {
      const cpw = formatCostPerWear(closetBreakdown.totalUsd, wearCount);
      const pillText = cpw ? `Worn ${wearCount}\u00D7 \u2022 ${cpw}` : `Worn ${wearCount}\u00D7`;
      body.append(el("span", "wear-pill", pillText));
    }

    const footer = el("div", "closet-card-footer");
    const wearBtn = el("button", "btn btn-sm btn-outline", "Log Wear");
    wearBtn.type = "button";
    wearBtn.addEventListener("click", () => logOutfitWear(outfit.id));

    const viewBtn = el("button", "btn btn-sm btn-outline", "Details");
    viewBtn.type = "button";
    viewBtn.addEventListener("click", () => openClosetDetailModal(outfit.id));

    const editBtn = el("button", "btn btn-sm btn-outline", "Edit");
    editBtn.type = "button";
    editBtn.addEventListener("click", () => openClosetEditModal(outfit.id));

    const delBtn = el("button", "btn btn-sm btn-ghost", "Delete");
    delBtn.type = "button";
    delBtn.addEventListener("click", () => deleteClosetOutfit(outfit.id));

    footer.append(wearBtn, viewBtn, editBtn, delBtn);
    body.append(footer);
    card.append(body);
    return card;
  });

  grid.replaceChildren(...cards);
}

function logOutfitWear(outfitId) {
  let updated = null;
  state.closet = (state.closet || []).map((o) => {
    if (o.id !== outfitId) return o;
    const nextCount = Math.min(9999, (Number(o.wearCount) || 0) + 1);
    updated = { ...o, wearCount: nextCount, lastWornAtMs: Date.now() };
    return updated;
  });
  if (!updated) return;
  saveClosetToStorage(state.closet);
  renderCloset();
  if (state.activeDetailOutfitId === outfitId) {
    renderWearTrackerInDetail(updated);
  }
  showToast(`Logged wear #${updated.wearCount} for "${updated.title}".`);
}

function adjustOutfitWear(outfitId, nextCount) {
  const safeCount = Math.max(0, Math.min(9999, Number(nextCount) || 0));
  let updated = null;
  state.closet = (state.closet || []).map((o) => {
    if (o.id !== outfitId) return o;
    updated = {
      ...o,
      wearCount: safeCount,
      lastWornAtMs: safeCount === 0 ? null : o.lastWornAtMs || Date.now()
    };
    return updated;
  });
  if (!updated) return;
  saveClosetToStorage(state.closet);
  renderCloset();
  if (state.activeDetailOutfitId === outfitId) {
    renderWearTrackerInDetail(updated);
  }
}

const INVENTORY_COLOR_I18N = {
  en: {
    label: "Color Palette",
    allHues: "All Hues",
    selected: (n) => `${n} selected`,
    clear: "Clear",
    clearAll: "Clear Filters",
    emptyTitle: "No Matching Hues",
    emptyBody: "No boutique garments match your current color palette and audience filters. Try clearing a hue to see more pieces."
  },
  ar: {
    label: "لوحة الألوان",
    allHues: "جميع الألوان",
    selected: (n) => `${n} محدد`,
    clear: "مسح",
    clearAll: "مسح الفلاتر",
    emptyTitle: "لا توجد ألوان مطابقة",
    emptyBody: "لا توجد قطع مطابقة لاختيار الألوان والفئة الحالية. جرّب مسح أحد الألوان لعرض المزيد."
  },
  fr: {
    label: "Palette de couleurs",
    allHues: "Toutes teintes",
    selected: (n) => `${n} sélectionnée(s)`,
    clear: "Effacer",
    clearAll: "Effacer les filtres",
    emptyTitle: "Aucune teinte correspondante",
    emptyBody: "Aucune pièce ne correspond à votre sélection de couleurs et de catégorie. Effacez une teinte pour voir plus d'articles."
  },
  tr: {
    label: "Renk Paleti",
    allHues: "Tüm Renkler",
    selected: (n) => `${n} seçili`,
    clear: "Temizle",
    clearAll: "Filtreleri Temizle",
    emptyTitle: "Eşleşen Renk Yok",
    emptyBody: "Seçtiğiniz renk paleti ve kategoriye uyan parça bulunamadı. Daha fazla ürün görmek için bir rengi kaldırın."
  },
  ur: {
    label: "رنگوں کا پیلیٹ",
    allHues: "تمام رنگ",
    selected: (n) => `${n} منتخب`,
    clear: "صاف کریں",
    clearAll: "فلٹر صاف کریں",
    emptyTitle: "کوئی مماثل رنگ نہیں ملا",
    emptyBody: "موجودہ رنگوں اور زمرے کے مطابق کوئی لباس دستیاب نہیں۔ مزید ملبوسات دیکھنے کے لیے کسی رنگ کو ہٹائیں۔"
  }
};

const INVENTORY_COLOR_RULES = [
  { name: "Rosewood", re: /\brosewood\b/i },
  { name: "Silk Ivory", re: /\b(?:silk ivory|ivory|cream)\b/i },
  { name: "Sage Olive", re: /\b(?:sage olive|sage|olive)\b/i },
  { name: "Warm Camel", re: /\b(?:warm camel|camel|khaki|tan)\b/i },
  { name: "Dusty Mauve", re: /\b(?:dusty mauve|dusty rose|mauve|blush)\b/i },
  { name: "Chambray Blue", re: /\b(?:chambray blue|chambray|denim|navy|blue)\b/i },
  { name: "Espresso", re: /\b(?:espresso|chocolate|mocha)\b/i },
  { name: "Champagne Gold", re: /\b(?:champagne gold|champagne|gold|brass)\b/i }
];

function getColorFilterI18n() {
  return INVENTORY_COLOR_I18N[state.language] || INVENTORY_COLOR_I18N.en;
}

function resolveAtelierColorHex(colorName) {
  const clean = String(colorName || "").trim().toLowerCase();
  const exact = (CATALOG.colors || []).find((c) => c.name.toLowerCase() === clean);
  if (exact) return exact.hex;
  const fuzzy = INVENTORY_COLOR_RULES.find((r) => r.re.test(clean));
  if (fuzzy) {
    const def = (CATALOG.colors || []).find((c) => c.name === fuzzy.name);
    if (def) return def.hex;
  }
  return "#6e3b49";
}

function isLightHex(hex) {
  const raw = String(hex || "").replace("#", "");
  if (raw.length !== 6) return false;
  const r = parseInt(raw.slice(0, 2), 16);
  const g = parseInt(raw.slice(2, 4), 16);
  const b = parseInt(raw.slice(4, 6), 16);
  return (0.299 * r + 0.587 * g + 0.114 * b) > 165;
}

function matchesInventoryColorFilter(itemColor, selectedColor) {
  const target = String(selectedColor || "").trim();
  if (!target) return true;
  const actual = String(itemColor || "").trim();
  if (!actual) return false;
  if (actual.toLowerCase() === target.toLowerCase()) return true;
  if (actual.toLowerCase().includes(target.toLowerCase()) || target.toLowerCase().includes(actual.toLowerCase())) {
    return true;
  }
  const rule = INVENTORY_COLOR_RULES.find((r) => r.name.toLowerCase() === target.toLowerCase());
  return Boolean(rule && rule.re.test(actual));
}

function matchesAnyInventoryColor(itemColor, selectedColors) {
  if (!Array.isArray(selectedColors) || selectedColors.length === 0) return true;
  return selectedColors.some((hue) => matchesInventoryColorFilter(itemColor, hue));
}

function buildInventoryColorOptions(items) {
  const map = new Map();
  (CATALOG.colors || []).forEach((c) => map.set(c.name.toLowerCase(), { name: c.name, hex: c.hex }));
  (items || []).forEach((item) => {
    const cleaned = String(item.color || "").trim();
    if (!cleaned) return;
    const alreadyCovered = Array.from(map.values()).some((opt) => matchesInventoryColorFilter(cleaned, opt.name));
    if (!alreadyCovered) {
      map.set(cleaned.toLowerCase(), { name: cleaned, hex: resolveAtelierColorHex(cleaned) });
    }
  });
  return Array.from(map.values());
}

function renderInventoryColorBar(allItems, audienceFiltered) {
  const row = document.getElementById("inventory-color-swatches");
  const labelEl = document.getElementById("inventory-color-filter-label");
  const selectedPill = document.getElementById("inventory-color-selected-pill");
  const clearBtn = document.getElementById("inventory-color-clear-btn");
  if (!row) return;

  const ct = getColorFilterI18n();
  const selectedColors = Array.isArray(state.inventoryColors) ? state.inventoryColors : [];
  if (labelEl) labelEl.textContent = ct.label;
  if (selectedPill) {
    selectedPill.textContent = ct.selected(selectedColors.length);
    selectedPill.classList.toggle("hidden", selectedColors.length === 0);
  }
  if (clearBtn) {
    clearBtn.textContent = ct.clear;
    clearBtn.classList.toggle("hidden", selectedColors.length === 0);
  }

  const options = buildInventoryColorOptions(allItems);
  const allBtn = el("button", `color-filter-pill is-all${selectedColors.length === 0 ? " active" : ""}`, ct.allHues);
  allBtn.type = "button";
  allBtn.setAttribute("aria-pressed", selectedColors.length === 0 ? "true" : "false");
  allBtn.addEventListener("click", () => {
    state.inventoryColors = [];
    renderInventory();
  });

  const hueButtons = options.map((opt) => {
    const isActive = selectedColors.some((s) => s.toLowerCase() === opt.name.toLowerCase());
    const count = audienceFiltered.filter((item) => matchesInventoryColorFilter(item.color, opt.name)).length;
    const btn = el(
      "button",
      `color-filter-pill${isActive ? " active" : ""}${count === 0 && !isActive ? " is-empty" : ""}`
    );
    btn.type = "button";
    btn.setAttribute("aria-pressed", isActive ? "true" : "false");
    btn.setAttribute("aria-label", `${opt.name} (${count})`);

    const dot = el("span", "color-filter-dot");
    dot.style.backgroundColor = opt.hex;
    if (isActive) {
      dot.textContent = "\u2713";
      dot.style.color = isLightHex(opt.hex) ? "#2b2023" : "#ffffff";
    }
    const textLabel = count > 0 ? `${opt.name} (${count})` : opt.name;
    btn.append(dot, document.createTextNode(textLabel));
    btn.addEventListener("click", () => {
      const prev = Array.isArray(state.inventoryColors) ? state.inventoryColors : [];
      if (prev.some((s) => s.toLowerCase() === opt.name.toLowerCase())) {
        state.inventoryColors = prev.filter((s) => s.toLowerCase() !== opt.name.toLowerCase());
      } else {
        state.inventoryColors = [...prev, opt.name];
      }
      renderInventory();
    });
    return btn;
  });

  row.replaceChildren(allBtn, ...hueButtons);
}

const INVENTORY_FIT_CHART_I18N = {
  en: {
    title: "Size & Charter Fit Breakdown",
    subtitle: (fullFit, total, targetSizes) =>
      `${fullFit}/${total} in-stock fit size & charter • Targets: ${targetSizes}`,
    editCharter: "Edit Charter",
    showChart: "Show Chart",
    hideChart: "Hide Chart",
    sizeChartTitle: "Available Size Ranges vs. Charter",
    sizeChartHint: "★ = Your saved size target",
    donutTitle: "Charter Fit Share",
    legendCharterFit: "Charter Fit",
    legendCoverageGap: "Charter Gap",
    legendOutOfStock: "Out of Stock",
    shareFullFit: "Size + Charter Fit",
    shareSizeGap: "Size Match, Gap",
    shareOtherSize: "Charter Fit, Other Size",
    shareUnavailable: "Out of Stock / Gap",
    rulesTitle: "Charter Rule Compliance (In Stock)",
    ruleNeckline: "Neckline",
    ruleSleeves: "Sleeves",
    ruleHemline: "Hemline",
    ruleHijab: "Hijab / Access.",
    hijabOn: "Included",
    hijabOff: "Excluded",
    bucketLength: "Length",
    bucketGirls: "Girls",
    bucketOneSize: "One Size",
    targetBadge: "Your size",
    emptyMsg: "Add boutique garments to compare available size ranges against your modesty charter.",
    tooltipUnit: "piece(s)"
  },
  ar: {
    title: "تحليل المقاسات وميثاق الاحتشام",
    subtitle: (fullFit, total, targetSizes) =>
      `${fullFit}/${total} قطعة متوفرة تطابق المقاس والميثاق • المقاسات: ${targetSizes}`,
    editCharter: "تعديل الميثاق",
    showChart: "إظهار المخطط",
    hideChart: "إخفاء المخطط",
    sizeChartTitle: "المقاسات المتوفرة مقابل الميثاق",
    sizeChartHint: "★ = مقاسك المحفوظ",
    donutTitle: "نسبة التوافق مع الميثاق",
    legendCharterFit: "توافق كامل",
    legendCoverageGap: "فجوة تغطية",
    legendOutOfStock: "غير متوفر",
    shareFullFit: "مقاس + ميثاق",
    shareSizeGap: "مقاس فقط (فجوة)",
    shareOtherSize: "ميثاق (مقاس آخر)",
    shareUnavailable: "نفد / غير متوافق",
    rulesTitle: "الالتزام بقواعد الميثاق (المتوفر)",
    ruleNeckline: "الياقة",
    ruleSleeves: "الأكمام",
    ruleHemline: "الطول",
    ruleHijab: "الحجاب / الإكسسوارات",
    hijabOn: "مسموح",
    hijabOff: "مستبعد",
    bucketLength: "الطول",
    bucketGirls: "بناتي",
    bucketOneSize: "مقاس موحد",
    targetBadge: "مقاسك",
    emptyMsg: "أضيفي قطعاً من المتجر لمقارنة المقاسات المتوفرة مع ميثاق الاحتشام الخاص بك.",
    tooltipUnit: "قطعة"
  },
  fr: {
    title: "Répartition Tailles & Charte",
    subtitle: (fullFit, total, targetSizes) =>
      `${fullFit}/${total} en stock conformes taille & charte • Cibles : ${targetSizes}`,
    editCharter: "Modifier la charte",
    showChart: "Afficher",
    hideChart: "Masquer",
    sizeChartTitle: "Tailles disponibles vs. charte",
    sizeChartHint: "★ = Votre taille enregistrée",
    donutTitle: "Part de conformité",
    legendCharterFit: "Conforme",
    legendCoverageGap: "Écart charte",
    legendOutOfStock: "Rupture",
    shareFullFit: "Taille + Charte",
    shareSizeGap: "Taille OK, écart",
    shareOtherSize: "Charte OK, autre taille",
    shareUnavailable: "Rupture / Écart",
    rulesTitle: "Respect des règles (en stock)",
    ruleNeckline: "Encolure",
    ruleSleeves: "Manches",
    ruleHemline: "Longueur",
    ruleHijab: "Hijab / Access.",
    hijabOn: "Inclus",
    hijabOff: "Exclu",
    bucketLength: "Long.",
    bucketGirls: "Filles",
    bucketOneSize: "T. Unique",
    targetBadge: "Votre taille",
    emptyMsg: "Ajoutez des pièces boutique pour comparer les tailles disponibles à votre charte.",
    tooltipUnit: "pièce(s)"
  },
  tr: {
    title: "Beden & İlke Uyum Analizi",
    subtitle: (fullFit, total, targetSizes) =>
      `${fullFit}/${total} stokta beden ve ilke uyumlu • Hedef: ${targetSizes}`,
    editCharter: "İlkeyi Düzenle",
    showChart: "Grafiği Göster",
    hideChart: "Grafiği Gizle",
    sizeChartTitle: "Mevcut Bedenler ve İlke Uyumu",
    sizeChartHint: "★ = Kayıtlı hedef bedeniniz",
    donutTitle: "İlke Uyum Dağılımı",
    legendCharterFit: "Tam Uyum",
    legendCoverageGap: "Örtünme Farkı",
    legendOutOfStock: "Stokta Yok",
    shareFullFit: "Beden + İlke",
    shareSizeGap: "Beden Tam, Fark Var",
    shareOtherSize: "İlke Tam, Farklı Beden",
    shareUnavailable: "Tükendi / Uyumsuz",
    rulesTitle: "İlke Kuralları Uyumu (Stokta)",
    ruleNeckline: "Yaka",
    ruleSleeves: "Kol",
    ruleHemline: "Etek Boyu",
    ruleHijab: "Şal / Aksesuar",
    hijabOn: "Dahil",
    hijabOff: "Hariç",
    bucketLength: "Boy",
    bucketGirls: "Kız Çocuk",
    bucketOneSize: "Tek Beden",
    targetBadge: "Bedeniniz",
    emptyMsg: "Mevcut beden aralıklarını örtünme ilkelerinizle karşılaştırmak için butik ürünü ekleyin.",
    tooltipUnit: "parça"
  },
  ur: {
    title: "سائز اور چارٹر مطابقت کا جائزہ",
    subtitle: (fullFit, total, targetSizes) =>
      `${fullFit}/${total} دستیاب اشیاء سائز اور چارٹر کے مطابق • مطلوبہ: ${targetSizes}`,
    editCharter: "چارٹر ترمیم کریں",
    showChart: "چارٹ دکھائیں",
    hideChart: "چارٹ چھپائیں",
    sizeChartTitle: "دستیاب سائز بمقابلہ چارٹر",
    sizeChartHint: "★ = آپ کا محفوظ کردہ سائز",
    donutTitle: "چارٹر مطابقت کا حصہ",
    legendCharterFit: "چارٹر کے مطابق",
    legendCoverageGap: "کورج کمی",
    legendOutOfStock: "دستیاب نہیں",
    shareFullFit: "سائز + چارٹر",
    shareSizeGap: "سائز درست، کمی",
    shareOtherSize: "چارٹر درست، دوسرا سائز",
    shareUnavailable: "ختم / غیر مطابق",
    rulesTitle: "چارٹر اصولوں کی پابندی (دستیاب)",
    ruleNeckline: "گلا",
    ruleSleeves: "آستین",
    ruleHemline: "لمبائی",
    ruleHijab: "حجاب / لوازمات",
    hijabOn: "شامل",
    hijabOff: "خارج",
    bucketLength: "لمبائی",
    bucketGirls: "گرلز",
    bucketOneSize: "ون سائز",
    targetBadge: "آپ کا سائز",
    emptyMsg: "دستیاب سائز رینج کا اپنے چارٹر سے موازنہ کرنے کے لیے بوتیک کے ملبوسات شامل کریں۔",
    tooltipUnit: "پیس"
  }
};

function getFitChartI18n() {
  return INVENTORY_FIT_CHART_I18N[state.language] || INVENTORY_FIT_CHART_I18N.en;
}

const FIT_CHART_LETTER_ORDER = [
  { key: "XS", rank: 1 },
  { key: "S", rank: 2 },
  { key: "M", rank: 3 },
  { key: "L", rank: 4 },
  { key: "XL", rank: 5 },
  { key: "XXL", rank: 6 },
  { key: "XXXL", rank: 7 }
];

function evaluateCharterRuleCompliance(item, profile) {
  const cat = (item.category || "").trim().toLowerCase();
  const summary = (item.coverageSummary || "").trim().toLowerCase();

  let hijabOk = true;
  if (cat === "headwear & accessory") {
    hijabOk = Boolean(profile.hijabFriendly);
  }

  let necklineOk = true;
  const neckPref = (profile.necklineRule || "").toLowerCase();
  if (summary && (neckPref.includes("high") || neckPref.includes("mock") || neckPref.includes("crew"))) {
    if (/(low neck|v-neck|plunge|strapless)/.test(summary)) necklineOk = false;
  }

  let sleeveOk = true;
  const sleevePref = (profile.sleeveRule || "").toLowerCase();
  if (summary && (sleevePref.includes("full") || sleevePref.includes("wrist") || sleevePref.includes("long"))) {
    if (/(sleeveless|short sleeve|cap sleeve)/.test(summary)) sleeveOk = false;
  }

  let hemlineOk = true;
  if (summary && ["bottom", "dress & abaya", "set & co-ord", "outerwear"].includes(cat)) {
    const hemPref = (profile.hemlineRule || "").toLowerCase();
    const isFloorOnly = hemPref.includes("floor") && !hemPref.includes("ankle");
    if (isFloorOnly) {
      if (/(midi|knee)/.test(summary)) hemlineOk = false;
      const meetsFloorOrMaxi = /(floor|maxi|full-length)/.test(summary);
      if (!meetsFloorOrMaxi && /(calf|mid-thigh)/.test(summary)) hemlineOk = false;
    } else if (hemPref.includes("ankle") || hemPref.includes("maxi")) {
      if (summary.includes("above knee") || summary.includes("mini ")) hemlineOk = false;
      if (summary.includes("midi") && !summary.includes("maxi") && !summary.includes("ankle")) hemlineOk = false;
    }
  }

  return {
    necklineOk,
    sleeveOk,
    hemlineOk,
    hijabOk,
    allOk: necklineOk && sleeveOk && hemlineOk && hijabOk
  };
}

function expandItemSizeBuckets(item) {
  const rawRange = String(item?.sizeRange || "").trim();
  const lower = rawRange.toLowerCase();
  const audience = String(item?.audience || "").trim().toLowerCase();

  if (!rawRange || lower.includes("one size") || lower.includes("free size") || lower.includes("all sizes") || lower === "os") {
    return ["One Size"];
  }
  if (audience === "girls" || (lower.includes("girls") && /\d/.test(lower))) {
    return ["Girls"];
  }
  if (lower.includes("length") || lower.includes('"')) {
    return ["Length"];
  }

  const cleaned = rawRange
    .toUpperCase()
    .replace(/TEENS/g, "")
    .replace(/LADIES/g, "")
    .trim();
  const rangeMatch = cleaned.match(/([A-Z0-9]+)\s*(?:-|TO|–|—)\s*([A-Z0-9]+)/);
  if (rangeMatch) {
    const s = LETTER_SIZE_RANK[rangeMatch[1]];
    const e = LETTER_SIZE_RANK[rangeMatch[2]];
    if (s !== undefined && e !== undefined) {
      const low = Math.min(s, e);
      const high = Math.max(s, e);
      const matched = FIT_CHART_LETTER_ORDER.filter((b) => b.rank >= low && b.rank <= high).map((b) => b.key);
      if (matched.length > 0) return matched;
    }
  }
  const tokens = cleaned.match(/[A-Z0-9]+/g) || [];
  const tokenRanks = new Set(tokens.map((tok) => LETTER_SIZE_RANK[tok]).filter((v) => v !== undefined));
  if (tokenRanks.size > 0) {
    const matched = FIT_CHART_LETTER_ORDER.filter((b) => tokenRanks.has(b.rank)).map((b) => b.key);
    if (matched.length > 0) return matched;
  }
  return ["One Size"];
}

function analyzeInventoryFitForCharts(items, profile, labels) {
  const safeItems = Array.isArray(items) ? items : [];
  const safeProfile = profile || DEFAULT_PROFILE;
  const t = labels || INVENTORY_FIT_CHART_I18N.en;

  const targetRanks = new Set();
  const profileAudience = String(safeProfile.audience || "").trim().toLowerCase();
  const includeLadies = profileAudience !== "girls";
  if (includeLadies) {
    resolveTargetRanks(safeProfile.topSize).forEach((r) => targetRanks.add(r));
    resolveTargetRanks(safeProfile.bottomSize).forEach((r) => targetRanks.add(r));
  }
  const girlsPref = String(safeProfile.girlsSize || "").trim();
  const hasGirlsTarget = Boolean(girlsPref) && girlsPref.toLowerCase() !== "not needed";
  const hasLengthTarget = includeLadies && Boolean(String(safeProfile.dressAbayaLength || "").match(/\d+/));
  const hasOneSizeTarget = Boolean(safeProfile.hijabFriendly);

  const buckets = new Map();
  const orderedKeys = [
    ...FIT_CHART_LETTER_ORDER.map((b) => b.key),
    "Length",
    "Girls",
    "One Size"
  ];
  orderedKeys.forEach((key) => {
    buckets.set(key, { key, fit: 0, gap: 0, outOfStock: 0, total: 0 });
  });

  let fullFitCount = 0;
  let sizeGapCount = 0;
  let charterOtherSizeCount = 0;
  let unavailableCount = 0;
  let inStockTotal = 0;

  let necklinePass = 0;
  let sleevePass = 0;
  let hemlinePass = 0;
  let hijabPass = 0;

  safeItems.forEach((item) => {
    const isInStock = item.inStock !== false;
    const sizeMatch = matchesItemSavedSizes(item, safeProfile);
    const rules = evaluateCharterRuleCompliance(item, safeProfile);
    const charterMatch = rules.allOk;

    if (isInStock) {
      inStockTotal += 1;
      if (rules.necklineOk) necklinePass += 1;
      if (rules.sleeveOk) sleevePass += 1;
      if (rules.hemlineOk) hemlinePass += 1;
      if (rules.hijabOk) hijabPass += 1;

      if (sizeMatch && charterMatch) fullFitCount += 1;
      else if (sizeMatch && !charterMatch) sizeGapCount += 1;
      else if (!sizeMatch && charterMatch) charterOtherSizeCount += 1;
      else unavailableCount += 1;
    } else {
      unavailableCount += 1;
    }

    const itemBuckets = expandItemSizeBuckets(item);
    itemBuckets.forEach((bucketKey) => {
      const entry = buckets.get(bucketKey);
      if (!entry) return;
      entry.total += 1;
      if (!isInStock) entry.outOfStock += 1;
      else if (charterMatch) entry.fit += 1;
      else entry.gap += 1;
    });
  });

  const displayLabelForKey = (key) => {
    if (key === "Length") return t.bucketLength;
    if (key === "Girls") return t.bucketGirls;
    if (key === "One Size") return t.bucketOneSize;
    return key;
  };

  const isTargetBucket = (key) => {
    const letterDef = FIT_CHART_LETTER_ORDER.find((b) => b.key === key);
    if (letterDef) return targetRanks.has(letterDef.rank);
    if (key === "Length") return hasLengthTarget;
    if (key === "Girls") return hasGirlsTarget;
    if (key === "One Size") return hasOneSizeTarget;
    return false;
  };

  const sizeBreakdown = orderedKeys
    .map((key) => buckets.get(key))
    .filter((entry) => {
      if (!entry) return false;
      // Always show XS-XXL when there is inventory, hide XXXL unless present or targeted
      if (entry.key === "XXXL") return entry.total > 0 || isTargetBucket(entry.key);
      if (entry.key === "Girls" || entry.key === "Length" || entry.key === "One Size") {
        return entry.total > 0 || isTargetBucket(entry.key);
      }
      return true;
    })
    .map((entry) => {
      const target = isTargetBucket(entry.key);
      const baseLabel = displayLabelForKey(entry.key);
      return {
        key: entry.key,
        name: target ? `${baseLabel} \u2605` : baseLabel,
        baseLabel,
        isTarget: target,
        fit: entry.fit,
        gap: entry.gap,
        outOfStock: entry.outOfStock,
        total: entry.total
      };
    });

  const totalCount = safeItems.length;
  const toPct = (count) => (totalCount > 0 ? Math.round((count / totalCount) * 100) : 0);

  const fitShare = [
    { bucketKey: "full_fit", name: t.shareFullFit, value: fullFitCount, fill: "#4c6455", percent: toPct(fullFitCount) },
    { bucketKey: "size_gap", name: t.shareSizeGap, value: sizeGapCount, fill: "#c9985a", percent: toPct(sizeGapCount) },
    { bucketKey: "other_size", name: t.shareOtherSize, value: charterOtherSizeCount, fill: "#6e3b49", percent: toPct(charterOtherSizeCount) },
    { bucketKey: "unavailable", name: t.shareUnavailable, value: unavailableCount, fill: "#cbb8bc", percent: toPct(unavailableCount) }
  ].filter((seg) => seg.value > 0);

  const ruleChecks = [
    {
      key: "neckline",
      label: t.ruleNeckline,
      ruleValue: safeProfile.necklineRule || "Any",
      pass: necklinePass,
      total: inStockTotal
    },
    {
      key: "sleeves",
      label: t.ruleSleeves,
      ruleValue: safeProfile.sleeveRule || "Any",
      pass: sleevePass,
      total: inStockTotal
    },
    {
      key: "hemline",
      label: t.ruleHemline,
      ruleValue: safeProfile.hemlineRule || "Any",
      pass: hemlinePass,
      total: inStockTotal
    },
    {
      key: "hijab",
      label: t.ruleHijab,
      ruleValue: safeProfile.hijabFriendly ? t.hijabOn : t.hijabOff,
      pass: hijabPass,
      total: inStockTotal
    }
  ];

  return {
    totalCount,
    inStockTotal,
    fullFitCount,
    sizeGapCount,
    charterOtherSizeCount,
    unavailableCount,
    sizeBreakdown,
    fitShare,
    ruleChecks
  };
}

function renderInventoryFitChart(items) {
  const panel = document.getElementById("inventory-fit-chart-panel");
  const titleEl = document.getElementById("inventory-fit-chart-title");
  const summaryEl = document.getElementById("inventory-fit-chart-summary");
  const editBtn = document.getElementById("inventory-fit-edit-charter-btn");
  const toggleBtn = document.getElementById("inventory-fit-chart-toggle-btn");
  const rootEl = document.getElementById("recharts-inventory-fit-root");
  if (!panel || !rootEl) return;

  const ft = getFitChartI18n();
  if (titleEl) titleEl.textContent = ft.title;
  if (editBtn) editBtn.textContent = ft.editCharter;

  const analytics = analyzeInventoryFitForCharts(items, state.profile, ft);
  if (summaryEl) {
    summaryEl.textContent = ft.subtitle(
      analytics.fullFitCount,
      analytics.inStockTotal,
      formatSizeSummary(state.profile)
    );
  }

  const expanded = Boolean(state.inventoryFitChartExpanded);
  if (toggleBtn) {
    toggleBtn.textContent = expanded ? ft.hideChart : ft.showChart;
    toggleBtn.setAttribute("aria-expanded", expanded ? "true" : "false");
  }
  const activeFilterWrap = document.getElementById("inventory-fit-active-filter");
  if (activeFilterWrap) {
    const f = state.inventoryFitFilter;
    if (!f) {
      activeFilterWrap.classList.add("hidden");
      activeFilterWrap.replaceChildren();
    } else {
      const bt = getBagI18n();
      const chipBtn = el("button", "fit-filter-active-chip", `${bt.fitFilterActive(f.label)} ×`);
      chipBtn.type = "button";
      chipBtn.addEventListener("click", () => toggleInventoryFitFilter(null));
      activeFilterWrap.replaceChildren(chipBtn);
      activeFilterWrap.classList.remove("hidden");
    }
  }
  rootEl.classList.toggle("hidden", !expanded);
  if (!expanded) return;

  // Avoid mounting Recharts ResponsiveContainer while tab is hidden (0x0 bounds)
  const inventoryView = document.getElementById("view-inventory");
  if (inventoryView && inventoryView.classList.contains("hidden")) return;

  const React = window.React;
  const ReactDOM = window.ReactDOM;
  const Recharts = window.Recharts;
  if (!React || !ReactDOM || !Recharts) {
    rootEl.textContent = "Recharts is loading or unavailable offline.";
    return;
  }

  const h = React.createElement;
  const {
    ResponsiveContainer,
    BarChart,
    Bar,
    XAxis,
    YAxis,
    CartesianGrid,
    Tooltip,
    PieChart,
    Pie,
    Cell
  } = Recharts;

  const barChartCard = h(
    "div",
    { className: "chart-card" },
    h(
      "div",
      { className: "chart-card-head" },
      h("h3", { className: "chart-card-title" }, ft.sizeChartTitle),
      h(
        "div",
        { className: "chart-legend-inline" },
        h(
          "span",
          { className: "chart-legend-pill" },
          h("span", { className: "chart-legend-swatch", style: { backgroundColor: "#4c6455" } }),
          ft.legendCharterFit
        ),
        h(
          "span",
          { className: "chart-legend-pill" },
          h("span", { className: "chart-legend-swatch", style: { backgroundColor: "#c9985a" } }),
          ft.legendCoverageGap
        ),
        h(
          "span",
          { className: "chart-legend-pill" },
          h("span", { className: "chart-legend-swatch", style: { backgroundColor: "#d8c5c8" } }),
          ft.legendOutOfStock
        )
      )
    ),
    analytics.totalCount === 0
      ? h("p", { className: "chart-empty-note" }, ft.emptyMsg)
      : h(
          "div",
          null,
          h(
            "div",
            { className: "chart-bar-wrap inventory-fit-bar-wrap" },
            h(
              ResponsiveContainer,
              { width: "100%", height: 220 },
              h(
                BarChart,
                {
                  data: analytics.sizeBreakdown,
                  margin: { top: 8, right: 12, left: -16, bottom: 4 }
                },
                h(CartesianGrid, { strokeDasharray: "3 3", stroke: "#eadfe1", vertical: false }),
                h(XAxis, {
                  dataKey: "name",
                  tick: { fontSize: 11, fill: "#1f1a1b", fontWeight: 600 },
                  axisLine: { stroke: "#d5c2c5" },
                  tickLine: false,
                  interval: 0
                }),
                h(YAxis, {
                  allowDecimals: false,
                  tick: { fontSize: 11, fill: "#59484b" },
                  axisLine: false,
                  tickLine: false
                }),
                h(Tooltip, {
                  labelFormatter: (_label, payload) => {
                    const p = payload?.[0]?.payload;
                    if (!p) return _label;
                    return p.isTarget ? `${p.baseLabel} \u2605 (${ft.targetBadge})` : p.baseLabel;
                  },
                  formatter: (value, name) => [`${value} ${ft.tooltipUnit}`, name],
                  contentStyle: {
                    borderRadius: "12px",
                    border: "1px solid #d5c2c5",
                    backgroundColor: "#ffffff",
                    fontSize: "12px"
                  }
                }),
                h(Bar, {
                  dataKey: "fit",
                  name: ft.legendCharterFit,
                  stackId: "size",
                  fill: "#4c6455",
                  radius: [0, 0, 0, 0],
                  maxBarSize: 28,
                  onClick: (entry) => {
                    const key = entry?.key || entry?.payload?.key;
                    const label = entry?.baseLabel || entry?.payload?.baseLabel || key;
                    if (key) toggleInventoryFitFilter({ kind: "size", key, label });
                  }
                }),
                h(Bar, {
                  dataKey: "gap",
                  name: ft.legendCoverageGap,
                  stackId: "size",
                  fill: "#c9985a",
                  radius: [0, 0, 0, 0],
                  maxBarSize: 28,
                  onClick: (entry) => {
                    const key = entry?.key || entry?.payload?.key;
                    const label = entry?.baseLabel || entry?.payload?.baseLabel || key;
                    if (key) toggleInventoryFitFilter({ kind: "size", key, label });
                  }
                }),
                h(Bar, {
                  dataKey: "outOfStock",
                  name: ft.legendOutOfStock,
                  stackId: "size",
                  fill: "#d8c5c8",
                  radius: [4, 4, 0, 0],
                  maxBarSize: 28,
                  onClick: (entry) => {
                    const key = entry?.key || entry?.payload?.key;
                    const label = entry?.baseLabel || entry?.payload?.baseLabel || key;
                    if (key) toggleInventoryFitFilter({ kind: "size", key, label });
                  }
                })
              )
            )
          ),
          h(
            "p",
            { className: "inventory-fit-hint" },
            ft.sizeChartHint
          )
        )
  );

  const charterShareCard = h(
    "div",
    { className: "chart-card" },
    h(
      "div",
      { className: "chart-card-head" },
      h("h3", { className: "chart-card-title" }, ft.donutTitle),
      h(
        "span",
        { className: "pill pill-sage" },
        `${analytics.fullFitCount}/${analytics.inStockTotal}`
      )
    ),
    analytics.totalCount === 0
      ? h("p", { className: "chart-empty-note" }, ft.emptyMsg)
      : h(
          "div",
          { className: "inventory-fit-right-body" },
          h(
            "div",
            { className: "chart-body-split" },
            h(
              "div",
              { className: "chart-donut-wrap" },
              h(
                ResponsiveContainer,
                { width: "100%", height: 156 },
                h(
                  PieChart,
                  null,
                  h(
                    Pie,
                    {
                      data: analytics.fitShare,
                      dataKey: "value",
                      nameKey: "name",
                      cx: "50%",
                      cy: "50%",
                      innerRadius: 38,
                      outerRadius: 62,
                      paddingAngle: 3,
                      stroke: "#f6f0ea",
                      strokeWidth: 1.5,
                      onClick: (entry) => {
                        const bucketKey = entry?.bucketKey || entry?.payload?.bucketKey;
                        const label = entry?.name || entry?.payload?.name || bucketKey;
                        if (bucketKey) toggleInventoryFitFilter({ kind: "share", key: bucketKey, label });
                      }
                    },
                    analytics.fitShare.map((entry) =>
                      h(Cell, { key: entry.name, fill: entry.fill })
                    )
                  ),
                  h(Tooltip, {
                    formatter: (value, name, props) => [
                      `${value} ${ft.tooltipUnit} (${props?.payload?.percent ?? 0}%)`,
                      name
                    ],
                    contentStyle: {
                      borderRadius: "12px",
                      border: "1px solid #d5c2c5",
                      backgroundColor: "#ffffff",
                      fontSize: "12px"
                    }
                  })
                )
              )
            ),
            h(
              "div",
              { className: "color-legend-list" },
              analytics.fitShare.map((entry) => {
                const isAct = state.inventoryFitFilter?.kind === "share" && state.inventoryFitFilter?.key === entry.bucketKey;
                return h(
                  "div",
                  {
                    className: `color-legend-item is-clickable${isAct ? " is-active-filter" : ""}`,
                    key: entry.name,
                    role: "button",
                    tabIndex: 0,
                    onClick: () => toggleInventoryFitFilter({ kind: "share", key: entry.bucketKey, label: entry.name }),
                    onKeyDown: (e) => {
                      if (e.key === "Enter" || e.key === " ") {
                        e.preventDefault();
                        toggleInventoryFitFilter({ kind: "share", key: entry.bucketKey, label: entry.name });
                      }
                    }
                  },
                  h(
                    "span",
                    { className: "color-legend-label" },
                    h("span", { className: "color-legend-dot", style: { backgroundColor: entry.fill } }),
                    h("span", { className: "color-legend-name" }, entry.name)
                  ),
                  h("span", { className: "color-legend-pct" }, `${entry.value} (${entry.percent}%)`)
                );
              })
            )
          ),
          h(
            "div",
            { className: "charter-rule-bars" },
            h("span", { className: "charter-rule-bars-title" }, ft.rulesTitle),
            analytics.ruleChecks.map((rule) => {
              const pct = rule.total > 0 ? Math.round((rule.pass / rule.total) * 100) : 0;
              const isAct = state.inventoryFitFilter?.kind === "rule" && state.inventoryFitFilter?.key === rule.key;
              return h(
                "div",
                {
                  className: `charter-rule-row is-clickable${isAct ? " is-active-filter" : ""}`,
                  key: rule.key,
                  role: "button",
                  tabIndex: 0,
                  onClick: () => toggleInventoryFitFilter({ kind: "rule", key: rule.key, label: `${rule.label} Gap` }),
                  onKeyDown: (e) => {
                    if (e.key === "Enter" || e.key === " ") {
                      e.preventDefault();
                      toggleInventoryFitFilter({ kind: "rule", key: rule.key, label: `${rule.label} Gap` });
                    }
                  }
                },
                h(
                  "div",
                  { className: "charter-rule-row-top" },
                  h(
                    "span",
                    { className: "charter-rule-name" },
                    `${rule.label}: `,
                    h("span", { className: "charter-rule-val" }, rule.ruleValue)
                  ),
                  h("span", { className: "charter-rule-count" }, `${rule.pass}/${rule.total}`)
                ),
                h(
                  "div",
                  { className: "charter-rule-track" },
                  h("div", {
                    className: "charter-rule-fill",
                    style: { width: `${pct}%` }
                  })
                )
              );
            })
          )
        )
  );

  const tree = h("div", { className: "recharts-closet-grid inventory-fit-grid" }, barChartCard, charterShareCard);
  if (!rechartsInventoryFitRoot && typeof ReactDOM.createRoot === "function") {
    rechartsInventoryFitRoot = ReactDOM.createRoot(rootEl);
  }
  if (rechartsInventoryFitRoot) {
    rechartsInventoryFitRoot.render(tree);
  } else if (typeof ReactDOM.render === "function") {
    ReactDOM.render(tree, rootEl);
  }
}

function matchesInventoryFitFilter(item, profile, filter) {
  if (!filter) return true;
  if (filter.kind === "size") {
    return expandItemSizeBuckets(item).includes(filter.key);
  }
  const rules = evaluateCharterRuleCompliance(item, profile || DEFAULT_PROFILE);
  const sizeMatch = matchesItemSavedSizes(item, profile || DEFAULT_PROFILE);
  const inStock = item.inStock !== false;
  if (filter.kind === "share") {
    if (filter.key === "full_fit") return inStock && sizeMatch && rules.allOk;
    if (filter.key === "size_gap") return inStock && sizeMatch && !rules.allOk;
    if (filter.key === "other_size") return inStock && !sizeMatch && rules.allOk;
    if (filter.key === "unavailable") return !inStock || (!sizeMatch && !rules.allOk);
  }
  if (filter.kind === "rule") {
    if (!inStock) return false;
    if (filter.key === "neckline") return !rules.necklineOk;
    if (filter.key === "sleeves") return !rules.sleeveOk;
    if (filter.key === "hemline") return !rules.hemlineOk;
    if (filter.key === "hijab") return !rules.hijabOk;
  }
  return true;
}

function toggleInventoryFitFilter(nextFilter) {
  const cur = state.inventoryFitFilter;
  if (!nextFilter || (cur && cur.kind === nextFilter.kind && cur.key === nextFilter.key)) {
    state.inventoryFitFilter = null;
    state.inventoryFilterDirection = -1;
  } else {
    state.inventoryFitFilter = nextFilter;
    state.inventoryFilterDirection = 1;
  }
  state.inventoryAnimateCards = true;
  renderInventory();
}

function renderInventory() {
  const items = state.inventory || [];
  const inStockItems = items.filter((i) => i.inStock !== false);
  const exactInStockCount = inStockItems.filter((i) => matchesItemSavedSizes(i, state.profile)).length;
  const wishlistCount = items.filter((i) => Boolean(i.wishlist)).length;
  const alterationsCount = items.filter(
    (i) => (i.alterationStatus && i.alterationStatus !== "None") || Boolean(i.alterationNote)
  ).length;
  const alertedIds = state.stockAlerts?.newItemIds || new Set();

  const statsPill = document.getElementById("inventory-stats-pill");
  if (statsPill) {
    statsPill.textContent = `${exactInStockCount}/${inStockItems.length} Exact Size Match`;
  }
  const sizeSummary = document.getElementById("inventory-size-summary");
  if (sizeSummary) {
    sizeSummary.textContent = `Saved Sizes: ${formatSizeSummary(state.profile)}`;
  }
  renderInventoryFitChart(items);

  const filterRow = document.getElementById("inventory-filter-chips");
  if (filterRow) {
    filterRow.replaceChildren(
      ...CATALOG.inventoryFilters.map((filter) => {
        let label = filter;
        if (filter === "Wishlist" && wishlistCount > 0) label = `Wishlist (${wishlistCount})`;
        if (filter === "Alterations" && alterationsCount > 0) label = `Alterations (${alterationsCount})`;
        const btn = el("button", `filter-chip ${state.inventoryFilter === filter ? "active" : ""}`, label);
        btn.type = "button";
        btn.addEventListener("click", () => animateInventoryFilterChange(filter));
        return btn;
      })
    );
  }

  const audienceFiltered = items.filter((item) => {
    if (state.inventoryFilter === "Exact Size Match") {
      return item.inStock !== false && matchesItemSavedSizes(item, state.profile);
    }
    if (state.inventoryFilter === "Wishlist") {
      return Boolean(item.wishlist);
    }
    if (state.inventoryFilter === "Alterations") {
      return (item.alterationStatus && item.alterationStatus !== "None") || Boolean(item.alterationNote);
    }
    if (state.inventoryFilter === "Ladies" || state.inventoryFilter === "Girls" || state.inventoryFilter === "Teens") {
      return (item.audience || "").toLowerCase() === state.inventoryFilter.toLowerCase();
    }
    return true;
  });

  renderInventoryColorBar(items, audienceFiltered);

  const selectedColors = Array.isArray(state.inventoryColors) ? state.inventoryColors : [];
  const colorFiltered = selectedColors.length === 0
    ? audienceFiltered
    : audienceFiltered.filter((item) => matchesAnyInventoryColor(item.color, selectedColors));
  const filtered = state.inventoryFitFilter
    ? colorFiltered.filter((item) => matchesInventoryFitFilter(item, state.profile, state.inventoryFitFilter))
    : colorFiltered;

  const grid = document.getElementById("inventory-grid");
  const emptyEl = document.getElementById("inventory-empty-state");
  const emptyTitleEl = document.getElementById("inventory-empty-title");
  const emptyMsgEl = document.getElementById("inventory-empty-message");
  const emptyClearBtn = document.getElementById("inventory-empty-clear-btn");
  if (!grid || !emptyEl) return;

  const animateSwap = Boolean(state.inventoryAnimateCards);
  state.inventoryAnimateCards = false;
  const dirClass = state.inventoryFilterDirection < 0 ? "is-slide-backward" : "is-slide-forward";

  if (filtered.length === 0) {
    grid.classList.remove("is-transitioning-out", "is-slide-forward", "is-slide-backward");
    grid.replaceChildren();
    emptyEl.classList.remove("hidden", "is-slide-forward", "is-slide-backward");
    if (animateSwap) {
      // Force reflow so rapid filter switches replay the slide/fade entrance cleanly
      void emptyEl.offsetWidth;
      emptyEl.classList.add(dirClass);
    }
    const hasFilters = items.length > 0 && (state.inventoryFilter !== "All" || selectedColors.length > 0 || Boolean(state.inventoryFitFilter));
    const ct = getColorFilterI18n();
    if (emptyTitleEl) {
      emptyTitleEl.textContent = hasFilters ? ct.emptyTitle : "No Matching Boutique Stock";
    }
    if (emptyMsgEl) {
      emptyMsgEl.textContent = hasFilters
        ? ct.emptyBody
        : "Add a new boutique garment or switch your filter to view all local inventory items.";
    }
    if (emptyClearBtn) {
      emptyClearBtn.textContent = ct.clearAll;
      emptyClearBtn.classList.toggle("hidden", !hasFilters);
    }
    return;
  }

  if (emptyClearBtn) emptyClearBtn.classList.add("hidden");
  emptyEl.classList.add("hidden");
  emptyEl.classList.remove("is-slide-forward", "is-slide-backward");
  const cards = filtered.map((item, cardIdx) => {
    const isInStock = item.inStock !== false;
    const isWishlist = Boolean(item.wishlist);
    const isExactMatch = isInStock && matchesItemSavedSizes(item, state.profile);
    const isNewFitAlert = alertedIds.has(item.id);
    const card = el(
      "article",
      `inventory-card${isNewFitAlert ? " is-new-fit" : ""}${!isInStock ? " is-out-of-stock" : ""}`
    );
    card.style.setProperty("--inv-stagger", `${Math.min(cardIdx, 6) * 28}ms`);

    const mediaWrap = el("div", "inventory-card-media");
    const img = el("img", "inventory-card-img");
    img.src = resolveInventoryItemImage(item);
    img.alt = `Garment photo for ${item.name || "boutique item"}`;
    img.loading = "lazy";
    mediaWrap.append(img);

    const priceOverlay = el("span", "inventory-price-overlay", formatUsd(Number(item.priceUsd) || 0));
    mediaWrap.append(priceOverlay);
    if (!isInStock) {
      mediaWrap.append(el("span", "inventory-stock-overlay pill pill-rose", "Out of Stock"));
    }
    card.append(mediaWrap);

    const body = el("div", "inventory-card-body");

    const topRow = el("div", "inventory-card-top");
    const badges = el("div", "inventory-card-badges");
    if (isNewFitAlert) {
      badges.append(el("span", "new-fit-pill", "\u2605 New Fit"));
    }
    badges.append(el("span", "pill pill-sage", `${item.audience || "Ladies"} \u2022 ${item.category || "Garment"}`));
    if (isExactMatch) {
      badges.append(el("span", "pill pill-brass", "Exact Size Match"));
    }
    if (isWishlist) {
      badges.append(
        el(
          "span",
          `pill ${isInStock ? "wishlist-pill-ready" : "wishlist-pill-watch"}`,
          isInStock ? "Wishlist Ready" : "Watching Restock"
        )
      );
    }
    if (item.alterationStatus && item.alterationStatus !== "None") {
      const altClass =
        item.alterationStatus === "Needed"
          ? "alteration-pill-needed"
          : item.alterationStatus === "At Tailor"
            ? "alteration-pill-tailor"
            : "alteration-pill-done";
      badges.append(el("span", `pill ${altClass}`, `Tailor: ${item.alterationStatus}`));
    }
    topRow.append(badges);
    body.append(topRow);

    body.append(el("h3", "serif-title inventory-card-title", item.name));

    const metaRow = el("div", "inventory-meta-row");
    const colorChip = el("span", "tag-chip inventory-card-color-chip");
    const colorDot = el("span", "inventory-card-color-dot");
    colorDot.style.backgroundColor = resolveAtelierColorHex(item.color);
    colorChip.append(colorDot, document.createTextNode(item.color || "Neutral"));
    metaRow.append(
      el("span", "tag-chip", item.boutiqueName || "Local Atelier"),
      el("span", "tag-chip", `Size: ${item.sizeRange || "One Size"}`),
      colorChip
    );
    if (item.trendTag) {
      metaRow.append(el("span", "tag-chip", item.trendTag));
    }
    body.append(metaRow);

    if (item.coverageSummary) {
      body.append(el("div", "coverage-pill", item.coverageSummary));
    }
    if (item.desiredSizeNote) {
      body.append(el("div", "inventory-desired-note", `Desired size: ${item.desiredSizeNote}`));
    }
    const altCost = Math.max(0, Number(item.alterationCostUsd) || 0);
    if (item.alterationNote || altCost > 0) {
      const parts = [];
      if (item.alterationNote) parts.push(`Alteration: ${item.alterationNote}`);
      if (altCost > 0) parts.push(`+${formatUsd(altCost)} tailoring`);
      body.append(el("div", "inventory-alteration-note", parts.join(" • ")));
    }

    const footer = el("div", "inventory-card-footer");
    const statusText = el(
      "span",
      `small ${isInStock ? "muted" : ""}`,
      isInStock ? "In Stock locally" : "Restock to trigger size alert"
    );
    const actions = el("div", "inventory-card-actions");

    const wishBtn = el(
      "button",
      `btn btn-sm btn-outline${isWishlist ? " btn-wishlist-active" : ""}`,
      isWishlist ? "\u2665 Saved" : "\u2661 Wishlist"
    );
    wishBtn.type = "button";
    wishBtn.setAttribute("aria-pressed", isWishlist ? "true" : "false");
    wishBtn.addEventListener("click", () => handleToggleInventoryWishlist(item.id));

    const editBtn = el("button", "btn btn-sm btn-outline", "Edit");
    editBtn.type = "button";
    editBtn.addEventListener("click", () => openEditInventoryModal(item.id));

    const toggleBtn = el(
      "button",
      `btn btn-sm ${isInStock ? "btn-outline" : "btn-primary"}`,
      isInStock ? "Out of Stock" : "Restock"
    );
    toggleBtn.type = "button";
    toggleBtn.addEventListener("click", () => handleToggleInventoryStock(item.id));

    const delBtn = el("button", "btn btn-sm btn-ghost", "Remove");
    delBtn.type = "button";
    delBtn.addEventListener("click", () => handleDeleteInventoryItem(item.id));

    const addToBagBtn = el(
      "button",
      `btn btn-sm ${isInStock ? "btn-primary" : "btn-outline"}`,
      !isInStock
        ? "Out of Stock"
        : getBagQuantityForInventoryItem(item.id) > 0
          ? `${getBagI18n().inBag(getBagQuantityForInventoryItem(item.id))}`
          : getBagI18n().addToBag
    );
    addToBagBtn.type = "button";
    addToBagBtn.disabled = !isInStock;
    addToBagBtn.addEventListener("click", () => addInventoryItemToBag(item));

    actions.append(addToBagBtn, wishBtn, editBtn, toggleBtn, delBtn);
    footer.append(statusText, actions);
    body.append(footer);
    card.append(body);
    return card;
  });

  grid.classList.remove("is-transitioning-out", "is-slide-forward", "is-slide-backward");
  grid.replaceChildren(...cards);
  if (animateSwap) {
    void grid.offsetWidth;
    grid.classList.add(dirClass);
  }
}

function animateInventoryFilterChange(nextFilter, nextColors = undefined) {
  const prevFilter = state.inventoryFilter;
  const targetColors = nextColors === undefined ? state.inventoryColors : nextColors;
  const colorsChanged = JSON.stringify(targetColors || []) !== JSON.stringify(state.inventoryColors || []);
  if (nextFilter === prevFilter && !colorsChanged) return;

  const prevIdx = Math.max(0, CATALOG.inventoryFilters.indexOf(prevFilter));
  const nextIdx = Math.max(0, CATALOG.inventoryFilters.indexOf(nextFilter));
  const dir = nextIdx >= prevIdx ? 1 : -1;
  state.inventoryFilterDirection = dir;

  inventoryTransitionToken += 1;
  const token = inventoryTransitionToken;
  if (inventoryFilterTimer) {
    clearTimeout(inventoryFilterTimer);
    inventoryFilterTimer = null;
  }

  const prefersReduced =
    typeof window !== "undefined" &&
    typeof window.matchMedia === "function" &&
    window.matchMedia("(prefers-reduced-motion: reduce)").matches;

  const commitRender = () => {
    state.inventoryFilter = nextFilter;
    if (nextColors !== undefined) {
      state.inventoryColors = targetColors;
    }
    state.inventoryAnimateCards = !prefersReduced;
    renderInventory();
  };

  const grid = document.getElementById("inventory-grid");
  if (prefersReduced || !grid || grid.children.length === 0) {
    commitRender();
    return;
  }

  const isRtl = document.documentElement.getAttribute("dir") === "rtl";
  const exitDir = (dir >= 0 ? -1 : 1) * (isRtl ? -1 : 1);
  grid.style.setProperty("--inv-exit-dir", String(exitDir));
  grid.classList.remove("is-slide-forward", "is-slide-backward");
  grid.classList.add("is-transitioning-out");

  // Update active chip visual immediately for snappy tactile feedback
  const chipButtons = document.querySelectorAll("#inventory-filter-chips .filter-chip");
  chipButtons.forEach((btn, idx) => {
    btn.classList.toggle("active", CATALOG.inventoryFilters[idx] === nextFilter);
  });

  inventoryFilterTimer = setTimeout(() => {
    if (token !== inventoryTransitionToken) return;
    inventoryFilterTimer = null;
    commitRender();
  }, 115);
}

function handleToggleInventoryWishlist(itemId) {
  let targetItem = null;
  state.inventory = (state.inventory || []).map((item) => {
    if (item.id !== itemId) return item;
    targetItem = { ...item, wishlist: !item.wishlist };
    return targetItem;
  });
  saveInventoryToStorage(state.inventory);
  renderAll();
  if (targetItem) {
    showToast(
      targetItem.wishlist
        ? `Added "${targetItem.name}" to your restock wishlist.`
        : `Removed "${targetItem.name}" from your wishlist.`
    );
  }
}

function handleToggleInventoryStock(itemId) {
  let targetItem = null;
  state.inventory = (state.inventory || []).map((item) => {
    if (item.id !== itemId) return item;
    targetItem = { ...item, inStock: item.inStock === false };
    return targetItem;
  });
  saveInventoryToStorage(state.inventory);
  renderAll();
  if (targetItem) {
    if (targetItem.inStock && matchesItemSavedSizes(targetItem, state.profile)) {
      showToast(`Restocked "${targetItem.name}" \u2014 fits your exact saved sizes!`);
    } else if (targetItem.inStock) {
      showToast(`Restocked "${targetItem.name}".`);
    } else {
      showToast(`Marked "${targetItem.name}" out of stock.`);
    }
  }
}

function handleDeleteInventoryItem(itemId) {
  state.inventory = (state.inventory || []).filter((item) => item.id !== itemId);
  saveInventoryToStorage(state.inventory);
  renderAll();
  showToast("Removed item from Boutique Inventory.");
}

function renderPlanner() {
  const planner = state.planner || DEFAULT_PLANNER_STATE;
  const pendingCount = planner.shoppingList.filter((i) => !i.purchased).length;
  const navPlannerBadge = document.getElementById("nav-planner-badge");
  if (navPlannerBadge) {
    navPlannerBadge.textContent = pendingCount > 99 ? "99+" : String(pendingCount);
    navPlannerBadge.classList.toggle("hidden", pendingCount <= 0);
  }

  const isShopping = state.plannerSection !== "capsule";
  const tabShop = document.getElementById("planner-tab-shopping");
  const tabCap = document.getElementById("planner-tab-capsule");
  const panelShop = document.getElementById("planner-shopping-panel");
  const panelCap = document.getElementById("planner-capsule-panel");
  if (!tabShop || !panelShop || !panelCap) return;

  tabShop.classList.toggle("active", isShopping);
  tabShop.setAttribute("aria-selected", isShopping ? "true" : "false");
  tabCap.classList.toggle("active", !isShopping);
  tabCap.setAttribute("aria-selected", !isShopping ? "true" : "false");
  panelShop.classList.toggle("hidden", !isShopping);
  panelCap.classList.toggle("hidden", isShopping);

  renderPlannerShopping(planner);
  renderPlannerCapsule(planner);
}

const PLANNER_PROMO_I18N = {
  en: {
    applyInPlanner: "Apply in Planner",
    budgetOverview: "Budget Overview",
    budgetCap: (v) => `Budget Cap: ${v}`,
    editBudget: "Edit Budget",
    subtotal: "Original Subtotal",
    savingsLabel: (c, d) => `Promo ${c} (${d})`,
    planned: "Planned",
    netPlanned: "Net Planned",
    purchased: "Purchased",
    remaining: "Remaining",
    overBudget: "Over Budget",
    promoTitle: "Promo Code & Discounts",
    promoPlaceholder: "Enter code (e.g. NOOR20)",
    apply: "Apply",
    addItem: "+ Add Shopping Item",
    clearPurchased: "Clear Purchased",
    owned: "Owned",
    remove: "Remove",
    appliedMsg: (c, s) => `Code ${c} applied — saving ${s} on eligible items.`,
    minSpendHint: (s, b, c) => `Add ${s} more from ${b} to unlock ${c}.`,
    boutiqueHint: (b, c) => `Add items from ${b} to unlock ${c}.`,
    emptyListHint: (c) => `Add shopping list items to calculate savings for ${c}.`,
    inactiveHint: (c) => `Code ${c} is currently paused in Studio Offers.`,
    noValueHint: (c) => `Code ${c} has no numeric discount (e.g. 20% OFF or $25 OFF).`,
    invalidHint: (c) => `Code ${c} was not found in active Studio Offers.`,
    appliedToast: (c) => `Applied promo code ${c} in Planner.`,
    removedToast: (c) => `Removed promo code ${c}.`
  },
  ar: {
    applyInPlanner: "تطبيق في المخطط",
    budgetOverview: "نظرة عامة على الميزانية",
    budgetCap: (v) => `سقف الميزانية: ${v}`,
    editBudget: "تعديل الميزانية",
    subtotal: "المجموع الأصلي",
    savingsLabel: (c, d) => `كود ${c} (${d})`,
    planned: "المخطط",
    netPlanned: "الصافي المخطط",
    purchased: "المشترى",
    remaining: "المتبقي",
    overBudget: "تجاوز الميزانية",
    promoTitle: "أكواد الخصم والعروض",
    promoPlaceholder: "أدخل الكود (مثال NOOR20)",
    apply: "تطبيق",
    addItem: "+ إضافة قطعة للتسوق",
    clearPurchased: "مسح المشتريات",
    owned: "مملوك",
    remove: "حذف",
    appliedMsg: (c, s) => `تم تطبيق الكود ${c} — توفير ${s} على القطع المؤهلة.`,
    minSpendHint: (s, b, c) => `أضف ${s} أخرى من ${b} لتفعيل ${c}.`,
    boutiqueHint: (b, c) => `أضف قطعًا من ${b} لتفعيل الكود ${c}.`,
    emptyListHint: (c) => `أضف قطعًا لقائمة التسوق لحساب خصم ${c}.`,
    inactiveHint: (c) => `الكود ${c} متوقف حاليًا في عروض الاستوديو.`,
    noValueHint: (c) => `الكود ${c} لا يحتوي على قيمة خصم رقمية.`,
    invalidHint: (c) => `الكود ${c} غير موجود في العروض النشطة.`,
    appliedToast: (c) => `تم تطبيق الكود ${c} في المخطط.`,
    removedToast: (c) => `تم إزالة الكود ${c}.`
  },
  fr: {
    applyInPlanner: "Appliquer au Plan",
    budgetOverview: "Aperçu du Budget",
    budgetCap: (v) => `Plafond : ${v}`,
    editBudget: "Modifier",
    subtotal: "Sous-total initial",
    savingsLabel: (c, d) => `Code ${c} (${d})`,
    planned: "Prévu",
    netPlanned: "Net Prévu",
    purchased: "Acheté",
    remaining: "Restant",
    overBudget: "Dépassé",
    promoTitle: "Code Promo & Remises",
    promoPlaceholder: "Entrer un code (ex. NOOR20)",
    apply: "Appliquer",
    addItem: "+ Ajouter un Article",
    clearPurchased: "Effacer les Achats",
    owned: "Possédé",
    remove: "Retirer",
    appliedMsg: (c, s) => `Code ${c} appliqué — économie de ${s} sur les articles éligibles.`,
    minSpendHint: (s, b, c) => `Ajoutez ${s} de chez ${b} pour débloquer ${c}.`,
    boutiqueHint: (b, c) => `Ajoutez des articles de ${b} pour débloquer ${c}.`,
    emptyListHint: (c) => `Ajoutez des articles pour calculer la remise ${c}.`,
    inactiveHint: (c) => `Le code ${c} est actuellement en pause.`,
    noValueHint: (c) => `Le code ${c} n'a pas de remise chiffrée.`,
    invalidHint: (c) => `Code ${c} introuvable dans les offres actives.`,
    appliedToast: (c) => `Code promo ${c} appliqué au Planificateur.`,
    removedToast: (c) => `Code promo ${c} retiré.`
  },
  tr: {
    applyInPlanner: "Planlayıcıda Uygula",
    budgetOverview: "Bütçe Özeti",
    budgetCap: (v) => `Bütçe Limiti: ${v}`,
    editBudget: "Düzenle",
    subtotal: "İlk Ara Toplam",
    savingsLabel: (c, d) => `Kod ${c} (${d})`,
    planned: "Planlanan",
    netPlanned: "Net Planlanan",
    purchased: "Satın Alınan",
    remaining: "Kalan",
    overBudget: "Bütçe Aşıldı",
    promoTitle: "Promosyon Kodu & İndirimler",
    promoPlaceholder: "Kod girin (ör. NOOR20)",
    apply: "Uygula",
    addItem: "+ Alışveriş Ürünü Ekle",
    clearPurchased: "Alınanları Temizle",
    owned: "Mevcut",
    remove: "Kaldır",
    appliedMsg: (c, s) => `${c} uygulandı — uygun ürünlerde ${s} tasarruf.`,
    minSpendHint: (s, b, c) => `${c} için ${b} mağazasından ${s} daha ekleyin.`,
    boutiqueHint: (b, c) => `${c} kodunu açmak için ${b} ürünleri ekleyin.`,
    emptyListHint: (c) => `${c} tasarrufunu görmek için ürün ekleyin.`,
    inactiveHint: (c) => `${c} kodu şu anda duraklatıldı.`,
    noValueHint: (c) => `${c} kodunda sayısal indirim değeri yok.`,
    invalidHint: (c) => `${c} kodu aktif tekliflerde bulunamadı.`,
    appliedToast: (c) => `${c} kodu Planlayıcıda uygulandı.`,
    removedToast: (c) => `${c} kodu kaldırıldı.`
  },
  ur: {
    applyInPlanner: "پلانر میں لگائیں",
    budgetOverview: "بجٹ کا جائزہ",
    budgetCap: (v) => `بجٹ کی حد: ${v}`,
    editBudget: "بجٹ بدلیں",
    subtotal: "اصل مجموعہ",
    savingsLabel: (c, d) => `کوڈ ${c} (${d})`,
    planned: "منصوبہ بند",
    netPlanned: "خالص منصوبہ بند",
    purchased: "خریدا گیا",
    remaining: "باقی",
    overBudget: "بجٹ سے زیادہ",
    promoTitle: "پرومو کوڈ اور رعایت",
    promoPlaceholder: "کوڈ درج کریں (مثلاً NOOR20)",
    apply: "لاگو کریں",
    addItem: "+ خریداری آئٹم شامل کریں",
    clearPurchased: "خریدی ہوئی صاف کریں",
    owned: "موجود",
    remove: "ہٹائیں",
    appliedMsg: (c, s) => `کوڈ ${c} لاگو ہوگیا — اہل آئٹمز پر ${s} بچت۔`,
    minSpendHint: (s, b, c) => `${c} کے لیے ${b} سے مزید ${s} شامل کریں۔`,
    boutiqueHint: (b, c) => `${c} کے لیے ${b} کے آئٹمز شامل کریں۔`,
    emptyListHint: (c) => `${c} کی رعایت کے لیے آئٹمز شامل کریں۔`,
    inactiveHint: (c) => `کوڈ ${c} اس وقت روکا ہوا ہے۔`,
    noValueHint: (c) => `کوڈ ${c} میں عددی رعایت نہیں ہے۔`,
    invalidHint: (c) => `کوڈ ${c} فعال پیشکشوں میں نہیں ملا۔`,
    appliedToast: (c) => `پرومو کوڈ ${c} پلانر میں لاگو ہوگیا۔`,
    removedToast: (c) => `پرومو کوڈ ${c} ہٹا دیا گیا۔`
  }
};

function plannerPromoText() {
  return PLANNER_PROMO_I18N[state.language] || PLANNER_PROMO_I18N.en;
}

function normalizePromoCodeJs(raw) {
  return String(raw || "").trim().toUpperCase().replace(/\s+/g, "").slice(0, 24);
}

function parseDiscountJs(label) {
  const cleaned = String(label || "").trim();
  if (!cleaned) return null;
  const pctMatch = cleaned.match(/(\d+(?:\.\d+)?)\s*%/);
  if (pctMatch) {
    const pct = Number(pctMatch[1]);
    if (Number.isFinite(pct) && pct > 0 && pct <= 95) return { type: "percent", value: pct };
  }
  const flatMatch = cleaned.match(/(?:\$|USD\s*)(\d+(?:\.\d+)?)/i) || cleaned.match(/(\d+(?:\.\d+)?)\s*(?:USD|DOLLARS?)\s*OFF/i);
  if (flatMatch) {
    const flat = Number(flatMatch[1]);
    if (Number.isFinite(flat) && flat > 0) return { type: "flat", value: Math.min(50000, flat) };
  }
  return null;
}

function evaluatePromoDiscountJs(rawCode, promos, shoppingList) {
  const items = Array.isArray(shoppingList) ? shoppingList : [];
  const rawSubtotalUsd = items.reduce((s, i) => s + Math.max(0, Number(i.priceUsd) || 0), 0);
  const code = normalizePromoCodeJs(rawCode);
  if (!code) {
    return { code: "", normalizedCode: "", promo: null, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd, netTotalUsd: rawSubtotalUsd, statusKind: "NONE", minSpendShortfallUsd: 0 };
  }
  const promo = (promos || []).find((p) => normalizePromoCodeJs(p.code) === code);
  if (!promo) {
    return { code, normalizedCode: code, promo: null, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd, netTotalUsd: rawSubtotalUsd, statusKind: "INVALID_CODE", minSpendShortfallUsd: 0 };
  }
  if (!promo.active) {
    return { code, normalizedCode: code, promo, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd, netTotalUsd: rawSubtotalUsd, statusKind: "INACTIVE", minSpendShortfallUsd: 0 };
  }
  const parsed = parseDiscountJs(promo.discountLabel);
  if (!parsed) {
    return { code, normalizedCode: code, promo, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd, netTotalUsd: rawSubtotalUsd, statusKind: "NO_NUMERIC_VALUE", minSpendShortfallUsd: 0 };
  }
  if (items.length === 0) {
    return { code, normalizedCode: code, promo, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd: 0, netTotalUsd: 0, statusKind: "EMPTY_LIST", minSpendShortfallUsd: 0 };
  }
  const promoBoutique = String(promo.boutiqueName || "").trim().toLowerCase();
  const isWide = !promoBoutique || ["all", "all boutiques", "any", "any boutique", "local atelier", "storewide"].includes(promoBoutique);
  const eligibleItems = isWide
    ? items
    : items.filter((it) => {
        const itemB = String(it.boutiqueName || "").trim().toLowerCase();
        return Boolean(itemB) && (itemB.includes(promoBoutique) || promoBoutique.includes(itemB));
      });
  if (eligibleItems.length === 0) {
    return { code, normalizedCode: code, promo, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd, netTotalUsd: rawSubtotalUsd, statusKind: "BOUTIQUE_NO_MATCH", minSpendShortfallUsd: 0 };
  }
  const eligibleSubtotalUsd = eligibleItems.reduce((s, i) => s + Math.max(0, Number(i.priceUsd) || 0), 0);
  const minSpend = Number(promo.minSpendUsd) || 0;
  if (eligibleSubtotalUsd + 0.004 < minSpend) {
    return { code, normalizedCode: code, promo, isEligible: false, hasDiscount: false, discountUsd: 0, rawSubtotalUsd, netTotalUsd: rawSubtotalUsd, statusKind: "MIN_SPEND_NOT_MET", minSpendShortfallUsd: Math.max(0, minSpend - eligibleSubtotalUsd) };
  }
  const rawDiscount = parsed.type === "percent" ? eligibleSubtotalUsd * (parsed.value / 100) : parsed.value;
  const discountUsd = Math.max(0, Math.min(eligibleSubtotalUsd, rawDiscount));
  return {
    code,
    normalizedCode: code,
    promo,
    isEligible: true,
    hasDiscount: discountUsd > 0.004,
    discountUsd,
    rawSubtotalUsd,
    netTotalUsd: Math.max(0, rawSubtotalUsd - discountUsd),
    statusKind: "APPLIED",
    minSpendShortfallUsd: 0
  };
}

function applyPlannerPromoCode(rawCode, switchToPlanner) {
  const code = normalizePromoCodeJs(rawCode);
  if (!code) return;
  if (!state.planner) state.planner = structuredCloneFallback(DEFAULT_PLANNER_STATE);
  state.planner.appliedPromoCode = code;
  savePlannerToStorage(state.planner);
  const input = document.getElementById("planner-promo-input");
  if (input) input.value = code;
  if (switchToPlanner && typeof switchView === "function") {
    state.plannerSection = "shopping";
    switchView("planner");
  }
  renderPlanner();
  showToast(plannerPromoText().appliedToast(code));
}

function clearPlannerPromoCode() {
  if (!state.planner) return;
  const prev = state.planner.appliedPromoCode;
  state.planner.appliedPromoCode = "";
  savePlannerToStorage(state.planner);
  const input = document.getElementById("planner-promo-input");
  if (input) input.value = "";
  renderPlanner();
  if (prev) showToast(plannerPromoText().removedToast(prev));
}

function renderPlannerShopping(planner) {
  const pt = plannerPromoText();
  const bt = getBagI18n();
  const items = planner.shoppingList || [];
  const cap = Number(planner.budgetCapUsd) || 350;
  const promos = state.promoState?.promos || DEFAULT_PROMOS;
  const evalRes = evaluatePromoDiscountJs(planner.appliedPromoCode || "", promos, items);
  const alterationTotal = items.reduce((s, i) => s + Math.max(0, Number(i.alterationCostUsd) || 0), 0);
  const planned = evalRes.netTotalUsd + alterationTotal;
  const hasDiscount = evalRes.isEligible && evalRes.discountUsd > 0.004;
  const purchased = items.filter((i) => i.purchased).reduce((s, i) => s + Math.max(0, Number(i.priceUsd) || 0) + Math.max(0, Number(i.alterationCostUsd) || 0), 0);
  const remaining = cap - planned;
  const isOver = remaining < -0.005;
  const pct = cap > 0 ? Math.min(100, Math.round((planned / cap) * 100)) : 0;

  const setText = (id, text) => {
    const node = document.getElementById(id);
    if (node) node.textContent = text;
  };
  setText("planner-budget-overview-heading", pt.budgetOverview);
  setText("planner-budget-cap-label", pt.budgetCap(formatUsd(cap)));
  setText("planner-edit-budget-btn", pt.editBudget);
  setText("planner-planned-label", hasDiscount ? pt.netPlanned : pt.planned);
  setText("planner-purchased-label", pt.purchased);
  setText("planner-promo-title", pt.promoTitle);
  setText("planner-promo-apply-btn", pt.apply);
  setText("planner-add-item-btn", pt.addItem);
  setText("planner-clear-purchased-btn", pt.clearPurchased);
  const promoInput = document.getElementById("planner-promo-input");
  if (promoInput) {
    promoInput.placeholder = pt.promoPlaceholder;
    if (promoInput !== document.activeElement && promoInput.value !== (planner.appliedPromoCode || "")) {
      promoInput.value = planner.appliedPromoCode || "";
    }
  }

  const breakdownEl = document.getElementById("planner-discount-breakdown");
  const promoRowsEl = document.getElementById("planner-promo-rows");
  const altRowEl = document.getElementById("planner-alterations-row");
  if (breakdownEl) {
    breakdownEl.classList.toggle("hidden", !hasDiscount && alterationTotal <= 0);
    if (promoRowsEl) {
      promoRowsEl.classList.toggle("hidden", !hasDiscount);
    }
    if (hasDiscount && evalRes.promo) {
      setText("planner-subtotal-label", pt.subtotal);
      setText("planner-subtotal-value", formatUsd(evalRes.rawSubtotalUsd));
      setText("planner-savings-label", pt.savingsLabel(evalRes.code, evalRes.promo.discountLabel));
      setText("planner-savings-value", `-${formatUsd(evalRes.discountUsd)}`);
    }
    if (altRowEl) {
      altRowEl.classList.toggle("hidden", alterationTotal <= 0);
      if (alterationTotal > 0) {
        setText("planner-alterations-label", bt.estAlterations);
        setText("planner-alterations-value", `+${formatUsd(alterationTotal)}`);
      }
    }
  }

  const fill = document.getElementById("planner-budget-fill");
  fill.style.width = `${pct}%`;
  fill.classList.toggle("is-over", isOver);
  document.getElementById("planner-budget-track").setAttribute("aria-valuenow", String(pct));

  document.getElementById("planner-metric-planned").textContent = formatUsd(planned);
  document.getElementById("planner-metric-purchased").textContent = formatUsd(purchased);
  document.getElementById("planner-metric-remaining").textContent = formatUsd(remaining);
  document.getElementById("planner-remaining-label").textContent = isOver ? pt.overBudget : pt.remaining;
  const remTile = document.getElementById("planner-remaining-tile");
  remTile.classList.toggle("metric-error-soft", isOver);
  remTile.classList.toggle("metric-brass-soft", !isOver);

  // Promo quick chips & validation status
  const chipsEl = document.getElementById("planner-promo-chips");
  if (chipsEl) {
    const activePromos = promos.filter((p) => p.active);
    chipsEl.replaceChildren(
      ...activePromos.map((p) => {
        const isSel = normalizePromoCodeJs(planner.appliedPromoCode) === normalizePromoCodeJs(p.code);
        const btn = el("button", `filter-chip planner-promo-chip${isSel ? " active" : ""}`, `${p.code} \u2022 ${p.discountLabel}`);
        btn.type = "button";
        btn.addEventListener("click", () => {
          if (isSel) clearPlannerPromoCode();
          else applyPlannerPromoCode(p.code, false);
        });
        return btn;
      })
    );
  }

  const statusEl = document.getElementById("planner-promo-status");
  if (statusEl) {
    if (!evalRes.code) {
      statusEl.classList.add("hidden");
    } else {
      statusEl.classList.remove("hidden", "is-applied", "is-warning", "is-error");
      let msg = "";
      if (evalRes.statusKind === "APPLIED") {
        statusEl.classList.add("is-applied");
        msg = pt.appliedMsg(evalRes.code, formatUsd(evalRes.discountUsd));
      } else if (evalRes.statusKind === "MIN_SPEND_NOT_MET") {
        statusEl.classList.add("is-warning");
        msg = pt.minSpendHint(formatUsd(evalRes.minSpendShortfallUsd), evalRes.promo?.boutiqueName || "", evalRes.code);
      } else if (evalRes.statusKind === "BOUTIQUE_NO_MATCH") {
        statusEl.classList.add("is-warning");
        msg = pt.boutiqueHint(evalRes.promo?.boutiqueName || "", evalRes.code);
      } else if (evalRes.statusKind === "EMPTY_LIST") {
        statusEl.classList.add("is-warning");
        msg = pt.emptyListHint(evalRes.code);
      } else if (evalRes.statusKind === "INACTIVE") {
        statusEl.classList.add("is-error");
        msg = pt.inactiveHint(evalRes.code);
      } else if (evalRes.statusKind === "NO_NUMERIC_VALUE") {
        statusEl.classList.add("is-warning");
        msg = pt.noValueHint(evalRes.code);
      } else {
        statusEl.classList.add("is-error");
        msg = pt.invalidHint(evalRes.code);
      }
      setText("planner-promo-status-text", msg);
    }
  }

  const hasPurchased = items.some((i) => i.purchased);
  document.getElementById("planner-clear-purchased-btn").classList.toggle("hidden", !hasPurchased);

  const listEl = document.getElementById("planner-shopping-list");
  const emptyEl = document.getElementById("planner-shopping-empty");
  emptyEl.classList.toggle("hidden", items.length > 0);
  if (items.length === 0) {
    listEl.replaceChildren();
    return;
  }

  listEl.replaceChildren(
    ...items.map((item) => {
      const row = el("div", `planner-row-card${item.purchased ? " is-checked" : ""}`);
      const cb = document.createElement("input");
      cb.type = "checkbox";
      cb.className = "planner-row-check";
      cb.checked = Boolean(item.purchased);
      cb.setAttribute("aria-label", `Mark ${item.name} purchased`);
      cb.addEventListener("change", () => {
        state.planner.shoppingList = state.planner.shoppingList.map((x) =>
          x.id === item.id ? { ...x, purchased: !x.purchased } : x
        );
        savePlannerToStorage(state.planner);
        renderPlanner();
      });

      const body = el("div", "planner-row-body");
      body.append(el("span", "planner-row-title", item.name));
      const meta = [item.boutiqueName || "Local Boutique", item.sizeNote, item.sourceOutfitTitle !== "Custom" ? item.sourceOutfitTitle : ""]
        .filter(Boolean)
        .join(" \u2022 ");
      body.append(el("span", "planner-row-sub", meta));

      const priceCol = el("div", "planner-price-col");
      const price = el(
        "span",
        `detail-piece-price${Number(item.priceUsd) <= 0 ? " is-owned" : ""}`,
        Number(item.priceUsd) <= 0 ? pt.owned : formatUsd(item.priceUsd)
      );
      priceCol.append(price);
      const itemAlt = Math.max(0, Number(item.alterationCostUsd) || 0);
      if (itemAlt > 0) {
        priceCol.append(el("span", "bag-item-alteration-tag", bt.tailoringTag(formatUsd(itemAlt))));
      }

      const delBtn = el("button", "btn btn-sm btn-ghost", pt.remove);
      delBtn.type = "button";
      delBtn.addEventListener("click", () => {
        state.planner.shoppingList = state.planner.shoppingList.filter((x) => x.id !== item.id);
        savePlannerToStorage(state.planner);
        renderPlanner();
      });

      row.append(cb, body, priceCol, delBtn);
      return row;
    })
  );
}

function renderPlannerCapsule(planner) {
  const cap = planner.capsule;
  const nameInput = document.getElementById("capsule-trip-name-input");
  if (nameInput && nameInput !== document.activeElement && nameInput.value !== cap.tripName) {
    nameInput.value = cap.tripName;
  }
  document.getElementById("capsule-days-label").textContent = `${cap.daysCount} day${cap.daysCount === 1 ? "" : "s"}`;

  const climateRow = document.getElementById("capsule-climate-chips");
  climateRow.replaceChildren(
    ...CATALOG.tripClimates.map((climate) => {
      const btn = el("button", `filter-chip ${cap.climate === climate ? "active" : ""}`, climate);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.planner.capsule.climate = climate;
        savePlannerToStorage(state.planner);
        renderPlannerCapsule(state.planner);
      });
      return btn;
    })
  );

  const includedSet = new Set(cap.includedOutfitIds || []);
  const selectedCount = state.closet.filter((o) => includedSet.has(o.id)).length;
  document.getElementById("capsule-selected-count-pill").textContent = `${selectedCount} selected`;

  const selectorEl = document.getElementById("capsule-outfits-selector");
  if (state.closet.length === 0) {
    selectorEl.replaceChildren(el("p", "small muted", "Save outfits to My Closet first to include them in your trip packing capsule."));
  } else {
    selectorEl.replaceChildren(
      ...state.closet.map((outfit) => {
        const checked = includedSet.has(outfit.id);
        const row = el("div", `planner-row-card${checked ? "" : ""}`);
        const cb = document.createElement("input");
        cb.type = "checkbox";
        cb.className = "planner-row-check";
        cb.checked = checked;
        cb.addEventListener("change", () => toggleOutfitInCapsule(outfit.id, outfit.title));

        const body = el("div", "planner-row-body");
        body.append(
          el("span", "planner-row-title", outfit.title),
          el("span", "planner-row-sub", `${outfit.occasion || "Curated"} \u2022 ${(outfit.matchedPieces || []).length} pieces`)
        );
        row.append(cb, body);
        return row;
      })
    );
  }

  const packingList = buildPackingListJs(cap, state.closet);
  const packedCount = packingList.filter((e) => e.packed).length;
  const packPct = packingList.length > 0 ? Math.round((packedCount / packingList.length) * 100) : 0;
  document.getElementById("capsule-packed-progress-label").textContent = `${packedCount} / ${packingList.length} packed`;
  document.getElementById("capsule-packed-progress-fill").style.width = `${packPct}%`;

  const packListEl = document.getElementById("capsule-packing-list");
  if (packingList.length === 0) {
    packListEl.replaceChildren(el("p", "small muted", "Select outfits above or add custom travel essentials to build your packing list."));
    return;
  }

  packListEl.replaceChildren(
    ...packingList.map((entry) => {
      const row = el("div", `planner-row-card${entry.packed ? " is-checked" : ""}`);
      const cb = document.createElement("input");
      cb.type = "checkbox";
      cb.className = "planner-row-check";
      cb.checked = entry.packed;
      cb.addEventListener("change", () => {
        const set = new Set(state.planner.capsule.packedItemKeys || []);
        if (set.has(entry.key)) set.delete(entry.key);
        else set.add(entry.key);
        state.planner.capsule.packedItemKeys = Array.from(set);
        savePlannerToStorage(state.planner);
        renderPlannerCapsule(state.planner);
      });

      const body = el("div", "planner-row-body");
      body.append(el("span", "planner-row-title", entry.label));
      const sub = entry.sourceOutfits.length > 0
        ? `${entry.category} \u2022 ${entry.sourceOutfits.join(", ")}`
        : entry.category;
      body.append(el("span", "planner-row-sub", sub));

      const qty = el("span", "pill pill-brass", entry.qtyHint);
      row.append(cb, body, qty);

      if (entry.isCustom) {
        const rm = el("button", "btn btn-sm btn-ghost", "Remove");
        rm.type = "button";
        rm.addEventListener("click", () => {
          state.planner.capsule.customItems = state.planner.capsule.customItems.filter(
            (x) => x.toLowerCase() !== entry.label.toLowerCase()
          );
          state.planner.capsule.packedItemKeys = state.planner.capsule.packedItemKeys.filter((k) => k !== entry.key);
          savePlannerToStorage(state.planner);
          renderPlannerCapsule(state.planner);
        });
        row.append(rm);
      }
      return row;
    })
  );
}

function addShoppingItemsFromOutfit(outfit) {
  const breakdown = estimateOutfitPriceBreakdownJs(outfit);
  const existingKeys = new Set(
    (state.planner.shoppingList || []).map((i) => `${i.name.trim().toLowerCase()}|${(i.sourceOutfitTitle || "").trim().toLowerCase()}`)
  );
  let added = 0;
  breakdown.pieces.forEach((p) => {
    const key = `${p.displayName.trim().toLowerCase()}|${String(outfit.title || "").trim().toLowerCase()}`;
    if (existingKeys.has(key)) return;
    existingKeys.add(key);
    state.planner.shoppingList.unshift({
      id: `shop-${Date.now()}-${Math.random().toString(36).slice(2, 6)}`,
      name: p.displayName,
      boutiqueName: p.boutiqueName,
      priceUsd: p.priceUsd,
      sizeNote: p.sizeRange || (p.category === "Bottom" ? state.profile.bottomSize : state.profile.topSize),
      sourceOutfitTitle: outfit.title,
      category: p.category,
      purchased: Boolean(p.isOwnedOrCloset)
    });
    added += 1;
  });
  savePlannerToStorage(state.planner);
  renderPlanner();
  if (added > 0) {
    showToast(`Added ${added} piece${added === 1 ? "" : "s"} from "${outfit.title}" to Shopping List.`);
  } else {
    showToast(`Pieces from "${outfit.title}" are already on your Shopping List.`);
  }
}

function toggleOutfitInCapsule(outfitId, outfitTitle = "") {
  const set = new Set(state.planner.capsule.includedOutfitIds || []);
  let added = false;
  if (set.has(outfitId)) {
    set.delete(outfitId);
  } else {
    set.add(outfitId);
    added = true;
  }
  state.planner.capsule.includedOutfitIds = Array.from(set);
  savePlannerToStorage(state.planner);
  renderPlanner();
  if (outfitTitle) {
    showToast(added ? `Added "${outfitTitle}" to Travel Capsule.` : `Removed "${outfitTitle}" from Travel Capsule.`);
  }
}

function renderAll() {
  state.stockAlerts = evaluateExactSizeStockAlerts(state.inventory, state.profile);
  renderStockAlertIndicators();
  renderPromoBanner();
  renderMastheadAndCharter();
  renderDailyEdit();
  renderComposerControls();
  renderComposerResults();
  renderInventory();
  renderCloset();
  renderPlanner();
  renderShoppingBag();
  requestAnimationFrame(updateScrollNavState);
}

/* Shopping Bag / Cart */
const SHOPPING_BAG_I18N = {
  en: {
    bag: "Bag",
    title: "Shopping Bag",
    subtitle: "Local boutique reserve & promo calculator",
    addToBag: "Add to Bag",
    inBag: (n) => `In Bag (${n})`,
    emptyTitle: "Your Bag is Empty",
    emptyBody: "Add in-stock garments from Boutique Stock to calculate totals, apply promo codes, and build a reservation summary.",
    browse: "Browse Boutique",
    clear: "Clear",
    subtotal: "Subtotal",
    total: "Estimated Total",
    toPlanner: "To Planner",
    reserve: "Reserve Summary",
    receiptTitle: "Reservation Summary Ready",
    receiptBody: "Share this list with your local boutique to hold pieces for pickup. No payment is charged online.",
    copy: "Copy Summary",
    clearBag: "Clear Bag",
    promoTitle: "Promo Code & Discounts",
    apply: "Apply",
    removedToast: "Removed item from Shopping Bag.",
    copiedToast: "Copied bag summary to clipboard.",
    tabBag: "Bag",
    tabReservations: "Reservations",
    estAlterations: "Est. Alterations",
    tailoringTag: (amt) => `+${amt} tailoring`,
    pickupNotesLabel: "Pickup Notes (optional)",
    pickupNotesHint: "e.g., Picking up Friday afternoon",
    pickupSlotLabel: "Pickup Slot (optional)",
    pickupSlotNone: "No slot scheduled",
    pickupSlotClear: "Clear",
    pickupSlotSharePrefix: "Pickup Slot",
    pickupSlotUpdatedToast: "Pickup slot updated.",
    saveReservation: "Save Reservation",
    reservationsEmptyTitle: "No Reservations Yet",
    reservationsEmptyBody: "Save a reservation summary from your shopping bag to track pickup status, boutique notes, and estimated tailoring costs.",
    statusPending: "Pending",
    statusConfirmed: "Confirmed",
    statusReady: "Ready for Pickup",
    statusPickedUp: "Picked Up",
    statusCancelled: "Cancelled",
    savedReservationToast: (code) => `Saved boutique reservation #${code}.`,
    deletedReservationToast: "Removed reservation from history.",
    notesPrefix: (notes) => `Pickup notes: ${notes}`,
    deleteBtn: "Delete",
    fitFilterActive: (label) => `Fit Filter: ${label}`,
    googleCalendarBtn: "Google Calendar",
    appleCalendarBtn: "Apple Calendar (.ics)",
    exportAllCalendarBtn: (n) => `Export all fittings (${n})`,
    calendarNeedSlotToast: "Pick a pickup date and time first to add this fitting to your calendar.",
    calendarExportedToast: "Downloaded calendar invite (.ics) with 24h & 2h reminders."
  },
  ar: {
    bag: "الحقيبة",
    title: "حقيبة التسوق",
    subtitle: "ملخص حجز البوتيك وحاسبة الخصم",
    addToBag: "أضف للحقيبة",
    inBag: (n) => `بالحقيبة (${n})`,
    emptyTitle: "حقيبتك فارغة",
    emptyBody: "أضف القطع المتوفرة من مخزون البوتيك لحساب الإجمالي وتطبيق أكواد الخصم وإنشاء ملخص حجز.",
    browse: "تصفح البوتيك",
    clear: "مسح",
    subtotal: "المجموع الفرعي",
    total: "الإجمالي التقديري",
    toPlanner: "للمخطط",
    reserve: "ملخص الحجز",
    receiptTitle: "ملخص الحجز جاهز",
    receiptBody: "شارك هذه القائمة مع البوتيك المحلي لحجز القطع للاستلام. لا يتم تحصيل أي مبلغ عبر الإنترنت.",
    copy: "نسخ الملخص",
    clearBag: "إفراغ الحقيبة",
    promoTitle: "كود الخصم والخصومات",
    apply: "تطبيق",
    removedToast: "تمت إزالة القطعة من حقيبة التسوق.",
    copiedToast: "تم نسخ ملخص الحقيبة.",
    tabBag: "الحقيبة",
    tabReservations: "الحجوزات",
    estAlterations: "التعديلات التقديرية",
    tailoringTag: (amt) => `+${amt} خياطة`,
    pickupNotesLabel: "ملاحظات الاستلام (اختياري)",
    pickupNotesHint: "مثال: الاستلام عصر الجمعة",
    pickupSlotLabel: "موعد الاستلام (اختياري)",
    pickupSlotNone: "لم يُحدد موعد",
    pickupSlotClear: "مسح",
    pickupSlotSharePrefix: "موعد الاستلام",
    pickupSlotUpdatedToast: "تم تحديث موعد الاستلام.",
    saveReservation: "حفظ الحجز",
    reservationsEmptyTitle: "لا توجد حجوزات بعد",
    reservationsEmptyBody: "احفظ ملخص الحجز من حقيبتك لتتبع حالة الاستلام والملاحظات وتكاليف التعديل.",
    statusPending: "قيد الانتظار",
    statusConfirmed: "مؤكد",
    statusReady: "جاهز للاستلام",
    statusPickedUp: "تم الاستلام",
    statusCancelled: "ملغى",
    savedReservationToast: (code) => `تم حفظ الحجز #${code}.`,
    deletedReservationToast: "تم حذف الحجز من السجل.",
    notesPrefix: (notes) => `ملاحظات الاستلام: ${notes}`,
    deleteBtn: "حذف",
    fitFilterActive: (label) => `تصفية الملاءمة: ${label}`,
    googleCalendarBtn: "تقويم Google",
    appleCalendarBtn: "تقويم Apple (.ics)",
    exportAllCalendarBtn: (n) => `تصدير جميع المواعيد (${n})`,
    calendarNeedSlotToast: "اختر تاريخ ووقت الاستلام أولاً لإضافة الموعد للتقويم.",
    calendarExportedToast: "تم تنزيل دعوة التقويم (.ics) مع تذكير قبل ٢٤ ساعة وساعتين."
  },
  fr: {
    bag: "Panier",
    title: "Panier",
    subtitle: "Réservation boutique & calcul de remise",
    addToBag: "Ajouter",
    inBag: (n) => `Au panier (${n})`,
    emptyTitle: "Votre panier est vide",
    emptyBody: "Ajoutez des pièces disponibles du stock boutique pour calculer vos totaux, appliquer un code promo et préparer votre réservation.",
    browse: "Parcourir le stock",
    clear: "Vider",
    subtotal: "Sous-total",
    total: "Total estimé",
    toPlanner: "Planificateur",
    reserve: "Réserver",
    receiptTitle: "Résumé de réservation prêt",
    receiptBody: "Partagez cette liste avec votre boutique locale pour mettre les pièces de côté. Aucun paiement en ligne.",
    copy: "Copier",
    clearBag: "Vider le panier",
    promoTitle: "Code promo & remises",
    apply: "Appliquer",
    removedToast: "Article retiré du panier.",
    copiedToast: "Résumé du panier copié.",
    tabBag: "Panier",
    tabReservations: "Réservations",
    estAlterations: "Retouches est.",
    tailoringTag: (amt) => `+${amt} retouche`,
    pickupNotesLabel: "Notes de retrait (optionnel)",
    pickupNotesHint: "ex. Retrait vendredi après-midi",
    pickupSlotLabel: "Créneau de retrait (optionnel)",
    pickupSlotNone: "Aucun créneau défini",
    pickupSlotClear: "Effacer",
    pickupSlotSharePrefix: "Créneau de retrait",
    pickupSlotUpdatedToast: "Créneau de retrait mis à jour.",
    saveReservation: "Enregistrer la réservation",
    reservationsEmptyTitle: "Aucune réservation",
    reservationsEmptyBody: "Enregistrez un résumé depuis votre panier pour suivre le statut de retrait et les frais de retouche.",
    statusPending: "En attente",
    statusConfirmed: "Confirmée",
    statusReady: "Prête à retirer",
    statusPickedUp: "Récupérée",
    statusCancelled: "Annulée",
    savedReservationToast: (code) => `Réservation #${code} enregistrée.`,
    deletedReservationToast: "Réservation supprimée de l’historique.",
    notesPrefix: (notes) => `Notes de retrait : ${notes}`,
    deleteBtn: "Supprimer",
    fitFilterActive: (label) => `Filtre coupe : ${label}`,
    googleCalendarBtn: "Google Agenda",
    appleCalendarBtn: "Apple Calendar (.ics)",
    exportAllCalendarBtn: (n) => `Tout exporter (${n})`,
    calendarNeedSlotToast: "Choisissez d’abord une date et une heure de retrait pour ajouter ce rendez-vous.",
    calendarExportedToast: "Invitation calendrier (.ics) téléchargée avec rappels 24h et 2h."
  },
  tr: {
    bag: "Sepet",
    title: "Alışveriş Sepeti",
    subtitle: "Butik rezervasyonu ve indirim hesaplayıcı",
    addToBag: "Sepete Ekle",
    inBag: (n) => `Sepette (${n})`,
    emptyTitle: "Sepetiniz Boş",
    emptyBody: "Toplam tutarı hesaplamak, promosyon kodu uygulamak ve rezervasyon özeti oluşturmak için stoktaki ürünleri ekleyin.",
    browse: "Butiğe Göz At",
    clear: "Temizle",
    subtotal: "Ara Toplam",
    total: "Tahmini Toplam",
    toPlanner: "Planlayıcıya",
    reserve: "Rezerve Et",
    receiptTitle: "Rezervasyon Özeti Hazır",
    receiptBody: "Parçaları ayırtmak için bu listeyi yerel butiğinizle paylaşın. Çevrimiçi ödeme alınmaz.",
    copy: "Özeti Kopyala",
    clearBag: "Sepeti Temizle",
    promoTitle: "Promosyon Kodu ve İndirimler",
    apply: "Uygula",
    removedToast: "Ürün sepetten kaldırıldı.",
    copiedToast: "Sepet özeti panoya kopyalandı.",
    tabBag: "Sepet",
    tabReservations: "Rezervasyonlar",
    estAlterations: "Tahmini Tadilat",
    tailoringTag: (amt) => `+${amt} tadilat`,
    pickupNotesLabel: "Teslim Alma Notu (isteğe bağlı)",
    pickupNotesHint: "örn. Cuma öğleden sonra teslim",
    pickupSlotLabel: "Teslim Zamanı (isteğe bağlı)",
    pickupSlotNone: "Zaman seçilmedi",
    pickupSlotClear: "Temizle",
    pickupSlotSharePrefix: "Teslim Zamanı",
    pickupSlotUpdatedToast: "Teslim zamanı güncellendi.",
    saveReservation: "Rezervasyonu Kaydet",
    reservationsEmptyTitle: "Henüz Rezervasyon Yok",
    reservationsEmptyBody: "Teslim durumunu ve tadilat maliyetlerini takip etmek için sepet özetini kaydedin.",
    statusPending: "Bekliyor",
    statusConfirmed: "Onaylandı",
    statusReady: "Teslime Hazır",
    statusPickedUp: "Teslim Alındı",
    statusCancelled: "İptal Edildi",
    savedReservationToast: (code) => `Rezervasyon #${code} kaydedildi.`,
    deletedReservationToast: "Rezervasyon geçmişten silindi.",
    notesPrefix: (notes) => `Teslim notu: ${notes}`,
    deleteBtn: "Sil",
    fitFilterActive: (label) => `Uyum Filtresi: ${label}`,
    googleCalendarBtn: "Google Takvim",
    appleCalendarBtn: "Apple Takvim (.ics)",
    exportAllCalendarBtn: (n) => `Tümünü aktar (${n})`,
    calendarNeedSlotToast: "Takvime eklemek için önce teslim tarih ve saatini seçin.",
    calendarExportedToast: "24 sa ve 2 sa hatırlatmalı takvim daveti (.ics) indirildi."
  },
  ur: {
    bag: "بیگ",
    title: "شاپنگ بیگ",
    subtitle: "بوتیک ریزرو اور پرومو کیلکولیٹر",
    addToBag: "بیگ میں شامل کریں",
    inBag: (n) => `بیگ میں (${n})`,
    emptyTitle: "آپ کا بیگ خالی ہے",
    emptyBody: "کل قیمت کا حساب لگانے، پرومو کوڈ لاگو کرنے اور ریزرویشن خلاصہ بنانے کے لیے دستیاب ملبوسات شامل کریں۔",
    browse: "بوتیک دیکھیں",
    clear: "صاف کریں",
    subtotal: "ذیلی کل",
    total: "اندازاً کل",
    toPlanner: "پلانر میں",
    reserve: "ریزرو خلاصہ",
    receiptTitle: "ریزرویشن خلاصہ تیار ہے",
    receiptBody: "ملبوسات محفوظ کرانے کے لیے یہ فہرست مقامی بوتیک سے شیئر کریں۔ آن لائن ادائیگی نہیں لی جاتی۔",
    copy: "خلاصہ کاپی کریں",
    clearBag: "بیگ خالی کریں",
    promoTitle: "پرومو کوڈ اور رعایت",
    apply: "لاگو کریں",
    removedToast: "لباس بیگ سے ہٹا دیا گیا۔",
    copiedToast: "بیگ خلاصہ کاپی ہو گیا۔",
    tabBag: "بیگ",
    tabReservations: "ریزرویشنز",
    estAlterations: "اندازاً سلائی / ترمیم",
    tailoringTag: (amt) => `+${amt} سلائی`,
    pickupNotesLabel: "وصولی کے نوٹس (اختیاری)",
    pickupNotesHint: "مثال: جمعہ سہ پہر وصولی",
    pickupSlotLabel: "وصولی کا وقت (اختیاری)",
    pickupSlotNone: "کوئی وقت منتخب نہیں",
    pickupSlotClear: "صاف کریں",
    pickupSlotSharePrefix: "وصولی کا وقت",
    pickupSlotUpdatedToast: "وصولی کا وقت اپ ڈیٹ ہو گیا۔",
    saveReservation: "ریزرویشن محفوظ کریں",
    reservationsEmptyTitle: "ابھی کوئی ریزرویشن نہیں",
    reservationsEmptyBody: "وصولی کی صورتحال اور سلائی اخراجات دیکھنے کے لیے بیگ سے ریزرویشن محفوظ کریں۔",
    statusPending: "زیر التوا",
    statusConfirmed: "تصدیق شدہ",
    statusReady: "وصولی کے لیے تیار",
    statusPickedUp: "وصول کر لیا گیا",
    statusCancelled: "منسوخ",
    savedReservationToast: (code) => `ریزرویشن #${code} محفوظ ہو گئی۔`,
    deletedReservationToast: "ریزرویشن ہسٹری سے ہٹا دی گئی۔",
    notesPrefix: (notes) => `وصولی نوٹس: ${notes}`,
    deleteBtn: "حذف کریں",
    fitFilterActive: (label) => `فٹ فلٹر: ${label}`,
    googleCalendarBtn: "Google کیلنڈر",
    appleCalendarBtn: "Apple کیلنڈر (.ics)",
    exportAllCalendarBtn: (n) => `تمام اپائنٹمنٹس برآمد کریں (${n})`,
    calendarNeedSlotToast: "کیلنڈر میں شامل کرنے سے پہلے وصولی کی تاریخ اور وقت منتخب کریں۔",
    calendarExportedToast: "24 اور 2 گھنٹے پہلے یاد دہانی کے ساتھ کیلنڈر دعوت (.ics) ڈاؤن لوڈ ہو گئی۔"
  }
};

function getBagI18n() {
  return SHOPPING_BAG_I18N[state.language] || SHOPPING_BAG_I18N.en;
}

function loadShoppingBag() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.shoppingBag);
    if (!raw) return { items: [], appliedPromoCode: "" };
    const parsed = JSON.parse(raw);
    return {
      items: Array.isArray(parsed.items) ? parsed.items : [],
      appliedPromoCode: normalizePromoCodeJs(parsed.appliedPromoCode || "")
    };
  } catch {
    return { items: [], appliedPromoCode: "" };
  }
}

function saveShoppingBag(bag) {
  try {
    localStorage.setItem(STORAGE_KEYS.shoppingBag, JSON.stringify(bag));
  } catch {
    // ignore quota issues
  }
}

function getBagQuantityForInventoryItem(itemId) {
  const items = state.shoppingBag?.items || [];
  return items
    .filter((b) => b.inventoryItemId === itemId)
    .reduce((sum, b) => sum + (Number(b.quantity) || 0), 0);
}

function addInventoryItemToBag(item) {
  if (!item || item.inStock === false) return;
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  const items = [...(bag.items || [])];
  const existingIdx = items.findIndex(
    (b) => (item.id && b.inventoryItemId === item.id) ||
      (b.name.toLowerCase() === String(item.name || "").toLowerCase() &&
        b.boutiqueName.toLowerCase() === String(item.boutiqueName || "").toLowerCase())
  );
  if (existingIdx >= 0) {
    items[existingIdx] = {
      ...items[existingIdx],
      quantity: Math.min(99, (Number(items[existingIdx].quantity) || 1) + 1),
      unitPriceUsd: Math.max(0, Number(item.priceUsd) || 0),
      alterationCostUsd: Math.max(0, Number(item.alterationCostUsd) || 0)
    };
    showToast(`Updated "${item.name}" quantity in Shopping Bag.`);
  } else {
    items.push({
      id: `bag_${Date.now()}_${Math.random().toString(36).slice(2, 7)}`,
      inventoryItemId: item.id || "",
      name: item.name || "Boutique Garment",
      boutiqueName: item.boutiqueName || "Local Atelier",
      color: item.color || "",
      sizeLabel: item.sizeRange || "",
      category: item.category || "",
      unitPriceUsd: Math.max(0, Number(item.priceUsd) || 0),
      alterationCostUsd: Math.max(0, Number(item.alterationCostUsd) || 0),
      quantity: 1
    });
    showToast(`Added "${item.name}" to Shopping Bag.`);
  }
  state.shoppingBag = { ...bag, items };
  saveShoppingBag(state.shoppingBag);
  renderInventory();
  renderShoppingBag();
}

function updateBagItemQty(bagId, delta) {
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  const nextItems = [];
  for (const item of bag.items || []) {
    if (item.id !== bagId) {
      nextItems.push(item);
      continue;
    }
    const nextQty = (Number(item.quantity) || 1) + delta;
    if (nextQty > 0) {
      nextItems.push({ ...item, quantity: Math.min(99, nextQty) });
    }
  }
  state.shoppingBag = { ...bag, items: nextItems };
  saveShoppingBag(state.shoppingBag);
  renderInventory();
  renderShoppingBag();
}

function removeBagItem(bagId) {
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  state.shoppingBag = {
    ...bag,
    items: (bag.items || []).filter((i) => i.id !== bagId)
  };
  saveShoppingBag(state.shoppingBag);
  showToast(getBagI18n().removedToast);
  renderInventory();
  renderShoppingBag();
}

function clearShoppingBag() {
  state.shoppingBag = { items: [], appliedPromoCode: "" };
  state.bagShowReceipt = false;
  saveShoppingBag(state.shoppingBag);
  renderInventory();
  renderShoppingBag();
}

function openShoppingBagDrawer() {
  state.bagDrawerOpen = true;
  state.bagShowReceipt = false;
  renderShoppingBag();
}

function closeShoppingBagDrawer() {
  state.bagDrawerOpen = false;
  renderShoppingBag();
}

function moveBagToPlanner() {
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  if (!bag.items.length) return;
  const planner = state.planner || { ...DEFAULT_PLANNER_STATE };
  const nextList = [...(planner.shoppingList || [])];
  for (const b of bag.items) {
    const qty = Math.max(1, Number(b.quantity) || 1);
    const label = qty > 1 ? `${b.name} (x${qty})` : b.name;
    const lineTotal = (Number(b.unitPriceUsd) || 0) * qty;
    const lineAltTotal = Math.max(0, Number(b.alterationCostUsd) || 0) * qty;
    const matchIdx = nextList.findIndex(
      (x) => (x.name.toLowerCase() === b.name.toLowerCase() || x.name.toLowerCase() === label.toLowerCase()) &&
        (x.boutiqueName || "").toLowerCase() === (b.boutiqueName || "").toLowerCase()
    );
    if (matchIdx >= 0) {
      nextList[matchIdx] = { ...nextList[matchIdx], name: label, priceUsd: lineTotal, alterationCostUsd: lineAltTotal, purchased: false };
    } else {
      nextList.unshift({
        id: `shop_${Date.now()}_${Math.random().toString(36).slice(2, 6)}`,
        name: label,
        boutiqueName: b.boutiqueName || "Local Atelier",
        priceUsd: lineTotal,
        alterationCostUsd: lineAltTotal,
        sizeNote: b.sizeLabel || "",
        purchased: false
      });
    }
  }
  state.planner = {
    ...planner,
    shoppingList: nextList,
    appliedPromoCode: bag.appliedPromoCode || planner.appliedPromoCode || ""
  };
  savePlannerToStorage(state.planner);
  closeShoppingBagDrawer();
  switchView("planner");
  renderPlanner();
  showToast(`Moved ${bag.items.reduce((s, i) => s + (i.quantity || 1), 0)} bag item(s) to Planner.`);
}

const RESERVATION_STATUSES = ["Pending", "Confirmed", "Ready for Pickup", "Picked Up", "Cancelled"];

function loadReservations() {
  try {
    const raw = localStorage.getItem(STORAGE_KEYS.reservations);
    if (!raw) return [];
    const parsed = JSON.parse(raw);
    return Array.isArray(parsed) ? parsed.slice(0, 50) : [];
  } catch {
    return [];
  }
}

function saveReservations(list) {
  try {
    localStorage.setItem(STORAGE_KEYS.reservations, JSON.stringify((list || []).slice(0, 50)));
  } catch {
    // ignore storage quota errors
  }
}

function getReservationStatusLabel(status, bt) {
  const t = bt || getBagI18n();
  if (status === "Confirmed") return t.statusConfirmed;
  if (status === "Ready for Pickup") return t.statusReady;
  if (status === "Picked Up") return t.statusPickedUp;
  if (status === "Cancelled") return t.statusCancelled;
  return t.statusPending;
}

function getReservationStatusClass(status) {
  if (status === "Confirmed") return "is-confirmed";
  if (status === "Ready for Pickup") return "is-ready";
  if (status === "Picked Up") return "is-picked-up";
  if (status === "Cancelled") return "is-cancelled";
  return "is-pending";
}

function combinePickupDateAndTime(dateStr, timeStr) {
  const d = String(dateStr || "").trim();
  if (!/^\d{4}-\d{2}-\d{2}$/.test(d)) return null;
  const [year, month, day] = d.split("-").map(Number);
  const t = String(timeStr || "14:00").trim();
  const tm = /^(\d{2}):(\d{2})/.exec(t);
  const hour = tm ? Math.min(23, Math.max(0, Number(tm[1]))) : 14;
  const minute = tm ? Math.min(59, Math.max(0, Number(tm[2]))) : 0;
  const dt = new Date(year, month - 1, day, hour, minute, 0, 0);
  const ms = dt.getTime();
  return Number.isFinite(ms) ? ms : null;
}

function splitPickupSlotMs(slotMs) {
  const n = Number(slotMs);
  if (!Number.isFinite(n) || n <= 0) return { dateStr: "", timeStr: "14:00" };
  const dt = new Date(n);
  const pad = (v) => String(v).padStart(2, "0");
  return {
    dateStr: `${dt.getFullYear()}-${pad(dt.getMonth() + 1)}-${pad(dt.getDate())}`,
    timeStr: `${pad(dt.getHours())}:${pad(dt.getMinutes())}`
  };
}

function formatPickupSlot(slotMs) {
  const n = Number(slotMs);
  if (!Number.isFinite(n) || n <= 0) return "";
  try {
    const dt = new Date(n);
    const datePart = dt.toLocaleDateString(undefined, { weekday: "short", month: "short", day: "numeric" });
    const timePart = dt.toLocaleTimeString(undefined, { hour: "numeric", minute: "2-digit" });
    return `${datePart} • ${timePart}`;
  } catch {
    return "";
  }
}

function createReservationFromBag(pickupNotes, pickupSlotMs = null) {
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  const items = bag.items || [];
  if (!items.length) return null;
  const subtotalUsd = items.reduce((s, i) => s + (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1), 0);
  const alterationCostUsd = items.reduce((s, i) => s + Math.max(0, Number(i.alterationCostUsd) || 0) * (Number(i.quantity) || 1), 0);
  const asChecklist = items.map((i) => ({
    id: i.id,
    name: i.name,
    boutiqueName: i.boutiqueName,
    priceUsd: (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1),
    purchased: false
  }));
  const promoEval = evaluatePromoDiscountJs(bag.appliedPromoCode, state.promoState?.promos || [], asChecklist);
  const boutiques = Array.from(new Set(items.map((i) => i.boutiqueName || "Local Atelier"))).slice(0, 20);
  const validSlotMs = Number.isFinite(Number(pickupSlotMs)) && Number(pickupSlotMs) > 0 ? Number(pickupSlotMs) : null;
  const reservation = {
    id: `res_${Date.now()}_${Math.random().toString(36).slice(2, 7)}`,
    createdAtMs: Date.now(),
    status: "Pending",
    items: items.map((i) => ({ ...i })),
    appliedPromoCode: promoEval.hasDiscount ? promoEval.normalizedCode : "",
    subtotalUsd,
    discountUsd: promoEval.hasDiscount ? promoEval.discountUsd : 0,
    alterationCostUsd,
    netTotalUsd: promoEval.netTotalUsd + alterationCostUsd,
    pickupNotes: String(pickupNotes || "").trim().slice(0, 300),
    pickupSlotMs: validSlotMs,
    boutiques
  };
  state.reservations = [reservation, ...(state.reservations || [])].slice(0, 50);
  saveReservations(state.reservations);
  clearShoppingBag();
  state.bagDrawerTab = "reservations";
  renderShoppingBag();
  showToast(getBagI18n().savedReservationToast(reservation.id.slice(-6).toUpperCase()));
  return reservation;
}

function updateReservationStatus(reservationId, nextStatus) {
  if (!RESERVATION_STATUSES.includes(nextStatus)) return;
  state.reservations = (state.reservations || []).map((r) =>
    r.id === reservationId ? { ...r, status: nextStatus } : r
  );
  saveReservations(state.reservations);
  renderShoppingBag();
}

function updateReservationPickupSlot(reservationId, pickupSlotMs) {
  const validSlotMs = Number.isFinite(Number(pickupSlotMs)) && Number(pickupSlotMs) > 0 ? Number(pickupSlotMs) : null;
  state.reservations = (state.reservations || []).map((r) =>
    r.id === reservationId ? { ...r, pickupSlotMs: validSlotMs } : r
  );
  saveReservations(state.reservations);
  renderShoppingBag();
  showToast(getBagI18n().pickupSlotUpdatedToast);
}

function deleteReservation(reservationId) {
  state.reservations = (state.reservations || []).filter((r) => r.id !== reservationId);
  saveReservations(state.reservations);
  renderShoppingBag();
  showToast(getBagI18n().deletedReservationToast);
}

function buildReservationShareText(res) {
  const shortId = String(res.id || "").slice(-6).toUpperCase();
  const dateStr = new Date(res.createdAtMs || Date.now()).toLocaleDateString();
  const lines = [
    `Modest Tailor — Boutique Reservation #${shortId}`,
    `Status: ${res.status} • ${dateStr}`
  ];
  const slotLabel = formatPickupSlot(res.pickupSlotMs);
  if (slotLabel) {
    lines.push(`${getBagI18n().pickupSlotSharePrefix}: ${slotLabel}`);
  }
  if (Array.isArray(res.boutiques) && res.boutiques.length) {
    lines.push(`Boutiques: ${res.boutiques.join(", ")}`);
  }
  lines.push("-----------------------------------");
  (res.items || []).forEach((i) => {
    const qty = Number(i.quantity) || 1;
    const lineTotal = (Number(i.unitPriceUsd) || 0) * qty;
    const altTotal = Math.max(0, Number(i.alterationCostUsd) || 0) * qty;
    const altText = altTotal > 0 ? ` + ${formatUsd(altTotal)} est. tailoring` : "";
    lines.push(`${qty}x ${i.name} — ${formatUsd(lineTotal)}${altText}`);
  });
  lines.push("-----------------------------------");
  lines.push(`Subtotal: ${formatUsd(res.subtotalUsd || 0)}`);
  if ((res.discountUsd || 0) > 0 && res.appliedPromoCode) {
    lines.push(`Promo ${res.appliedPromoCode}: -${formatUsd(res.discountUsd)}`);
  }
  if ((res.alterationCostUsd || 0) > 0) {
    lines.push(`Est. Alterations: +${formatUsd(res.alterationCostUsd)}`);
  }
  lines.push(`Estimated Total: ${formatUsd(res.netTotalUsd || 0)}`);
  if (res.pickupNotes) {
    lines.push(`Pickup Notes: ${res.pickupNotes}`);
  }
  return lines.join("\n");
}

const FITTING_DURATION_MS = 45 * 60 * 1000;

function sanitizeCalendarShortId(id) {
  const cleaned = String(id || "").replace(/[^a-zA-Z0-9]/g, "").slice(-6).toUpperCase();
  return cleaned || "FITTING";
}

function formatUtcIcsTimestamp(epochMs) {
  const d = new Date(epochMs);
  const pad = (n) => String(n).padStart(2, "0");
  return (
    d.getUTCFullYear() +
    pad(d.getUTCMonth() + 1) +
    pad(d.getUTCDate()) +
    "T" +
    pad(d.getUTCHours()) +
    pad(d.getUTCMinutes()) +
    pad(d.getUTCSeconds()) +
    "Z"
  );
}

function escapeIcsText(raw) {
  return String(raw || "")
    .replace(/\r\n/g, "\n")
    .replace(/\r/g, "\n")
    .replace(/\\/g, "\\\\")
    .replace(/;/g, "\\;")
    .replace(/,/g, "\\,")
    .replace(/\n/g, "\\n");
}

function foldIcsLine(line) {
  const encoder = typeof TextEncoder !== "undefined" ? new TextEncoder() : null;
  if (!encoder) return line;
  if (encoder.encode(line).length <= 75) return line;
  let out = "";
  let bytes = 0;
  let first = true;
  for (const ch of line) {
    const chBytes = encoder.encode(ch).length;
    const limit = first ? 75 : 74;
    if (bytes + chBytes > limit && bytes > 0) {
      out += "\r\n ";
      bytes = 0;
      first = false;
    }
    out += ch;
    bytes += chBytes;
  }
  return out;
}

function buildCalendarEventMeta(res) {
  const shortId = sanitizeCalendarShortId(res.id);
  const title = `Modest Tailor Fitting — #${shortId}`;
  const location = (Array.isArray(res.boutiques) ? res.boutiques : [])
    .map((b) => String(b || "").trim())
    .filter(Boolean)
    .join(", ") || "Local Modest Tailor Boutique";
  const qty = (res.items || []).reduce((sum, i) => sum + (Number(i.quantity) || 1), 0);
  const descLines = [
    `Boutique garment fitting & pickup (${qty} piece(s)).`,
    `Status: ${res.status || "Pending"}`
  ];
  if (Array.isArray(res.items) && res.items.length) {
    descLines.push("", "Reserved Items:");
    res.items.forEach((i) => {
      const q = Number(i.quantity) || 1;
      const lineTotal = (Number(i.unitPriceUsd) || 0) * q;
      const altTotal = Math.max(0, Number(i.alterationCostUsd) || 0) * q;
      const altSuffix = altTotal > 0 ? ` (+${formatUsd(altTotal)} est. tailoring)` : "";
      descLines.push(`- ${q}x ${i.name} — ${formatUsd(lineTotal)}${altSuffix}`);
    });
  }
  descLines.push("", `Estimated Total: ${formatUsd(res.netTotalUsd || 0)}`);
  if (res.appliedPromoCode && (res.discountUsd || 0) > 0) {
    descLines.push(`Promo Applied: ${res.appliedPromoCode} (-${formatUsd(res.discountUsd)})`);
  }
  if (res.pickupNotes) {
    descLines.push(`Pickup Notes: ${res.pickupNotes}`);
  }
  descLines.push("", "No online payment charged — pay in person at the boutique.");
  return { shortId, title, location, description: descLines.join("\n") };
}

function sanitizePickupSlotMs(raw) {
  const num = Number(raw);
  return Number.isFinite(num) && num >= 1000000000000 && num <= 4102444800000 ? num : null;
}

function buildGoogleCalendarUrl(res) {
  const startMs = sanitizePickupSlotMs(res.pickupSlotMs);
  if (!startMs) return null;
  const endMs = startMs + FITTING_DURATION_MS;
  const meta = buildCalendarEventMeta(res);
  const params = new URLSearchParams({
    action: "TEMPLATE",
    text: meta.title,
    dates: `${formatUtcIcsTimestamp(startMs)}/${formatUtcIcsTimestamp(endMs)}`,
    details: meta.description,
    location: meta.location
  });
  return `https://calendar.google.com/calendar/render?${params.toString()}`;
}

function buildIcsCalendarContent(reservations, nowMs = Date.now()) {
  const scheduled = (reservations || [])
    .map((res) => ({ res, startMs: sanitizePickupSlotMs(res.pickupSlotMs) }))
    .filter((entry) => entry.startMs !== null);
  if (!scheduled.length) return null;

  const dtStamp = formatUtcIcsTimestamp(nowMs);
  const lines = [
    "BEGIN:VCALENDAR",
    "VERSION:2.0",
    "PRODID:-//Modest Tailor//Boutique Fitting Export//EN",
    "CALSCALE:GREGORIAN",
    "METHOD:PUBLISH",
    `X-WR-CALNAME:${escapeIcsText("Modest Tailor Fittings")}`
  ];

  scheduled.forEach(({ res, startMs }) => {
    const endMs = startMs + FITTING_DURATION_MS;
    const meta = buildCalendarEventMeta(res);
    const uidPart = String(res.id || meta.shortId).replace(/[^a-zA-Z0-9_-]/g, "").slice(0, 80) || meta.shortId;
    const status = String(res.status || "").toLowerCase() === "cancelled" ? "CANCELLED" : "CONFIRMED";
    lines.push(
      "BEGIN:VEVENT",
      `UID:modest-tailor-${uidPart}@modesttailor.app`,
      `DTSTAMP:${dtStamp}`,
      `DTSTART:${formatUtcIcsTimestamp(startMs)}`,
      `DTEND:${formatUtcIcsTimestamp(endMs)}`,
      `SUMMARY:${escapeIcsText(meta.title)}`,
      `LOCATION:${escapeIcsText(meta.location)}`,
      `DESCRIPTION:${escapeIcsText(meta.description)}`,
      `STATUS:${status}`,
      "BEGIN:VALARM",
      "ACTION:DISPLAY",
      `DESCRIPTION:${escapeIcsText("Reminder: Boutique fitting tomorrow")}`,
      "TRIGGER:-P1D",
      "END:VALARM",
      "BEGIN:VALARM",
      "ACTION:DISPLAY",
      `DESCRIPTION:${escapeIcsText("Reminder: Boutique fitting in 2 hours")}`,
      "TRIGGER:-PT2H",
      "END:VALARM",
      "END:VEVENT"
    );
  });

  lines.push("END:VCALENDAR");
  return lines.map(foldIcsLine).join("\r\n") + "\r\n";
}

function downloadIcsFile(reservations) {
  const ics = buildIcsCalendarContent(reservations);
  if (!ics) {
    showToast(getBagI18n().calendarNeedSlotToast);
    return false;
  }
  const fileName = reservations.length === 1
    ? `modest-tailor-fitting-${sanitizeCalendarShortId(reservations[0].id).toLowerCase()}.ics`
    : `modest-tailor-fittings-${Date.now()}.ics`;
  const blob = new Blob([ics], { type: "text/calendar;charset=utf-8" });
  const url = URL.createObjectURL(blob);
  const link = document.createElement("a");
  link.href = url;
  link.download = fileName;
  document.body.appendChild(link);
  link.click();
  link.remove();
  setTimeout(() => URL.revokeObjectURL(url), 1000);
  showToast(getBagI18n().calendarExportedToast);
  return true;
}

function renderReservationsPanel() {
  const bt = getBagI18n();
  const list = state.reservations || [];
  const emptyEl = document.getElementById("bag-reservations-empty");
  const listEl = document.getElementById("bag-reservations-list");
  if (!listEl || !emptyEl) return;

  const emptyTitle = document.getElementById("reservations-empty-title");
  const emptyBody = document.getElementById("reservations-empty-body");
  if (emptyTitle) emptyTitle.textContent = bt.reservationsEmptyTitle;
  if (emptyBody) emptyBody.textContent = bt.reservationsEmptyBody;

  if (list.length === 0) {
    emptyEl.classList.remove("hidden");
    listEl.replaceChildren();
    return;
  }
  emptyEl.classList.add("hidden");
  const scheduledList = list.filter((r) => sanitizePickupSlotMs(r.pickupSlotMs) !== null);
  const headerChildren = [];
  if (scheduledList.length > 0) {
    const toolbar = el("div", "reservation-export-toolbar");
    const exportAllBtn = el("button", "btn btn-sm btn-outline reservation-export-all-btn", bt.exportAllCalendarBtn(scheduledList.length));
    exportAllBtn.type = "button";
    exportAllBtn.addEventListener("click", () => downloadIcsFile(scheduledList));
    toolbar.append(exportAllBtn);
    headerChildren.push(toolbar);
  }
  listEl.replaceChildren(
    ...headerChildren,
    ...list.map((res) => {
      const card = el("div", "reservation-card");
      const head = el("div", "reservation-card-head");
      const headLeft = el("div");
      const shortId = String(res.id || "").slice(-6).toUpperCase();
      const dateStr = new Date(res.createdAtMs || Date.now()).toLocaleDateString();
      headLeft.append(el("div", "reservation-id-title", `#${shortId} • ${dateStr}`));
      if (Array.isArray(res.boutiques) && res.boutiques.length) {
        headLeft.append(el("div", "small muted", res.boutiques.join(", ")));
      }
      const badge = el("span", `reservation-status-pill ${getReservationStatusClass(res.status)}`, getReservationStatusLabel(res.status, bt));
      head.append(headLeft, badge);

      const chipRow = el("div", "reservation-status-chips");
      RESERVATION_STATUSES.forEach((st) => {
        const chip = el("button", `filter-chip${res.status === st ? " active" : ""}`, getReservationStatusLabel(st, bt));
        chip.type = "button";
        chip.addEventListener("click", () => updateReservationStatus(res.id, st));
        chipRow.append(chip);
      });

      const linesWrap = el("div", "reservation-lines");
      (res.items || []).forEach((i) => {
        const qty = Number(i.quantity) || 1;
        const lineTotal = (Number(i.unitPriceUsd) || 0) * qty;
        const altTotal = Math.max(0, Number(i.alterationCostUsd) || 0) * qty;
        const row = el("div", "reservation-line-row");
        row.append(el("span", "", `${qty}x ${i.name}`), el("strong", "", formatUsd(lineTotal)));
        linesWrap.append(row);
        if (altTotal > 0) {
          linesWrap.append(el("span", "bag-item-alteration-tag", bt.tailoringTag(formatUsd(altTotal))));
        }
      });

      card.append(head, chipRow, linesWrap);

      if ((res.discountUsd || 0) > 0 && res.appliedPromoCode) {
        const dr = el("div", "bag-summary-row bag-discount-row");
        dr.append(el("span", "", res.appliedPromoCode), el("span", "", `-${formatUsd(res.discountUsd)}`));
        card.append(dr);
      }
      if ((res.alterationCostUsd || 0) > 0) {
        const ar = el("div", "bag-summary-row bag-alterations-row");
        ar.append(el("span", "", bt.estAlterations), el("span", "", `+${formatUsd(res.alterationCostUsd)}`));
        card.append(ar);
      }
      const tot = el("div", "bag-summary-row bag-total-row");
      tot.append(el("strong", "", bt.total), el("strong", "", formatUsd(res.netTotalUsd || 0)));
      card.append(tot);

      const slotBox = el("div", "reservation-slot-box");
      const slotHead = el("div", "reservation-slot-head");
      const formattedSlot = formatPickupSlot(res.pickupSlotMs);
      slotHead.append(el("strong", "", formattedSlot || bt.pickupSlotNone));
      if (formattedSlot) {
        const clearSlotBtn = el("button", "btn btn-ghost reservation-slot-clear", bt.pickupSlotClear);
        clearSlotBtn.type = "button";
        clearSlotBtn.addEventListener("click", () => updateReservationPickupSlot(res.id, null));
        slotHead.append(clearSlotBtn);
      }
      const slotInputs = el("div", "reservation-slot-grid");
      const { dateStr: initDate, timeStr: initTime } = splitPickupSlotMs(res.pickupSlotMs);
      const dateInput = document.createElement("input");
      dateInput.type = "date";
      dateInput.className = "input";
      dateInput.value = initDate;
      dateInput.setAttribute("aria-label", bt.pickupSlotLabel);
      const timeInput = document.createElement("input");
      timeInput.type = "time";
      timeInput.className = "input";
      timeInput.value = initDate ? initTime : "";
      timeInput.setAttribute("aria-label", bt.pickupSlotLabel);
      const onSlotInputChange = () => {
        if (!dateInput.value) {
          updateReservationPickupSlot(res.id, null);
          return;
        }
        const combined = combinePickupDateAndTime(dateInput.value, timeInput.value || "14:00");
        if (combined) updateReservationPickupSlot(res.id, combined);
      };
      dateInput.addEventListener("change", onSlotInputChange);
      timeInput.addEventListener("change", onSlotInputChange);
      slotInputs.append(dateInput, timeInput);
      slotBox.append(slotHead, slotInputs);
      card.append(slotBox);

      const calRow = el("div", "reservation-calendar-row");
      const googleUrl = buildGoogleCalendarUrl(res);
      if (googleUrl) {
        const googleLink = el("a", "btn btn-sm btn-outline reservation-cal-btn", bt.googleCalendarBtn);
        googleLink.href = googleUrl;
        googleLink.target = "_blank";
        googleLink.rel = "noopener noreferrer";
        calRow.append(googleLink);
      } else {
        const googlePromptBtn = el("button", "btn btn-sm btn-outline reservation-cal-btn", bt.googleCalendarBtn);
        googlePromptBtn.type = "button";
        googlePromptBtn.addEventListener("click", () => {
          dateInput.focus();
          showToast(bt.calendarNeedSlotToast);
        });
        calRow.append(googlePromptBtn);
      }
      const appleBtn = el("button", "btn btn-sm btn-outline reservation-cal-btn", bt.appleCalendarBtn);
      appleBtn.type = "button";
      appleBtn.addEventListener("click", () => {
        if (!googleUrl) {
          dateInput.focus();
          showToast(bt.calendarNeedSlotToast);
          return;
        }
        downloadIcsFile([res]);
      });
      calRow.append(appleBtn);
      card.append(calRow);

      if (res.pickupNotes) {
        card.append(el("div", "reservation-notes-box", bt.notesPrefix(res.pickupNotes)));
      }

      const actions = el("div", "reservation-card-actions");
      const copyBtn = el("button", "btn btn-sm btn-outline", bt.copy);
      copyBtn.type = "button";
      copyBtn.addEventListener("click", async () => {
        try {
          await navigator.clipboard.writeText(buildReservationShareText(res));
        } catch {
          // ignore clipboard errors
        }
        showToast(bt.copiedToast);
      });
      const delBtn = el("button", "btn btn-sm btn-ghost", bt.deleteBtn);
      delBtn.type = "button";
      delBtn.addEventListener("click", () => deleteReservation(res.id));
      actions.append(copyBtn, delBtn);
      card.append(actions);
      return card;
    })
  );
}

function buildBagSummaryText() {
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  const subtotal = bag.items.reduce((s, i) => s + (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1), 0);
  const alterationSubtotal = bag.items.reduce((s, i) => s + Math.max(0, Number(i.alterationCostUsd) || 0) * (Number(i.quantity) || 1), 0);
  const asChecklist = bag.items.map((i) => ({
    id: i.id,
    name: i.name,
    boutiqueName: i.boutiqueName,
    priceUsd: (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1),
    purchased: false
  }));
  const promoEval = evaluatePromoDiscountJs(bag.appliedPromoCode, state.promoState?.promos || [], asChecklist);
  const lines = [
    "Modest Tailor — Boutique Bag Summary",
    "-----------------------------------",
    ...bag.items.map((i) => {
      const qty = Number(i.quantity) || 1;
      const lineTotal = (Number(i.unitPriceUsd) || 0) * qty;
      const lineAlt = Math.max(0, Number(i.alterationCostUsd) || 0) * qty;
      const altSuffix = lineAlt > 0 ? ` + ${formatUsd(lineAlt)} est. tailoring` : "";
      return `${qty}x ${i.name} (${i.sizeLabel || "One Size"} • ${i.boutiqueName || "Local Atelier"}) — ${formatUsd(lineTotal)}${altSuffix}`;
    }),
    "-----------------------------------",
    `Subtotal: ${formatUsd(subtotal)}`
  ];
  if (promoEval.hasDiscount && promoEval.promo) {
    lines.push(`Promo ${promoEval.normalizedCode} (${promoEval.promo.discountLabel}): -${formatUsd(promoEval.discountUsd)}`);
  }
  if (alterationSubtotal > 0) {
    lines.push(`Est. Alterations: +${formatUsd(alterationSubtotal)}`);
  }
  lines.push(`Estimated Total: ${formatUsd(promoEval.netTotalUsd + alterationSubtotal)}`);
  return lines.join("\n");
}

function renderShoppingBag() {
  const bt = getBagI18n();
  const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
  const items = bag.items || [];
  const totalQty = items.reduce((s, i) => s + (Number(i.quantity) || 1), 0);

  const topLabel = document.getElementById("topbar-bag-label");
  const topBadge = document.getElementById("topbar-bag-badge");
  if (topLabel) topLabel.textContent = bt.bag;
  if (topBadge) {
    topBadge.textContent = String(totalQty);
    topBadge.classList.toggle("hidden", totalQty === 0);
  }

  const backdrop = document.getElementById("bag-drawer-backdrop");
  const drawer = document.getElementById("shopping-bag-drawer");
  if (!drawer || !backdrop) return;
  backdrop.classList.toggle("hidden", !state.bagDrawerOpen);
  drawer.classList.toggle("hidden", !state.bagDrawerOpen);
  if (!state.bagDrawerOpen) return;

  const setText = (id, text) => {
    const n = document.getElementById(id);
    if (n) n.textContent = text;
  };
  setText("bag-drawer-title", bt.title);
  setText("bag-drawer-subtitle", bt.subtitle);
  setText("bag-empty-title", bt.emptyTitle);
  setText("bag-empty-body", bt.emptyBody);
  setText("bag-browse-boutique-btn", bt.browse);
  setText("bag-clear-btn", bt.clear);
  setText("bag-subtotal-label", bt.subtotal);
  setText("bag-total-label", bt.total);
  setText("bag-move-to-planner-btn", bt.toPlanner);
  setText("bag-reserve-btn", bt.reserve);
  setText("bag-promo-title", bt.promoTitle);
  setText("bag-promo-apply-btn", bt.apply);
  setText("bag-receipt-title", bt.receiptTitle);
  setText("bag-receipt-subtitle", bt.receiptBody);
  setText("bag-copy-summary-btn", bt.copy);
  setText("bag-done-clear-btn", bt.clearBag);
  setText("bag-alterations-label", bt.estAlterations);
  setText("bag-pickup-slot-label", bt.pickupSlotLabel);
  setText("bag-pickup-notes-label", bt.pickupNotesLabel);
  setText("bag-save-reservation-btn", bt.saveReservation);
  const notesInput = document.getElementById("bag-pickup-notes-input");
  if (notesInput) notesInput.placeholder = bt.pickupNotesHint;

  const resCount = (state.reservations || []).length;
  const tabBagBtn = document.getElementById("bag-tab-bag");
  const tabResBtn = document.getElementById("bag-tab-reservations");
  if (tabBagBtn) {
    tabBagBtn.textContent = totalQty > 0 ? `${bt.tabBag} (${totalQty})` : bt.tabBag;
    tabBagBtn.classList.toggle("active", state.bagDrawerTab !== "reservations");
    tabBagBtn.setAttribute("aria-selected", state.bagDrawerTab !== "reservations" ? "true" : "false");
  }
  if (tabResBtn) {
    tabResBtn.textContent = resCount > 0 ? `${bt.tabReservations} (${resCount})` : bt.tabReservations;
    tabResBtn.classList.toggle("active", state.bagDrawerTab === "reservations");
    tabResBtn.setAttribute("aria-selected", state.bagDrawerTab === "reservations" ? "true" : "false");
  }

  const countPill = document.getElementById("bag-drawer-count-pill");
  if (countPill) {
    countPill.textContent = String(totalQty);
    countPill.classList.toggle("hidden", totalQty === 0);
  }
  const clearBtn = document.getElementById("bag-clear-btn");
  if (clearBtn) clearBtn.classList.toggle("hidden", state.bagDrawerTab === "reservations" || items.length === 0 || state.bagShowReceipt);

  const resPanel = document.getElementById("bag-reservations-panel");
  const emptyState = document.getElementById("bag-empty-state");
  const bodyEl = document.getElementById("bag-drawer-body");
  const footerEl = document.getElementById("bag-drawer-footer");
  if (state.bagDrawerTab === "reservations") {
    if (resPanel) resPanel.classList.remove("hidden");
    if (emptyState) emptyState.classList.add("hidden");
    if (bodyEl) bodyEl.classList.add("hidden");
    if (footerEl) footerEl.classList.add("hidden");
    renderReservationsPanel();
    return;
  }
  if (resPanel) resPanel.classList.add("hidden");
  if (items.length === 0) {
    if (emptyState) emptyState.classList.remove("hidden");
    if (bodyEl) bodyEl.classList.add("hidden");
    if (footerEl) footerEl.classList.add("hidden");
    return;
  }
  if (emptyState) emptyState.classList.add("hidden");
  if (bodyEl) bodyEl.classList.remove("hidden");
  if (footerEl) footerEl.classList.remove("hidden");

  const listEl = document.getElementById("bag-items-list");
  if (listEl) {
    listEl.replaceChildren(
      ...items.map((item) => {
        const qty = Number(item.quantity) || 1;
        const lineTotal = (Number(item.unitPriceUsd) || 0) * qty;
        const lineAlt = Math.max(0, Number(item.alterationCostUsd) || 0) * qty;
        const card = el("div", "bag-line-item");
        const top = el("div", "bag-line-top");
        const left = el("div");
        left.append(el("div", "bag-line-title", item.name));
        const meta = el("div", "bag-line-meta");
        meta.append(document.createTextNode(`${item.boutiqueName || "Local Atelier"}${item.sizeLabel ? ` • ${item.sizeLabel}` : ""}`));
        if (item.color) {
          const dot = el("span", "inventory-card-color-dot");
          dot.style.backgroundColor = resolveAtelierColorHex(item.color);
          meta.append(dot, document.createTextNode(item.color));
        }
        left.append(meta);
        const priceCol = el("div", "bag-line-price-col");
        priceCol.append(el("span", "bag-line-price", formatUsd(lineTotal)));
        if (lineAlt > 0) {
          priceCol.append(el("span", "bag-item-alteration-tag", bt.tailoringTag(formatUsd(lineAlt))));
        }
        top.append(left, priceCol);

        const bottom = el("div", "bag-line-bottom");
        const stepper = el("div", "bag-qty-stepper");
        const decBtn = el("button", "bag-qty-btn", "−");
        decBtn.type = "button";
        decBtn.setAttribute("aria-label", "Decrease quantity");
        decBtn.addEventListener("click", () => updateBagItemQty(item.id, -1));
        const incBtn = el("button", "bag-qty-btn", "+");
        incBtn.type = "button";
        incBtn.setAttribute("aria-label", "Increase quantity");
        incBtn.addEventListener("click", () => updateBagItemQty(item.id, 1));
        stepper.append(decBtn, el("span", "", String(item.quantity || 1)), incBtn);

        const removeBtn = el("button", "btn btn-sm btn-ghost", "Remove");
        removeBtn.type = "button";
        removeBtn.addEventListener("click", () => removeBagItem(item.id));
        bottom.append(stepper, removeBtn);

        card.append(top, bottom);
        return card;
      })
    );
  }

  const subtotal = items.reduce((s, i) => s + (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1), 0);
  const asChecklist = items.map((i) => ({
    id: i.id,
    name: i.name,
    boutiqueName: i.boutiqueName,
    priceUsd: (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1),
    purchased: false
  }));
  const promos = state.promoState?.promos || [];
  const promoEval = evaluatePromoDiscountJs(bag.appliedPromoCode, promos, asChecklist);

  const promoInput = document.getElementById("bag-promo-input");
  if (promoInput && document.activeElement !== promoInput) {
    promoInput.value = bag.appliedPromoCode || "";
  }
  const chipsEl = document.getElementById("bag-promo-chips");
  if (chipsEl) {
    chipsEl.replaceChildren(
      ...promos.filter((p) => p.active !== false).map((p) => {
        const btn = el("button", `filter-chip${promoEval.normalizedCode === normalizePromoCodeJs(p.code) ? " active" : ""}`, `${p.code} • ${p.discountLabel}`);
        btn.type = "button";
        btn.addEventListener("click", () => {
          state.shoppingBag = { ...bag, appliedPromoCode: normalizePromoCodeJs(p.code) };
          saveShoppingBag(state.shoppingBag);
          renderShoppingBag();
        });
        return btn;
      })
    );
  }
  const statusEl = document.getElementById("bag-promo-status");
  if (statusEl) {
    if (!bag.appliedPromoCode) {
      statusEl.classList.add("hidden");
    } else {
      statusEl.classList.remove("hidden", "is-applied", "is-warning", "is-error");
      if (promoEval.statusKind === "APPLIED") {
        statusEl.classList.add("is-applied");
        statusEl.textContent = `Code ${promoEval.normalizedCode} applied — saving ${formatUsd(promoEval.discountUsd)}.`;
      } else if (promoEval.statusKind === "MIN_SPEND_NOT_MET") {
        statusEl.classList.add("is-warning");
        statusEl.textContent = `Add ${formatUsd(promoEval.minSpendShortfallUsd)} more from ${promoEval.promo?.boutiqueName || "Boutique"} to unlock ${promoEval.promo?.discountLabel || "offer"}.`;
      } else if (promoEval.statusKind === "BOUTIQUE_NO_MATCH") {
        statusEl.classList.add("is-warning");
        statusEl.textContent = `Add items from ${promoEval.promo?.boutiqueName || "matching boutique"} to unlock ${promoEval.promo?.discountLabel || "offer"}.`;
      } else {
        statusEl.classList.add("is-error");
        statusEl.textContent = `Code ${promoEval.normalizedCode} was not found in active Studio Offers.`;
      }
    }
  }

  const boutiqueEl = document.getElementById("bag-boutique-subtotals");
  if (boutiqueEl) {
    const map = new Map();
    items.forEach((i) => {
      const k = i.boutiqueName || "Local Atelier";
      const val = (Number(i.unitPriceUsd) || 0) * (Number(i.quantity) || 1);
      map.set(k, (map.get(k) || 0) + val);
    });
    if (map.size > 1) {
      boutiqueEl.replaceChildren(
        ...Array.from(map.entries()).map(([k, v]) => {
          const row = el("div", "bag-summary-row");
          row.append(el("span", "", k), el("span", "", formatUsd(v)));
          return row;
        })
      );
    } else {
      boutiqueEl.replaceChildren();
    }
  }

  const subtotalRow = document.getElementById("bag-subtotal-value")?.parentElement;
  if (subtotalRow) subtotalRow.classList.toggle("is-discounted", Boolean(promoEval.hasDiscount));
  setText("bag-subtotal-value", formatUsd(subtotal));

  const discountRow = document.getElementById("bag-discount-row");
  if (discountRow) {
    discountRow.classList.toggle("hidden", !promoEval.hasDiscount || !promoEval.promo);
    if (promoEval.hasDiscount && promoEval.promo) {
      setText("bag-discount-label", `Promo ${promoEval.normalizedCode} (${promoEval.promo.discountLabel})`);
      setText("bag-discount-value", `-${formatUsd(promoEval.discountUsd)}`);
    }
  }
  const alterationSubtotal = items.reduce((s, i) => s + Math.max(0, Number(i.alterationCostUsd) || 0) * (Number(i.quantity) || 1), 0);
  const altRow = document.getElementById("bag-alterations-row");
  if (altRow) {
    altRow.classList.toggle("hidden", alterationSubtotal <= 0);
    if (alterationSubtotal > 0) {
      setText("bag-alterations-value", `+${formatUsd(alterationSubtotal)}`);
    }
  }
  setText("bag-total-value", formatUsd(promoEval.netTotalUsd + alterationSubtotal));

  const receiptCard = document.getElementById("bag-receipt-card");
  if (receiptCard) {
    receiptCard.classList.toggle("hidden", !state.bagShowReceipt);
    const linesEl = document.getElementById("bag-receipt-lines");
    if (state.bagShowReceipt && linesEl) {
      const receiptNodes = items.map((i) => {
        const qty = Number(i.quantity) || 1;
        const row = el("div", "bag-receipt-line");
        row.append(
          el("span", "", `${qty}x ${i.name}`),
          el("span", "", formatUsd((Number(i.unitPriceUsd) || 0) * qty))
        );
        return row;
      });
      if (alterationSubtotal > 0) {
        const ar = el("div", "bag-receipt-line bag-alterations-row");
        ar.append(el("span", "", bt.estAlterations), el("span", "", `+${formatUsd(alterationSubtotal)}`));
        receiptNodes.push(ar);
      }
      linesEl.replaceChildren(...receiptNodes);
    }
  }
}

/* Closet Actions */
function toggleClosetFavorite(outfitId) {
  state.closet = state.closet.map((o) =>
    o.id === outfitId ? { ...o, favorite: !o.favorite } : o
  );
  saveClosetToStorage(state.closet);
  renderAll();
  if (state.activeDetailOutfitId === outfitId) {
    openClosetDetailModal(outfitId);
  }
}

function deleteClosetOutfit(outfitId) {
  state.closet = state.closet.filter((o) => o.id !== outfitId);
  saveClosetToStorage(state.closet);
  if (state.activeDetailOutfitId === outfitId) {
    closeClosetDetailModal();
  }
  showToast("Removed ensemble from My Closet.");
  renderAll();
}

/* Modals */
function populateSelect(id, options, selectedValue) {
  const select = document.getElementById(id);
  select.replaceChildren(
    ...options.map((opt) => {
      const o = document.createElement("option");
      o.value = opt;
      o.textContent = opt;
      if (opt === selectedValue) o.selected = true;
      return o;
    })
  );
}

function renderDraftPreferenceChips() {
  const colorsWrap = document.getElementById("pref-colors-chips");
  colorsWrap.replaceChildren(
    ...CATALOG.colors.map((c) => {
      const active = state.draftColors.includes(c.name);
      const btn = el("button", `filter-chip ${active ? "active" : ""}`);
      btn.type = "button";
      const dot = el("span", "swatch-dot");
      dot.style.backgroundColor = c.hex;
      btn.append(dot, document.createTextNode(c.name));
      btn.addEventListener("click", () => {
        state.draftColors = active
          ? state.draftColors.filter((n) => n !== c.name)
          : [...state.draftColors, c.name];
        renderDraftPreferenceChips();
      });
      return btn;
    })
  );

  const trendsWrap = document.getElementById("pref-trends-chips");
  trendsWrap.replaceChildren(
    ...CATALOG.trendTags.map((t) => {
      const active = state.draftTrends.includes(t);
      const btn = el("button", `filter-chip ${active ? "active" : ""}`, t);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.draftTrends = active
          ? state.draftTrends.filter((n) => n !== t)
          : [...state.draftTrends, t];
        renderDraftPreferenceChips();
      });
      return btn;
    })
  );
}

function openPreferencesModal() {
  const p = state.profile;
  populateSelect("pref-audience", CATALOG.audiences, p.audience);
  document.getElementById("pref-district").value = p.cityOrArea || "";
  populateSelect("pref-neckline", CATALOG.necklines, p.necklineRule);
  populateSelect("pref-sleeve", CATALOG.sleeves, p.sleeveRule);
  populateSelect("pref-hemline", CATALOG.hemlines, p.hemlineRule);
  populateSelect("pref-fit", CATALOG.fits, p.fitRule);
  document.getElementById("pref-hijab").checked = Boolean(p.hijabFriendly);
  populateSelect("pref-top-size", CATALOG.ladiesSizes, p.topSize);
  populateSelect("pref-bottom-size", CATALOG.ladiesSizes, p.bottomSize);
  populateSelect("pref-abaya-length", CATALOG.abayaLengths, p.dressAbayaLength);
  populateSelect("pref-girls-size", CATALOG.girlsTeensSizes, p.girlsSize);

  const m = p.measurements || DEFAULT_PROFILE.measurements;
  document.getElementById("pref-meas-unit").value = m.unit === "cm" ? "cm" : "in";
  document.getElementById("pref-meas-bust").value = m.bust || "";
  document.getElementById("pref-meas-waist").value = m.waist || "";
  document.getElementById("pref-meas-hips").value = m.hips || "";
  document.getElementById("pref-meas-shoulder").value = m.shoulderWidth || "";
  document.getElementById("pref-meas-sleeve").value = m.sleeveLength || "";
  document.getElementById("pref-meas-hem").value = m.hollowToHem || "";
  document.getElementById("pref-meas-inseam").value = m.inseam || "";
  document.getElementById("pref-meas-notes").value = m.tailoringNotes || "";
  const langSelect = document.getElementById("pref-language-select");
  if (langSelect) {
    populateLanguageSelect(langSelect);
    langSelect.value = state.language || "en";
  }
  const currencySelect = document.getElementById("pref-currency-select");
  if (currencySelect) {
    populateCurrencySelect(currencySelect);
    currencySelect.value = state.currency || "USD";
  }

  state.draftColors = [...(p.favoriteColors || [])];
  state.draftTrends = [...(p.trendTags || [])];
  renderDraftPreferenceChips();

  document.getElementById("preferences-modal").classList.remove("hidden");
}

function closePreferencesModal() {
  document.getElementById("preferences-modal").classList.add("hidden");
}

function openClosetDetailModal(outfitId) {
  const outfit = state.closet.find((o) => o.id === outfitId);
  if (!outfit) return;
  openRichOutfitDetailModal(outfit, { isSavedCloset: true });
}

function openRichOutfitDetailModal(outfit, options = {}) {
  const { isSavedCloset = false, imageSrc = "" } = options;
  state.activeDetailOutfitId = isSavedCloset ? outfit.id : null;
  state.activeDetailOutfit = outfit;

  const breakdown = estimateOutfitPriceBreakdownJs(outfit, state.selectedSeason);
  document.getElementById("detail-audience-pill").textContent = outfit.audience || "Ladies";
  document.getElementById("detail-modal-title").textContent = outfit.title;
  document.getElementById("detail-occasion-line").textContent = outfit.occasion || "Curated Look";

  const detailImg = document.getElementById("detail-design-img");
  if (detailImg) {
    detailImg.src = imageSrc || resolveOutfitDesignImage(outfit);
    detailImg.alt = `${outfit.title || "Modest outfit"} design preview`;
  }
  const priceBadge = document.getElementById("detail-price-badge");
  if (priceBadge) {
    priceBadge.textContent = `${breakdown.hasEstimatedPrices ? "~" : ""}${formatUsd(breakdown.totalUsd)} est.`;
    priceBadge.classList.remove("hidden");
  }
  document.getElementById("detail-coverage-box").textContent =
    outfit.coverageVerification || "Verified modest coverage";

  // Price Breakdown Box
  const priceBox = document.getElementById("detail-price-breakdown-box");
  if (priceBox) {
    const head = el("div", "detail-info-head");
    head.append(
      el("strong", "small", "Item Prices & Availability"),
      el("strong", "small detail-piece-price", `${breakdown.hasEstimatedPrices ? "~" : ""}${formatUsd(breakdown.totalUsd)}`)
    );
    const rows = breakdown.pieces.map((p) => {
      const row = el("div", "detail-price-row");
      const meta = el("div", "detail-piece-meta");
      meta.append(el("span", "detail-piece-name", p.displayName));
      const status = p.isOwnedOrCloset
        ? "Owned"
        : p.matchedItem
          ? (p.inStock ? "In Stock" : "Out of Stock")
          : "Estimated";
      const subParts = [p.boutiqueName, status, p.sizeRange].filter(Boolean).join(" \u2022 ");
      meta.append(el("span", "detail-piece-sub", subParts));
      const priceText = p.isOwnedOrCloset
        ? "Owned"
        : `${p.isEstimatedPrice ? "~" : ""}${formatUsd(p.priceUsd)}`;
      row.append(meta, el("span", `detail-piece-price${p.isOwnedOrCloset ? " is-owned" : ""}`, priceText));
      return row;
    });
    const children = [head, ...rows];
    if (breakdown.hasEstimatedPrices) {
      children.push(el("span", "detail-piece-sub", "~ indicates category estimate for unmatched local pieces"));
    }
    priceBox.replaceChildren(...children);
  }

  // Fabric, Opacity & Layering Comfort Guide Box
  const guideBox = document.getElementById("detail-comfort-guide-box");
  if (guideBox) {
    const g = breakdown.comfortGuide;
    const head = el("div", "detail-info-head");
    head.append(el("strong", "small", "Fabric, Opacity & Layering Guide"));
    const badges = el("div", "comfort-badges-row");
    badges.append(
      el("span", "pill pill-sage", g.fabricFamily),
      el("span", `opacity-pill level-${g.opacityScore}`, g.opacityLevel)
    );
    guideBox.replaceChildren(
      head,
      badges,
      el("p", "small", g.layeringAdvice),
      el("p", "detail-piece-sub", `${g.climateTip} Care: ${g.careNote}`)
    );
  }

  document.getElementById("detail-trend-text").textContent = outfit.trendHighlight || "Editorial capsule";
  document.getElementById("detail-boutiques-text").textContent =
    (breakdown.primaryBoutiques || ["Local Atelier"]).join(" \u2022 ");
  document.getElementById("detail-notes-text").textContent = outfit.stylingNotes || "";

  const favBtn = document.getElementById("detail-fav-btn");
  const editBtn = document.getElementById("detail-edit-btn");
  const delBtn = document.getElementById("detail-delete-btn");
  const capBtn = document.getElementById("detail-toggle-capsule-btn");

  favBtn.classList.toggle("hidden", !isSavedCloset);
  editBtn.classList.toggle("hidden", !isSavedCloset);
  delBtn.classList.toggle("hidden", !isSavedCloset);
  capBtn.classList.toggle("hidden", !isSavedCloset);

  if (isSavedCloset) {
    favBtn.textContent = outfit.favorite ? "\u2665 Favorited" : "\u2661 Favorite";
    const inCapsule = (state.planner.capsule.includedOutfitIds || []).includes(outfit.id);
    capBtn.textContent = inCapsule ? "\u2713 In Capsule" : "Add to Capsule";
  }

  const wearBox = document.getElementById("detail-wear-tracker-box");
  if (wearBox) {
    wearBox.classList.toggle("hidden", !isSavedCloset);
    if (isSavedCloset) {
      renderWearTrackerInDetail(outfit, breakdown);
    }
  }

  document.getElementById("closet-detail-modal").classList.remove("hidden");
}

function renderWearTrackerInDetail(outfit, existingBreakdown) {
  const wearBox = document.getElementById("detail-wear-tracker-box");
  if (!wearBox || !outfit) return;
  const breakdown = existingBreakdown || estimateOutfitPriceBreakdownJs(outfit, state.selectedSeason);
  const count = Number(outfit.wearCount) || 0;
  const cpw = formatCostPerWear(breakdown.totalUsd, count);
  const lastWorn = formatLastWornDate(outfit.lastWornAtMs);
  const countLabel = count === 0 ? "Not worn yet" : count === 1 ? "Worn 1\u00D7" : `Worn ${count}\u00D7`;

  const head = el("div", "detail-info-head");
  head.append(el("strong", "small", "Wear & Cost-Per-Wear"));
  if (cpw) {
    head.append(el("span", "wear-pill", cpw));
  }

  const meta = el("p", "small muted", lastWorn ? `${countLabel} \u2022 Last worn ${lastWorn}` : countLabel);
  const actions = el("div", "wear-tracker-actions");
  const plusBtn = el("button", "btn btn-sm btn-primary", "+1 Wear");
  plusBtn.type = "button";
  plusBtn.addEventListener("click", () => logOutfitWear(outfit.id));
  actions.append(plusBtn);
  if (count > 0) {
    const decBtn = el("button", "btn btn-sm btn-outline", "-1");
    decBtn.type = "button";
    decBtn.addEventListener("click", () => adjustOutfitWear(outfit.id, count - 1));
    const resetBtn = el("button", "btn btn-sm btn-ghost", "Reset");
    resetBtn.type = "button";
    resetBtn.addEventListener("click", () => adjustOutfitWear(outfit.id, 0));
    actions.append(decBtn, resetBtn);
  }
  wearBox.replaceChildren(head, meta, actions);
}

function closeClosetDetailModal() {
  state.activeDetailOutfitId = null;
  state.activeDetailOutfit = null;
  document.getElementById("closet-detail-modal").classList.add("hidden");
}

function openClosetEditModal(outfitId) {
  const outfit = state.closet.find((o) => o.id === outfitId);
  if (!outfit) return;
  state.editingOutfitId = outfitId;
  document.getElementById("edit-outfit-title").value = outfit.title || "";
  document.getElementById("edit-outfit-notes").value = outfit.stylingNotes || "";
  document.getElementById("closet-edit-modal").classList.remove("hidden");
}

function closeClosetEditModal() {
  state.editingOutfitId = null;
  document.getElementById("closet-edit-modal").classList.add("hidden");
}

function openAddInventoryModal() {
  populateSelect("inv-category-select", CATALOG.garmentCategories, "Top");
  populateSelect("inv-audience-select", ["Ladies", "Girls", "Teens"], "Ladies");
  populateSelect("inv-trend-select", CATALOG.trendTags, CATALOG.trendTags[0]);
  document.getElementById("inv-name-input").value = "";
  document.getElementById("inv-boutique-input").value = "Atelier Noor";
  document.getElementById("inv-size-input").value = state.profile.topSize || "M";
  document.getElementById("inv-price-input").value = "78";
  const addAltInput = document.getElementById("inv-alteration-cost-input");
  if (addAltInput) addAltInput.value = "0";
  document.getElementById("inv-color-input").value = state.profile.favoriteColors?.[0] || "Rosewood";
  document.getElementById("inv-coverage-input").value =
    `${state.profile.necklineRule}, ${state.profile.sleeveRule}, opaque lined drape`;
  document.getElementById("add-inventory-modal").classList.remove("hidden");
}

function closeAddInventoryModal() {
  document.getElementById("add-inventory-modal").classList.add("hidden");
}

function openEditInventoryModal(itemId) {
  const item = (state.inventory || []).find((i) => i.id === itemId);
  if (!item) return;
  state.editingInventoryId = itemId;
  document.getElementById("edit-inv-name-input").value = item.name || "";
  document.getElementById("edit-inv-boutique-input").value = item.boutiqueName || "";
  document.getElementById("edit-inv-price-input").value = String(Math.round(Number(item.priceUsd) || 0));
  document.getElementById("edit-inv-color-input").value = item.color || "";
  document.getElementById("edit-inv-size-input").value = item.sizeRange || "";
  document.getElementById("edit-inv-desired-size-input").value = item.desiredSizeNote || "";
  document.getElementById("edit-inv-instock-input").checked = item.inStock !== false;
  document.getElementById("edit-inv-wishlist-input").checked = Boolean(item.wishlist);
  document.getElementById("edit-inv-alteration-status").value =
    CATALOG.alterationStatuses.includes(item.alterationStatus) ? item.alterationStatus : "None";
  document.getElementById("edit-inv-alteration-note").value = item.alterationNote || "";
  const editAltInput = document.getElementById("edit-inv-alteration-cost-input");
  if (editAltInput) editAltInput.value = String(Math.round(Number(item.alterationCostUsd) || 0));
  document.getElementById("edit-inventory-modal").classList.remove("hidden");
}

function closeEditInventoryModal() {
  state.editingInventoryId = null;
  document.getElementById("edit-inventory-modal").classList.add("hidden");
}

/* Shared Deep-Link Banner */
function hydrateSharedDeepLink() {
  const params = new URLSearchParams(window.location.search);
  const title = params.get("title");
  if (!title) return;

  const banner = document.getElementById("shared-look-banner");
  const titleEl = document.getElementById("shared-title");
  const metaEl = document.getElementById("shared-meta");
  const covEl = document.getElementById("shared-coverage");
  const notesEl = document.getElementById("shared-notes");
  const piecesEl = document.getElementById("shared-pieces");
  const deepLinkEl = document.getElementById("shared-deep-link");
  const saveBtn = document.getElementById("save-shared-btn");

  const audience = params.get("audience") || "Ladies";
  const occasion = params.get("occasion") || "Curated Look";
  const coverage = params.get("coverage") || "Verified modest neckline, sleeve & hemline coverage";
  const notes = params.get("notes") || "";
  const pieces = (params.get("pieces") || "").split("|").map((s) => s.trim()).filter(Boolean);

  titleEl.textContent = title;
  metaEl.textContent = `${audience} \u2022 ${occasion}`;
  const sharedImg = document.getElementById("shared-design-img");
  if (sharedImg) {
    sharedImg.src = resolveOutfitDesignImage({ title, audience, occasion, matchedPieces: pieces });
    sharedImg.alt = `${title} design preview`;
    sharedImg.classList.remove("hidden");
  }
  covEl.textContent = coverage;
  notesEl.textContent = notes;
  piecesEl.replaceChildren(...pieces.map((p) => el("span", "tag-chip", p)));

  const query = params.toString();
  deepLinkEl.setAttribute("href", query ? `modesttailor://outfit?${query}` : "modesttailor://outfit");

  saveBtn.onclick = () => {
    toggleSaveOutfit({
      title,
      audience,
      occasion,
      coverageVerification: coverage,
      stylingNotes: notes,
      matchedPieces: pieces,
      boutiqueSources: ["Shared Atelier Look"]
    });
  };
  document.getElementById("dismiss-shared").onclick = () => banner.classList.add("hidden");
  banner.classList.remove("hidden");
}

/* Language Mode & RTL Support (5 languages matching Android res/values-*) */
const LANG_STORAGE_KEY = "modest_tailor_lang_v1";
const LANGUAGES = [
  { tag: "en", nativeName: "English", englishName: "English", shortCode: "EN", rtl: false },
  { tag: "ar", nativeName: "العربية", englishName: "Arabic", shortCode: "AR", rtl: true },
  { tag: "fr", nativeName: "Français", englishName: "French", shortCode: "FR", rtl: false },
  { tag: "tr", nativeName: "Türkçe", englishName: "Turkish", shortCode: "TR", rtl: false },
  { tag: "ur", nativeName: "اردو", englishName: "Urdu", shortCode: "UR", rtl: true }
];

const I18N = {
  en: {
    navStudio: "Tailor Studio",
    navInventory: "Boutique Stock",
    navCloset: "My Closet",
    navPlanner: "Planner",
    navPrefs: "Charter & Sizes",
    androidApp: "Android App",
    studioEyebrow: "PERSONALIZED MODEST STYLING",
    studioTitle: "Modest Tailor Studio",
    closetEyebrow: "SAVED LOOKBOOK",
    closetTitle: "My Closet",
    closetSubtitle: "Bookmarked modest ensembles, personal styling notes, and instant shareable look cards.",
    inventoryEyebrow: "LOCAL BOUTIQUE STOCK",
    inventoryTitle: "Boutique Inventory",
    inventorySubtitle: "Browse local pieces, add new boutique arrivals, or restock items to check exact-size fit alerts.",
    plannerEyebrow: "BUDGET & PACKING",
    plannerTitle: "Wardrobe Planner",
    plannerSubtitle: "Track estimated outfit costs, shopping checklists, and deduplicated travel capsule packing lists.",
    plannerTabShopping: "Budget & Shopping",
    plannerTabCapsule: "Travel Capsule",
    prefModalTitle: "Personalize Your Atelier",
    prefLanguageLabel: "App Language",
    langModalEyebrow: "DISPLAY LANGUAGE",
    langModalTitle: "Choose Language",
    langModalSubtitle: "Switch the interface language immediately. Arabic and Urdu automatically mirror layouts right-to-left.",
    langClose: "Close",
    langChangedToast: "Language updated to English."
  },
  ar: {
    navStudio: "استوديو المنسّقة",
    navInventory: "مخزون المتاجر",
    navCloset: "خزانتي",
    navPlanner: "المخطط",
    navPrefs: "الميثاق والمقاسات",
    androidApp: "تطبيق أندرويد",
    studioEyebrow: "تنسيق محتشم مخصص",
    studioTitle: "استوديو الخياط المحتشم",
    closetEyebrow: "دفتر الإطلالات المحفوظة",
    closetTitle: "خزانتي",
    closetSubtitle: "إطلالات محتشمة محفوظة مع ملاحظات التنسيق وبطاقات المشاركة الفورية.",
    inventoryEyebrow: "مخزون المتاجر المحلية",
    inventoryTitle: "مخزون البوتيك",
    inventorySubtitle: "تصفحي القطع المحلية وأضيفي الوصول الجديد أو عدّلي التعديلات وتنبيهات المقاس.",
    plannerEyebrow: "الميزانية والحقائب",
    plannerTitle: "مخطط الخزانة",
    plannerSubtitle: "تابعي التكلفة التقديرية وقوائم التسوق وكبسولة السفر.",
    plannerTabShopping: "الميزانية والتسوق",
    plannerTabCapsule: "كبسولة السفر",
    prefModalTitle: "خصّصي أتيليه الأزياء",
    prefLanguageLabel: "لغة التطبيق",
    langModalEyebrow: "لغة العرض",
    langModalTitle: "اختيار اللغة",
    langModalSubtitle: "بدّلي لغة الواجهة فوراً. تدعم العربية والأردية اتجاه من اليمين لليسار تلقائياً.",
    langClose: "إغلاق",
    langChangedToast: "تم تغيير اللغة إلى العربية."
  },
  fr: {
    navStudio: "Studio",
    navInventory: "Stock",
    navCloset: "Mon Dressing",
    navPlanner: "Planificateur",
    navPrefs: "Charte & Tailles",
    androidApp: "App Android",
    studioEyebrow: "STYLISME MODESTE SUR MESURE",
    studioTitle: "Studio Modest Tailor",
    closetEyebrow: "LOOKBOOK ENREGISTRÉ",
    closetTitle: "Mon Dressing",
    closetSubtitle: "Tenues modestes favorites, notes de style et cartes partageables instantanément.",
    inventoryEyebrow: "STOCK BOUTIQUE LOCAL",
    inventoryTitle: "Inventaire Boutique",
    inventorySubtitle: "Parcourez les pièces locales, ajoutez des nouveautés et suivez vos retouches.",
    plannerEyebrow: "BUDGET & VALISE",
    plannerTitle: "Planificateur",
    plannerSubtitle: "Suivez vos budgets, listes d'achats et capsules de voyage.",
    plannerTabShopping: "Budget & Achats",
    plannerTabCapsule: "Capsule Voyage",
    prefModalTitle: "Personnaliser votre Atelier",
    prefLanguageLabel: "Langue de l'application",
    langModalEyebrow: "LANGUE D'AFFICHAGE",
    langModalTitle: "Choisir la langue",
    langModalSubtitle: "Changez la langue instantanément. L'arabe et l'ourdou basculent automatiquement en RTL.",
    langClose: "Fermer",
    langChangedToast: "Langue mise à jour en Français."
  },
  tr: {
    navStudio: "Stüdyo",
    navInventory: "Stok",
    navCloset: "Dolabım",
    navPlanner: "Planlayıcı",
    navPrefs: "Kurallar & Beden",
    androidApp: "Android Uygulama",
    studioEyebrow: "ÖZEL TESETTÜR STİL",
    studioTitle: "Modest Tailor Stüdyo",
    closetEyebrow: "KAYITLI KOMBİNLER",
    closetTitle: "Dolabım",
    closetSubtitle: "Kaydedilmiş kombinler, kişisel stil notları ve paylaşılabilir kartlar.",
    inventoryEyebrow: "YEREL BUTİK STOĞU",
    inventoryTitle: "Butik Envanteri",
    inventorySubtitle: "Yerel parçaları keşfedin, yeni ürünler ekleyin ve tadilatları takip edin.",
    plannerEyebrow: "BÜTÇE & BAVUL",
    plannerTitle: "Gardırop Planlayıcı",
    plannerSubtitle: "Tahmini fiyatları, alışveriş listesini ve seyahat kapsüllerini yönetin.",
    plannerTabShopping: "Bütçe & Alışveriş",
    plannerTabCapsule: "Seyahat Kapsülü",
    prefModalTitle: "Atölyenizi Kişiselleştirin",
    prefLanguageLabel: "Uygulama Dili",
    langModalEyebrow: "GÖRÜNTÜLEME DİLİ",
    langModalTitle: "Dil Seçin",
    langModalSubtitle: "Arayüz dilini anında değiştirin. Arapça ve Urduca otomatik olarak RTL olur.",
    langClose: "Kapat",
    langChangedToast: "Dil Türkçe olarak güncellendi."
  },
  ur: {
    navStudio: "اسٹوڈیو",
    navInventory: "اسٹاک",
    navCloset: "میری الماری",
    navPlanner: "پلانر",
    navPrefs: "اصول اور سائز",
    androidApp: "اینڈرائیڈ ایپ",
    studioEyebrow: "مخصوص باحیا اسٹائلنگ",
    studioTitle: "Modest Tailor اسٹوڈیو",
    closetEyebrow: "محفوظ لک بک",
    closetTitle: "میری الماری",
    closetSubtitle: "محفوظ شدہ باحیا جوڑے، اسٹائل نوٹس اور فوری شیئر کارڈز۔",
    inventoryEyebrow: "مقامی بوتیک اسٹاک",
    inventoryTitle: "بوتیک انوینٹری",
    inventorySubtitle: "مقامی ملبوسات دیکھیں، نئے جوڑے شامل کریں اور الٹریشن ٹریک کریں۔",
    plannerEyebrow: "بجٹ اور پیکنگ",
    plannerTitle: "الماری پلانر",
    plannerSubtitle: "تخمینی قیمتیں، شاپنگ لسٹ اور سفری کیپسول سنبھالیں۔",
    plannerTabShopping: "بجٹ اور خریداری",
    plannerTabCapsule: "سفری کیپسول",
    prefModalTitle: "اپنا اٹیلیئر ترتیب دیں",
    prefLanguageLabel: "ایپ کی زبان",
    langModalEyebrow: "زبان کا انتخاب",
    langModalTitle: "زبان منتخب کریں",
    langModalSubtitle: "انٹرفیس کی زبان فوراً بدلیں۔ عربی اور اردو خودکار طور پر دائیں سے بائیں (RTL) ہوتی ہیں۔",
    langClose: "بند کریں",
    langChangedToast: "زبان اردو میں تبدیل کر دی گئی۔"
  }
};

function loadLanguage() {
  try {
    const saved = (localStorage.getItem(LANG_STORAGE_KEY) || "en").toLowerCase();
    return LANGUAGES.some((l) => l.tag === saved) ? saved : "en";
  } catch {
    return "en";
  }
}

function saveLanguage(tag) {
  try {
    localStorage.setItem(LANG_STORAGE_KEY, tag);
  } catch {
    // ignore storage quota errors
  }
}

function getLanguageMeta(tag) {
  return LANGUAGES.find((l) => l.tag === tag) || LANGUAGES[0];
}

function t(key) {
  const dict = I18N[state.language] || I18N.en;
  return dict[key] || I18N.en[key] || key;
}

function populateLanguageSelect(selectEl) {
  if (!selectEl) return;
  selectEl.replaceChildren(
    ...LANGUAGES.map((lang) => {
      const opt = el("option", "", `${lang.nativeName} (${lang.englishName})`);
      opt.value = lang.tag;
      return opt;
    })
  );
}

function applyLanguage() {
  const meta = getLanguageMeta(state.language);
  document.documentElement.lang = meta.tag;
  document.documentElement.dir = meta.rtl ? "rtl" : "ltr";

  const setText = (id, text) => {
    const node = document.getElementById(id);
    if (node) node.textContent = text;
  };
  setText("language-switcher-code", meta.shortCode);
  setText("nav-label-studio", t("navStudio"));
  setText("nav-label-inventory", t("navInventory"));
  setText("nav-label-closet", t("navCloset"));
  setText("nav-label-planner", t("navPlanner"));
  setText("nav-label-preferences", t("navPrefs"));
  setText("topbar-android-link", t("androidApp"));
  setText("studio-eyebrow", t("studioEyebrow"));
  setText("studio-title", t("studioTitle"));
  setText("closet-eyebrow", t("closetEyebrow"));
  setText("closet-title", t("closetTitle"));
  setText("closet-subtitle", t("closetSubtitle"));
  setText("inventory-eyebrow", t("inventoryEyebrow"));
  setText("inventory-title", t("inventoryTitle"));
  setText("inventory-subtitle", t("inventorySubtitle"));
  setText("planner-eyebrow", t("plannerEyebrow"));
  setText("planner-title", t("plannerTitle"));
  setText("planner-subtitle", t("plannerSubtitle"));
  setText("planner-tab-shopping", t("plannerTabShopping"));
  setText("planner-tab-capsule", t("plannerTabCapsule"));
  setText("pref-modal-title", t("prefModalTitle"));
  setText("pref-language-label", t("prefLanguageLabel"));
  setText("language-modal-eyebrow", t("langModalEyebrow"));
  setText("language-modal-title", t("langModalTitle"));
  setText("language-modal-subtitle", t("langModalSubtitle"));
  setText("cancel-language-btn", t("langClose"));

  const langSelect = document.getElementById("pref-language-select");
  if (langSelect) {
    populateLanguageSelect(langSelect);
    langSelect.value = meta.tag;
  }
  applyCurrencyStrings();
  renderPromoBanner();
  renderPlanner();
}

/* Display Currency */
const CURRENCY_STORAGE_KEY = "modest_tailor_currency_v1";
const CURRENCIES = [
  { code: "USD", symbol: "$", displayName: "US Dollar", rate: 1.0 },
  { code: "EUR", symbol: "€", displayName: "Euro", rate: 0.92 },
  { code: "GBP", symbol: "£", displayName: "British Pound", rate: 0.79 },
  { code: "AED", symbol: "AED ", displayName: "UAE Dirham", rate: 3.67 },
  { code: "SAR", symbol: "SAR ", displayName: "Saudi Riyal", rate: 3.75 },
  { code: "TRY", symbol: "₺", displayName: "Turkish Lira", rate: 34.0 },
  { code: "CAD", symbol: "CA$", displayName: "Canadian Dollar", rate: 1.38 },
  { code: "PKR", symbol: "PKR ", displayName: "Pakistani Rupee", rate: 278.0 },
  { code: "MYR", symbol: "RM ", displayName: "Malaysian Ringgit", rate: 4.45 }
];

const CURRENCY_I18N = {
  en: {
    prefLabel: "Display Currency",
    eyebrow: "DISPLAY CURRENCY",
    title: "Choose Currency",
    subtitle: "Convert displayed boutique prices, budgets, and cost-per-wear estimates immediately.",
    rateNote: "Using built-in approximate exchange rates. Saved records remain stored in USD.",
    close: "Close",
    toast: (code) => `Currency updated to ${code}.`
  },
  ar: {
    prefLabel: "عملة العرض",
    eyebrow: "عملة العرض",
    title: "اختيار العملة",
    subtitle: "حوّلي أسعار البوتيك والميزانيات وتكلفة الارتداء المعروضة فوراً.",
    rateNote: "تُستخدم أسعار صرف تقريبية مدمجة. تبقى السجلات المحفوظة بالدولار الأمريكي.",
    close: "إغلاق",
    toast: (code) => `تم تحديث العملة إلى ${code}.`
  },
  fr: {
    prefLabel: "Devise d'affichage",
    eyebrow: "DEVISE D'AFFICHAGE",
    title: "Choisir la devise",
    subtitle: "Convertissez immédiatement les prix, budgets et coûts par port affichés.",
    rateNote: "Taux de change approximatifs intégrés. Les données enregistrées restent en USD.",
    close: "Fermer",
    toast: (code) => `Devise mise à jour : ${code}.`
  },
  tr: {
    prefLabel: "Para Birimi",
    eyebrow: "PARA BİRİMİ",
    title: "Para Birimi Seçin",
    subtitle: "Görüntülenen butik fiyatlarını, bütçeleri ve giyim başı maliyeti anında dönüştürün.",
    rateNote: "Yerleşik yaklaşık döviz kurları kullanılır. Kayıtlı veriler USD olarak saklanır.",
    close: "Kapat",
    toast: (code) => `Para birimi ${code} olarak güncellendi.`
  },
  ur: {
    prefLabel: "کرنسی",
    eyebrow: "کرنسی کا انتخاب",
    title: "کرنسی منتخب کریں",
    subtitle: "دکھائی جانے والی قیمتیں، بجٹ اور فی پہناو لاگت فوراً تبدیل کریں۔",
    rateNote: "تقریباً درست بلٹ ان شرح تبادلہ استعمال کی جاتی ہے۔ محفوظ ڈیٹا USD میں رہتا ہے۔",
    close: "بند کریں",
    toast: (code) => `کرنسی ${code} پر تبدیل کر دی گئی۔`
  }
};

function currencyText() {
  return CURRENCY_I18N[state.language] || CURRENCY_I18N.en;
}

function loadCurrency() {
  try {
    const saved = String(localStorage.getItem(CURRENCY_STORAGE_KEY) || "USD").trim().toUpperCase();
    return CURRENCIES.some((c) => c.code === saved) ? saved : "USD";
  } catch {
    return "USD";
  }
}

function saveCurrency(code) {
  try {
    localStorage.setItem(CURRENCY_STORAGE_KEY, code);
  } catch {
    // ignore storage quota errors
  }
}

function getCurrencyMeta(code) {
  const normalized = String(code || state.currency || "USD").trim().toUpperCase();
  return CURRENCIES.find((c) => c.code === normalized) || CURRENCIES[0];
}

function formatCurrencyRateHint(meta) {
  if (meta.code === "USD") return "Base currency (1 USD)";
  const rateText = meta.rate >= 10 ? meta.rate.toFixed(1) : meta.rate.toFixed(2);
  return `~${rateText} ${meta.code} per USD`;
}

function populateCurrencySelect(selectEl) {
  if (!selectEl) return;
  selectEl.replaceChildren(
    ...CURRENCIES.map((c) => {
      const opt = el("option", "", `${c.displayName} (${c.code})`);
      opt.value = c.code;
      return opt;
    })
  );
}

function applyCurrencyStrings() {
  const meta = getCurrencyMeta(state.currency);
  const ct = currencyText();
  const setText = (id, text) => {
    const node = document.getElementById(id);
    if (node) node.textContent = text;
  };
  setText("currency-switcher-symbol", meta.symbol.trim());
  setText("currency-switcher-code", meta.code);
  setText("pref-currency-label", ct.prefLabel);
  setText("currency-modal-eyebrow", ct.eyebrow);
  setText("currency-modal-title", ct.title);
  setText("currency-modal-subtitle", ct.subtitle);
  setText("currency-rate-note", ct.rateNote);
  setText("cancel-currency-btn", ct.close);
  const currencySelect = document.getElementById("pref-currency-select");
  if (currencySelect) {
    populateCurrencySelect(currencySelect);
    currencySelect.value = meta.code;
  }
}

function renderCurrencyOptions() {
  const listEl = document.getElementById("currency-options-list");
  if (!listEl) return;
  const activeCode = getCurrencyMeta(state.currency).code;
  listEl.replaceChildren(
    ...CURRENCIES.map((c) => {
      const btn = el("button", `lang-option-card${c.code === activeCode ? " active" : ""}`);
      btn.type = "button";
      btn.dataset.currency = c.code;

      const metaDiv = el("div", "lang-option-meta");
      const titleRow = el("div", "lang-option-title-row");
      titleRow.appendChild(el("span", "", `${c.displayName} (${c.code})`));
      titleRow.appendChild(el("span", "lang-rtl-badge", c.symbol.trim()));
      metaDiv.appendChild(titleRow);
      metaDiv.appendChild(el("span", "muted small", formatCurrencyRateHint(c)));
      btn.appendChild(metaDiv);

      btn.appendChild(el("span", "lang-option-check", c.code === activeCode ? "\u2713" : ""));
      btn.addEventListener("click", () => {
        setAppCurrency(c.code, true);
        closeCurrencyModal();
      });
      return btn;
    })
  );
}

function setAppCurrency(code, announce = false) {
  const meta = getCurrencyMeta(code);
  state.currency = meta.code;
  saveCurrency(meta.code);
  applyCurrencyStrings();
  renderCurrencyOptions();
  renderAll();
  const detailModal = document.getElementById("closet-detail-modal");
  if (detailModal && !detailModal.classList.contains("hidden") && state.activeDetailOutfitId) {
    openClosetDetailModal(state.activeDetailOutfitId);
  }
  if (announce) {
    showToast(currencyText().toast(meta.code));
  }
}

function openCurrencyModal() {
  applyCurrencyStrings();
  renderCurrencyOptions();
  const modal = document.getElementById("currency-modal");
  if (modal) modal.classList.remove("hidden");
}

function closeCurrencyModal() {
  const modal = document.getElementById("currency-modal");
  if (modal) modal.classList.add("hidden");
}

/* Dynamic Studio Promotional Banner */
const PROMO_STORAGE_KEY = "modest_tailor_promos_v1";
const DEFAULT_PROMOS = [
  {
    id: "promo_noor_winter",
    title: "Winter Abayas & Trench Outerwear",
    boutiqueName: "Atelier Noor",
    code: "NOOR20",
    discountLabel: "20% OFF",
    seasonTag: "WINTER EDIT",
    minSpendUsd: 120,
    expiryLabel: "Seasonal offer",
    active: true,
    tone: "rosewood"
  },
  {
    id: "promo_olive_knit",
    title: "Layered Co-ords & Modest Knits",
    boutiqueName: "Olive & Loom Boutique",
    code: "OLIVE15",
    discountLabel: "15% OFF",
    seasonTag: "BOUTIQUE CODE",
    minSpendUsd: 85,
    expiryLabel: "Limited run",
    active: true,
    tone: "sage"
  },
  {
    id: "promo_cedar_family",
    title: "Girls & Teens Occasionwear Event",
    boutiqueName: "Little Cedar Modest Kids",
    code: "CEDAR10",
    discountLabel: "10% OFF",
    seasonTag: "FAMILY SALE",
    minSpendUsd: 60,
    expiryLabel: "While stock lasts",
    active: true,
    tone: "brass"
  },
  {
    id: "promo_harir_silk",
    title: "Silk Hijabs & Evening Shawl Trio",
    boutiqueName: "Dar Al-Harir",
    code: "HARIR25",
    discountLabel: "25% OFF",
    seasonTag: "ATELIER SPECIAL",
    minSpendUsd: 150,
    expiryLabel: "Select silk lines",
    active: true,
    tone: "rosewood"
  }
];

const PROMO_I18N = {
  en: {
    copy: "Copy",
    copied: "Copied!",
    minSpend: (amt) => `Min ${amt}`,
    restoreChip: (n) => `Seasonal Offers (${n})`,
    addChip: "Add Boutique Promo",
    copiedToast: (code) => `Copied promo code ${code}.`,
    managerEyebrow: "SEASONAL SALES",
    managerTitle: "Boutique Offers & Codes",
    managerSubtitle: "Toggle, remove, or add your own seasonal sale codes. Default offers are curated for starter boutiques and stored on this browser.",
    addHeading: "Add Promo Code",
    labelTitle: "Sale Title",
    labelCode: "Promo Code",
    labelDiscount: "Discount",
    labelBoutique: "Boutique",
    labelMinSpend: "Min Spend (USD)",
    addCta: "Add Offer",
    resetCta: "Restore Default Offers",
    done: "Done",
    activeLabel: "Active",
    pausedLabel: "Paused",
    deleteLabel: "Delete"
  },
  ar: {
    copy: "نسخ",
    copied: "تم النسخ!",
    minSpend: (amt) => `الحد الأدنى ${amt}`,
    restoreChip: (n) => `عروض الموسم (${n})`,
    addChip: "إضافة عرض بوتيك",
    copiedToast: (code) => `تم نسخ كود الخصم ${code}.`,
    managerEyebrow: "عروض موسمية",
    managerTitle: "عروض وأكواد البوتيك",
    managerSubtitle: "فعّلي أو احذفي أو أضيفي أكواد الخصم الخاصة بك. تُحفظ العروض على هذا المتصفح.",
    addHeading: "إضافة كود خصم",
    labelTitle: "عنوان العرض",
    labelCode: "كود الخصم",
    labelDiscount: "الخصم",
    labelBoutique: "البوتيك",
    labelMinSpend: "الحد الأدنى (USD)",
    addCta: "إضافة العرض",
    resetCta: "استعادة العروض الافتراضية",
    done: "تم",
    activeLabel: "فعّال",
    pausedLabel: "متوقف",
    deleteLabel: "حذف"
  },
  fr: {
    copy: "Copier",
    copied: "Copié !",
    minSpend: (amt) => `Min ${amt}`,
    restoreChip: (n) => `Offres de saison (${n})`,
    addChip: "Ajouter une promo",
    copiedToast: (code) => `Code promo ${code} copié.`,
    managerEyebrow: "VENTES DE SAISON",
    managerTitle: "Offres & codes boutique",
    managerSubtitle: "Activez, supprimez ou ajoutez vos propres codes promo. Les offres sont stockées dans ce navigateur.",
    addHeading: "Ajouter un code promo",
    labelTitle: "Titre de l'offre",
    labelCode: "Code promo",
    labelDiscount: "Remise",
    labelBoutique: "Boutique",
    labelMinSpend: "Achat min (USD)",
    addCta: "Ajouter l'offre",
    resetCta: "Restaurer les offres",
    done: "Terminé",
    activeLabel: "Actif",
    pausedLabel: "Pause",
    deleteLabel: "Supprimer"
  },
  tr: {
    copy: "Kopyala",
    copied: "Kopyalandı!",
    minSpend: (amt) => `Min ${amt}`,
    restoreChip: (n) => `Sezon Fırsatları (${n})`,
    addChip: "İndirim Kodu Ekle",
    copiedToast: (code) => `${code} kodu kopyalandı.`,
    managerEyebrow: "SEZON İNDİRİMLERİ",
    managerTitle: "Butik Fırsatları ve Kodlar",
    managerSubtitle: "Kendi sezonluk indirim kodlarınızı ekleyin, açıp kapatın veya silin.",
    addHeading: "İndirim Kodu Ekle",
    labelTitle: "Kampanya Adı",
    labelCode: "İndirim Kodu",
    labelDiscount: "İndirim",
    labelBoutique: "Butik",
    labelMinSpend: "Min Sepet (USD)",
    addCta: "Fırsat Ekle",
    resetCta: "Varsayılanları Yükle",
    done: "Tamam",
    activeLabel: "Aktif",
    pausedLabel: "Duraklatıldı",
    deleteLabel: "Sil"
  },
  ur: {
    copy: "کاپی",
    copied: "کاپی ہو گیا!",
    minSpend: (amt) => `کم از کم ${amt}`,
    restoreChip: (n) => `موسمی آفرز (${n})`,
    addChip: "بوتیک کوڈ شامل کریں",
    copiedToast: (code) => `کوڈ ${code} کاپی ہو گیا۔`,
    managerEyebrow: "موسمی سیل",
    managerTitle: "بوتیک آفرز اور کوڈز",
    managerSubtitle: "اپنے ڈسکاؤنٹ کوڈز شامل کریں، بند یا فعال کریں۔",
    addHeading: "نیا پرومو کوڈ",
    labelTitle: "سیل کا عنوان",
    labelCode: "پرومو کوڈ",
    labelDiscount: "رعایت",
    labelBoutique: "بوتیک",
    labelMinSpend: "کم از کم خرید (USD)",
    addCta: "آفر شامل کریں",
    resetCta: "ڈیفالٹ آفرز بحال کریں",
    done: "مکمل",
    activeLabel: "فعال",
    pausedLabel: "بند",
    deleteLabel: "حذف"
  }
};

function promoText() {
  return PROMO_I18N[state.language] || PROMO_I18N.en;
}

function loadPromoState() {
  try {
    const raw = localStorage.getItem(PROMO_STORAGE_KEY);
    if (!raw) {
      return { promos: DEFAULT_PROMOS.map((p) => ({ ...p })), bannerDismissed: false };
    }
    const parsed = JSON.parse(raw);
    const promos = Array.isArray(parsed.promos)
      ? parsed.promos
          .filter((p) => p && String(p.title || "").trim() && String(p.code || "").trim())
          .map((p, idx) => ({
            id: String(p.id || `promo_${idx}`),
            title: String(p.title).trim().slice(0, 80),
            boutiqueName: String(p.boutiqueName || "Local Atelier").trim().slice(0, 60),
            code: String(p.code).trim().toUpperCase().replace(/\s+/g, "").slice(0, 24),
            discountLabel: String(p.discountLabel || "SALE").trim().toUpperCase().slice(0, 24),
            seasonTag: String(p.seasonTag || "SEASONAL SALE").trim().toUpperCase().slice(0, 24),
            minSpendUsd: Math.max(0, Math.min(50000, Number(p.minSpendUsd) || 0)),
            expiryLabel: String(p.expiryLabel || "").trim().slice(0, 40),
            active: p.active !== false,
            tone: ["rosewood", "sage", "brass"].includes(p.tone) ? p.tone : "rosewood"
          }))
      : DEFAULT_PROMOS.map((p) => ({ ...p }));
    return {
      promos,
      bannerDismissed: Boolean(parsed.bannerDismissed)
    };
  } catch {
    return { promos: DEFAULT_PROMOS.map((p) => ({ ...p })), bannerDismissed: false };
  }
}

function savePromoState(promoState) {
  try {
    localStorage.setItem(PROMO_STORAGE_KEY, JSON.stringify(promoState));
  } catch {
    // ignore storage quota errors
  }
}

let promoRotationTimer = null;
let promoCopiedResetTimer = null;

function getActivePromos() {
  const list = state.promoState?.promos || [];
  return list.filter((p) => p.active);
}

function schedulePromoRotation() {
  if (promoRotationTimer) {
    clearInterval(promoRotationTimer);
    promoRotationTimer = null;
  }
  const active = getActivePromos();
  if (state.promoPaused || state.promoState?.bannerDismissed || active.length <= 1) return;
  promoRotationTimer = setInterval(() => {
    const currentActive = getActivePromos();
    if (currentActive.length <= 1 || state.promoPaused || state.promoState?.bannerDismissed) return;
    state.promoIndex = ((state.promoIndex || 0) + 1) % currentActive.length;
    renderPromoBanner();
  }, 5500);
}

function renderPromoBanner() {
  const banner = document.getElementById("studio-promo-banner");
  const restoreBtn = document.getElementById("promo-restore-btn");
  if (!banner || !restoreBtn) return;

  const pt = promoText();
  const promoState = state.promoState || { promos: DEFAULT_PROMOS, bannerDismissed: false };
  const activePromos = promoState.promos.filter((p) => p.active);

  const setText = (id, text) => {
    const node = document.getElementById(id);
    if (node) node.textContent = text;
  };
  setText("promo-manager-eyebrow", pt.managerEyebrow);
  setText("promo-manager-title", pt.managerTitle);
  setText("promo-manager-subtitle", pt.managerSubtitle);
  setText("promo-add-heading", pt.addHeading);
  setText("promo-label-title", pt.labelTitle);
  setText("promo-label-code", pt.labelCode);
  setText("promo-label-discount", pt.labelDiscount);
  setText("promo-label-boutique", pt.labelBoutique);
  setText("promo-label-min-spend", pt.labelMinSpend);
  setText("promo-add-submit-btn", pt.addCta);
  setText("promo-reset-defaults-btn", pt.resetCta);
  setText("cancel-promo-manager-btn", pt.done);

  if (promoState.bannerDismissed || activePromos.length === 0) {
    banner.classList.add("hidden");
    restoreBtn.classList.remove("hidden");
    setText(
      "promo-restore-label",
      activePromos.length > 0 ? pt.restoreChip(activePromos.length) : pt.addChip
    );
    return;
  }

  banner.classList.remove("hidden");
  restoreBtn.classList.add("hidden");

  const idx = Math.max(0, Math.min(activePromos.length - 1, state.promoIndex || 0));
  state.promoIndex = idx;
  const promo = activePromos[idx];

  banner.classList.remove("promo-tone-rosewood", "promo-tone-sage", "promo-tone-brass");
  banner.classList.add(`promo-tone-${promo.tone || "rosewood"}`);

  setText("promo-discount-badge", promo.discountLabel);
  setText("promo-season-tag", promo.seasonTag);
  setText("promo-title", promo.title);

  const metaParts = [promo.boutiqueName];
  if (promo.minSpendUsd > 0) metaParts.push(pt.minSpend(formatUsd(promo.minSpendUsd)));
  if (promo.expiryLabel) metaParts.push(promo.expiryLabel);
  setText("promo-meta", metaParts.join(" \u2022 "));

  setText("promo-code-text", promo.code);
  setText("promo-copy-label", state.copiedPromoCode === promo.code ? pt.copied : pt.copy);
  setText("promo-apply-planner-btn", plannerPromoText().applyInPlanner);

  const pauseBtn = document.getElementById("promo-pause-btn");
  if (pauseBtn) {
    pauseBtn.textContent = state.promoPaused ? "\u25B6" : "\u275A\u275A";
    pauseBtn.classList.toggle("hidden", activePromos.length <= 1);
  }
  const controls = document.getElementById("promo-carousel-controls");
  if (controls) {
    controls.classList.toggle("hidden", activePromos.length <= 1);
  }
  const dots = document.getElementById("promo-dots");
  if (dots) {
    dots.replaceChildren(
      ...activePromos.map((p, i) => {
        const dot = el("button", `promo-dot${i === idx ? " active" : ""}`);
        dot.type = "button";
        dot.setAttribute("aria-label", p.title);
        dot.addEventListener("click", () => {
          state.promoIndex = i;
          renderPromoBanner();
          schedulePromoRotation();
        });
        return dot;
      })
    );
  }
}

function renderPromoManagerList() {
  const listEl = document.getElementById("promo-manager-list");
  if (!listEl) return;
  const pt = promoText();
  const promos = state.promoState?.promos || [];
  listEl.replaceChildren(
    ...promos.map((p) => {
      const row = el("div", "promo-manager-row");
      const meta = el("div", "promo-manager-meta");
      const titleLine = el("div", "promo-manager-title-line");
      titleLine.appendChild(el("span", "promo-manager-code", p.code));
      titleLine.appendChild(el("span", "lang-rtl-badge", p.discountLabel));
      meta.appendChild(titleLine);
      meta.appendChild(el("span", "small", p.title));
      const subParts = [p.boutiqueName];
      if (p.minSpendUsd > 0) subParts.push(pt.minSpend(formatUsd(p.minSpendUsd)));
      meta.appendChild(el("span", "muted small", subParts.join(" \u2022 ")));

      const actions = el("div", "promo-manager-actions");
      const toggleBtn = el("button", `btn btn-sm ${p.active ? "btn-primary" : "btn-outline"}`, p.active ? pt.activeLabel : pt.pausedLabel);
      toggleBtn.type = "button";
      toggleBtn.addEventListener("click", () => {
        state.promoState.promos = state.promoState.promos.map((x) =>
          x.id === p.id ? { ...x, active: !x.active } : x
        );
        state.promoIndex = 0;
        savePromoState(state.promoState);
        renderPromoManagerList();
        renderPromoBanner();
        schedulePromoRotation();
      });

      const delBtn = el("button", "btn btn-sm btn-ghost", pt.deleteLabel);
      delBtn.type = "button";
      delBtn.addEventListener("click", () => {
        state.promoState.promos = state.promoState.promos.filter((x) => x.id !== p.id);
        state.promoIndex = 0;
        savePromoState(state.promoState);
        renderPromoManagerList();
        renderPromoBanner();
        schedulePromoRotation();
      });

      actions.append(toggleBtn, delBtn);
      row.append(meta, actions);
      return row;
    })
  );
}

function openPromoManagerModal() {
  renderPromoBanner();
  renderPromoManagerList();
  const modal = document.getElementById("promo-manager-modal");
  if (modal) modal.classList.remove("hidden");
}

function closePromoManagerModal() {
  const modal = document.getElementById("promo-manager-modal");
  if (modal) modal.classList.add("hidden");
}

function copyActivePromoCode() {
  const active = getActivePromos();
  if (!active.length) return;
  const promo = active[Math.max(0, Math.min(active.length - 1, state.promoIndex || 0))];
  if (navigator.clipboard && typeof navigator.clipboard.writeText === "function") {
    navigator.clipboard.writeText(promo.code).catch(() => {});
  }
  state.copiedPromoCode = promo.code;
  renderPromoBanner();
  showToast(promoText().copiedToast(promo.code));
  if (promoCopiedResetTimer) clearTimeout(promoCopiedResetTimer);
  promoCopiedResetTimer = setTimeout(() => {
    state.copiedPromoCode = "";
    renderPromoBanner();
  }, 2200);
}

function renderLanguageOptions() {
  const listEl = document.getElementById("language-options-list");
  if (!listEl) return;
  const activeTag = state.language || "en";
  listEl.replaceChildren(
    ...LANGUAGES.map((lang) => {
      const btn = el("button", `lang-option-card${lang.tag === activeTag ? " active" : ""}`);
      btn.type = "button";
      btn.dataset.lang = lang.tag;

      const metaDiv = el("div", "lang-option-meta");
      const titleRow = el("div", "lang-option-title-row");
      titleRow.appendChild(el("span", "", lang.nativeName));
      if (lang.rtl) {
        titleRow.appendChild(el("span", "lang-rtl-badge", "RTL"));
      }
      metaDiv.appendChild(titleRow);
      metaDiv.appendChild(el("span", "muted small", `${lang.englishName} (${lang.shortCode})`));
      btn.appendChild(metaDiv);

      btn.appendChild(el("span", "lang-option-check", lang.tag === activeTag ? "\u2713" : ""));
      btn.addEventListener("click", () => {
        setAppLanguage(lang.tag, true);
        closeLanguageModal();
      });
      return btn;
    })
  );
}

function setAppLanguage(tag, announce = false) {
  const meta = getLanguageMeta(tag);
  state.language = meta.tag;
  saveLanguage(meta.tag);
  applyLanguage();
  renderLanguageOptions();
  renderInventory();
  renderShoppingBag();
  if (announce) {
    showToast(t("langChangedToast"));
  }
}

function openLanguageModal() {
  renderLanguageOptions();
  const modal = document.getElementById("language-modal");
  if (modal) modal.classList.remove("hidden");
}

function closeLanguageModal() {
  const modal = document.getElementById("language-modal");
  if (modal) modal.classList.add("hidden");
}

/* Event Wiring */
document.addEventListener("DOMContentLoaded", () => {
  state.language = loadLanguage();
  state.currency = loadCurrency();
  state.promoState = loadPromoState();
  state.promoIndex = 0;
  state.promoPaused = false;
  state.copiedPromoCode = "";
  applyLanguage();
  applyCurrencyStrings();
  renderAll();
  schedulePromoRotation();
  hydrateSharedDeepLink();

  document.getElementById("promo-copy-btn").addEventListener("click", copyActivePromoCode);
  const applyBannerBtn = document.getElementById("promo-apply-planner-btn");
  if (applyBannerBtn) {
    applyBannerBtn.addEventListener("click", () => {
      const active = getActivePromos();
      if (!active.length) return;
      const promo = active[Math.max(0, Math.min(active.length - 1, state.promoIndex || 0))];
      applyPlannerPromoCode(promo.code, true);
    });
  }
  const plannerPromoApplyBtn = document.getElementById("planner-promo-apply-btn");
  if (plannerPromoApplyBtn) {
    plannerPromoApplyBtn.addEventListener("click", () => {
      const input = document.getElementById("planner-promo-input");
      if (input && input.value.trim()) applyPlannerPromoCode(input.value, false);
    });
  }
  const plannerPromoInput = document.getElementById("planner-promo-input");
  if (plannerPromoInput) {
    plannerPromoInput.addEventListener("keydown", (e) => {
      if (e.key === "Enter" && plannerPromoInput.value.trim()) {
        e.preventDefault();
        applyPlannerPromoCode(plannerPromoInput.value, false);
      }
    });
  }
  const plannerPromoRemoveBtn = document.getElementById("planner-promo-remove-btn");
  if (plannerPromoRemoveBtn) {
    plannerPromoRemoveBtn.addEventListener("click", clearPlannerPromoCode);
  }
  document.getElementById("promo-pause-btn").addEventListener("click", () => {
    state.promoPaused = !state.promoPaused;
    renderPromoBanner();
    schedulePromoRotation();
  });
  document.getElementById("promo-prev-btn").addEventListener("click", () => {
    const active = getActivePromos();
    if (active.length <= 1) return;
    state.promoIndex = (state.promoIndex - 1 + active.length) % active.length;
    renderPromoBanner();
    schedulePromoRotation();
  });
  document.getElementById("promo-next-btn").addEventListener("click", () => {
    const active = getActivePromos();
    if (active.length <= 1) return;
    state.promoIndex = (state.promoIndex + 1) % active.length;
    renderPromoBanner();
    schedulePromoRotation();
  });
  document.getElementById("promo-dismiss-btn").addEventListener("click", () => {
    state.promoState.bannerDismissed = true;
    savePromoState(state.promoState);
    renderPromoBanner();
    schedulePromoRotation();
  });
  document.getElementById("promo-restore-btn").addEventListener("click", () => {
    if (getActivePromos().length === 0) {
      openPromoManagerModal();
      return;
    }
    state.promoState.bannerDismissed = false;
    savePromoState(state.promoState);
    renderPromoBanner();
    schedulePromoRotation();
  });
  document.getElementById("promo-manage-btn").addEventListener("click", openPromoManagerModal);
  document.getElementById("close-promo-manager-btn").addEventListener("click", closePromoManagerModal);
  document.getElementById("cancel-promo-manager-btn").addEventListener("click", closePromoManagerModal);
  document.getElementById("promo-add-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const title = document.getElementById("promo-input-title").value.trim();
    const code = document.getElementById("promo-input-code").value.trim().toUpperCase().replace(/\s+/g, "");
    if (!title || !code) return;
    const tones = ["rosewood", "sage", "brass"];
    const nextPromo = {
      id: `promo_${Date.now()}`,
      title: title.slice(0, 80),
      boutiqueName: (document.getElementById("promo-input-boutique").value.trim() || "Local Atelier").slice(0, 60),
      code: code.slice(0, 24),
      discountLabel: (document.getElementById("promo-input-discount").value.trim() || "SALE").toUpperCase().slice(0, 24),
      seasonTag: "BOUTIQUE CODE",
      minSpendUsd: Math.max(0, Math.min(50000, Number(document.getElementById("promo-input-min-spend").value) || 0)),
      expiryLabel: "",
      active: true,
      tone: tones[state.promoState.promos.length % tones.length]
    };
    state.promoState.promos = [nextPromo, ...state.promoState.promos];
    state.promoState.bannerDismissed = false;
    state.promoIndex = 0;
    savePromoState(state.promoState);
    e.target.reset();
    renderPromoManagerList();
    renderPromoBanner();
    schedulePromoRotation();
  });
  document.getElementById("promo-reset-defaults-btn").addEventListener("click", () => {
    state.promoState = { promos: DEFAULT_PROMOS.map((p) => ({ ...p })), bannerDismissed: false };
    state.promoIndex = 0;
    savePromoState(state.promoState);
    renderPromoManagerList();
    renderPromoBanner();
    schedulePromoRotation();
  });

  document.getElementById("currency-switcher-btn").addEventListener("click", openCurrencyModal);
  document.getElementById("close-currency-btn").addEventListener("click", closeCurrencyModal);
  document.getElementById("cancel-currency-btn").addEventListener("click", closeCurrencyModal);
  document.getElementById("language-switcher-btn").addEventListener("click", openLanguageModal);
  document.getElementById("close-language-btn").addEventListener("click", closeLanguageModal);
  document.getElementById("cancel-language-btn").addEventListener("click", closeLanguageModal);

  document.getElementById("nav-tab-studio").addEventListener("click", () => switchView("studio"));
  document.getElementById("nav-tab-inventory").addEventListener("click", () => switchView("inventory"));
  document.getElementById("nav-tab-closet").addEventListener("click", () => switchView("closet"));
  document.getElementById("nav-tab-planner").addEventListener("click", () => switchView("planner"));
  document.getElementById("brand-home-link").addEventListener("click", (e) => {
    e.preventDefault();
    switchView("studio");
  });
  document.getElementById("nav-open-preferences").addEventListener("click", openPreferencesModal);

  document.getElementById("metric-stock-btn").addEventListener("click", () => switchView("inventory"));
  document.getElementById("metric-closet-btn").addEventListener("click", () => switchView("closet"));
  document.getElementById("charter-summary-btn").addEventListener("click", openPreferencesModal);

  document.getElementById("studio-view-stock-alert-btn").addEventListener("click", () => switchView("inventory"));
  document.getElementById("studio-dismiss-stock-alert-btn").addEventListener("click", acknowledgeExactSizeStockAlerts);
  document.getElementById("inventory-dismiss-stock-alert-btn").addEventListener("click", acknowledgeExactSizeStockAlerts);
  document.getElementById("inventory-fit-edit-charter-btn")?.addEventListener("click", openPreferencesModal);
  document.getElementById("inventory-fit-chart-toggle-btn")?.addEventListener("click", () => {
    state.inventoryFitChartExpanded = !state.inventoryFitChartExpanded;
    renderInventoryFitChart(state.inventory || []);
  });
  document.getElementById("open-add-piece-btn").addEventListener("click", openAddInventoryModal);
  document.getElementById("inventory-empty-add-btn").addEventListener("click", openAddInventoryModal);
  const invColorClearBtn = document.getElementById("inventory-color-clear-btn");
  if (invColorClearBtn) {
    invColorClearBtn.addEventListener("click", () => {
      state.inventoryColors = [];
      renderInventory();
    });
  }
  const invEmptyClearBtn = document.getElementById("inventory-empty-clear-btn");
  if (invEmptyClearBtn) {
    invEmptyClearBtn.addEventListener("click", () => {
      state.inventoryFitFilter = null;
      animateInventoryFilterChange("All", []);
    });
  }
  document.getElementById("topbar-bag-btn")?.addEventListener("click", openShoppingBagDrawer);
  document.getElementById("bag-close-btn")?.addEventListener("click", closeShoppingBagDrawer);
  document.getElementById("bag-drawer-backdrop")?.addEventListener("click", closeShoppingBagDrawer);
  document.getElementById("bag-tab-bag")?.addEventListener("click", () => {
    state.bagDrawerTab = "bag";
    renderShoppingBag();
  });
  document.getElementById("bag-tab-reservations")?.addEventListener("click", () => {
    state.bagDrawerTab = "reservations";
    state.bagShowReceipt = false;
    renderShoppingBag();
  });
  document.getElementById("bag-save-reservation-btn")?.addEventListener("click", () => {
    const notesEl = document.getElementById("bag-pickup-notes-input");
    const dateEl = document.getElementById("bag-pickup-date-input");
    const timeEl = document.getElementById("bag-pickup-time-input");
    const notes = notesEl ? notesEl.value : "";
    const slotMs = dateEl && dateEl.value ? combinePickupDateAndTime(dateEl.value, timeEl?.value || "14:00") : null;
    createReservationFromBag(notes, slotMs);
    if (notesEl) notesEl.value = "";
    if (dateEl) dateEl.value = "";
    if (timeEl) timeEl.value = "";
  });
  document.getElementById("bag-clear-btn")?.addEventListener("click", clearShoppingBag);
  document.getElementById("bag-done-clear-btn")?.addEventListener("click", () => {
    clearShoppingBag();
    closeShoppingBagDrawer();
  });
  document.getElementById("bag-browse-boutique-btn")?.addEventListener("click", () => {
    closeShoppingBagDrawer();
    switchView("inventory");
  });
  document.getElementById("bag-move-to-planner-btn")?.addEventListener("click", moveBagToPlanner);
  document.getElementById("bag-reserve-btn")?.addEventListener("click", () => {
    state.bagShowReceipt = !state.bagShowReceipt;
    renderShoppingBag();
  });
  document.getElementById("bag-copy-summary-btn")?.addEventListener("click", async () => {
    const text = buildBagSummaryText();
    try {
      await navigator.clipboard.writeText(text);
    } catch {
      // ignore clipboard restrictions
    }
    showToast(getBagI18n().copiedToast);
  });
  document.getElementById("bag-promo-apply-btn")?.addEventListener("click", () => {
    const code = normalizePromoCodeJs(document.getElementById("bag-promo-input")?.value || "");
    const bag = state.shoppingBag || { items: [], appliedPromoCode: "" };
    state.shoppingBag = { ...bag, appliedPromoCode: code };
    saveShoppingBag(state.shoppingBag);
    renderShoppingBag();
  });
  document.getElementById("close-add-inv-btn").addEventListener("click", closeAddInventoryModal);
  document.getElementById("cancel-add-inv-btn").addEventListener("click", closeAddInventoryModal);

  document.getElementById("add-inventory-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const name = document.getElementById("inv-name-input").value.trim();
    const boutiqueName = document.getElementById("inv-boutique-input").value.trim() || "Local Atelier";
    const category = document.getElementById("inv-category-select").value;
    const audience = document.getElementById("inv-audience-select").value;
    const sizeRange = document.getElementById("inv-size-input").value.trim();
    const priceUsd = Math.max(1, Number(document.getElementById("inv-price-input").value) || 75);
    const alterationCostRaw = Number(document.getElementById("inv-alteration-cost-input")?.value);
    const alterationCostUsd = Number.isFinite(alterationCostRaw) ? Math.min(5000, Math.max(0, alterationCostRaw)) : 0;
    const color = document.getElementById("inv-color-input").value.trim() || "Rosewood";
    const trendTag = document.getElementById("inv-trend-select").value;
    const coverageSummary = document.getElementById("inv-coverage-input").value.trim();
    if (!name || !sizeRange) return;

    const newItem = {
      id: `inv-${Date.now()}-${Math.random().toString(36).slice(2, 6)}`,
      name,
      category,
      audience,
      boutiqueName,
      priceUsd,
      alterationCostUsd,
      color,
      sizeRange,
      coverageSummary,
      trendTag,
      occasions: ["Everyday Chic", "Work & Studio"],
      seasons: [state.selectedSeason],
      inStock: true
    };
    state.inventory = [newItem, ...(state.inventory || [])];
    saveInventoryToStorage(state.inventory);
    closeAddInventoryModal();
    renderAll();

    if (matchesItemSavedSizes(newItem, state.profile)) {
      showToast(`Alert: "${newItem.name}" added and fits your exact saved sizes!`);
    } else {
      showToast(`Added "${newItem.name}" to Boutique Inventory.`);
    }
  });

  document.getElementById("qa-daily-btn").addEventListener("click", () => {
    document.getElementById("daily-edit-section").scrollIntoView({ behavior: "smooth" });
  });
  document.getElementById("qa-closet-btn").addEventListener("click", () => switchView("closet"));
  document.getElementById("qa-preferences-btn").addEventListener("click", openPreferencesModal);

  document.getElementById("refresh-daily-btn").addEventListener("click", () => {
    state.dailyRotationSeed += 1;
    renderDailyEdit();
    showToast("Refreshed today's daily personalized edit.");
  });

  document.getElementById("starter-ladies-btn").addEventListener("click", () => {
    state.selectedOccasion = "Work & Studio";
    state.selectedSeason = "Crisp Autumn Layering";
    state.customNote = "Refined Ladies silhouette pairing pleated satin drape with tailored linen outerwear";
    renderComposerControls();
    document.getElementById("composer-section").scrollIntoView({ behavior: "smooth" });
  });

  document.getElementById("starter-girls-btn").addEventListener("click", () => {
    state.selectedOccasion = "Weekend Garden Brunch";
    state.selectedSeason = "Warm Sunlit Spring";
    state.customNote = "Playful, breathable Girls & Teens modest capsule with full-sleeve comfort";
    renderComposerControls();
    document.getElementById("composer-section").scrollIntoView({ behavior: "smooth" });
  });

  document.getElementById("composer-note-input").addEventListener("input", (e) => {
    state.customNote = e.target.value;
  });

  document.getElementById("generate-outfits-btn").addEventListener("click", () => {
    state.composerResult = generateBespokeRecommendation(
      state.profile,
      state.feedback,
      state.selectedOccasion,
      state.selectedSeason,
      state.customNote
    );
    renderComposerResults();
    document.getElementById("composer-results-wrap").scrollIntoView({ behavior: "smooth", block: "nearest" });
  });

  // Edit Boutique Piece & Wishlist Modal
  document.getElementById("close-edit-inv-btn").addEventListener("click", closeEditInventoryModal);
  document.getElementById("cancel-edit-inv-btn").addEventListener("click", closeEditInventoryModal);
  document.getElementById("edit-inventory-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const id = state.editingInventoryId;
    if (!id) return;
    const name = document.getElementById("edit-inv-name-input").value.trim();
    const boutiqueName = document.getElementById("edit-inv-boutique-input").value.trim() || "Local Atelier";
    const priceRaw = Number(document.getElementById("edit-inv-price-input").value);
    const priceUsd = Number.isFinite(priceRaw) ? Math.min(50000, Math.max(0, priceRaw)) : 0;
    const color = document.getElementById("edit-inv-color-input").value.trim() || "Neutral";
    const sizeRange = document.getElementById("edit-inv-size-input").value.trim() || "One Size";
    const desiredSizeNote = document.getElementById("edit-inv-desired-size-input").value.trim().slice(0, 40);
    const inStock = Boolean(document.getElementById("edit-inv-instock-input").checked);
    const wishlist = Boolean(document.getElementById("edit-inv-wishlist-input").checked);
    const rawAltStatus = document.getElementById("edit-inv-alteration-status").value;
    const alterationStatus = CATALOG.alterationStatuses.includes(rawAltStatus) ? rawAltStatus : "None";
    const alterationNote = document.getElementById("edit-inv-alteration-note").value.trim().slice(0, 180);
    const altCostRaw = Number(document.getElementById("edit-inv-alteration-cost-input")?.value);
    const alterationCostUsd = Number.isFinite(altCostRaw) ? Math.min(5000, Math.max(0, altCostRaw)) : 0;

    state.inventory = (state.inventory || []).map((item) =>
      item.id === id
        ? {
            ...item,
            name: name || item.name,
            boutiqueName,
            priceUsd,
            alterationCostUsd,
            color,
            sizeRange,
            desiredSizeNote,
            inStock,
            wishlist,
            alterationStatus,
            alterationNote
          }
        : item
    );
    saveInventoryToStorage(state.inventory);
    closeEditInventoryModal();
    renderAll();
    showToast(`Updated "${name || "boutique piece"}" (${formatUsd(priceUsd)}).`);
  });

  // Closet controls
  document.getElementById("closet-back-studio-btn").addEventListener("click", () => switchView("studio"));
  document.getElementById("closet-empty-cta").addEventListener("click", () => switchView("studio"));
  document.getElementById("closet-search-input").addEventListener("input", (e) => {
    state.closetSearch = e.target.value;
    renderCloset();
  });
  document.getElementById("closet-search-clear").addEventListener("click", () => {
    state.closetSearch = "";
    renderCloset();
  });
  document.getElementById("closet-exact-size-toggle").addEventListener("change", (e) => {
    state.closetExactSizeOnly = Boolean(e.target.checked);
    renderCloset();
  });
  document.getElementById("closet-clear-filters-btn").addEventListener("click", () => {
    state.closetExactSizeOnly = false;
    state.closetFilter = "All";
    state.closetSearch = "";
    renderCloset();
  });
  document.getElementById("closet-analytics-toggle-btn").addEventListener("click", () => {
    state.closetAnalyticsExpanded = !state.closetAnalyticsExpanded;
    renderClosetAnalytics(state.closet);
  });

  // Preferences Modal
  document.getElementById("close-preferences-btn").addEventListener("click", closePreferencesModal);
  document.getElementById("cancel-preferences-btn").addEventListener("click", closePreferencesModal);
  document.getElementById("preferences-form").addEventListener("submit", (e) => {
    e.preventDefault();
    state.profile = {
      audience: document.getElementById("pref-audience").value,
      cityOrArea: document.getElementById("pref-district").value.trim() || "Oakbrook & Promenade",
      necklineRule: document.getElementById("pref-neckline").value,
      sleeveRule: document.getElementById("pref-sleeve").value,
      hemlineRule: document.getElementById("pref-hemline").value,
      fitRule: document.getElementById("pref-fit").value,
      hijabFriendly: document.getElementById("pref-hijab").checked,
      topSize: document.getElementById("pref-top-size").value,
      bottomSize: document.getElementById("pref-bottom-size").value,
      dressAbayaLength: document.getElementById("pref-abaya-length").value,
      girlsSize: document.getElementById("pref-girls-size").value,
      favoriteColors: state.draftColors.length > 0 ? [...state.draftColors] : ["Rosewood"],
      trendTags: state.draftTrends.length > 0 ? [...state.draftTrends] : ["Quiet Luxury Linen"],
      measurements: {
        unit: document.getElementById("pref-meas-unit").value === "cm" ? "cm" : "in",
        bust: document.getElementById("pref-meas-bust").value.trim().slice(0, 16),
        waist: document.getElementById("pref-meas-waist").value.trim().slice(0, 16),
        hips: document.getElementById("pref-meas-hips").value.trim().slice(0, 16),
        shoulderWidth: document.getElementById("pref-meas-shoulder").value.trim().slice(0, 16),
        sleeveLength: document.getElementById("pref-meas-sleeve").value.trim().slice(0, 16),
        hollowToHem: document.getElementById("pref-meas-hem").value.trim().slice(0, 16),
        inseam: document.getElementById("pref-meas-inseam").value.trim().slice(0, 16),
        tailoringNotes: document.getElementById("pref-meas-notes").value.trim().slice(0, 240)
      }
    };
    saveProfileToStorage(state.profile);
    if (state.composerResult) {
      state.composerResult = generateBespokeRecommendation(
        state.profile,
        state.feedback,
        state.selectedOccasion,
        state.selectedSeason,
        state.customNote
      );
    }
    const nextLang = document.getElementById("pref-language-select")?.value;
    if (nextLang && nextLang !== state.language) {
      setAppLanguage(nextLang, false);
    }
    const nextCurrency = document.getElementById("pref-currency-select")?.value;
    if (nextCurrency && nextCurrency !== state.currency) {
      setAppCurrency(nextCurrency, false);
    }
    closePreferencesModal();
    renderAll();
    showToast("Saved modesty charter, clothing sizes & refreshed recommendations.");
  });

  // Closet Detail, Planner Actions & Edit Modals
  document.getElementById("close-detail-btn").addEventListener("click", closeClosetDetailModal);
  document.getElementById("detail-add-shopping-btn").addEventListener("click", () => {
    if (state.activeDetailOutfit) addShoppingItemsFromOutfit(state.activeDetailOutfit);
  });
  document.getElementById("detail-toggle-capsule-btn").addEventListener("click", () => {
    if (state.activeDetailOutfitId && state.activeDetailOutfit) {
      toggleOutfitInCapsule(state.activeDetailOutfitId, state.activeDetailOutfit.title);
      const inCap = state.planner.capsule.includedOutfitIds.includes(state.activeDetailOutfitId);
      document.getElementById("detail-toggle-capsule-btn").textContent = inCap ? "\u2713 In Capsule" : "Add to Capsule";
    }
  });
  document.getElementById("detail-fav-btn").addEventListener("click", () => {
    if (state.activeDetailOutfitId) toggleClosetFavorite(state.activeDetailOutfitId);
  });
  document.getElementById("detail-share-btn").addEventListener("click", () => {
    const outfit = state.activeDetailOutfit || state.closet.find((o) => o.id === state.activeDetailOutfitId);
    if (outfit) shareOutfit(outfit);
  });
  document.getElementById("detail-edit-btn").addEventListener("click", () => {
    const id = state.activeDetailOutfitId;
    closeClosetDetailModal();
    if (id) openClosetEditModal(id);
  });
  document.getElementById("detail-delete-btn").addEventListener("click", () => {
    if (state.activeDetailOutfitId) deleteClosetOutfit(state.activeDetailOutfitId);
  });

  // Planner View Controls
  document.getElementById("planner-tab-shopping").addEventListener("click", () => {
    state.plannerSection = "shopping";
    renderPlanner();
  });
  document.getElementById("planner-tab-capsule").addEventListener("click", () => {
    state.plannerSection = "capsule";
    renderPlanner();
  });
  document.getElementById("planner-edit-budget-btn").addEventListener("click", () => {
    document.getElementById("budget-cap-input").value = String(Math.round(state.planner.budgetCapUsd || 350));
    document.getElementById("edit-budget-modal").classList.remove("hidden");
  });
  document.getElementById("close-budget-btn").addEventListener("click", () => document.getElementById("edit-budget-modal").classList.add("hidden"));
  document.getElementById("cancel-budget-btn").addEventListener("click", () => document.getElementById("edit-budget-modal").classList.add("hidden"));
  document.getElementById("edit-budget-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const val = Math.max(10, Number(document.getElementById("budget-cap-input").value) || 350);
    state.planner.budgetCapUsd = val;
    savePlannerToStorage(state.planner);
    document.getElementById("edit-budget-modal").classList.add("hidden");
    renderPlanner();
    showToast(`Updated budget cap to ${formatUsd(val)}.`);
  });

  document.getElementById("planner-add-item-btn").addEventListener("click", () => {
    document.getElementById("shop-name-input").value = "";
    document.getElementById("shop-boutique-input").value = "";
    document.getElementById("shop-price-input").value = "68";
    document.getElementById("shop-size-input").value = state.profile.topSize || "M";
    document.getElementById("add-shopping-modal").classList.remove("hidden");
  });
  document.getElementById("close-add-shop-btn").addEventListener("click", () => document.getElementById("add-shopping-modal").classList.add("hidden"));
  document.getElementById("cancel-add-shop-btn").addEventListener("click", () => document.getElementById("add-shopping-modal").classList.add("hidden"));
  document.getElementById("add-shopping-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const name = document.getElementById("shop-name-input").value.trim();
    if (!name) return;
    const boutiqueName = document.getElementById("shop-boutique-input").value.trim() || "Local Boutique";
    const priceUsd = Math.max(0, Number(document.getElementById("shop-price-input").value) || 0);
    const sizeNote = document.getElementById("shop-size-input").value.trim();
    state.planner.shoppingList.unshift({
      id: `shop-${Date.now()}-${Math.random().toString(36).slice(2, 6)}`,
      name,
      boutiqueName,
      priceUsd,
      sizeNote,
      sourceOutfitTitle: "Custom",
      category: inferPieceCategoryJs(name),
      purchased: false
    });
    savePlannerToStorage(state.planner);
    document.getElementById("add-shopping-modal").classList.add("hidden");
    renderPlanner();
    showToast(`Added "${name}" (${formatUsd(priceUsd)}) to Shopping List.`);
  });

  document.getElementById("planner-clear-purchased-btn").addEventListener("click", () => {
    state.planner.shoppingList = state.planner.shoppingList.filter((i) => !i.purchased);
    savePlannerToStorage(state.planner);
    renderPlanner();
    showToast("Cleared purchased shopping items.");
  });

  document.getElementById("capsule-trip-name-input").addEventListener("input", (e) => {
    state.planner.capsule.tripName = e.target.value;
    savePlannerToStorage(state.planner);
  });
  document.getElementById("capsule-days-dec-btn").addEventListener("click", () => {
    state.planner.capsule.daysCount = Math.max(1, (state.planner.capsule.daysCount || 3) - 1);
    savePlannerToStorage(state.planner);
    renderPlannerCapsule(state.planner);
  });
  document.getElementById("capsule-days-inc-btn").addEventListener("click", () => {
    state.planner.capsule.daysCount = Math.min(30, (state.planner.capsule.daysCount || 3) + 1);
    savePlannerToStorage(state.planner);
    renderPlannerCapsule(state.planner);
  });
  document.getElementById("capsule-add-custom-btn").addEventListener("click", () => {
    const input = document.getElementById("capsule-custom-item-input");
    const val = input.value.trim();
    if (!val) return;
    if (!state.planner.capsule.customItems.some((x) => x.toLowerCase() === val.toLowerCase())) {
      state.planner.capsule.customItems.push(val);
      savePlannerToStorage(state.planner);
    }
    input.value = "";
    renderPlannerCapsule(state.planner);
  });

  document.getElementById("close-edit-btn").addEventListener("click", closeClosetEditModal);
  document.getElementById("cancel-edit-btn").addEventListener("click", closeClosetEditModal);
  document.getElementById("closet-edit-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const id = state.editingOutfitId;
    if (!id) return;
    const newTitle = document.getElementById("edit-outfit-title").value.trim();
    const newNotes = document.getElementById("edit-outfit-notes").value.trim();
    if (!newTitle) return;

    state.closet = state.closet.map((o) =>
      o.id === id ? { ...o, title: newTitle, stylingNotes: newNotes } : o
    );
    saveClosetToStorage(state.closet);
    closeClosetEditModal();
    renderAll();
    showToast("Updated closet look notes.");
  });

  // Floating quick scroll-up / scroll-down controls
  const scrollUpBtn = document.getElementById("scroll-up-btn");
  const scrollDownBtn = document.getElementById("scroll-down-btn");
  if (scrollUpBtn) {
    scrollUpBtn.addEventListener("click", () => {
      const step = Math.round(Math.max(window.innerHeight * 0.78, 360));
      window.scrollBy({ top: -step, behavior: "smooth" });
    });
  }
  if (scrollDownBtn) {
    scrollDownBtn.addEventListener("click", () => {
      const step = Math.round(Math.max(window.innerHeight * 0.78, 360));
      window.scrollBy({ top: step, behavior: "smooth" });
    });
  }
  window.addEventListener("scroll", updateScrollNavState, { passive: true });
  window.addEventListener("resize", updateScrollNavState, { passive: true });
  requestAnimationFrame(updateScrollNavState);
});
