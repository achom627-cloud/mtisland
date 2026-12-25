package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y98 extends f78 {
    private static final y98 zze;
    private byte zzd = 2;
    private h78 zzb = x78.Y;

    static {
        y98 y98Var = new y98();
        zze = y98Var;
        f78.e(y98.class, y98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzd);
        }
        if (i2 == 2) {
            return new y78(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zzb", m98.class});
        }
        if (i2 == 3) {
            return new y98();
        }
        if (i2 == 4) {
            return new i88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 == 6) {
            return f78.c(y98.class);
        }
        this.zzd = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
