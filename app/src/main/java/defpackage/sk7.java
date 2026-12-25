package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sk7 extends gu5 {
    public static final sk7 c = new sk7(tk7.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        return ((qk7) obj).U.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        rk7 rk7Var = (rk7) obj;
        rk7Var.getClass();
        int iN = bl1Var.c(this.b, i).n();
        rk7Var.b(rk7Var.d() + 1);
        int[] iArr = rk7Var.a;
        int i2 = rk7Var.b;
        rk7Var.b = i2 + 1;
        iArr[i2] = iN;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        int[] iArr = ((qk7) obj).U;
        rk7 rk7Var = new rk7();
        rk7Var.a = iArr;
        rk7Var.b = iArr.length;
        rk7Var.b(10);
        return rk7Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new qk7(new int[0]);
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        int[] iArr = ((qk7) obj).U;
        e27Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.k(this.b, i2).l(iArr[i2]);
        }
    }
}
