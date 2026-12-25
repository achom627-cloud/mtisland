package defpackage;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sy6 {
    public static final float a = ViewConfiguration.getScrollFriction();

    public static final q82 a(ra3 ra3Var) {
        dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
        boolean zC = ra3Var.c(dc2Var.b());
        Object objO = ra3Var.O();
        if (zC || objO == wk1.a) {
            objO = new q82(new zm4(dc2Var));
            ra3Var.k0(objO);
        }
        return (q82) objO;
    }
}
