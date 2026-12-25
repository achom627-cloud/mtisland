package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d08 extends ku4 implements m64 {
    public me2 i0;
    public boolean j0;
    public n93 k0;

    @Override // defpackage.m64
    public final un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        me2 me2Var = this.i0;
        me2 me2Var2 = me2.U;
        int iJ = me2Var != me2Var2 ? 0 : in1.j(j);
        me2 me2Var3 = this.i0;
        me2 me2Var4 = me2.V;
        tl5 tl5VarE = nn4Var.e(jn1.a(iJ, (this.i0 == me2Var2 || !this.j0) ? in1.h(j) : Integer.MAX_VALUE, me2Var3 == me2Var4 ? in1.i(j) : 0, (this.i0 == me2Var4 || !this.j0) ? in1.g(j) : Integer.MAX_VALUE));
        int iC = xu9.c(tl5VarE.U, in1.j(j), in1.h(j));
        int iC2 = xu9.c(tl5VarE.V, in1.i(j), in1.g(j));
        return vn4Var.p0(iC, iC2, lr2.U, new f60(this, iC, tl5VarE, iC2, vn4Var));
    }
}
