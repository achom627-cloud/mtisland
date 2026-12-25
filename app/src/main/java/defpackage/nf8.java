package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nf8 extends b78 {
    private static final nf8 zzh;
    private h78 zzd;
    private h78 zze;
    private h78 zzf;
    private byte zzg = 2;

    static {
        nf8 nf8Var = new nf8();
        zzh = nf8Var;
        f78.e(nf8.class, nf8Var);
    }

    public nf8() {
        x78 x78Var = x78.Y;
        this.zzd = x78Var;
        this.zze = x78Var;
        this.zzf = x78Var;
    }

    public static nf8 q() {
        return zzh;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new y78(zzh, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003\u001b", new Object[]{"zzd", re8.class, "zze", re8.class, "zzf", re8.class});
        }
        if (i2 == 3) {
            return new nf8();
        }
        if (i2 == 4) {
            return new u88(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 == 6) {
            return f78.c(nf8.class);
        }
        this.zzg = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final h78 n() {
        return this.zzd;
    }

    public final h78 o() {
        return this.zze;
    }

    public final h78 p() {
        return this.zzf;
    }
}
