package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class at6 {
    public static final xy6 a = u2a.e(0.0f, 0.0f, null, 7);

    public static final lj a(long j) {
        return new lj(new ef1(j), new oj7(yj.d0, new tk(1, ef1.g(j))), null, 12);
    }

    public static final qz6 b(long j, d03 d03Var, String str, ra3 ra3Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            d03Var = a;
        }
        d03 d03Var2 = d03Var;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean zF = ra3Var.f(ef1.g(j));
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            oj7 oj7Var = new oj7(yj.d0, new tk(1, ef1.g(j)));
            ra3Var.k0(oj7Var);
            objO = oj7Var;
        }
        int i3 = i << 6;
        return wj.d(new ef1(j), (oj7) objO, d03Var2, null, str2, ra3Var, (i & 14) | ((i << 3) & 896) | (57344 & i3) | (i3 & 458752), 8);
    }
}
