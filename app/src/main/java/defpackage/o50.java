package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o50 extends gu5 {
    public static final o50 c = new o50(p50.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        m50 m50Var = (m50) obj;
        m50Var.getClass();
        boolean zR = bl1Var.r(this.b, i);
        m50Var.b(m50Var.d() + 1);
        boolean[] zArr = m50Var.a;
        int i2 = m50Var.b;
        m50Var.b = i2 + 1;
        zArr[i2] = zR;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        m50 m50Var = new m50();
        m50Var.a = zArr;
        m50Var.b = zArr.length;
        m50Var.b(10);
        return m50Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new boolean[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        e27Var.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.c(this.b, i2, zArr[i2]);
        }
    }
}
