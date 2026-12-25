package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nw4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bx4 V;

    public /* synthetic */ nw4(bx4 bx4Var, int i) {
        this.U = i;
        this.V = bx4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        bx4 bx4Var = this.V;
        switch (i) {
            case 0:
                xq7.I(bx4Var, new ww4(bx4Var, ((Boolean) obj).booleanValue(), null, 1));
                break;
            case 1:
                xq7.I(bx4Var, new ww4(bx4Var, ((Boolean) obj).booleanValue(), null, 0));
                break;
            case 2:
                xq7.I(bx4Var, new ww4(bx4Var, ((Boolean) obj).booleanValue(), null, 3));
                break;
            case 3:
                ls6 ls6Var = (ls6) obj;
                ls6Var.getClass();
                xq7.I(bx4Var, new hn3(bx4Var, ls6Var, null, 12));
                break;
            case 4:
                ks6 ks6Var = (ks6) obj;
                ks6Var.getClass();
                xq7.I(bx4Var, new hn3(bx4Var, ks6Var, null, 13));
                break;
            case 5:
                xq7.I(bx4Var, new ww4(bx4Var, ((Boolean) obj).booleanValue(), null, 2));
                break;
            default:
                xq7.I(bx4Var, new e10(bx4Var, ((Integer) obj).intValue(), (rp1) null, 10));
                break;
        }
        return mm7Var;
    }
}
