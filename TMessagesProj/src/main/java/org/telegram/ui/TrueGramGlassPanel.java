package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;

/** TrueGram: bottom panel style. Default = stock Telegram glass tabs, LIQUID = QWEA0 LiquidGlassTabBar. */
public final class TrueGramGlassPanel {

    private static final String PREFS = "truegram_glass_panel";
    private static final String KEY_LIQUID = "liquid";

    private TrueGramGlassPanel() {
    }

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean isLiquid(Context context) {
        return prefs(context).getBoolean(KEY_LIQUID, false);
    }

    public static void setLiquid(Context context, boolean value) {
        prefs(context).edit().putBoolean(KEY_LIQUID, value).apply();
    }
}
