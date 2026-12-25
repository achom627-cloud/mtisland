package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gi1 implements rp1 {
    public static final gi1 V = new gi1(0);
    public static final gi1 W = new gi1(1);
    public final /* synthetic */ int U;

    public /* synthetic */ gi1(int i) {
        this.U = i;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        int i = this.U;
        gr2 gr2Var = gr2.U;
        switch (i) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return gr2Var;
        }
    }

    @Override // defpackage.rp1
    public final void j(Object obj) {
        switch (this.U) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            case 1:
            default:
                return;
        }
    }

    public String toString() {
        switch (this.U) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void b(Object obj) {
    }

    private final void c(Object obj) {
    }
}
