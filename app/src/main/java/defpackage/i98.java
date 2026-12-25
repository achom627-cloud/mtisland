package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i98 extends b78 {
    private static final i98 zzi;
    private int zzd;
    private k98 zzf;
    private x98 zzg;
    private byte zzh = 2;
    private h78 zze = x78.Y;

    static {
        i98 i98Var = new i98();
        zzi = i98Var;
        f78.e(i98.class, i98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new y78(zzi, "\u0001\u0003\u0000\u0001\u0004\r\u0003\u0000\u0001\u0001\u0004ဉ\u0005\nЛ\rဉ\u0004", new Object[]{"zzd", "zzg", "zze", m98.class, "zzf"});
        }
        if (i2 == 3) {
            return new i98();
        }
        if (i2 == 4) {
            return new u88(zzi);
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 == 6) {
            return f78.c(i98.class);
        }
        this.zzh = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
