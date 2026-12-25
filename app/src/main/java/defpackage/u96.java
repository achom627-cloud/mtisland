package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u96 extends sp1 implements u13 {
    public final u13 X;
    public final xq1 Y;
    public final int Z;
    public xq1 a0;
    public rp1 b0;

    public u96(u13 u13Var, xq1 xq1Var) {
        super(gi1.W, gr2.U);
        this.X = u13Var;
        this.Y = xq1Var;
        this.Z = ((Number) xq1Var.V(new r05(9), 0)).intValue();
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        try {
            Object objZ = z(rp1Var, obj);
            return objZ == hr1.U ? objZ : mm7.a;
        } catch (Throwable th) {
            this.a0 = new bh2(rp1Var.i(), th);
            throw th;
        }
    }

    @Override // defpackage.u00, defpackage.ir1
    public final ir1 f() {
        rp1 rp1Var = this.b0;
        if (rp1Var instanceof ir1) {
            return (ir1) rp1Var;
        }
        return null;
    }

    @Override // defpackage.sp1, defpackage.rp1
    public final xq1 i() {
        xq1 xq1Var = this.a0;
        return xq1Var == null ? gr2.U : xq1Var;
    }

    @Override // defpackage.u00
    public final StackTraceElement w() {
        return null;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Throwable thA = j66.a(obj);
        if (thA != null) {
            this.a0 = new bh2(i(), thA);
        }
        rp1 rp1Var = this.b0;
        if (rp1Var != null) {
            rp1Var.j(obj);
        }
        return hr1.U;
    }

    public final Object z(rp1 rp1Var, Object obj) {
        xq1 xq1VarI = rp1Var.i();
        u6a.c(xq1VarI);
        xq1 xq1Var = this.a0;
        if (xq1Var != xq1VarI) {
            if (xq1Var instanceof bh2) {
                throw new IllegalStateException(s27.g("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((bh2) xq1Var).V + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) xq1VarI.V(new aw4(10, this), 0)).intValue() != this.Z) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.Y + ",\n\t\tbut emission happened in " + xq1VarI + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.a0 = xq1VarI;
        }
        this.b0 = rp1Var;
        o93 o93Var = w96.a;
        u13 u13Var = this.X;
        u13Var.getClass();
        Object objH = o93Var.h(u13Var, obj, this);
        if (!oz3.d(objH, hr1.U)) {
            this.b0 = null;
        }
        return objH;
    }
}
