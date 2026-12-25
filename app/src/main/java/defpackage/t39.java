package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t39 extends f78 {
    private static final t39 zze;
    private int zzb;
    private int zzd;

    static {
        t39 t39Var = new t39();
        zze = t39Var;
        f78.e(t39.class, t39Var);
    }

    public static x09 n() {
        return (x09) zze.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new t39();
        }
        if (i2 == 4) {
            return new x09(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(t39.class);
    }

    public final /* synthetic */ void o(int i) {
        this.zzb |= 1;
        this.zzd = 0;
    }
}
