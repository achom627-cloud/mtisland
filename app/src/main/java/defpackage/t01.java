package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t01 extends ku4 implements oq5 {
    public x83 i0;

    @Override // defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        dq5Var.getClass();
        if (eq5Var != eq5.V) {
            return;
        }
        float fC = x99.h(this).s0.C(0.0f);
        for (lq5 lq5Var : dq5Var.a) {
            if (ag9.c(lq5Var)) {
                rs1 rs1Var = (rs1) this.i0.c();
                if (pt0.e(rs1Var) && ay0.f(rs1Var, lq5Var.c, ay0.b(rs1Var)) <= fC) {
                    lq5Var.a();
                }
            }
        }
    }

    @Override // defpackage.oq5
    public final boolean e0() {
        return true;
    }

    @Override // defpackage.oq5
    public final void n0() {
    }
}
