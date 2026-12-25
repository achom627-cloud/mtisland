package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fc8 extends b78 {
    private static final fc8 zzj;
    private int zzd;
    private Object zzf;
    private qx9 zzg;
    private int zzh;
    private int zze = 0;
    private byte zzi = 2;

    static {
        fc8 fc8Var = new fc8();
        zzj = fc8Var;
        f78.e(fc8.class, fc8Var);
    }

    public fc8() {
        int[] iArr = g78.X;
    }

    public static ib8 n() {
        return (ib8) zzj.l();
    }

    public static fc8 o() {
        return zzj;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new y78(zzj, "\u0004\u0006\u0001\u0001\u0001\b\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh", h48.c, la8.class, lt8.class, t39.class, cs8.class});
        }
        if (i2 == 3) {
            return new fc8();
        }
        if (i2 == 4) {
            return new ib8(zzj);
        }
        if (i2 == 5) {
            return zzj;
        }
        if (i2 == 6) {
            return f78.c(fc8.class);
        }
        this.zzi = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final /* synthetic */ void p(qx9 qx9Var) {
        this.zzg = qx9Var;
        this.zzd |= 1;
    }

    public final void q(int i) {
        this.zzh = kq5.b(i);
        this.zzd |= 2;
    }

    public final /* synthetic */ void r(t39 t39Var) {
        this.zzf = t39Var;
        this.zze = 7;
    }
}
