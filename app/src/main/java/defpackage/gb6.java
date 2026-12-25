package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gb6 implements n93 {
    public static final gb6 V = new gb6(0);
    public static final gb6 W = new gb6(1);
    public final /* synthetic */ int U;

    public /* synthetic */ gb6(int i) {
        this.U = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        String str;
        j93 j93Var;
        switch (this.U) {
            case 0:
                long j = ((ef1) obj2).a;
                return j == 16 ? Boolean.FALSE : Integer.valueOf(hw4.j(j));
            default:
                l1 l1Var = (l1) obj;
                l1 l1Var2 = (l1) obj2;
                if (l1Var == null || (str = l1Var.a) == null) {
                    str = l1Var2.a;
                }
                if (l1Var == null || (j93Var = l1Var.b) == null) {
                    j93Var = l1Var2.b;
                }
                return new l1(str, j93Var);
        }
    }
}
