package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d13 extends gu5 {
    public static final d13 c = new d13(h13.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        b13 b13Var = (b13) obj;
        b13Var.getClass();
        float fG = bl1Var.g(this.b, i);
        b13Var.b(b13Var.d() + 1);
        float[] fArr = b13Var.a;
        int i2 = b13Var.b;
        b13Var.b = i2 + 1;
        fArr[i2] = fG;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        b13 b13Var = new b13();
        b13Var.a = fArr;
        b13Var.b = fArr.length;
        b13Var.b(10);
        return b13Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new float[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        e27Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.i(this.b, i2, fArr[i2]);
        }
    }
}
