package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xs4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ m85 V;
    public final /* synthetic */ boolean W;

    public /* synthetic */ xs4(boolean z, m85 m85Var) {
        this.U = 3;
        this.W = z;
        this.V = m85Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                rt0 rt0Var = new rt0();
                m85 m85Var = this.V;
                xq7.I(m85Var, new h85(m85Var, this.W, rt0Var, null, 0));
                break;
            case 1:
                rt0 rt0Var2 = new rt0();
                m85 m85Var2 = this.V;
                xq7.I(m85Var2, new h85(m85Var2, this.W, rt0Var2, null, 1));
                break;
            case 2:
                rt0 rt0Var3 = new rt0();
                m85 m85Var3 = this.V;
                xq7.I(m85Var3, new h85(m85Var3, this.W, rt0Var3, null, 2));
                break;
            default:
                boolean z = this.W;
                m85 m85Var4 = this.V;
                if (!z) {
                    m85Var4.e(new jl7("choose_notification_application"));
                } else {
                    m85Var4.e(new jl7("unlock_pro/"));
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xs4(m85 m85Var, boolean z, int i) {
        this.U = i;
        this.V = m85Var;
        this.W = z;
    }
}
