package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wg5 {
    public static final vg5 a;
    public static final lg5 b;

    static {
        vg5 vg5Var = new vg5(0);
        a = vg5Var;
        g68 g68Var = g68.c0;
        x94 x94Var = new x94(2);
        lc0 lc0VarA = l69.a(gr2.U);
        long jB = jn1.b(0, 0, 0, 0, 15);
        b = new lg5(0, 0, 0, vd5.V, 0, 0, 0, g68Var, x94Var, lc0VarA, vg5Var, jB);
    }

    public static final long a(lg5 lg5Var, int i) {
        int i2 = lg5Var.c;
        long j = (((((long) i) * ((long) (lg5Var.b + i2))) + ((long) (-lg5Var.f))) + ((long) lg5Var.d)) - ((long) i2);
        int i3 = (int) (lg5Var.e == vd5.V ? lg5Var.i() >> 32 : lg5Var.i() & 4294967295L);
        lg5Var.n.getClass();
        long jC = j - ((long) (i3 - xu9.c(0, 0, i3)));
        if (jC < 0) {
            return 0L;
        }
        return jC;
    }

    public static final v92 b(int i, x83 x83Var, ra3 ra3Var, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        e26 e26Var = v92.H;
        boolean zD = ra3Var.d(i) | ra3Var.c(0.0f) | ra3Var.f(x83Var);
        Object objO = ra3Var.O();
        if (zD || objO == wk1.a) {
            objO = new ht1(i, x83Var);
            ra3Var.k0(objO);
        }
        v92 v92Var = (v92) iw9.d(objArr, e26Var, (x83) objO, ra3Var, 0);
        v92Var.G.setValue(x83Var);
        return v92Var;
    }
}
