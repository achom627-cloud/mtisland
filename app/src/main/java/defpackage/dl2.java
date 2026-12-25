package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dl2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ sl2 V;

    public /* synthetic */ dl2(sl2 sl2Var, int i) {
        this.U = i;
        this.V = sl2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        sl2 sl2Var = this.V;
        switch (i) {
            case 0:
                xq7.I(sl2Var, new pl2(sl2Var, null, 1));
                break;
            case 1:
                xq7.I(sl2Var, new ml2(sl2Var, null, 0));
                break;
            case 2:
                xq7.I(sl2Var, new pl2(sl2Var, null, 0));
                break;
            case 3:
                xq7.I(sl2Var, new ml2(sl2Var, null, 2));
                break;
            case 4:
                xq7.I(sl2Var, new ml2(sl2Var, null, 2));
                break;
            case 5:
                xq7.I(sl2Var, new ml2(sl2Var, null, 1));
                break;
            case 6:
                xq7.I(sl2Var, new pl2(sl2Var, null, 2));
                break;
            default:
                sl2Var.l.k(null);
                break;
        }
        return mm7Var;
    }
}
