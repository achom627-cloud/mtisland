package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bi8 extends xh8 {
    public final /* synthetic */ int V = 1;
    public final ra8 W;
    public final pe8 X;

    public bi8(mk8 mk8Var, ra8 ra8Var, pe8 pe8Var) {
        super(mk8Var.d);
        this.W = ra8Var;
        this.X = pe8Var;
    }

    @Override // defpackage.xh8
    public final void a() {
        int i = this.V;
        pe8 pe8Var = this.X;
        ra8 ra8Var = this.W;
        switch (i) {
            case 0:
                ra8Var.c(pe8Var, new od8());
                break;
            default:
                ra8Var.c(pe8Var, new od8());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi8(ek8 ek8Var, ra8 ra8Var, pe8 pe8Var) {
        super(ek8Var.e);
        this.W = ra8Var;
        this.X = pe8Var;
    }
}
