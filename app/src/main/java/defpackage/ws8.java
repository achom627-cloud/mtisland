package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ws8 extends f78 {
    private static final ws8 zzd;
    private o78 zzb = o78.V;

    static {
        ws8 ws8Var = new ws8();
        zzd = ws8Var;
        f78.e(ws8.class, ws8Var);
    }

    public ws8() {
        Object[] objArr = x78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            s88 s88Var = s88.Y;
            return new y78(zzd, "\u0004\u0001\u0000\u0000\u000b\u000b\u0001\u0001\u0000\u0000\u000b2", new Object[]{"zzb", new n78(s88Var, "", s88Var, "")});
        }
        if (i2 == 3) {
            return new ws8();
        }
        if (i2 == 4) {
            return new bs8(zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        if (i2 != 6) {
            return null;
        }
        return f78.c(ws8.class);
    }
}
