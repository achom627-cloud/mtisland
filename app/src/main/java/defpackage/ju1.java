package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ju1 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;

    public /* synthetic */ ju1(int i, long j, long j2) {
        this.U = 2;
        this.V = j;
        this.W = j2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hu6 hu6Var = hu6.a;
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = hi0.e(ra3Var);
                    }
                    hu6Var.a((nx4) objO, null, hu6.g(this.V, 0L, 0L, 0L, ra3Var, 1022), false, this.W, ra3Var, 196614, 10);
                }
                break;
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hu6 hu6Var2 = hu6.a;
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = hi0.e(ra3Var2);
                    }
                    hu6Var2.a((nx4) objO2, null, hu6.g(this.V, 0L, 0L, 0L, ra3Var2, 1022), false, this.W, ra3Var2, 196614, 10);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                vu9.c(this.V, this.W, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ju1(long j, long j2, int i, byte b) {
        this.U = i;
        this.V = j;
        this.W = j2;
    }
}
