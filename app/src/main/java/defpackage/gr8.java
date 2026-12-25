package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gr8 extends f78 {
    private static final gr8 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        gr8 gr8Var = new gr8();
        zzf = gr8Var;
        f78.e(gr8.class, gr8Var);
    }

    public static gr8 n() {
        return zzf;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", h48.f, "zze", h48.e});
        }
        if (i2 == 3) {
            return new gr8();
        }
        if (i2 == 4) {
            return new i88(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(gr8.class);
    }

    public final int o() {
        int i = this.zzd;
        int i2 = (i < 0 || i > 6) ? 0 : i + 1;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }

    public final int p() {
        int i = this.zze;
        int i2 = (i < 0 || i > 13) ? 0 : i + 1;
        if (i2 == 0) {
            return 1;
        }
        return i2;
    }
}
