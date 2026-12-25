package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yc9 extends n29 {
    private static final yc9 zzb;
    private int zzd;
    private int zze;
    private int zzg;
    private int zzi;
    private int zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        yc9 yc9Var = new yc9();
        zzb = yc9Var;
        n29.f(yc9.class, yc9Var);
    }

    public static /* synthetic */ void o(yc9 yc9Var, int i) {
        yc9Var.zzd |= 1;
        yc9Var.zze = i;
    }

    public static lc9 p() {
        return (lc9) zzb.k();
    }

    public static /* synthetic */ void q(yc9 yc9Var, String str) {
        yc9Var.zzd |= 8;
        yc9Var.zzh = str;
    }

    public static /* synthetic */ void r(yc9 yc9Var, String str) {
        str.getClass();
        yc9Var.zzd |= 2;
        yc9Var.zzf = str;
    }

    public static /* synthetic */ void s(yc9 yc9Var, int i) {
        yc9Var.zzd |= 32;
        yc9Var.zzj = i;
    }

    public static /* synthetic */ void t(yc9 yc9Var, int i) {
        yc9Var.zzd |= 16;
        yc9Var.zzi = i;
    }

    public static void u(yc9 yc9Var, int i) {
        yc9Var.zzg = zi8.c(i);
        yc9Var.zzd |= 4;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0006\u0000\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004\bင\u0005", new Object[]{"zzd", "zze", "zzf", "zzg", xx8.d, "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new yc9();
        }
        if (i2 == 4) {
            return new lc9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
