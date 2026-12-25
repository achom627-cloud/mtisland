package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yo8 extends f78 {
    private static final yo8 zzb;

    static {
        yo8 yo8Var = new yo8();
        zzb = yo8Var;
        f78.e(yo8.class, yo8Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzb, "\u0004\u0000", null);
        }
        if (i2 == 3) {
            return new yo8();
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
        return f78.c(yo8.class);
    }
}
