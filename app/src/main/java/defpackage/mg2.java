package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mg2 extends gu5 {
    public static final mg2 c = new mg2(ug2.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        kg2 kg2Var = (kg2) obj;
        kg2Var.getClass();
        double dJ = bl1Var.j(this.b, i);
        kg2Var.b(kg2Var.d() + 1);
        double[] dArr = kg2Var.a;
        int i2 = kg2Var.b;
        kg2Var.b = i2 + 1;
        dArr[i2] = dJ;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        kg2 kg2Var = new kg2();
        kg2Var.a = dArr;
        kg2Var.b = dArr.length;
        kg2Var.b(10);
        return kg2Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new double[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        e27Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            double d = dArr[i2];
            fu5 fu5Var = this.b;
            fu5Var.getClass();
            e27Var.g(fu5Var, i2);
            e27Var.f(d);
        }
    }
}
