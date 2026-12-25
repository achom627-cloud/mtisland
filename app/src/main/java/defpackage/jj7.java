package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jj7 implements p34 {
    public final p34 a;
    public final p34 b;
    public final p34 c;
    public final tl6 d;

    public jj7(p34 p34Var, p34 p34Var2, p34 p34Var3) {
        tl6 tl6Var;
        this.a = p34Var;
        this.b = p34Var2;
        this.c = p34Var3;
        rl6[] rl6VarArr = new rl6[0];
        y97 y97Var = new y97(7, this);
        if (r27.G("kotlin.Triple")) {
            ev2.o("Blank serial names are prohibited");
            tl6Var = null;
        } else {
            qb1 qb1Var = new qb1("kotlin.Triple");
            y97Var.n(qb1Var);
            tl6Var = new tl6("kotlin.Triple", c37.b, qb1Var.b.size(), bt.I(rl6VarArr), qb1Var);
        }
        this.d = tl6Var;
    }

    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        tl6 tl6Var = this.d;
        bl1 bl1VarA = v82Var.A(tl6Var);
        Object obj = tu9.U;
        Object objU = obj;
        Object objU2 = objU;
        Object objU3 = objU2;
        while (true) {
            int i = bl1VarA.i(tl6Var);
            if (i == -1) {
                bl1VarA.p(tl6Var);
                if (objU == obj) {
                    throw new xl6("Element 'first' is missing");
                }
                if (objU2 == obj) {
                    throw new xl6("Element 'second' is missing");
                }
                if (objU3 != obj) {
                    return new ij7(objU, objU2, objU3);
                }
                throw new xl6("Element 'third' is missing");
            }
            if (i == 0) {
                objU = bl1VarA.u(tl6Var, 0, this.a, null);
            } else if (i == 1) {
                objU2 = bl1VarA.u(tl6Var, 1, this.b, null);
            } else {
                if (i != 2) {
                    throw new xl6(kq5.n("Unexpected index ", i));
                }
                objU3 = bl1VarA.u(tl6Var, 2, this.c, null);
            }
        }
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return this.d;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        ij7 ij7Var = (ij7) obj;
        ij7Var.getClass();
        tl6 tl6Var = this.d;
        e27 e27VarA = e27Var.a(tl6Var);
        e27VarA.r(tl6Var, 0, this.a, ij7Var.U);
        e27VarA.r(tl6Var, 1, this.b, ij7Var.V);
        e27VarA.r(tl6Var, 2, this.c, ij7Var.W);
        e27VarA.w(tl6Var);
    }
}
