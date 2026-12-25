package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mo2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zo2 V;

    public /* synthetic */ mo2(zo2 zo2Var, int i) {
        this.U = i;
        this.V = zo2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        zo2 zo2Var = this.V;
        switch (i) {
            case 0:
                xq7.I(zo2Var, new wo2(zo2Var, (rp1) null, 2));
                break;
            case 1:
                zo2Var.f();
                break;
            default:
                xq7.I(zo2Var, new wo2(zo2Var, (rp1) null, 1));
                break;
        }
        return mm7Var;
    }
}
