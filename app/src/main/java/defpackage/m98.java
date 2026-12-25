package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m98 extends b78 {
    private static final m98 zze;
    private byte zzd = 2;

    static {
        m98 m98Var = new m98();
        zze = m98Var;
        f78.e(m98.class, m98Var);
    }

    public m98() {
        Object[] objArr = x78.X;
    }

    @Override // defpackage.f78
    public final Object h(int i, f78 f78Var) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzd);
        }
        if (i2 == 2) {
            return new y78(zze, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new m98();
        }
        if (i2 == 4) {
            return new u88(zze);
        }
        if (i2 == 5) {
            return zze;
        }
        if (i2 == 6) {
            return f78.c(m98.class);
        }
        this.zzd = f78Var == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
