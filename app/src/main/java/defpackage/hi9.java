package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hi9 extends n29 {
    private static final hi9 zzb;
    private int zzd;
    private yc9 zze;
    private long zzf;

    static {
        hi9 hi9Var = new hi9();
        zzb = hi9Var;
        n29.f(hi9.class, hi9Var);
    }

    public static ai9 o() {
        return (ai9) zzb.k();
    }

    public static /* synthetic */ void p(hi9 hi9Var, yc9 yc9Var) {
        hi9Var.zze = yc9Var;
        hi9Var.zzd |= 1;
    }

    public static /* synthetic */ void q(hi9 hi9Var, long j) {
        hi9Var.zzd |= 2;
        hi9Var.zzf = j;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new hi9();
        }
        if (i2 == 4) {
            return new ai9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
