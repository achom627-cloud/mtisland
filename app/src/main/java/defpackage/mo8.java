package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mo8 extends f78 {
    private static final mo8 zzf;
    private int zzb;
    private v88 zzd;
    private byte zze = 2;

    static {
        mo8 mo8Var = new mo8();
        zzf = mo8Var;
        f78.e(mo8.class, mo8Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new mo8();
        }
        if (i2 == 4) {
            return new i88(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 == 6) {
            return f78.c(mo8.class);
        }
        this.zze = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
