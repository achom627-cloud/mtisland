package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n98 extends b78 {
    private static final n98 zzf;
    private byte zze = 2;
    private h78 zzd = x78.Y;

    static {
        n98 n98Var = new n98();
        zzf = n98Var;
        f78.e(n98.class, n98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new y78(zzf, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzd", o98.class});
        }
        if (i2 == 3) {
            return new n98();
        }
        if (i2 == 4) {
            return new u88(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 == 6) {
            return f78.c(n98.class);
        }
        this.zze = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
