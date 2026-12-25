package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class to0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ bp0 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ to0(bp0 bp0Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = bp0Var;
        this.W = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.W;
        bp0 bp0Var = this.V;
        switch (i) {
            case 0:
                xq7.I(bp0Var, new r3(bp0Var, null, 13));
                paa.d(oy4Var, 12);
                break;
            default:
                xq7.I(bp0Var, new c6(bp0Var, false, null, 3));
                paa.d(oy4Var, 14);
                break;
        }
        return mm7Var;
    }
}
