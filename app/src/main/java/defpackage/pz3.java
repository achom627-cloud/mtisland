package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pz3 extends e66 {
    public int V;
    public final /* synthetic */ p W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz3(p pVar) {
        super(a58.a);
        this.W = pVar;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.V;
        if (i == 0) {
            this.V = 1;
            fy9.e(obj);
            p pVar = this.W;
            qj7.f(1, pVar);
            return pVar.n(this);
        }
        if (i != 1) {
            ev2.r("This coroutine had already completed");
            return null;
        }
        this.V = 2;
        fy9.e(obj);
        return obj;
    }
}
