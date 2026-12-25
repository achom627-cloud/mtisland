package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class md0 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;
    public final /* synthetic */ ui4 W;
    public final /* synthetic */ oy4 X;

    public /* synthetic */ md0(x83 x83Var, ui4 ui4Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = x83Var;
        this.W = ui4Var;
        this.X = oy4Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.X;
        switch (i) {
            case 0:
                lu4 lu4Var = (lu4) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                lu4Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ra3Var.f(lu4Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else {
                    q48.b((ji4) oy4Var.getValue(), this.V, g0a.b(lu4Var, 0.8f, 0.8f), this.W, ra3Var, 1073741824);
                }
                break;
            default:
                lu4 lu4Var2 = (lu4) obj;
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                lu4Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ra3Var2.f(lu4Var2) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    q48.b((ji4) oy4Var.getValue(), this.V, lu4Var2, this.W, ra3Var2, ((iIntValue2 << 6) & 896) | 1073741824);
                }
                break;
        }
        return mm7Var;
    }
}
