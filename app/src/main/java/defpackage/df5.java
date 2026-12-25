package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class df5 implements u13 {
    public final /* synthetic */ float U;
    public final /* synthetic */ oy4 V;

    public df5(float f, oy4 oy4Var) {
        this.U = f;
        this.V = oy4Var;
    }

    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        ch5 ch5Var = (ch5) obj;
        int iIntValue = ((Number) ch5Var.U).intValue();
        int iIntValue2 = ((Number) ch5Var.V).intValue();
        if (iIntValue > 0 || iIntValue2 > this.U) {
            i07 i07Var = gf5.a;
            this.V.setValue(Boolean.TRUE);
        }
        return mm7.a;
    }
}
