package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f75 implements o93 {
    public final /* synthetic */ a75 U;
    public final /* synthetic */ b75 V;

    public f75(a75 a75Var, b75 b75Var) {
        this.U = a75Var;
        this.V = b75Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        ra3 ra3Var = (ra3) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((g96) obj).getClass();
        if (ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
            f9a.b(this.U.a, ze9.n((hd7) ra3Var.j(nc7.a), this.V.i), ef1.j, 8.0f, false, 0, false, false, ra3Var, 28032, 224);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
