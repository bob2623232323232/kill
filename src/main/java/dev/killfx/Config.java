package dev.killfx;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Saved settings (config/killfx.json). */
public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("killfx.json");

    /** Index into KillEffects.DEFS. */
    public static int effect = 8;
    /** 0 low, 1 medium, 2 high. */
    public static int intensity = 1;
    public static boolean sound = true;
    /** 0-100 */
    public static int volume = 75;
    public static boolean popup = true;
    public static boolean flash = true;
    /** 0 players only, 1 mobs only, 2 everything. */
    public static int targets = 0;
    /** Seconds after your last hit during which a death still counts as your kill. */
    public static int creditSecs = 5;
    /** Seconds without a kill before the streak resets. */
    public static int streakSecs = 8;
    public static String theme = "ember";
    public static boolean anim = true;
    public static int kills = 0;
    public static int bestStreak = 0;
    /** User-made effects. Effect index DEFS.length + n selects customs.get(n). */
    public static final List<Custom> customs = new ArrayList<>();

    private static int i(JsonObject o, String k, int def, int lo, int hi) {
        return o.has(k) ? Math.max(lo, Math.min(hi, o.get(k).getAsInt())) : def;
    }

    private static boolean b(JsonObject o, String k, boolean def) {
        return o.has(k) ? o.get(k).getAsBoolean() : def;
    }

    public static void load() {
        try {
            if (!Files.exists(FILE)) return;
            JsonObject o = JsonParser.parseString(Files.readString(FILE)).getAsJsonObject();
            customs.clear();
            if (o.has("customs")) {
                for (var e : o.getAsJsonArray("customs")) {
                    if (customs.size() >= Custom.MAX) break;
                    JsonObject c = e.getAsJsonObject();
                    Custom u = new Custom();
                    u.a = i(c, "a", 1, 1, Custom.PNAMES.length - 1);
                    u.b = i(c, "b", 0, 0, Custom.PNAMES.length - 1);
                    u.shape = i(c, "shape", 0, 0, Custom.SHAPES.length - 1);
                    u.amount = i(c, "amount", 1, 0, Custom.AMOUNTS.length - 1);
                    u.speed = i(c, "speed", 1, 0, Custom.SPEEDS.length - 1);
                    u.sound = i(c, "sound", 1, 0, Custom.SNAMES.length - 1);
                    u.pitch = i(c, "pitch", 1, 0, Custom.PITCHES.length - 1);
                    customs.add(u);
                }
            }
            // Older configs (before the 50 extra effects) saved custom effects right after the 10 originals.
            if (o.has("effect") && !o.has("fxv") && o.get("effect").getAsInt() >= KillEffects.RANDOM_IDX + 1) o.addProperty("effect", o.get("effect").getAsInt() + (KillEffects.DEFS.length - (KillEffects.RANDOM_IDX + 1)));
            effect = i(o, "effect", effect, 0, KillEffects.DEFS.length - 1 + customs.size());
            intensity = i(o, "intensity", intensity, 0, 2);
            sound = b(o, "sound", sound);
            volume = i(o, "volume", volume, 0, 100);
            popup = b(o, "popup", popup);
            flash = b(o, "flash", flash);
            targets = i(o, "targets", targets, 0, 2);
            creditSecs = i(o, "creditSecs", creditSecs, 1, 30);
            streakSecs = i(o, "streakSecs", streakSecs, 1, 60);
            if (o.has("theme")) theme = o.get("theme").getAsString();
            anim = b(o, "anim", anim);
            kills = i(o, "kills", kills, 0, Integer.MAX_VALUE);
            bestStreak = i(o, "bestStreak", bestStreak, 0, Integer.MAX_VALUE);
        } catch (Exception e) {
            KillFxClient.LOG.warn("Could not read config", e);
        }
    }

    public static void save() {
        try {
            JsonObject o = new JsonObject();
            o.addProperty("fxv", 2);
            o.addProperty("effect", effect);
            o.addProperty("intensity", intensity);
            o.addProperty("sound", sound);
            o.addProperty("volume", volume);
            o.addProperty("popup", popup);
            o.addProperty("flash", flash);
            o.addProperty("targets", targets);
            o.addProperty("creditSecs", creditSecs);
            o.addProperty("streakSecs", streakSecs);
            o.addProperty("theme", theme);
            o.addProperty("anim", anim);
            o.addProperty("kills", kills);
            o.addProperty("bestStreak", bestStreak);
            JsonArray arr = new JsonArray();
            for (Custom u : customs) {
                JsonObject c = new JsonObject();
                c.addProperty("a", u.a); c.addProperty("b", u.b); c.addProperty("shape", u.shape); c.addProperty("amount", u.amount);
                c.addProperty("speed", u.speed); c.addProperty("sound", u.sound); c.addProperty("pitch", u.pitch);
                arr.add(c);
            }
            o.add("customs", arr);
            Files.writeString(FILE, GSON.toJson(o));
        } catch (Exception e) {
            KillFxClient.LOG.warn("Could not save config", e);
        }
    }
}
