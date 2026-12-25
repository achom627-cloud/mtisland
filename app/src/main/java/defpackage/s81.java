package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s81 implements z93 {
    public final xq1 U;
    public final int V;
    public final f90 W;

    public s81(xq1 xq1Var, int i, f90 f90Var) {
        this.U = xq1Var;
        this.V = i;
        this.W = f90Var;
    }

    @Override // defpackage.t13
    public Object a(u13 u13Var, rp1 rp1Var) {
        Object objD = l69.d(new q(u13Var, this, null, 26), rp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // defpackage.z93
    public final t13 c(xq1 xq1Var, int i, f90 f90Var) {
        xq1 xq1Var2 = this.U;
        xq1 xq1VarF = xq1Var.F(xq1Var2);
        f90 f90Var2 = f90.U;
        f90 f90Var3 = this.W;
        int i2 = this.V;
        if (f90Var == f90Var2) {
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i == -2) {
                        i = i2;
                    } else {
                        i += i2;
                        if (i < 0) {
                            i = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            f90Var = f90Var3;
        }
        return (oz3.d(xq1VarF, xq1Var2) && i == i2 && f90Var == f90Var3) ? this : g(xq1VarF, i, f90Var);
    }

    public String e() {
        return null;
    }

    public abstract Object f(cv5 cv5Var, rp1 rp1Var);

    public abstract s81 g(xq1 xq1Var, int i, f90 f90Var);

    public t13 h() {
        return null;
    }

    public q81 i(gr1 gr1Var) {
        int i = this.V;
        if (i == -3) {
            i = -2;
        }
        n93 ou0Var = new ou0(this, (rp1) null, 8);
        cv5 cv5Var = new cv5(g69.e(gr1Var, this.U), d58.a(i, this.W, null, 4));
        cv5Var.A0(jr1.W, cv5Var, ou0Var);
        return cv5Var;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strE = e();
        if (strE != null) {
            arrayList.add(strE);
        }
        gr2 gr2Var = gr2.U;
        xq1 xq1Var = this.U;
        if (xq1Var != gr2Var) {
            arrayList.add("context=" + xq1Var);
        }
        int i = this.V;
        if (i != -3) {
            arrayList.add("capacity=" + i);
        }
        f90 f90Var = f90.U;
        f90 f90Var2 = this.W;
        if (f90Var2 != f90Var) {
            arrayList.add("onBufferOverflow=" + f90Var2);
        }
        return getClass().getSimpleName() + '[' + df1.O(arrayList, ", ", null, null, null, 62) + ']';
    }
}
