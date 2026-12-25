package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ap2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ln2 V;

    public /* synthetic */ ap2(ln2 ln2Var, int i) {
        this.U = i;
        this.V = ln2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ln2 ln2Var = this.V;
        switch (i) {
            case 0:
                xq7.I(ln2Var, new kn2(ln2Var, (rp1) null, 2));
                break;
            case 1:
                xq7.I(ln2Var, new i7(ln2Var, (rp1) null, 10));
                break;
            case 2:
                xq7.I(ln2Var, new kn2(ln2Var, (rp1) null, 1));
                break;
            default:
                xq7.I(ln2Var, new kn2(ln2Var, (rp1) null, 1));
                break;
        }
        return mm7Var;
    }
}
