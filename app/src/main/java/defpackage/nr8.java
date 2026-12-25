package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nr8 extends b78 {
    private static final nr8 zzg;
    private Object zze;
    private int zzd = 0;
    private byte zzf = 2;

    static {
        nr8 nr8Var = new nr8();
        zzg = nr8Var;
        f78.e(nr8.class, nr8Var);
    }

    public static nr8 v() {
        return zzg;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzf);
        }
        if (i2 == 2) {
            return new y78(zzg, "\u0004\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0001\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u00057\u0000\u0006м\u0000", new Object[]{"zze", "zzd", gr8.class, iq8.class, aq8.class, fq8.class, w98.class});
        }
        if (i2 == 3) {
            return new nr8();
        }
        if (i2 == 4) {
            return new u88(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 == 6) {
            return f78.c(nr8.class);
        }
        this.zzf = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final gr8 n() {
        return this.zzd == 1 ? (gr8) this.zze : gr8.n();
    }

    public final boolean o() {
        return this.zzd == 2;
    }

    public final iq8 p() {
        return this.zzd == 2 ? (iq8) this.zze : iq8.o();
    }

    public final boolean q() {
        return this.zzd == 3;
    }

    public final aq8 r() {
        return this.zzd == 3 ? (aq8) this.zze : aq8.p();
    }

    public final boolean s() {
        return this.zzd == 5;
    }

    public final int t() {
        if (this.zzd == 5) {
            return ((Integer) this.zze).intValue();
        }
        return 0;
    }

    public final w98 u() {
        return this.zzd == 6 ? (w98) this.zze : w98.o();
    }
}
