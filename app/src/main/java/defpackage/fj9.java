package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fj9 extends n29 {
    private static final fj9 zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;

    static {
        fj9 fj9Var = new fj9();
        zzb = fj9Var;
        n29.f(fj9.class, fj9Var);
    }

    public static yi9 o() {
        return (yi9) zzb.k();
    }

    public static /* synthetic */ void p(fj9 fj9Var, boolean z) {
        fj9Var.zzd |= 8;
        fj9Var.zzh = z;
    }

    public static /* synthetic */ void q(fj9 fj9Var) {
        fj9Var.zzd |= 16;
        fj9Var.zzi = 0;
    }

    public static /* synthetic */ void r(fj9 fj9Var, long j) {
        fj9Var.zzd |= 4;
        fj9Var.zzg = j;
    }

    public static /* synthetic */ void s(fj9 fj9Var, int i) {
        fj9Var.zzd |= 32;
        fj9Var.zzj = i;
    }

    public static /* synthetic */ void t(fj9 fj9Var) {
        fj9Var.zzd |= 2;
        fj9Var.zzf = true;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006င\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new fj9();
        }
        if (i2 == 4) {
            return new yi9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
