package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wh9 extends n29 {
    private static final wh9 zzb;
    private int zzd;
    private int zze;

    static {
        wh9 wh9Var = new wh9();
        zzb = wh9Var;
        n29.f(wh9.class, wh9Var);
    }

    public static mh9 o() {
        return (mh9) zzb.k();
    }

    public static /* synthetic */ void p(wh9 wh9Var, int i) {
        wh9Var.zze = i - 1;
        wh9Var.zzd |= 1;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", xx8.i});
        }
        if (i2 == 3) {
            return new wh9();
        }
        if (i2 == 4) {
            return new mh9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
