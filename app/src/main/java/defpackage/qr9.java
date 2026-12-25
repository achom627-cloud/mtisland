package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qr9 extends f78 {
    private static final qr9 zzf;
    private int zzb;
    private ea8 zzd;
    private byte zze = 2;

    static {
        qr9 qr9Var = new qr9();
        zzf = qr9Var;
        f78.e(qr9.class, qr9Var);
    }

    public qr9() {
        Object[] objArr = x78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new qr9();
        }
        if (i2 == 4) {
            return new bs8(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 == 6) {
            return f78.c(qr9.class);
        }
        this.zze = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
