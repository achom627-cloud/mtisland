package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xk7 extends gu5 {
    public static final xk7 c = new xk7(yk7.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        return ((vk7) obj).U.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        wk7 wk7Var = (wk7) obj;
        wk7Var.getClass();
        long jB = bl1Var.c(this.b, i).b();
        wk7Var.b(wk7Var.d() + 1);
        long[] jArr = wk7Var.a;
        int i2 = wk7Var.b;
        wk7Var.b = i2 + 1;
        jArr[i2] = jB;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        long[] jArr = ((vk7) obj).U;
        wk7 wk7Var = new wk7();
        wk7Var.a = jArr;
        wk7Var.b = jArr.length;
        wk7Var.b(10);
        return wk7Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new vk7(new long[0]);
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        long[] jArr = ((vk7) obj).U;
        e27Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.k(this.b, i2).n(jArr[i2]);
        }
    }
}
