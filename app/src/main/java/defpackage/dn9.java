package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dn9 extends f78 {
    private static final dn9 zzi;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf = 2;
    private boolean zzg = true;
    private boolean zzh;

    static {
        dn9 dn9Var = new dn9();
        zzi = dn9Var;
        f78.e(dn9.class, dn9Var);
    }

    public static ok9 n() {
        return (ok9) zzi.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzi, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0004ဇ\u0003\u0005င\u0002\u0006ဇ\u0004", new Object[]{"zzb", "zzd", "zze", "zzg", "zzf", "zzh"});
        }
        if (i2 == 3) {
            return new dn9();
        }
        if (i2 == 4) {
            return new ok9(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(dn9.class);
    }

    public final /* synthetic */ void o(int i) {
        this.zzb |= 1;
        this.zzd = i;
    }

    public final /* synthetic */ void p(int i) {
        this.zzb |= 2;
        this.zze = i;
    }

    public final /* synthetic */ void q(int i) {
        this.zzb |= 4;
        this.zzf = i;
    }

    public final /* synthetic */ void r() {
        this.zzb |= 8;
        this.zzg = false;
    }

    public final /* synthetic */ void s() {
        this.zzb |= 16;
        this.zzh = true;
    }
}
