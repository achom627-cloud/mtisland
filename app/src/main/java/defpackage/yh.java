package defpackage;

import android.os.Process;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yh implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    public /* synthetic */ yh(int i, Runnable runnable) {
        this.U = 0;
        this.V = i;
        this.W = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        int i2 = this.V;
        Object obj = this.W;
        switch (i) {
            case 0:
                Process.setThreadPriority(i2);
                ((Runnable) obj).run();
                break;
            case 1:
                ((IntConsumer) obj).accept(i2);
                break;
            case 2:
                ((qg0) obj).a(i2);
                break;
            default:
                ((vp) obj).l(i2);
                break;
        }
    }

    public /* synthetic */ yh(Object obj, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
    }
}
