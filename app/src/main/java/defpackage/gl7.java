package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl7 extends gu5 {
    public static final gl7 c = new gl7(hl7.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        return ((el7) obj).U.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        fl7 fl7Var = (fl7) obj;
        fl7Var.getClass();
        short sW = bl1Var.c(this.b, i).w();
        fl7Var.b(fl7Var.d() + 1);
        short[] sArr = fl7Var.a;
        int i2 = fl7Var.b;
        fl7Var.b = i2 + 1;
        sArr[i2] = sW;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        short[] sArr = ((el7) obj).U;
        fl7 fl7Var = new fl7();
        fl7Var.a = sArr;
        fl7Var.b = sArr.length;
        fl7Var.b(10);
        return fl7Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new el7(new short[0]);
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        short[] sArr = ((el7) obj).U;
        e27Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.k(this.b, i2).t(sArr[i2]);
        }
    }
}
