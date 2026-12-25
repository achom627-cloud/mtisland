package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rh1 implements xq1, Serializable {
    public final xq1 U;
    public final vq1 V;

    public rh1(vq1 vq1Var, xq1 xq1Var) {
        xq1Var.getClass();
        vq1Var.getClass();
        this.U = xq1Var;
        this.V = vq1Var;
    }

    @Override // defpackage.xq1
    public final xq1 F(xq1 xq1Var) {
        xq1Var.getClass();
        return xq1Var == gr2.U ? this : (xq1) xq1Var.V(new xj1(7, (byte) 0), this);
    }

    @Override // defpackage.xq1
    public final vq1 Q(wq1 wq1Var) {
        wq1Var.getClass();
        while (true) {
            vq1 vq1VarQ = this.V.Q(wq1Var);
            if (vq1VarQ != null) {
                return vq1VarQ;
            }
            xq1 xq1Var = this.U;
            if (!(xq1Var instanceof rh1)) {
                return xq1Var.Q(wq1Var);
            }
            this = (rh1) xq1Var;
        }
    }

    @Override // defpackage.xq1
    public final Object V(n93 n93Var, Object obj) {
        return n93Var.k(this.U.V(n93Var, obj), this.V);
    }

    @Override // defpackage.xq1
    public final xq1 d0(wq1 wq1Var) {
        wq1Var.getClass();
        vq1 vq1Var = this.V;
        vq1 vq1VarQ = vq1Var.Q(wq1Var);
        xq1 xq1Var = this.U;
        if (vq1VarQ != null) {
            return xq1Var;
        }
        xq1 xq1VarD0 = xq1Var.d0(wq1Var);
        if (xq1VarD0 == xq1Var) {
            return this;
        }
        return xq1VarD0 == gr2.U ? vq1Var : new rh1(vq1Var, xq1VarD0);
    }

    public final boolean equals(Object obj) {
        boolean zD;
        if (this == obj) {
            return true;
        }
        if (obj instanceof rh1) {
            rh1 rh1Var = (rh1) obj;
            int i = 2;
            rh1 rh1Var2 = rh1Var;
            int i2 = 2;
            while (true) {
                xq1 xq1Var = rh1Var2.U;
                rh1Var2 = xq1Var instanceof rh1 ? (rh1) xq1Var : null;
                if (rh1Var2 == null) {
                    break;
                }
                i2++;
            }
            rh1 rh1Var3 = this;
            while (true) {
                xq1 xq1Var2 = rh1Var3.U;
                rh1Var3 = xq1Var2 instanceof rh1 ? (rh1) xq1Var2 : null;
                if (rh1Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    vq1 vq1Var = this.V;
                    if (!oz3.d(rh1Var.Q(vq1Var.getKey()), vq1Var)) {
                        zD = false;
                        break;
                    }
                    xq1 xq1Var3 = this.U;
                    if (!(xq1Var3 instanceof rh1)) {
                        xq1Var3.getClass();
                        vq1 vq1Var2 = (vq1) xq1Var3;
                        zD = oz3.d(rh1Var.Q(vq1Var2.getKey()), vq1Var2);
                        break;
                    }
                    this = (rh1) xq1Var3;
                }
                if (zD) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.V.hashCode() + this.U.hashCode();
    }

    public final String toString() {
        return "[" + ((String) V(new z4(26), "")) + ']';
    }
}
