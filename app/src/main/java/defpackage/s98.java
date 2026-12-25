package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s98 extends b78 {
    private static final s98 zzh;
    private int zzd;
    private x98 zzf;
    private byte zzg = 2;
    private h78 zze = x78.Y;

    static {
        s98 s98Var = new s98();
        zzh = s98Var;
        f78.e(s98.class, s98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new y78(zzh, "\u0001\u0002\u0000\u0001\u0005\b\u0002\u0000\u0001\u0001\u0005ဉ\u0004\bЛ", new Object[]{"zzd", "zzf", "zze", m98.class});
        }
        if (i2 == 3) {
            return new s98();
        }
        if (i2 == 4) {
            return new u88(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 == 6) {
            return f78.c(s98.class);
        }
        this.zzg = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
