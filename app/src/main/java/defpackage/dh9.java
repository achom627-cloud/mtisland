package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dh9 extends f78 {
    private static final dh9 zze;
    private int zzb;
    private int zzd;

    static {
        dh9 dh9Var = new dh9();
        zze = dh9Var;
        f78.e(dh9.class, dh9Var);
    }

    public static v69 n() {
        return (v69) zze.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzb", "zzd", h48.g});
        }
        if (i2 == 3) {
            return new dh9();
        }
        if (i2 == 4) {
            return new v69(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(dh9.class);
    }

    public final void o() {
        this.zzd = 2;
        this.zzb |= 1;
    }
}
