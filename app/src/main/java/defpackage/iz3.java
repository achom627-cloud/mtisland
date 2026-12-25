package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iz3 extends ku4 implements m64 {
    public final /* synthetic */ int i0;

    public int I(ah4 ah4Var, nn4 nn4Var, int i) {
        switch (this.i0) {
            case 0:
                break;
        }
        return nn4Var.e0(i);
    }

    @Override // defpackage.m64
    public int X(ah4 ah4Var, nn4 nn4Var, int i) {
        switch (this.i0) {
            case 0:
                break;
        }
        return nn4Var.X(i);
    }

    public abstract long X0(nn4 nn4Var, long j);

    public abstract boolean Y0();

    @Override // defpackage.m64
    public un4 e(vn4 vn4Var, nn4 nn4Var, long j) {
        long jX0 = X0(nn4Var, j);
        if (Y0()) {
            jX0 = jn1.e(j, jX0);
        }
        tl5 tl5VarE = nn4Var.e(jX0);
        return vn4Var.p0(tl5VarE.U, tl5VarE.V, lr2.U, new d0(tl5VarE, 7));
    }

    @Override // defpackage.m64
    public int g(ah4 ah4Var, nn4 nn4Var, int i) {
        switch (this.i0) {
            case 0:
                break;
        }
        return nn4Var.c0(i);
    }

    public int r(ah4 ah4Var, nn4 nn4Var, int i) {
        switch (this.i0) {
            case 0:
                break;
        }
        return nn4Var.g(i);
    }
}
