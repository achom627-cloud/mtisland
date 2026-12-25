package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qq3 {
    public static final i07 a = new i07(new tj2(21));
    public static final ql1 b = new ql1(new tj2(22));

    public static final lu4 a(pq3 pq3Var, lu4 lu4Var, int i) {
        pq3Var.getClass();
        lu4Var.getClass();
        switch (pq3Var.ordinal()) {
            case 0:
                return lu4Var;
            case 1:
                return x29.a(lu4Var, new nd4(0, ef1.j));
            case 2:
                return d2a.c(lu4Var, 3);
            case 3:
                return x29.a(lu4Var, new sj1(7));
            case 4:
                lu4Var.getClass();
                float fB = xu9.b(0.8f, 0.0f, 1.0f);
                return Build.VERSION.SDK_INT >= 33 ? lu4Var.c(new xk3(fB)) : lu4Var.c(new vk3(fB));
            case 5:
                lu4Var.getClass();
                return Build.VERSION.SDK_INT >= 33 ? lu4Var.c(new vd3()) : lu4Var;
            case 6:
                long j = ef1.j;
                return x29.a(lu4Var, new fn0(1, j, j));
            case 7:
                return x29.a(lu4Var, new wj1(19));
            case 8:
                lu4Var.getClass();
                float fB2 = xu9.b(1.0f, 0.0f, 1.5f);
                return Build.VERSION.SDK_INT >= 33 ? lu4Var.c(new ey5(fB2)) : lu4Var.c(new cy5(fB2));
            case 9:
                lu4Var.getClass();
                float fB3 = xu9.b(1.0f, 0.0f, 1.0f);
                return Build.VERSION.SDK_INT >= 33 ? lu4Var.c(new it7(i, fB3)) : lu4Var.c(new ft7(fB3));
            default:
                ev2.m();
                return null;
        }
    }
}
