package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ig9 extends n29 {
    private static final ig9 zzb;
    private int zzd;
    private c39 zze = t69.Y;
    private String zzf = "";
    private boolean zzg;

    static {
        ig9 ig9Var = new ig9();
        zzb = ig9Var;
        n29.f(ig9.class, ig9Var);
    }

    public static ig9 o() {
        return zzb;
    }

    public static /* synthetic */ void p(ig9 ig9Var, boolean z) {
        ig9Var.zzd |= 2;
        ig9Var.zzg = z;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", bg9.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new ig9();
        }
        if (i2 == 4) {
            return new rf9(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        throw null;
    }
}
