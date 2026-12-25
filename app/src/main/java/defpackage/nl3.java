package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nl3 extends ku4 implements oi7, oq5, kl1 {
    public gh2 i0;
    public fg j0;
    public boolean k0;

    public nl3(fg fgVar, gh2 gh2Var) {
        this.i0 = gh2Var;
        this.j0 = fgVar;
    }

    @Override // defpackage.oq5
    public final void O(dq5 dq5Var, eq5 eq5Var, long j) {
        if (eq5Var == eq5.V) {
            List list = dq5Var.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (a1(((lq5) list.get(i)).i)) {
                    int i2 = dq5Var.f;
                    if (i2 == 4) {
                        this.k0 = true;
                        Z0();
                        return;
                    } else {
                        if (i2 == 5) {
                            b1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // defpackage.ku4
    public final void Q0() {
        b1();
    }

    public final void X0() {
        fg fgVar;
        j26 j26Var = new j26();
        i18.g(this, new sd2(28, j26Var));
        nl3 nl3Var = (nl3) j26Var.U;
        if (nl3Var == null || (fgVar = nl3Var.j0) == null) {
            fgVar = this.j0;
        }
        Y0(fgVar);
    }

    public abstract void Y0(iq5 iq5Var);

    public final void Z0() {
        f26 f26Var = new f26();
        f26Var.U = true;
        i18.i(this, new ih2(f26Var));
        if (f26Var.U) {
            X0();
        }
    }

    public abstract boolean a1(int i);

    public final void b1() {
        if (this.k0) {
            this.k0 = false;
            if (this.h0) {
                j26 j26Var = new j26();
                i18.g(this, new hc(8, j26Var));
                nl3 nl3Var = (nl3) j26Var.U;
                if (nl3Var != null) {
                    nl3Var.X0();
                } else {
                    Y0(null);
                }
            }
        }
    }

    @Override // defpackage.oq5
    public final void n0() {
        b1();
    }

    @Override // defpackage.oq5
    public final long u() {
        if (this.i0 == null) {
            return eh7.a;
        }
        dc2 dc2Var = x99.h(this).s0;
        int i = eh7.b;
        return wd1.v(dc2Var.W(10.0f), dc2Var.W(40.0f), dc2Var.W(10.0f), dc2Var.W(40.0f));
    }
}
