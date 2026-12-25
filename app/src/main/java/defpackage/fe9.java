package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fe9 extends n29 {
    private static final fe9 zzb;
    private int zzd;
    private int zzf;
    private yc9 zzi;
    private boolean zzj;
    private boolean zzk;
    private wh9 zzl;
    private String zze = "";
    private z29 zzg = q29.Y;
    private c39 zzh = t69.Y;

    static {
        fe9 fe9Var = new fe9();
        zzb = fe9Var;
        n29.f(fe9.class, fe9Var);
    }

    public static vd9 o() {
        return (vd9) zzb.k();
    }

    public static void p(fe9 fe9Var, pd9 pd9Var) {
        RandomAccess randomAccess = fe9Var.zzg;
        if (!((jy8) randomAccess).U) {
            q29 q29Var = (q29) randomAccess;
            int i = q29Var.W;
            fe9Var.zzg = q29Var.a(i + i);
        }
        ((q29) fe9Var.zzg).h(pd9Var.U);
    }

    public static /* synthetic */ void q(fe9 fe9Var, yc9 yc9Var) {
        fe9Var.zzi = yc9Var;
        fe9Var.zzd |= 4;
    }

    public static /* synthetic */ void r(fe9 fe9Var) {
        fe9Var.zzd |= 1;
        fe9Var.zze = "ProxyBillingBroadcastReceiver";
    }

    public static /* synthetic */ void s(fe9 fe9Var, wh9 wh9Var) {
        fe9Var.zzl = wh9Var;
        fe9Var.zzd |= 32;
    }

    public static /* synthetic */ void t(fe9 fe9Var, int i) {
        fe9Var.zzf = i - 1;
        fe9Var.zzd |= 2;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ࠬ\u0004\u001b\u0005ဉ\u0002\u0006ဇ\u0003\u0007ဇ\u0004\bဉ\u0005", new Object[]{"zzd", "zze", "zzf", xx8.f, "zzg", xx8.e, "zzh", bh9.class, "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new fe9();
        }
        if (i2 == 4) {
            return new vd9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
