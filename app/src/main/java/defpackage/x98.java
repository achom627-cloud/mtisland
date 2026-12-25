package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x98 extends f78 {
    private static final x98 zze;
    private o78 zzb;
    private o78 zzd;

    static {
        x98 x98Var = new x98();
        zze = x98Var;
        f78.e(x98.class, x98Var);
    }

    public x98() {
        o78 o78Var = o78.V;
        this.zzb = o78Var;
        this.zzd = o78Var;
        Object[] objArr = x78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            s88 s88Var = s88.Y;
            return new y78(zze, "\u0001\u0002\u0000\u0000\u0006\u0007\u0002\u0002\u0000\u0000\u00062\u00072", new Object[]{"zzb", new n78(s88Var, "", s88.W, Float.valueOf(0.0f)), "zzd", new n78(s88Var, "", s88.a0, q98.n())});
        }
        if (i2 == 3) {
            return new x98();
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
        return f78.c(x98.class);
    }
}
