package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gs implements Executor {
    public final /* synthetic */ int U;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.U) {
            case 0:
                hs.d().b.c.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
