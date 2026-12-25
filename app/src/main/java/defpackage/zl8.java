package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zl8 extends f78 {
    private static final zl8 zze;
    private int zzb = 0;
    private Object zzd;

    static {
        zl8 zl8Var = new zl8();
        zze = zl8Var;
        f78.e(zl8.class, zl8Var);
    }

    public static zl8 q() {
        return zze;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new y78(zze, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zzd", "zzb", uj8.class, el8.class});
        }
        if (i2 == 3) {
            return new zl8();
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
        return f78.c(zl8.class);
    }

    public final uj8 n() {
        return this.zzb == 1 ? (uj8) this.zzd : uj8.o();
    }

    public final boolean o() {
        return this.zzb == 2;
    }

    public final el8 p() {
        return this.zzb == 2 ? (el8) this.zzd : el8.p();
    }
}
