package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lp implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ lp(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                up upVar = (up) obj;
                if (!upVar.getInternalPopup().a()) {
                    upVar.c0.m(upVar.getTextDirection(), upVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = upVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                rp rpVar = (rp) obj;
                up upVar2 = rpVar.y0;
                if (upVar2.isAttachedToWindow() && upVar2.getGlobalVisibleRect(rpVar.w0)) {
                    rpVar.s();
                    rpVar.c();
                } else {
                    rpVar.dismiss();
                }
                break;
            case 2:
                u51 u51Var = (u51) obj;
                ArrayList arrayList = u51Var.b0;
                if (u51Var.a() && arrayList.size() > 0) {
                    int i2 = 0;
                    if (!((t51) arrayList.get(0)).a.s0) {
                        View view = u51Var.i0;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i2 < size) {
                                Object obj2 = arrayList.get(i2);
                                i2++;
                                ((t51) obj2).a.c();
                            }
                        } else {
                            u51Var.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                ez6 ez6Var = (ez6) obj;
                kq4 kq4Var = ez6Var.b0;
                if (ez6Var.a() && !kq4Var.s0) {
                    View view2 = ez6Var.g0;
                    if (view2 != null && view2.isShown()) {
                        kq4Var.c();
                    } else {
                        ez6Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
