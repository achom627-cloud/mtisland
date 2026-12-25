package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eu1 implements p93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ij1 V;
    public final /* synthetic */ int W;

    public /* synthetic */ eu1(int i, int i2, ij1 ij1Var) {
        this.U = i2;
        this.V = ij1Var;
        this.W = i;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.W;
        ij1 ij1Var = this.V;
        lk lkVar = (lk) obj;
        ra3 ra3Var = (ra3) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        switch (i) {
            case 0:
                lkVar.getClass();
                int i3 = (iIntValue & 6) == 0 ? ((iIntValue & 8) == 0 ? ra3Var.f(lkVar) : ra3Var.h(lkVar) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i3 |= (iIntValue & 64) == 0 ? ra3Var.f(obj2) : ra3Var.h(obj2) ? 32 : 16;
                }
                if (!ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
                    ra3Var.U();
                } else {
                    ij1Var.s(lkVar, obj2, ra3Var, Integer.valueOf((i3 & 14) | ((i2 & 8) << 3) | (i3 & 112)));
                }
                break;
            default:
                lkVar.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ra3Var.f(obj2) : ra3Var.h(obj2) ? 32 : 16;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 145) != 144)) {
                    ra3Var.U();
                } else {
                    ij1Var.h(obj2, ra3Var, Integer.valueOf((i2 & 8) | ((iIntValue >> 3) & 14)));
                }
                break;
        }
        return mm7Var;
    }
}
