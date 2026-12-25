package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aq8 extends f78 {
    private static final aq8 zze;
    private h78 zzb;
    private h78 zzd;

    static {
        aq8 aq8Var = new aq8();
        zze = aq8Var;
        f78.e(aq8.class, aq8Var);
    }

    public aq8() {
        x78 x78Var = x78.Y;
        this.zzb = x78Var;
        float[] fArr = x68.X;
        this.zzd = x78Var;
    }

    public static aq8 p() {
        return zze;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0002\u0000\u0000\u0002\u0004\u0002\u0000\u0002\u0000\u0002\u001a\u0004\u001b", new Object[]{"zzb", "zzd", xq8.class});
        }
        if (i2 == 3) {
            return new aq8();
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
        return f78.c(aq8.class);
    }

    public final h78 n() {
        return this.zzb;
    }

    public final h78 o() {
        return this.zzd;
    }
}
