package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class da8 extends f78 {
    private static final da8 zzd;
    private o78 zzb = o78.V;

    static {
        da8 da8Var = new da8();
        zzd = da8Var;
        f78.e(da8.class, da8Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zzb", new n78(s88.Y, "", s88.a0, ca8.n())});
        }
        if (i2 == 3) {
            return new da8();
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
        return f78.c(da8.class);
    }
}
