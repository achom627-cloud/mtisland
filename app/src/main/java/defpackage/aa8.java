package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aa8 extends f78 {
    private static final aa8 zzd;
    private o78 zzb = o78.V;

    static {
        aa8 aa8Var = new aa8();
        zzd = aa8Var;
        f78.e(aa8.class, aa8Var);
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zzd, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0001\u0000\u0000\u00032", new Object[]{"zzb", new n78(s88.Y, "", s88.b0, l68.V)});
        }
        if (i2 == 3) {
            return new aa8();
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
        return f78.c(aa8.class);
    }
}
