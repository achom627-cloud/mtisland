package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ub2 implements dg1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ub2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.dg1
    public final long a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                vb2 vb2Var = (vb2) obj;
                long jA = vb2Var.n0.a();
                if (jA != 16) {
                    return jA;
                }
                g76 g76Var = (g76) d39.b(vb2Var, k76.b);
                if (g76Var != null) {
                    long j = g76Var.a;
                    if (j != 16) {
                        return j;
                    }
                }
                return ((ef1) d39.b(vb2Var, ao1.a)).a;
            case 1:
                vb2 vb2Var2 = (vb2) obj;
                return ((hn4) d39.b(vb2Var2, jn4.a)).a.g;
            case 2:
                vb2 vb2Var3 = (vb2) obj;
                return ((hn4) d39.b(vb2Var3, jn4.a)).a.f;
            default:
                return ((v76) obj).c;
        }
    }
}
