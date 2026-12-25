package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hc9 extends n29 {
    private static final hc9 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        hc9 hc9Var = new hc9();
        zzb = hc9Var;
        n29.f(hc9.class, hc9Var);
    }

    public static /* synthetic */ void o(hc9 hc9Var, int i) {
        hc9Var.zzg = i - 1;
        hc9Var.zzd |= 1;
    }

    public static ac9 p() {
        return (ac9) zzb.k();
    }

    public static void r(hc9 hc9Var, pd9 pd9Var) {
        hc9Var.zzh = pd9Var.U;
        hc9Var.zzd |= 2;
    }

    public static /* synthetic */ void s(hc9 hc9Var, ig9 ig9Var) {
        hc9Var.zzf = ig9Var;
        hc9Var.zze = 4;
    }

    public static /* synthetic */ void t(hc9 hc9Var, fj9 fj9Var) {
        hc9Var.zzf = fj9Var;
        hc9Var.zze = 3;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", xx8.c, nf9.class, fj9.class, ig9.class, "zzh", xx8.e});
        }
        if (i2 == 3) {
            return new hc9();
        }
        if (i2 == 4) {
            return new ac9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }

    public final ig9 q() {
        return this.zze == 4 ? (ig9) this.zzf : ig9.o();
    }
}
