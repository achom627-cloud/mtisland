package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b70 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bv5 V;

    public /* synthetic */ b70(bv5 bv5Var, int i) {
        this.U = i;
        this.V = bv5Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        bv5 bv5Var = this.V;
        switch (i) {
            case 0:
                bv5Var.setValue((uz4) obj);
                break;
            case 1:
                bv5Var.setValue(obj);
                break;
            default:
                bv5Var.setValue(obj);
                break;
        }
        return mm7Var;
    }
}
