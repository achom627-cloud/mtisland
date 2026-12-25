package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wd5 {
    public wd5(pv9 pv9Var) {
        new Rect();
    }

    public static wd5 a(pv9 pv9Var, int i) {
        if (i == 0) {
            return new wd5(pv9Var);
        }
        if (i == 1) {
            return new wd5(pv9Var);
        }
        ev2.o("invalid orientation");
        return null;
    }

    public static final bu1 b(er3 er3Var, ra3 ra3Var, int i) {
        er3Var.getClass();
        dk5 dk5Var = (dk5) ra3Var.j(xq7.e);
        boolean zF = ((((i & 14) ^ 6) > 4 && ra3Var.d(er3Var.ordinal())) || (i & 6) == 4) | ra3Var.f(dk5Var);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new bu1(er3Var, dk5Var);
            ra3Var.k0(objO);
        }
        return (bu1) objO;
    }

    public static j30 c(Object obj) {
        return new j30(obj.getClass().getSimpleName());
    }
}
