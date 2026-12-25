package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class di extends zq1 {
    public static final g77 g0 = new g77(new e4(11));
    public static final bi h0 = new bi(0);
    public final Choreographer W;
    public final Handler X;
    public boolean c0;
    public boolean d0;
    public final fi f0;
    public final Object Y = new Object();
    public final rs Z = new rs();
    public ArrayList a0 = new ArrayList();
    public ArrayList b0 = new ArrayList();
    public final ci e0 = new ci(this);

    public di(Choreographer choreographer, Handler handler) {
        this.W = choreographer;
        this.X = handler;
        this.f0 = new fi(choreographer, this);
    }

    public static final void v0(di diVar) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (diVar.Y) {
                rs rsVar = diVar.Z;
                runnable = (Runnable) (rsVar.isEmpty() ? null : rsVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (diVar.Y) {
                    rs rsVar2 = diVar.Z;
                    runnable = (Runnable) (rsVar2.isEmpty() ? null : rsVar2.removeFirst());
                }
            }
            synchronized (diVar.Y) {
                if (diVar.Z.isEmpty()) {
                    z = false;
                    diVar.c0 = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.zq1
    public final void T(xq1 xq1Var, Runnable runnable) {
        synchronized (this.Y) {
            this.Z.addLast(runnable);
            if (!this.c0) {
                this.c0 = true;
                this.X.post(this.e0);
                if (!this.d0) {
                    this.d0 = true;
                    this.W.postFrameCallback(this.e0);
                }
            }
        }
    }
}
