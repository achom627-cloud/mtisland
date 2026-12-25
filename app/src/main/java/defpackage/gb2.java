package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gb2 implements xq1 {
    public final xq1 U;

    public gb2(xq1 xq1Var) {
        this.U = xq1Var;
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        xq1 xq1VarF = this.U.F(xq1Var);
        int i = vq7.b;
        sv4 sv4Var = sv4.W;
        vq1 vq1VarQ = Q(sv4Var);
        zq1 zq1Var = vq1VarQ instanceof zq1 ? (zq1) vq1VarQ : null;
        vq1 vq1VarQ2 = xq1VarF.Q(sv4Var);
        zq1 zq1Var2 = vq1VarQ2 instanceof zq1 ? (zq1) vq1VarQ2 : null;
        if ((zq1Var instanceof hb2) && zq1Var != zq1Var2) {
            ((hb2) zq1Var).X = 0;
        }
        return new gb2(xq1VarF);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        return this.U.Q(wq1Var);
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return this.U.V(n93Var, obj);
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        xq1 xq1VarD0 = this.U.d0(wq1Var);
        int i = vq7.b;
        sv4 sv4Var = sv4.W;
        vq1 vq1VarQ = Q(sv4Var);
        zq1 zq1Var = vq1VarQ instanceof zq1 ? (zq1) vq1VarQ : null;
        vq1 vq1VarQ2 = xq1VarD0.Q(sv4Var);
        zq1 zq1Var2 = vq1VarQ2 instanceof zq1 ? (zq1) vq1VarQ2 : null;
        if ((zq1Var instanceof hb2) && zq1Var != zq1Var2) {
            ((hb2) zq1Var).X = 0;
        }
        return new gb2(xq1VarD0);
    }

    public final boolean equals(Object obj) {
        return oz3.d(this.U, obj);
    }

    public final int hashCode() {
        return this.U.hashCode();
    }

    public final String toString() {
        return "ForwardingCoroutineContext(delegate=" + this.U + ")";
    }
}
