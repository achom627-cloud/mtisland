package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class el8 extends f78 {
    private static final el8 zzf;
    private int zzb;
    private long zzd;
    private long zze;

    static {
        el8 el8Var = new el8();
        zzf = el8Var;
        f78.e(el8.class, el8Var);
    }

    public static el8 p() {
        return zzf;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new el8();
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
        return f78.c(el8.class);
    }

    public final long n() {
        return this.zzd;
    }

    public final long o() {
        return this.zze;
    }
}
