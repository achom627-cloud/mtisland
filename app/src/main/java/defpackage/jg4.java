package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jg4 extends gu5 {
    public static final jg4 c = new jg4(ug4.a);

    @Override // defpackage.z
    public final int h(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.we1, defpackage.z
    public final void j(bl1 bl1Var, int i, Object obj) {
        hg4 hg4Var = (hg4) obj;
        hg4Var.getClass();
        long jZ = bl1Var.z(this.b, i);
        hg4Var.b(hg4Var.d() + 1);
        long[] jArr = hg4Var.a;
        int i2 = hg4Var.b;
        hg4Var.b = i2 + 1;
        jArr[i2] = jZ;
    }

    @Override // defpackage.z
    public final Object k(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        hg4 hg4Var = new hg4();
        hg4Var.a = jArr;
        hg4Var.b = jArr.length;
        hg4Var.b(10);
        return hg4Var;
    }

    @Override // defpackage.gu5
    public final Object n() {
        return new long[0];
    }

    @Override // defpackage.gu5
    public final void o(e27 e27Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        e27Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            e27Var.o(this.b, i2, jArr[i2]);
        }
    }
}
