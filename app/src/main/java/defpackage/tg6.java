package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tg6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ wg6 V;

    public /* synthetic */ tg6(wg6 wg6Var, int i) {
        this.U = i;
        this.V = wg6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        wg6 wg6Var = this.V;
        switch (i) {
            case 0:
                xq7.I(wg6Var, new bb1(wg6Var, "", null, 26));
                xq7.I(wg6Var, new o5(wg6Var, false, null, 14));
                break;
            default:
                xq7.I(wg6Var, new o5(wg6Var, true, null, 14));
                break;
        }
        return mm7Var;
    }
}
