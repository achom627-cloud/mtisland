package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sp1 extends u00 {
    public final xq1 V;
    public transient rp1 W;

    public sp1(rp1 rp1Var) {
        this(rp1Var, rp1Var != null ? rp1Var.i() : null);
    }

    @Override // defpackage.rp1
    public xq1 i() {
        xq1 xq1Var = this.V;
        xq1Var.getClass();
        return xq1Var;
    }

    @Override // defpackage.u00
    public void y() {
        rp1 rp1Var = this.W;
        if (rp1Var != null && rp1Var != this) {
            vq1 vq1VarQ = i().Q(sv4.W);
            vq1VarQ.getClass();
            ue2 ue2Var = (ue2) rp1Var;
            ue2Var.m();
            wl0 wl0VarO = ue2Var.o();
            if (wl0VarO != null) {
                wl0VarO.q();
            }
        }
        this.W = gi1.V;
    }

    public sp1(rp1 rp1Var, xq1 xq1Var) {
        super(rp1Var);
        this.V = xq1Var;
    }
}
