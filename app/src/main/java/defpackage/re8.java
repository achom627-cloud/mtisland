package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class re8 extends f78 {
    private static final re8 zze;
    private int zzb = 0;
    private Object zzd;

    static {
        re8 re8Var = new re8();
        zze = re8Var;
        f78.e(re8.class, re8Var);
    }

    public re8() {
        int[] iArr = g78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0004\u0001\u0000\u0004\u0007\u0004\u0000\u0000\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"zzd", "zzb", c98.class, ws8.class, ey8.class, is8.class});
        }
        if (i2 == 3) {
            return new re8();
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
        return f78.c(re8.class);
    }

    public final c98 n() {
        return this.zzb == 4 ? (c98) this.zzd : c98.o();
    }

    public final ey8 o() {
        return this.zzb == 6 ? (ey8) this.zzd : ey8.o();
    }
}
