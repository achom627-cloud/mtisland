package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class cc1 extends IllegalStateException {
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(k92 k92Var, String str) {
        super("Bad response: " + k92Var + ". Text: \"" + str + '\"');
        this.U = 5;
        k92Var.getClass();
        str.getClass();
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        switch (this.U) {
            case 0:
                return null;
            default:
                return super.getCause();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc1(String str, int i) {
        super(str);
        this.U = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cc1(int i, String str, Throwable th) {
        super(str, th);
        this.U = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(String str, Throwable th) {
        super("Concurrent " + str + " attempts", th);
        this.U = 2;
        str.getClass();
    }
}
