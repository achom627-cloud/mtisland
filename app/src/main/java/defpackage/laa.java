package defpackage;

import android.graphics.Canvas;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class laa {
    public static final yb a(ye yeVar) {
        Canvas canvas = zb.a;
        yb ybVar = new yb();
        ybVar.a = new Canvas(g2a.a(yeVar));
        return ybVar;
    }

    public static final void b(int i, int i2) {
        if (i < 0 || i >= i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        }
    }

    public static final void c(int i, int i2) {
        if (i < 0 || i > i2) {
            ev2.j(hi0.i(i, i2, "index: ", ", size: "));
        }
    }

    public static final void d(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            e83.e(i3, hi0.n(i, i2, "fromIndex: ", ", toIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            ev2.o(hi0.i(i, i2, "fromIndex: ", " > toIndex: "));
        }
    }

    public static void e(TextView textView, int i) {
        if (i < 0) {
            b66.j();
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }
}
