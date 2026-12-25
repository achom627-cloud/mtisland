package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v98 extends b78 {
    private static final v98 zzg;
    private Object zze;
    private int zzd = 0;
    private byte zzf = 2;

    static {
        v98 v98Var = new v98();
        zzg = v98Var;
        f78.e(v98.class, v98Var);
    }

    public v98() {
        Object[] objArr = x78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return new y78(zzg, "\u0001\u0003\u0001\u0000\u0001\u0004\u0003\u0000\u0000\u0003\u0001м\u0000\u0002м\u0000\u0004м\u0000", new Object[]{"zze", "zzd", i98.class, p98.class, s98.class});
        }
        if (i2 == 3) {
            return new v98();
        }
        if (i2 == 4) {
            return new u88(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 == 6) {
            return f78.c(v98.class);
        }
        this.zzf = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
