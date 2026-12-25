package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class id9 extends n29 {
    private static final id9 zzb;

    static {
        id9 id9Var = new id9();
        zzb = id9Var;
        n29.f(id9.class, id9Var);
    }

    public static id9 o() {
        return zzb;
    }

    @Override // defpackage.n29
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new a79(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new id9();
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
