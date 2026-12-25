package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tg9 extends n29 {
    private static final tg9 zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private qe9 zzg;
    private af9 zzh;

    static {
        tg9 tg9Var = new tg9();
        zzb = tg9Var;
        n29.f(tg9.class, tg9Var);
    }

    public static /* synthetic */ void o(tg9 tg9Var, hi9 hi9Var) {
        tg9Var.zzf = hi9Var;
        tg9Var.zze = 8;
    }

    public static /* synthetic */ void p(tg9 tg9Var, ui9 ui9Var) {
        tg9Var.zzf = ui9Var;
        tg9Var.zze = 4;
    }

    public static mg9 q() {
        return (mg9) zzb.k();
    }

    public static /* synthetic */ void r(tg9 tg9Var, tb9 tb9Var) {
        tg9Var.zzf = tb9Var;
        tg9Var.zze = 2;
    }

    public static /* synthetic */ void s(tg9 tg9Var, hc9 hc9Var) {
        tg9Var.zzf = hc9Var;
        tg9Var.zze = 3;
    }

    public static /* synthetic */ void t(tg9 tg9Var, id9 id9Var) {
        id9Var.getClass();
        tg9Var.zzf = id9Var;
        tg9Var.zze = 7;
    }

    public static /* synthetic */ void u(tg9 tg9Var, fe9 fe9Var) {
        tg9Var.zzf = fe9Var;
        tg9Var.zze = 5;
    }

    public static /* synthetic */ void v(tg9 tg9Var, qe9 qe9Var) {
        qe9Var.getClass();
        tg9Var.zzg = qe9Var;
        tg9Var.zzd |= 1;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", tb9.class, hc9.class, ui9.class, fe9.class, "zzh", id9.class, hi9.class});
        }
        if (i2 == 3) {
            return new tg9();
        }
        if (i2 == 4) {
            return new mg9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
