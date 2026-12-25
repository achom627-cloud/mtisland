package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bg9 extends n29 {
    private static final bg9 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        bg9 bg9Var = new bg9();
        zzb = bg9Var;
        n29.f(bg9.class, bg9Var);
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", xx8.h, "zzf"});
        }
        if (i2 == 3) {
            return new bg9();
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
