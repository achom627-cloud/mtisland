package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class am1 implements DisplayManager.DisplayListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ am1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                cf2 cf2Var = (cf2) this.b;
                synchronized (cf2Var.c) {
                    cf2Var.d = null;
                    cf2Var.f = null;
                }
                return;
            default:
                return;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        int iT;
        switch (this.a) {
            case 0:
                bm1 bm1Var = (bm1) this.b;
                Context context = bm1Var.U;
                if (i == 0 && (iT = xq7.t(context)) != bm1Var.X) {
                    bm1Var.X = iT;
                    bm1Var.V.r(new Configuration(context.getResources().getConfiguration()));
                    return;
                }
                return;
            case 1:
                cf2 cf2Var = (cf2) this.b;
                synchronized (cf2Var.c) {
                    cf2Var.d = null;
                    cf2Var.f = null;
                }
                return;
            default:
                bu5 bu5Var = (bu5) this.b;
                Display defaultDisplay = bu5Var.getDefaultDisplay();
                if (defaultDisplay == null || defaultDisplay.getDisplayId() != i) {
                    return;
                }
                bu5Var.a();
                return;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                cf2 cf2Var = (cf2) this.b;
                synchronized (cf2Var.c) {
                    cf2Var.d = null;
                    cf2Var.f = null;
                }
                return;
            default:
                return;
        }
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(int i) {
    }

    private final void d(int i) {
    }
}
