package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r11 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ n6 V;

    public /* synthetic */ r11(n6 n6Var, int i) {
        this.U = i;
        this.V = n6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        n6 n6Var = this.V;
        switch (i) {
            case 0:
                n6Var.v(((Integer) obj).intValue());
                break;
            case 1:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(622797066, true, new g8(14, n6Var)), 3);
                break;
            case 2:
                n6Var.w(((Boolean) obj).booleanValue());
                break;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n6Var.getClass();
                xq7.I(n6Var, new m6(n6Var, zBooleanValue, null, 1));
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                n6Var.getClass();
                xq7.I(n6Var, new m6(n6Var, zBooleanValue2, null, 0));
                break;
        }
        return mm7Var;
    }
}
