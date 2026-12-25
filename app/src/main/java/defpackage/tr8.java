package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tr8 extends f78 {
    private static final tr8 zze;
    private int zzb;
    private boolean zzd;

    static {
        tr8 tr8Var = new tr8();
        zze = tr8Var;
        f78.e(tr8.class, tr8Var);
    }

    public tr8() {
        int[] iArr = g78.X;
    }

    public static qr8 n() {
        return (qr8) zze.l();
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new tr8();
        }
        if (i2 == 4) {
            return new qr8(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(tr8.class);
    }

    public final /* synthetic */ void o() {
        this.zzb |= 1;
        this.zzd = true;
    }
}
