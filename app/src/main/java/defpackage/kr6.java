package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kr6 extends gu5 {
    public static final kr6 c = new kr6(lr6.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        jr6 jr6Var = (jr6) obj;
        jr6Var.getClass();
        short sO = bl1Var.o(this.b, i);
        jr6Var.b(jr6Var.d() + 1);
        short[] sArr = jr6Var.a;
        int i2 = jr6Var.b;
        jr6Var.b = i2 + 1;
        sArr[i2] = sO;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        jr6 jr6Var = new jr6();
        jr6Var.a = sArr;
        jr6Var.b = sArr.length;
        jr6Var.b(10);
        return jr6Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new short[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        e27Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            short s = sArr[i2];
            fu5 fu5Var = this.b;
            fu5Var.getClass();
            e27Var.g(fu5Var, i2);
            e27Var.t(s);
        }
    }
}
