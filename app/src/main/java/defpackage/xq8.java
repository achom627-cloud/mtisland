package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xq8 extends f78 {
    private static final xq8 zzf;
    private int zzb;
    private h78 zzd = x78.Y;
    private long zze;

    static {
        xq8 xq8Var = new xq8();
        zzf = xq8Var;
        f78.e(xq8.class, xq8Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဂ\u0000", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new xq8();
        }
        if (i2 == 4) {
            return new i88(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(xq8.class);
    }

    public final int n() {
        return this.zzd.size();
    }

    public final String o() {
        return (String) this.zzd.get(0);
    }

    public final long p() {
        return this.zze;
    }
}
