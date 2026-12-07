package dev.killfx;

import java.util.List;

/**
 * Colour themes for the Sixbell Studios screen. Each theme has a background effect (Kind) drawn by FX.
 * Colours are ARGB.
 */
public record Theme(String id, String name, String sub, int bg, int card, int line, int accent, int accent2, Kind kind) {

    /** Background effect drawn behind the panel by FX. */
    public enum Kind { NONE, STARS, VOID, RAIN, SNOW, PETAL, EMBER, BUBBLES, LEAF, DIGITAL, GOLD, FOG, FIREFLY, GRID, RIPPLE, SCAN }

    private static final List<Theme> BASE = List.of(
            new Theme("ember",    "Ember",     "Warm coal glow",        0xFF1A1210, 0xFF2A1E1A, 0xFF3D2C26, 0xFFF2762B, 0xFFFFD23F, Kind.EMBER),
            new Theme("midnight", "Midnight",  "Stars over a dark sky", 0xFF0C1020, 0xFF161C33, 0xFF252D4D, 0xFF6C8CFF, 0xFFB38CFF, Kind.STARS),
            new Theme("void",     "Void",      "Drifting deep space",   0xFF07060C, 0xFF13111C, 0xFF221E30, 0xFF9B5CFF, 0xFF5CE1FF, Kind.VOID),
            new Theme("storm",    "Storm",     "Rain and lightning",    0xFF10161C, 0xFF1B242D, 0xFF2B3744, 0xFF4FB3E8, 0xFFA6E3FF, Kind.RAIN),
            new Theme("frost",    "Frost",     "Gentle snowfall",       0xFF121A22, 0xFF1E2A36, 0xFF2F3F50, 0xFF8FD3FF, 0xFFFFFFFF, Kind.SNOW),
            new Theme("sakura",   "Sakura",    "Falling petals",        0xFF1E1418, 0xFF2E1F25, 0xFF473039, 0xFFFF8FB8, 0xFFFFD1E0, Kind.PETAL),
            new Theme("ocean",    "Ocean",     "Rising bubbles",        0xFF081A1E, 0xFF10282E, 0xFF1C3D45, 0xFF1BC9B0, 0xFF5CE1FF, Kind.BUBBLES),
            new Theme("forest",   "Forest",    "Drifting leaves",       0xFF0F1810, 0xFF1A271B, 0xFF2B3D2C, 0xFF58D26F, 0xFFC6E86B, Kind.LEAF),
            new Theme("slate",    "Slate",     "Plain and calm",        0xFF16171A, 0xFF222428, 0xFF33363C, 0xFFE0E0E0, 0xFF9AA0A6, Kind.NONE),
            new Theme("matrix",   "Matrix",    "Falling green code",    0xFF040A06, 0xFF0B1A10, 0xFF143323, 0xFF2BFF7A, 0xFF9CFFC4, Kind.DIGITAL),
            new Theme("royal",    "Royal",     "Gold sparkle on navy",  0xFF0D1024, 0xFF171B3A, 0xFF2A3066, 0xFFFFC83D, 0xFFFFE9A6, Kind.GOLD),
            new Theme("neon",     "Neon",      "Synthwave grid",        0xFF0E0618, 0xFF1A0E2E, 0xFF35185A, 0xFFFF3DDC, 0xFF3DF2FF, Kind.GRID),
            new Theme("dusk",     "Dusk",      "Soft purple haze",      0xFF16111F, 0xFF211A30, 0xFF352A4D, 0xFFB57CFF, 0xFFFFA8D6, Kind.FOG),
            new Theme("aurora",   "Aurora",    "Glowing night lights",  0xFF07131A, 0xFF0E2230, 0xFF1A3A4D, 0xFF4DFFC3, 0xFF8C7CFF, Kind.FIREFLY),
            new Theme("crimson",  "Crimson",   "Deep red embers",       0xFF150809, 0xFF241012, 0xFF3F1A1D, 0xFFFF3B4A, 0xFFFF9A6B, Kind.EMBER),
            new Theme("lavender", "Lavender",  "Gentle purple petals",  0xFF17141F, 0xFF241F31, 0xFF3A3250, 0xFFC4A4FF, 0xFFEAD9FF, Kind.PETAL),
            new Theme("mint",     "Mint",      "Cool fresh bubbles",    0xFF0C1815, 0xFF14261F, 0xFF21402F, 0xFF6BFFC0, 0xFFD3FFEA, Kind.BUBBLES),
            new Theme("autumn",   "Autumn",    "Orange falling leaves", 0xFF1A120B, 0xFF281C12, 0xFF42301C, 0xFFFF8A2B, 0xFFE8C14A, Kind.LEAF),
            new Theme("glacier",  "Glacier",   "Icy blue snow",         0xFF0B1620, 0xFF132432, 0xFF21394D, 0xFF5CC8FF, 0xFFD6F3FF, Kind.SNOW),
            new Theme("abyss",    "Abyss",     "Deep dark space",       0xFF03050A, 0xFF0A0F1A, 0xFF152033, 0xFF3D7BFF, 0xFF8FE3FF, Kind.VOID),
            new Theme("storm2",   "Thunder",   "Heavy purple rain",     0xFF110E1A, 0xFF1C1829, 0xFF302943, 0xFF9D7BFF, 0xFFE0D4FF, Kind.RAIN),
            new Theme("mocha",    "Mocha",     "Warm coffee tones",     0xFF1A1411, 0xFF281F1A, 0xFF3F3128, 0xFFD9A066, 0xFFF0D2A8, Kind.NONE),
            new Theme("graphite", "Graphite",  "Dark with a blue edge", 0xFF0F1114, 0xFF1A1D22, 0xFF2A2F37, 0xFF4F8CFF, 0xFFA3C2FF, Kind.GRID)
    );

