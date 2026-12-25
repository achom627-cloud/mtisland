package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class di4 extends ku4 implements m64 {
    public int i0;
    public int j0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        long jA;
        nn4Var.getClass();
        long jD = jn1.d(j, m6a.a(this.i0, this.j0));
        if (in1.g(j) == Integer.MAX_VALUE && in1.h(j) != Integer.MAX_VALUE) {
            int i = (int) (jD >> 32);
            int i2 = (this.j0 * i) / this.i0;
            jA = jn1.a(i, i, i2, i2);
        } else if (in1.h(j) != Integer.MAX_VALUE || in1.g(j) == Integer.MAX_VALUE) {
            int i3 = (int) (jD >> 32);
            int i4 = (int) (jD & 4294967295L);
            jA = jn1.a(i3, i3, i4, i4);
        } else {
            int i5 = (int) (jD & 4294967295L);
            int i6 = (this.i0 * i5) / this.j0;
            jA = jn1.a(i6, i6, i5, i5);
        }
        tl5 tl5VarE = nn4Var.e(jA);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new ll(tl5VarE, 3));
    }
}
