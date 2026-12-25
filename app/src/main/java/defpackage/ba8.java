package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ba8 extends b78 {
    private static final ba8 zzg;
    private int zzd;
    private aa8 zze;
    private byte zzf = 2;

    static {
        ba8 ba8Var = new ba8();
        zzg = ba8Var;
        f78.e(ba8.class, ba8Var);
    }

    public ba8() {
        int[] iArr = g78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return new y78(zzg, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0003", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ba8();
        }
        if (i2 == 4) {
            return new u88(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 == 6) {
            return f78.c(ba8.class);
        }
        this.zzf = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
