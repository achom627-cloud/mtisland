package defpackage;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xn6 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ bo6 V;

    public /* synthetic */ xn6(bo6 bo6Var, int i) {
        this.U = i;
        this.V = bo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        bo6 bo6Var = this.V;
        switch (i) {
            case 0:
                bo6Var.a(false);
                break;
            case 1:
                bo6Var.i = false;
                bo6Var.c(false);
                break;
            case 2:
                Handler handler = bo6Var.f;
                handler.removeCallbacks(bo6Var.p);
                handler.removeCallbacks(bo6Var.q);
                bo6Var.i = false;
                bo6Var.h = false;
                bo6Var.c(false);
                bo6Var.b(false);
                break;
            default:
                bo6Var.m = null;
                break;
        }
    }
}
