package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cn1 {
    public static final lx4 a;

    static {
        d76 d76Var = kg1.e;
        int i = d76Var.c;
        zm1 zm1Var = new zm1(d76Var, d76Var, 1);
        int i2 = d76Var.c;
        ua5 ua5Var = kg1.x;
        int i3 = (ua5Var.c << 6) | i2;
        bn1 bn1Var = new bn1(d76Var, ua5Var, 0);
        int i4 = (i2 << 6) | ua5Var.c;
        bn1 bn1Var2 = new bn1(ua5Var, d76Var, 0);
        lx4 lx4Var = kx3.a;
        lx4 lx4Var2 = new lx4();
        lx4Var2.i(i | (i << 6), zm1Var);
        lx4Var2.i(i3, bn1Var);
        lx4Var2.i(i4, bn1Var2);
        a = lx4Var2;
    }
}
