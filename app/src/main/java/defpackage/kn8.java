package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kn8 extends f78 {
    private static final kn8 zze;
    private int zzb = 0;
    private Object zzd;

    static {
        kn8 kn8Var = new kn8();
        zze = kn8Var;
        f78.e(kn8.class, kn8Var);
    }

    public static ym8 n() {
        return (ym8) zze.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001:\u0000\u00027\u0000\u00037\u0000", new Object[]{"zzd", "zzb"});
        }
        if (i2 == 3) {
            return new kn8();
        }
        if (i2 == 4) {
            return new ym8(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(kn8.class);
    }

    public final /* synthetic */ void o() {
        this.zzb = 1;
        this.zzd = Boolean.TRUE;
    }
}
