package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zq1 extends f0 implements vq1 {
    public static final yq1 V = new yq1(sv4.W, new ta1(15));

    public zq1() {
        super(sv4.W);
    }

    @Override // defpackage.f0, defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        vq1 vq1Var;
        wq1Var.getClass();
        if (wq1Var instanceof yq1) {
            yq1 yq1Var = (yq1) wq1Var;
            wq1 wq1Var2 = this.U;
            if ((wq1Var2 == yq1Var || yq1Var.V == wq1Var2) && (vq1Var = (vq1) yq1Var.U.n(this)) != null) {
                return vq1Var;
            }
        } else if (sv4.W == wq1Var) {
            return this;
        }
        return null;
    }

    public abstract void T(xq1 xq1Var, Runnable runnable);

    @Override // defpackage.f0, defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        wq1Var.getClass();
        if (wq1Var instanceof yq1) {
            yq1 yq1Var = (yq1) wq1Var;
            wq1 wq1Var2 = this.U;
            if ((wq1Var2 != yq1Var && yq1Var.V != wq1Var2) || ((vq1) yq1Var.U.n(this)) == null) {
                return this;
            }
        } else if (sv4.W != wq1Var) {
            return this;
        }
        return gr2.U;
    }

    public void o0(xq1 xq1Var, Runnable runnable) {
        s69.d(this, xq1Var, runnable);
    }

    public boolean t0(xq1 xq1Var) {
        return !(this instanceof am7);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + o82.c(this);
    }

    public zq1 u0(int i) {
        gaa.a(i);
        return new uc4(this, i);
    }
}
