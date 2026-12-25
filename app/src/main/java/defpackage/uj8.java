package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uj8 extends f78 {
    private static final uj8 zze;
    private int zzb;
    private int zzd;

    static {
        uj8 uj8Var = new uj8();
        zze = uj8Var;
        f78.e(uj8.class, uj8Var);
    }

    public static uj8 o() {
        return zze;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", h48.d});
        }
        if (i2 == 3) {
            return new uj8();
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
        return f78.c(uj8.class);
    }

    public final int n() {
        int iA = zi8.a(this.zzd);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
