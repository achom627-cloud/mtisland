package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ea8 extends b78 {
    private static final ea8 zzg;
    private int zzd;
    private da8 zze;
    private byte zzf = 2;

    static {
        ea8 ea8Var = new ea8();
        zzg = ea8Var;
        f78.e(ea8.class, ea8Var);
    }

    public ea8() {
        Object[] objArr = x78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return new y78(zzg, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ea8();
        }
        if (i2 == 4) {
            return new u88(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 == 6) {
            return f78.c(ea8.class);
        }
        this.zzf = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
