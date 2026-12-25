package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hg7 implements mq4 {
    public wp4 U;
    public zp4 V;
    public final /* synthetic */ Toolbar W;

    public hg7(Toolbar toolbar) {
        this.W = toolbar;
    }

    @Override // defpackage.mq4
    public final boolean b(zp4 zp4Var) {
        Toolbar toolbar = this.W;
        KeyEvent.Callback callback = toolbar.f0;
        if (callback instanceof ue1) {
            ((bq4) ((ue1) callback)).U.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f0);
        toolbar.removeView(toolbar.e0);
        toolbar.f0 = null;
        ArrayList arrayList = toolbar.B0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.V = null;
        toolbar.requestLayout();
        zp4Var.C = false;
        zp4Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // defpackage.mq4
    public final boolean e(zp4 zp4Var) {
        Toolbar toolbar = this.W;
        toolbar.c();
        ViewParent parent = toolbar.e0.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.e0);
            }
            toolbar.addView(toolbar.e0);
        }
        View actionView = zp4Var.getActionView();
        toolbar.f0 = actionView;
        this.V = zp4Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f0);
            }
            ig7 ig7VarH = Toolbar.h();
            ig7VarH.a = (toolbar.k0 & 112) | 8388611;
            ig7VarH.b = 2;
            toolbar.f0.setLayoutParams(ig7VarH);
            toolbar.addView(toolbar.f0);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((ig7) childAt.getLayoutParams()).b != 2 && childAt != toolbar.U) {
                toolbar.removeViewAt(childCount);
                toolbar.B0.add(childAt);
            }
        }
        toolbar.requestLayout();
        zp4Var.C = true;
        zp4Var.n.p(false);
        KeyEvent.Callback callback = toolbar.f0;
        if (callback instanceof ue1) {
            ((bq4) ((ue1) callback)).U.onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // defpackage.mq4
    public final void f() {
        if (this.V != null) {
            wp4 wp4Var = this.U;
            if (wp4Var != null) {
                int size = wp4Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.U.getItem(i) == this.V) {
                        return;
                    }
                }
            }
            b(this.V);
        }
    }

    @Override // defpackage.mq4
    public final void i(Context context, wp4 wp4Var) {
        zp4 zp4Var;
        wp4 wp4Var2 = this.U;
        if (wp4Var2 != null && (zp4Var = this.V) != null) {
            wp4Var2.d(zp4Var);
        }
        this.U = wp4Var;
    }

    @Override // defpackage.mq4
    public final boolean j(j37 j37Var) {
        return false;
    }

    @Override // defpackage.mq4
    public final boolean k() {
        return false;
    }

    @Override // defpackage.mq4
    public final void g(wp4 wp4Var, boolean z) {
    }
}
