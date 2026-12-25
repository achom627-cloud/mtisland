package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ve implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ ve(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.U) {
            case 0:
                we weVar = (we) this.V;
                Context context = view.getContext();
                if (!weVar.c) {
                    context.getApplicationContext().registerComponentCallbacks(weVar.d);
                    weVar.c = true;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                we weVar = (we) obj;
                Context context = view.getContext();
                if (weVar.c) {
                    context.getApplicationContext().unregisterComponentCallbacks(weVar.d);
                    weVar.c = false;
                }
                break;
            case 1:
                u51 u51Var = (u51) obj;
                ViewTreeObserver viewTreeObserver = u51Var.r0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        u51Var.r0 = view.getViewTreeObserver();
                    }
                    u51Var.r0.removeGlobalOnLayoutListener(u51Var.c0);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 2:
                ez6 ez6Var = (ez6) obj;
                ViewTreeObserver viewTreeObserver2 = ez6Var.i0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        ez6Var.i0 = view.getViewTreeObserver();
                    }
                    ez6Var.i0.removeGlobalOnLayoutListener(ez6Var.c0);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((dz6) obj).m(null);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
