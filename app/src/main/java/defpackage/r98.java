package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r98 extends b78 {
    private static final r98 zze;
    private byte zzd = 2;

    static {
        r98 r98Var = new r98();
        zze = r98Var;
        f78.e(r98.class, r98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzd);
        }
        if (i2 == 2) {
            return new y78(zze, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new r98();
        }
        if (i2 == 4) {
            return new u88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 == 6) {
            return f78.c(r98.class);
        }
        this.zzd = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
