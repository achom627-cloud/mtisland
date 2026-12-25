package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nf9 extends n29 {
    private static final nf9 zzb;
    private int zzd;
    private int zze;

    static {
        nf9 nf9Var = new nf9();
        zzb = nf9Var;
        n29.f(nf9.class, nf9Var);
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", xx8.g});
        }
        if (i2 == 3) {
            return new nf9();
        }
        if (i2 == 4) {
            return new uw8(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
