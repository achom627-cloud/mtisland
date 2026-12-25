package defpackage;

import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a2a extends b78 {
    private static final a2a zzn;
    private int zzd;
    private kn8 zze;
    private z8a zzf;
    private ot8 zzg;
    private dn9 zzh;
    private dh9 zzi;
    private qr9 zzj;
    private tr8 zzk;
    private mo8 zzl;
    private byte zzm = 2;

    static {
        a2a a2aVar = new a2a();
        zzn = a2aVar;
        f78.e(a2a.class, a2aVar);
    }

    public static vz9 n() {
        return (vz9) zzn.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return new y78(zzn, "\u0004\b\u0000\u0001\u0005\u0014\b\u0000\u0000\u0002\u0005ဉ\u0004\u0006ဉ\u0005\tဉ\b\u000eဉ\u000b\u0011ဉ\u0010\u0012ᐉ\u0011\u0013ဉ\u0012\u0014ᐉ\u0013", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new a2a();
        }
        if (i2 == 4) {
            return new vz9(zzn);
        }
        if (i2 == 5) {
            return zzn;
        }
        if (i2 == 6) {
            return f78.c(a2a.class);
        }
        this.zzm = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final /* synthetic */ void o(kn8 kn8Var) {
        this.zze = kn8Var;
        this.zzd |= 16;
    }

    public final /* synthetic */ void p(z8a z8aVar) {
        this.zzf = z8aVar;
        this.zzd |= 32;
    }

    public final /* synthetic */ void q(dn9 dn9Var) {
        this.zzh = dn9Var;
        this.zzd |= 2048;
    }

    public final /* synthetic */ void r(dh9 dh9Var) {
        this.zzi = dh9Var;
        this.zzd |= ShadeBlockUserService.DISABLE_EXPAND;
    }

    public final /* synthetic */ void s(tr8 tr8Var) {
        this.zzk = tr8Var;
        this.zzd |= 262144;
    }
}
