package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ic implements Executor {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ ic(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((uc) obj).postOnAnimation(runnable);
                break;
            case 1:
                ((h50) obj).d.post(runnable);
                break;
            default:
                cq7 cq7Var = (cq7) obj;
                cq7Var.b.execute(new yc6(8, cq7Var, runnable));
                break;
        }
    }
}
