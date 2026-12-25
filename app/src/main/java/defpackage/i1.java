package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {
    public j1[] U;
    public int V;
    public int W;
    public r37 X;

    public final j1 e() {
        j1 j1VarF;
        r37 r37Var;
        synchronized (this) {
            try {
                j1[] j1VarArrG = this.U;
                if (j1VarArrG == null) {
                    j1VarArrG = g();
                    this.U = j1VarArrG;
                } else if (this.V >= j1VarArrG.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(j1VarArrG, j1VarArrG.length * 2);
                    this.U = (j1[]) objArrCopyOf;
                    j1VarArrG = (j1[]) objArrCopyOf;
                }
                int i = this.W;
                do {
                    j1VarF = j1VarArrG[i];
                    if (j1VarF == null) {
                        j1VarF = f();
                        j1VarArrG[i] = j1VarF;
                    }
                    i++;
                    if (i >= j1VarArrG.length) {
                        i = 0;
                    }
                } while (!j1VarF.a(this));
                this.W = i;
                this.V++;
                r37Var = this.X;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (r37Var != null) {
            r37Var.y(1);
        }
        return j1VarF;
    }

    public abstract j1 f();

    public abstract j1[] g();

    public final void h(j1 j1Var) {
        r37 r37Var;
        int i;
        rp1[] rp1VarArrB;
        synchronized (this) {
            try {
                int i2 = this.V - 1;
                this.V = i2;
                r37Var = this.X;
                if (i2 == 0) {
                    this.W = 0;
                }
                j1Var.getClass();
                rp1VarArrB = j1Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (rp1 rp1Var : rp1VarArrB) {
            if (rp1Var != null) {
                rp1Var.j(mm7.a);
            }
        }
        if (r37Var != null) {
            r37Var.y(-1);
        }
    }

    public final r37 i() {
        r37 r37Var;
        synchronized (this) {
            r37Var = this.X;
            if (r37Var == null) {
                int i = this.V;
                r37Var = new r37(1, Integer.MAX_VALUE, f90.V);
                r37Var.r(Integer.valueOf(i));
                this.X = r37Var;
            }
        }
        return r37Var;
    }
}
