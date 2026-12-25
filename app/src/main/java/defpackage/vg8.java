package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vg8 extends b78 {
    private static final vg8 zzk;
    private int zzd;
    private Object zzf;
    private int zzg;
    private qx9 zzi;
    private int zze = 0;
    private byte zzj = 2;
    private boolean zzh = true;

    static {
        vg8 vg8Var = new vg8();
        zzk = vg8Var;
        f78.e(vg8.class, vg8Var);
    }

    public static dg8 n() {
        return (dg8) zzk.l();
    }

    public static vg8 o() {
        return zzk;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzj);
        }
        if (i2 == 2) {
            return new y78(zzk, "\u0004\u0007\u0001\u0001\u0002\t\u0007\u0000\u0000\u0000\u0002᠌\u0001\u0004ဇ\u0003\u0005ဉ\u0004\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h48.c, "zzh", "zzi", r78.class, ps8.class, xt8.class, wr8.class});
        }
        if (i2 == 3) {
            return new vg8();
        }
        if (i2 == 4) {
            return new dg8(zzk);
        }
        if (i2 == 5) {
            return zzk;
        }
        if (i2 == 6) {
            return f78.c(vg8.class);
        }
        this.zzj = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final void p(int i) {
        this.zzg = kq5.b(i);
        this.zzd |= 2;
    }

    public final /* synthetic */ void q() {
        this.zzd |= 8;
        this.zzh = true;
    }

    public final /* synthetic */ void r(qx9 qx9Var) {
        this.zzi = qx9Var;
        this.zzd |= 16;
    }

    public final /* synthetic */ void s(r78 r78Var) {
        this.zzf = r78Var;
        this.zze = 6;
    }

    public final /* synthetic */ void t(xt8 xt8Var) {
        this.zzf = xt8Var;
        this.zze = 8;
    }
}
