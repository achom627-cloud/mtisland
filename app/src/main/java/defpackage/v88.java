package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v88 extends b78 {
    private static final v88 zze;
    private byte zzd = 2;

    static {
        v88 v88Var = new v88();
        zze = v88Var;
        f78.e(v88.class, v88Var);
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
            return new v88();
        }
        if (i2 == 4) {
            return new u88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 == 6) {
            return f78.c(v88.class);
        }
        this.zzd = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
