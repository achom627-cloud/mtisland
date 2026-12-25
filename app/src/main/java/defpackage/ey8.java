package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ey8 extends f78 {
    private static final ey8 zze;
    private int zzb;
    private int zzd;

    static {
        ey8 ey8Var = new ey8();
        zze = ey8Var;
        f78.e(ey8.class, ey8Var);
    }

    public static ey8 o() {
        return zze;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new ey8();
        }
        if (i2 == 4) {
            return new bs8(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(ey8.class);
    }

    public final int n() {
        return this.zzd;
    }
}
