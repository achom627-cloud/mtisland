package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class s35 extends UnsupportedOperationException {
    public final /* synthetic */ int U = 0;
    public final Object V;

    public s35(k92 k92Var, pb1 pb1Var, pb1 pb1Var2) {
        this.V = s27.g("\n        Expected response body of the type '" + pb1Var2 + "' but was '" + pb1Var + "'\n        In response from `" + k92Var.y().c().T() + "`\n        Response status `" + k92Var.c() + "`\n        Response header `ContentType: " + k92Var.a().e("Content-Type") + "` \n        Request header `Accept: " + k92Var.y().c().a().e("Accept") + "`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                return (String) obj;
            default:
                return "Missing ".concat(String.valueOf((my2) obj));
        }
    }

    public s35(my2 my2Var) {
        this.V = my2Var;
    }
}
