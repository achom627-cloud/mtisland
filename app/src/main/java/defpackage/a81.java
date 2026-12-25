package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a81 implements o93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;

    public /* synthetic */ a81(qz6 qz6Var, int i) {
        this.U = i;
        this.V = qz6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ra3Var.U();
                } else {
                    m7a m7aVar = m7a.h0;
                    long j = ((ef1) qz6Var.getValue()).a;
                    lu4 lu4VarM = ze9.m(iu4.b, 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    int i2 = st6.a;
                    m7aVar.n(nt6.n(nt6.e(lu4VarM, 48.0f), 2.0f), 0.0f, j, ra3Var, 3072);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((q74) obj).getClass();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ra3Var2.U();
                } else {
                    f7a.c(0, ra3Var2, ((Boolean) qz6Var.getValue()).booleanValue());
                }
                break;
        }
        return mm7Var;
    }
}
