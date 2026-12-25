package defpackage;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ci implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ di U;

    public ci(di diVar) {
        this.U = diVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.U.X.removeCallbacks(this);
        di.v0(this.U);
        di diVar = this.U;
        synchronized (diVar.Y) {
            if (diVar.d0) {
                diVar.d0 = false;
                ArrayList arrayList = diVar.a0;
                diVar.a0 = diVar.b0;
                diVar.b0 = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        di.v0(this.U);
        di diVar = this.U;
        synchronized (diVar.Y) {
            if (diVar.a0.isEmpty()) {
                diVar.W.removeFrameCallback(this);
                diVar.d0 = false;
            }
        }
    }
}
