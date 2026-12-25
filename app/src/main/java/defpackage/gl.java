package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gl extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gl(int i, Object obj) {
        super(0);
        this.V = i;
        this.W = obj;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                ((oy4) obj).setValue(Boolean.FALSE);
                return mm7.a;
            case 1:
                return new p95(((p95) ((oy4) obj).getValue()).a);
            default:
                fi7 fi7Var = (fi7) obj;
                Object objU = fi7Var.a.u();
                js2 js2Var = js2.W;
                return Boolean.valueOf(objU == js2Var && fi7Var.d.getValue() == js2Var);
        }
    }
}
