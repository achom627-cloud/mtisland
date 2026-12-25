package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p98 extends b78 {
    private static final p98 zzh;
    private int zzd;
    private x98 zzf;
    private byte zzg = 2;
    private h78 zze = x78.Y;

    static {
        p98 p98Var = new p98();
        zzh = p98Var;
        f78.e(p98.class, p98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new y78(zzh, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0001\u0001\u0002ဉ\u0000\u0004Л", new Object[]{"zzd", "zzf", "zze", m98.class});
        }
        if (i2 == 3) {
            return new p98();
        }
        if (i2 == 4) {
            return new u88(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 == 6) {
            return f78.c(p98.class);
        }
        this.zzg = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
