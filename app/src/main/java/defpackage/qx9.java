package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qx9 extends f78 {
    private static final qx9 zzf;
    private int zzb;
    private String zzd = "";
    private int zze = 1;

    static {
        qx9 qx9Var = new qx9();
        zzf = qx9Var;
        f78.e(qx9.class, qx9Var);
    }

    public static xt9 n() {
        return (xt9) zzf.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzf, "\u0004\u0002\u0000\u0001\u0001\u0005\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0005ဌ\u0004", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new qx9();
        }
        if (i2 == 4) {
            return new xt9(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(qx9.class);
    }

    public final /* synthetic */ void o(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    public final void p() {
        this.zze = 2;
        this.zzb |= 16;
    }
}
