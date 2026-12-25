package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j98 extends f78 {
    private static final j98 zzd;
    private o78 zzb = o78.V;

    static {
        j98 j98Var = new j98();
        zzd = j98Var;
        f78.e(j98.class, j98Var);
    }

    public j98() {
        int[] iArr = g78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzd, "\u0001\u0001\u0000\u0000\u0007\u0007\u0001\u0001\u0000\u0000\u00072", new Object[]{"zzb", new n78(s88.X, 0L, s88.W, Float.valueOf(0.0f))});
        }
        if (i2 == 3) {
            return new j98();
        }
        if (i2 == 4) {
            return new i88(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(j98.class);
    }
}
