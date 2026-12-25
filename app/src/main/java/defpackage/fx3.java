package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fx3 extends gu5 {
    public static final fx3 c = new fx3(rx3.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        dx3 dx3Var = (dx3) obj;
        dx3Var.getClass();
        int iV = bl1Var.v(this.b, i);
        dx3Var.b(dx3Var.d() + 1);
        int[] iArr = dx3Var.a;
        int i2 = dx3Var.b;
        dx3Var.b = i2 + 1;
        iArr[i2] = iV;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        dx3 dx3Var = new dx3();
        dx3Var.a = iArr;
        dx3Var.b = iArr.length;
        dx3Var.b(10);
        return dx3Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new int[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        e27Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.m(i2, iArr[i2], this.b);
        }
    }
}
