package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xt8 extends f78 {
    private static final xt8 zze;
    private int zzb;
    private int zzd;

    static {
        xt8 xt8Var = new xt8();
        zze = xt8Var;
        f78.e(xt8.class, xt8Var);
    }

    public static sq8 n() {
        return (sq8) zze.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new xt8();
        }
        if (i2 == 4) {
            return new sq8(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(xt8.class);
    }

    public final /* synthetic */ void o(int i) {
        this.zzb |= 1;
        this.zzd = 0;
    }
}
