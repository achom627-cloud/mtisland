package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k98 extends f78 {
    private static final k98 zze;
    private int zzb;
    private x98 zzd;

    static {
        k98 k98Var = new k98();
        zze = k98Var;
        f78.e(k98.class, k98Var);
    }

    public k98() {
        int[] iArr = g78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0002", new Object[]{"zzb", "zzd"});
        }
        if (i2 == 3) {
            return new k98();
        }
        if (i2 == 4) {
            return new i88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(k98.class);
    }
}
