package defpackage;

import android.graphics.Paint;
import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k5a {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.BatteryAlert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(15.67f, 4.0f, 14.0f, 4.0f);
        bj5VarK.h(14.0f, 3.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(1.0f);
        bj5VarK.h(8.33f, 4.0f);
        bj5VarK.d(7.6f, 4.0f, 7.0f, 4.6f, 7.0f, 5.33f);
        bj5VarK.o(15.33f);
        bj5VarK.d(7.0f, 21.4f, 7.6f, 22.0f, 8.34f, 22.0f);
        bj5VarK.g(7.32f);
        bj5VarK.e(0.74f, 0.0f, 1.34f, -0.6f, 1.34f, -1.33f);
        bj5VarK.h(17.0f, 5.33f);
        bj5VarK.d(17.0f, 4.6f, 16.4f, 4.0f, 15.67f, 4.0f);
        uq1.t(bj5VarK, 13.0f, 18.0f, -2.0f, -2.0f);
        uq1.y(bj5VarK, 2.0f, 2.0f, 13.0f, 13.0f);
        bj5VarK.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.o(-3.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.m(1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.o(3.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static ky6 b(e26 e26Var) {
        c68 c68Var;
        synchronized (f68.class) {
            z58 z58Var = new z58();
            synchronized (f68.class) {
                try {
                    if (f68.a == null) {
                        f68.a = new e68(0);
                    }
                    c68Var = (c68) f68.a.r(z58Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            c68Var.getClass();
            return new ky6(e26Var, c68Var);
        }
        c68Var.getClass();
        return new ky6(e26Var, c68Var);
    }

    public static final float c(Layout layout, int i, Paint paint) {
        float lineLeft = layout.getLineLeft(i);
        ThreadLocal threadLocal = uc7.a;
        if (layout.getEllipsisCount(i) <= 0 || layout.getParagraphDirection(i) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment == null ? -1 : ku3.a[paragraphAlignment.ordinal()]) == 1) {
            return uq1.x(layout.getWidth(), fMeasureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - fMeasureText) + Math.abs(lineLeft);
    }

    public static final float d(Layout layout, int i, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = uc7.a;
        if (layout.getEllipsisCount(i) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i) != -1 || layout.getWidth() >= layout.getLineRight(i)) {
            return 0.0f;
        }
        float fMeasureText = paint.measureText("…") + (layout.getLineRight(i) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i) + layout.getLineStart(i)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i);
        if ((paragraphAlignment != null ? ku3.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = (layout.getWidth() - fMeasureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i);
            width2 = layout.getWidth() - fMeasureText;
        }
        return width - width2;
    }
}
