package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z8a extends f78 {
    private static final z8a zzf;
    private int zzb;
    private boolean zzd;
    private int zze;

    static {
        z8a z8aVar = new z8a();
        zzf = z8aVar;
        f78.e(z8a.class, z8aVar);
    }

    public static w3a n() {
        return (w3a) zzf.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", "zze", h48.h});
        }
        if (i2 == 3) {
            return new z8a();
        }
        if (i2 == 4) {
            return new w3a(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(z8a.class);
    }

    public final /* synthetic */ void o() {
        this.zzb |= 1;
        this.zzd = true;
    }

    public final void p() {
        this.zze = uq1.D(2);
        this.zzb = 2 | this.zzb;
    }
}
