package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v23 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j26 V;

    public /* synthetic */ v23(int i, j26 j26Var) {
        this.U = i;
        this.V = j26Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j26 j26Var = this.V;
        switch (i) {
            case 0:
                j26Var.U = obj;
                throw new e(this);
            case 1:
                if (j26Var.U == xc9.a) {
                    j26Var.U = obj;
                    return mm7Var;
                }
                ev2.o("Flow has more than one element");
                return null;
            default:
                ah2 ah2Var = (ah2) obj;
                if (ah2Var instanceof xg2) {
                    j26Var.U = ((xg2) ah2Var).a;
                }
                return mm7Var;
        }
    }
}
