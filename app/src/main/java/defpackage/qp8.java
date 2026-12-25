package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qp8 extends f78 {
    private static final qp8 zzf;
    private Object zzd;
    private int zzb = 0;
    private byte zze = 2;

    static {
        qp8 qp8Var = new qp8();
        zzf = qp8Var;
        f78.e(qp8.class, qp8Var);
    }

    public static qo8 n() {
        return (qo8) zzf.l();
    }

    public static qp8 o() {
        return zzf;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0001\u0001м\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"zzd", "zzb", fp8.class, kp8.class, vo8.class, yo8.class, np8.class});
        }
        if (i2 == 3) {
            return new qp8();
        }
        if (i2 == 4) {
            return new qo8(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 == 6) {
            return f78.c(qp8.class);
        }
        this.zze = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final /* synthetic */ void p(fp8 fp8Var) {
        this.zzd = fp8Var;
        this.zzb = 1;
    }

    public final /* synthetic */ void q(kp8 kp8Var) {
        this.zzd = kp8Var;
        this.zzb = 2;
    }
}