    private static final List<Theme> MORE = List.of(
            new Theme("warden", "Warden", "Sculk glow", 0xFF0E1A1C, 0xFF112728, 0xFF174441, 0xFF3DE8D4, 0xFF1F8FA8, Kind.RIPPLE),
            new Theme("sculk", "Sculk", "Pulsing veins", 0xFF0C161B, 0xFF0D2026, 0xFF10363F, 0xFF21B5C9, 0xFF7DF9E6, Kind.RIPPLE),
            new Theme("deep_dark", "Deep Dark", "Cold and silent", 0xFF0C1218, 0xFF0E1920, 0xFF132732, 0xFF2C7A9A, 0xFF6FD3E8, Kind.FOG),
            new Theme("nether", "Nether", "Fiery wastes", 0xFF1B1010, 0xFF2A1412, 0xFF4A1F16, 0xFFFF5A2B, 0xFFFFB347, Kind.EMBER),
            new Theme("soul_sand", "Soul Sand", "Blue soul fire", 0xFF0F181F, 0xFF13252D, 0xFF1C3F4D, 0xFF4FD6FF, 0xFFA0F0FF, Kind.EMBER),
            new Theme("crimson_forest", "Crimson Forest", "Red fungus fog", 0xFF180D12, 0xFF250F16, 0xFF3F141E, 0xFFD6324A, 0xFFFF7B8A, Kind.FOG),
            new Theme("warped_forest", "Warped Forest", "Teal fungus fog", 0xFF0D171A, 0xFF0F2224, 0xFF133A3A, 0xFF2EC4B6, 0xFF7CF2D8, Kind.FOG),
            new Theme("the_end", "The End", "Pale end void", 0xFF191919, 0xFF272622, 0xFF434236, 0xFFE6E1A8, 0xFFC8A8F0, Kind.VOID),
            new Theme("chorus", "Chorus", "Purple blooms", 0xFF16121F, 0xFF20192D, 0xFF36284D, 0xFFB57CFF, 0xFFF0A8FF, Kind.FIREFLY),
            new Theme("ender_eye", "Ender Eye", "Always watching", 0xFF0E1818, 0xFF112421, 0xFF183E34, 0xFF3FD1A0, 0xFFB0FFE0, Kind.STARS),
            new Theme("obsidian", "Obsidian", "Dark crystal", 0xFF110F1B, 0xFF171226, 0xFF241B3E, 0xFF6E4BC7, 0xFFB39BFF, Kind.NONE),
            new Theme("lava", "Lava", "Molten rock", 0xFF1B0E0F, 0xFF2A1210, 0xFF4A1B12, 0xFFFF4A1C, 0xFFFFA42B, Kind.EMBER),
            new Theme("magma", "Magma", "Glowing cracks", 0xFF190E0F, 0xFF261210, 0xFF421912, 0xFFE0451F, 0xFFFFC15E, Kind.SCAN),
            new Theme("desert", "Desert", "Warm dunes", 0xFF1A1612, 0xFF272016, 0xFF44351E, 0xFFE8B04A, 0xFFFFE0A0, Kind.GOLD),
            new Theme("mesa", "Mesa", "Terracotta", 0xFF181111, 0xFF251614, 0xFF402219, 0xFFD9683A, 0xFFF2B07A, Kind.NONE),
            new Theme("savanna", "Savanna", "Golden grass", 0xFF181612, 0xFF252014, 0xFF40361B, 0xFFD8B440, 0xFFA8D860, Kind.LEAF),
            new Theme("jungle", "Jungle", "Humid canopy", 0xFF0F1814, 0xFF132519, 0xFF1B4024, 0xFF4CD964, 0xFFE0F060, Kind.FIREFLY),
            new Theme("swamp", "Swamp", "Murky green", 0xFF121511, 0xFF191F14, 0xFF27331A, 0xFF7AA83C, 0xFFC0D870, Kind.FOG),
            new Theme("taiga", "Taiga", "Cold pines", 0xFF101616, 0xFF15201E, 0xFF20352D, 0xFF5DB087, 0xFFB0E8D0, Kind.SNOW),
            new Theme("tundra", "Tundra", "Bare and white", 0xFF15181E, 0xFF1F252B, 0xFF334049, 0xFFA8D8F0, 0xFFFFFFFF, Kind.SNOW),
            new Theme("ice_spikes", "Ice Spikes", "Frozen grid", 0xFF11191F, 0xFF17262D, 0xFF24424D, 0xFF6FE0FF, 0xFFE8FBFF, Kind.GRID),
            new Theme("deep_ocean", "Deep Ocean", "Dark water", 0xFF0D111D, 0xFF0F1729, 0xFF142445, 0xFF2F6FE0, 0xFF6FB8FF, Kind.BUBBLES),
            new Theme("coral_reef", "Coral Reef", "Warm reef", 0xFF1B1119, 0xFF2A1722, 0xFF4A2436, 0xFFFF6FA8, 0xFFFFC16F, Kind.BUBBLES),
            new Theme("kelp", "Kelp", "Green sway", 0xFF0E1716, 0xFF11221C, 0xFF18392A, 0xFF3FBF7A, 0xFF9FE8B8, Kind.BUBBLES),
            new Theme("lagoon", "Lagoon", "Ripples", 0xFF0D181C, 0xFF102528, 0xFF153F42, 0xFF35D6D6, 0xFFA0FFF0, Kind.RIPPLE),
            new Theme("sunset", "Sunset", "Orange haze", 0xFF1B1213, 0xFF2A1918, 0xFF4A2722, 0xFFFF7A59, 0xFFFFC857, Kind.FOG),
            new Theme("sunrise", "Sunrise", "Golden glints", 0xFF1B1612, 0xFF2A2015, 0xFF4A361D, 0xFFFFB347, 0xFFFFE6A0, Kind.GOLD),
            new Theme("twilight", "Twilight", "Violet stars", 0xFF13111F, 0xFF1B172D, 0xFF2C234D, 0xFF8E6BFF, 0xFFFF8FB8, Kind.STARS),
            new Theme("nebula", "Nebula", "Space clouds", 0xFF170F1F, 0xFF23122D, 0xFF3B1B4D, 0xFFC84BFF, 0xFF4BD6FF, Kind.VOID),
            new Theme("galaxy", "Galaxy", "Spiral stars", 0xFF11121F, 0xFF17192D, 0xFF23274D, 0xFF6B7BFF, 0xFFFF7BD6, Kind.STARS),
            new Theme("comet", "Comet", "Icy streaks", 0xFF12191F, 0xFF19262D, 0xFF28424D, 0xFF7CE0FF, 0xFFFFFFFF, Kind.STARS),
            new Theme("eclipse", "Eclipse", "Dark sun", 0xFF1B1610, 0xFF2A2012, 0xFF4A3516, 0xFFFFB02E, 0xFF8F6BFF, Kind.VOID),
            new Theme("moonlight", "Moonlight", "Silver mist", 0xFF17181E, 0xFF22242B, 0xFF393D49, 0xFFC0D0F0, 0xFFFFFFFF, Kind.FOG),
            new Theme("candy", "Candy", "Sugar pop", 0xFF1B121C, 0xFF2A1928, 0xFF4A2743, 0xFFFF7AD9, 0xFF7AF0FF, Kind.PETAL),
            new Theme("bubblegum", "Bubblegum", "Pink pop", 0xFF1B131B, 0xFF2A1B26, 0xFF4A2B3E, 0xFFFF8AC8, 0xFFFFD6EE, Kind.BUBBLES),
            new Theme("cotton", "Cotton", "Soft clouds", 0xFF15171F, 0xFF1F232D, 0xFF333B4D, 0xFFA8C8FF, 0xFFFFC8E8, Kind.SNOW),
            new Theme("peach", "Peach", "Warm petals", 0xFF1B1416, 0xFF2A1E1C, 0xFF4A312A, 0xFFFFA07A, 0xFFFFD8B8, Kind.PETAL),
            new Theme("plum", "Plum", "Purple petals", 0xFF17121B, 0xFF231826, 0xFF3B273E, 0xFFC879C8, 0xFFF0B8F0, Kind.PETAL),
            new Theme("citrus", "Citrus", "Zesty bubbles", 0xFF1B1711, 0xFF2A2314, 0xFF4A3C1A, 0xFFFFC93C, 0xFF9BE85A, Kind.BUBBLES),
            new Theme("lime", "Lime", "Green code", 0xFF151A11, 0xFF1F2914, 0xFF33471A, 0xFFA8F53C, 0xFFE8FF8A, Kind.DIGITAL),
            new Theme("toxic", "Toxic", "Acid rain", 0xFF131B10, 0xFF1B2A12, 0xFF2C4A16, 0xFF8CFF2E, 0xFFFFEB3B, Kind.RAIN),
            new Theme("hacker", "Hacker", "Cyan code", 0xFF091B18, 0xFF092A20, 0xFF074A33, 0xFF00FF9C, 0xFF00B8FF, Kind.DIGITAL),
            new Theme("cyber", "Cyber", "Neon city", 0xFF09191F, 0xFF09262D, 0xFF07434D, 0xFF00E5FF, 0xFFFF2E88, Kind.GRID),
            new Theme("vapor", "Vapor", "Vaporwave", 0xFF1B111B, 0xFF2A1727, 0xFF4A2540, 0xFFFF71CE, 0xFF01CDFE, Kind.GRID),
            new Theme("arcade", "Arcade", "Scanlines", 0xFF1B190D, 0xFF2A270C, 0xFF4A430A, 0xFFFFE600, 0xFFFF3D81, Kind.SCAN),
            new Theme("retro", "Retro", "Old monitor", 0xFF1B1510, 0xFF2A1E12, 0xFF4A3317, 0xFFFFA630, 0xFF4FD1C5, Kind.SCAN),
            new Theme("hologram", "Hologram", "Light scan", 0xFF0F1A1F, 0xFF13282D, 0xFF1C464D, 0xFF4FF0FF, 0xFFA0A8FF, Kind.SCAN),
            new Theme("terminal", "Terminal", "Green screen", 0xFF0D1B14, 0xFF0F2A19, 0xFF154A25, 0xFF33FF66, 0xFFB8FFC8, Kind.SCAN),
            new Theme("steel", "Steel", "Cold metal", 0xFF14161B, 0xFF1D2026, 0xFF31363E, 0xFF9FB4C8, 0xFFE0ECF8, Kind.NONE),
            new Theme("copper", "Copper", "Warm metal", 0xFF191313, 0xFF261B18, 0xFF422B22, 0xFFE08A5A, 0xFFFFC9A0, Kind.NONE)
    );

    /** Every theme. */
    public static final List<Theme> ALL = java.util.stream.Stream.concat(BASE.stream(), MORE.stream()).toList();

    /** Finds a theme by its saved id, falling back to the first one. */
    public static Theme byId(String id) {
        if (id != null) for (Theme t : ALL) if (t.id.equalsIgnoreCase(id.trim())) return t;
        return ALL.get(0);
    }
}
