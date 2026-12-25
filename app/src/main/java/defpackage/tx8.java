package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tx8 extends n29 {
    private static final tx8 zzb;
    private int zzd;
    private String zze = "";

    static {
        tx8 tx8Var = new tx8();
        zzb = tx8Var;
        n29.f(tx8.class, tx8Var);
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new tx8();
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
