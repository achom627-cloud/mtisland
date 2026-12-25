package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qe9 extends n29 {
    private static final qe9 zzb;
    private int zzd;
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;
    private int zzs;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzo = "";
    private String zzp = "";
    private String zzq = "";
    private String zzr = "";

    static {
        qe9 qe9Var = new qe9();
        zzb = qe9Var;
        n29.f(qe9.class, qe9Var);
    }

    public static /* synthetic */ void A(qe9 qe9Var, int i) {
        qe9Var.zzd |= 256;
        qe9Var.zzm = i;
    }

    public static /* synthetic */ void B(qe9 qe9Var, int i) {
        qe9Var.zzd |= 8;
        qe9Var.zzh = i;
    }

    public static /* synthetic */ void C(qe9 qe9Var, long j) {
        qe9Var.zzd |= 16;
        qe9Var.zzi = j;
    }

    public static /* synthetic */ void D(qe9 qe9Var, long j) {
        qe9Var.zzd |= 32;
        qe9Var.zzj = j;
    }

    public static /* synthetic */ void o(qe9 qe9Var) {
        qe9Var.zzd |= 512;
        qe9Var.zzn = 926300087L;
    }

    public static /* synthetic */ void p(qe9 qe9Var, String str) {
        str.getClass();
        qe9Var.zzd |= 4;
        qe9Var.zzg = str;
    }

    public static /* synthetic */ void q(qe9 qe9Var) {
        String str = Build.BRAND;
        str.getClass();
        qe9Var.zzd |= 1024;
        qe9Var.zzo = str;
    }

    public static /* synthetic */ void r(qe9 qe9Var) {
        String str = Build.FINGERPRINT;
        str.getClass();
        qe9Var.zzd |= 8192;
        qe9Var.zzr = str;
    }

    public static /* synthetic */ void s(qe9 qe9Var) {
        String str = Build.MANUFACTURER;
        str.getClass();
        qe9Var.zzd |= 4096;
        qe9Var.zzq = str;
    }

    public static /* synthetic */ void t(qe9 qe9Var) {
        String str = Build.MODEL;
        str.getClass();
        qe9Var.zzd |= 2048;
        qe9Var.zzp = str;
    }

    public static /* synthetic */ void u(qe9 qe9Var, int i) {
        qe9Var.zzd |= 16384;
        qe9Var.zzs = i;
    }

    public static /* synthetic */ void v(qe9 qe9Var) {
        qe9Var.zzd |= 64;
        qe9Var.zzk = false;
    }

    public static /* synthetic */ void w(qe9 qe9Var) {
        qe9Var.zzd |= 1;
        qe9Var.zze = "9.1.0";
    }

    public static /* synthetic */ void x(qe9 qe9Var, String str) {
        qe9Var.zzd |= 2;
        qe9Var.zzf = str;
    }

    public static je9 y() {
        return (je9) zzb.k();
    }

    public static /* synthetic */ void z(qe9 qe9Var, int i) {
        qe9Var.zzd |= 128;
        qe9Var.zzl = i;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t\u000bဈ\n\fဈ\u000b\rဈ\f\u000eဈ\r\u000fင\u000e", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i2 == 3) {
            return new qe9();
        }
        if (i2 == 4) {
            return new je9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
