package defpackage;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lc implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ uc V;

    public /* synthetic */ lc(uc ucVar, int i) {
        this.U = i;
        this.V = ucVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        uc ucVar = this.V;
        switch (i) {
            case 0:
                rs rsVar = ucVar.f0;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!rsVar.isEmpty()) {
                    try {
                        ((x83) rsVar.removeLast()).c();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            case 1:
                ucVar.q1 = false;
                MotionEvent motionEvent = ucVar.g1;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    ucVar.G(motionEvent);
                    return;
                } else {
                    ev2.r("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
            default:
                uc.i(ucVar.getRoot());
                return;
        }
    }
}
