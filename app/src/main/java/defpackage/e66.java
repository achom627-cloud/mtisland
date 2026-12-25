package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e66 extends u00 {
    public e66(rp1 rp1Var) {
        super(rp1Var);
        if (rp1Var == null || rp1Var.i() == gr2.U) {
            return;
        }
        ev2.o("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.rp1
    public final xq1 i() {
        return gr2.U;
    }
}
