package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h98 extends f78 {
    private static final h98 zzf;
    private int zzb;
    private v98 zzd;
    private byte zze = 2;

    static {
        h98 h98Var = new h98();
        zzf = h98Var;
        f78.e(h98.class, h98Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new y78(zzf, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new h98();
        }
        if (i2 == 4) {
            return new i88(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 == 6) {
            return f78.c(h98.class);
        }
        this.zze = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
