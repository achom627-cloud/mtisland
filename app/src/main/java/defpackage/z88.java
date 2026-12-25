package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z88 extends f78 {
    private static final z88 zze;
    private int zzb = 0;
    private Object zzd;

    static {
        z88 z88Var = new z88();
        zze = z88Var;
        f78.e(z88.class, z88Var);
    }

    public static z88 o() {
        return zze;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zzd", "zzb", x88.class, w88.class, y88.class});
        }
        if (i2 == 3) {
            return new z88();
        }
        if (i2 == 4) {
            return new i88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(z88.class);
    }

    public final boolean n() {
        return this.zzb == 2;
    }
}
