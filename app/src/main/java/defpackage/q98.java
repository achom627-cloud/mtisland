package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q98 extends f78 {
    private static final q98 zzb;

    static {
        q98 q98Var = new q98();
        zzb = q98Var;
        f78.e(q98.class, q98Var);
    }

    public q98() {
        Object[] objArr = x78.X;
    }

    public static q98 n() {
        return zzb;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new q98();
        }
        if (i2 == 4) {
            return new i88(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(q98.class);
    }
}
