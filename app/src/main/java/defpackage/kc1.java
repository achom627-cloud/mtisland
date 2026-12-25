package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kc1 extends cc1 {
    public final /* synthetic */ int V;
    public final String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc1(k92 k92Var, String str, int i) {
        super(k92Var, str);
        this.V = i;
        k92Var.getClass();
        str.getClass();
        switch (i) {
            case 1:
                super(k92Var, str);
                this.W = "Unhandled redirect: " + k92Var.y().c().o0().a + ' ' + k92Var.y().c().T() + ". Status: " + k92Var.c() + ". Text: \"" + str + '\"';
                break;
            case 2:
                super(k92Var, str);
                this.W = "Server error(" + k92Var.y().c().o0().a + ' ' + k92Var.y().c().T() + ": " + k92Var.c() + ". Text: \"" + str + '\"';
                break;
            default:
                this.W = "Client request(" + k92Var.y().c().o0().a + ' ' + k92Var.y().c().T() + ") invalid: " + k92Var.c() + ". Text: \"" + str + '\"';
                break;
        }
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        switch (this.V) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.W;
    }
}
