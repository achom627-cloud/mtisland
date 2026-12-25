package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iq8 extends f78 {
    private static final iq8 zze;
    private int zzb;
    private String zzd = "";

    static {
        iq8 iq8Var = new iq8();
        zze = iq8Var;
        f78.e(iq8.class, iq8Var);
    }

    public static iq8 o() {
        return zze;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new iq8();
        }
        if (i2 == 4) {
            return new i88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(iq8.class);
    }

    public final String n() {
        return this.zzd;
    }
}
