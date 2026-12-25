package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gz7 {
    public static final lx4 a;
    public static final ez7[] b;

    static {
        lx4 lx4Var = new lx4(8);
        ez7.a.getClass();
        fz7 fz7Var = dz7.g;
        lx4Var.i(1, fz7Var);
        fz7 fz7Var2 = dz7.f;
        lx4Var.i(2, fz7Var2);
        fz7 fz7Var3 = dz7.b;
        lx4Var.i(4, fz7Var3);
        fz7 fz7Var4 = dz7.d;
        lx4Var.i(8, fz7Var4);
        fz7 fz7Var5 = dz7.h;
        lx4Var.i(16, fz7Var5);
        fz7 fz7Var6 = dz7.e;
        lx4Var.i(32, fz7Var6);
        fz7 fz7Var7 = dz7.i;
        lx4Var.i(64, fz7Var7);
        fz7 fz7Var8 = dz7.c;
        lx4Var.i(128, fz7Var8);
        a = lx4Var;
        b = new ez7[]{fz7Var, fz7Var2, fz7Var3, fz7Var7, fz7Var5, fz7Var6, fz7Var4, dz7.j, fz7Var8};
    }

    public static final void a(yg4 yg4Var, cw3 cw3Var, long j, int i, int i2) {
        if (ln8.g(j, -1L)) {
            return;
        }
        yg4Var.a(cw3Var.b(), (int) ((j >>> 48) & 65535));
        yg4Var.a(cw3Var.d(), (int) ((j >>> 32) & 65535));
        yg4Var.a(cw3Var.c(), i - ((int) ((j >>> 16) & 65535)));
        yg4Var.a(cw3Var.a(), i2 - ((int) (j & 65535)));
    }
}
