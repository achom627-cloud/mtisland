package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jd1 implements u13 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ jd1(oy4 oy4Var, int i) {
        this.U = i;
        this.V = oy4Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                oy4Var.setValue((v85) obj);
                break;
            default:
                oy4Var.setValue((String) obj);
                break;
        }
        return mm7Var;
    }
}
