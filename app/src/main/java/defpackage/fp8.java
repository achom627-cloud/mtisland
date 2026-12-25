package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fp8 extends f78 {
    private static final fp8 zzj;
    private int zzb;
    private qx9 zzd;
    private int zze;
    private int zzg;
    private a2a zzh;
    private byte zzi = 2;
    private String zzf = "";

    static {
        fp8 fp8Var = new fp8();
        zzj = fp8Var;
        f78.e(fp8.class, fp8Var);
    }

    public fp8() {
        Object[] objArr = x78.X;
    }

    public static cp8 n() {
        return (cp8) zzj.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new y78(zzj, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0001\u0001ဉ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0005᠌\u0003\u0006ᐉ\u0004", new Object[]{"zzb", "zzd", "zze", h48.c, "zzf", "zzg", h48.b, "zzh"});
        }
        if (i2 == 3) {
            return new fp8();
        }
        if (i2 == 4) {
            return new cp8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 == 6) {
            return f78.c(fp8.class);
        }
        this.zzi = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final /* synthetic */ void o(qx9 qx9Var) {
        this.zzd = qx9Var;
        this.zzb |= 1;
    }

    public final void p(int i) {
        this.zze = kq5.b(i);
        this.zzb |= 2;
    }

    public final /* synthetic */ void q(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    public final void r() {
        this.zzg = uq1.D(2);
        this.zzb |= 8;
    }

    public final /* synthetic */ void s(a2a a2aVar) {
        this.zzh = a2aVar;
        this.zzb |= 16;
    }
}
