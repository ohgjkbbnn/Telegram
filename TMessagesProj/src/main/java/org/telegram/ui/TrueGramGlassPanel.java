package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.drawable.Drawable;

import androidx.core.graphics.PathParser;

/** TrueGram: bottom panel style. Default = stock Telegram glass tabs, LIQUID = QWEA0 LiquidGlassTabBar. */
public final class TrueGramGlassPanel {

    private static final String PREFS = "truegram_glass_panel";
    private static final String KEY_LIQUID = "liquid";

    /** Material 3 phone icon, same as the stock calls tab. */
    public static final String ICON_CALL = "M6.62 10.79c1.44 2.83 3.76 5.14 6.59 6.59l2.2-2.2c.27-.27.67-.36 1.02-.24 1.12.37 2.33.57 3.57.57.55 0 1 .45 1 1V20c0 .55-.45 1-1 1-9.39 0-17-7.61-17-17 0-.55.45-1 1-1h3.5c.55 0 1 .45 1 1 0 1.25.2 2.45.57 3.57.11.35.03.74-.25 1.02l-2.2 2.2z";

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

    /** Draws an SVG path (Material 3 icon) as a Drawable; the view tints it through its colour filter. */
    public static Drawable pathIcon(String pathData) {
        return new PathDrawable(pathData);
    }

    private static final class PathDrawable extends Drawable {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path;

        PathDrawable(String data) {
            Path p;
            try {
                p = PathParser.createPathFromPathData(data);
            } catch (Exception e) {
                p = new Path();
            }
            path = p;
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(0xFFFFFFFF);
        }

        @Override
        public void draw(Canvas canvas) {
            final android.graphics.Rect b = getBounds();
            if (b.isEmpty()) {
                return;
            }
            // icon is designed on a 24x24 grid
            final float s = Math.min(b.width(), b.height()) / 24f;
            canvas.save();
            canvas.translate(b.left + (b.width() - 24 * s) / 2f, b.top + (b.height() - 24 * s) / 2f);
            canvas.scale(s, s);
            canvas.drawPath(path, paint);
            canvas.restore();
        }

        @Override
        public void setAlpha(int alpha) {
            paint.setAlpha(alpha);
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }

        @Override
        public int getIntrinsicWidth() {
            return 24;
        }

        @Override
        public int getIntrinsicHeight() {
            return 24;
        }
    }
}
