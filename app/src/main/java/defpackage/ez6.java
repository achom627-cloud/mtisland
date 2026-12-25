package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ez6 extends eq4 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context V;
    public final wp4 W;
    public final tp4 X;
    public final boolean Y;
    public final int Z;
    public final int a0;
    public final kq4 b0;
    public PopupWindow.OnDismissListener e0;
    public View f0;
    public View g0;
    public lq4 h0;
    public ViewTreeObserver i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public boolean n0;
    public final lp c0 = new lp(3, this);
    public final ve d0 = new ve(2, this);
    public int m0 = 0;

    public ez6(Context context, wp4 wp4Var, View view, int i, boolean z) {
        this.V = context;
        this.W = wp4Var;
        this.Y = z;
        this.X = new tp4(wp4Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.a0 = i;
        Resources resources = context.getResources();
        this.Z = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f0 = view;
        this.b0 = new kq4(context, null, i, 0);
        wp4Var.b(this, context);
    }

    @Override // defpackage.yr6
    public final boolean a() {
        return !this.j0 && this.b0.t0.isShowing();
    }

    @Override // defpackage.yr6
    public final void c() {
        View view;
        if (a()) {
            return;
        }
        if (this.j0 || (view = this.f0) == null) {
            ev2.r("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.g0 = view;
        kq4 kq4Var = this.b0;
        fp fpVar = kq4Var.t0;
        fp fpVar2 = kq4Var.t0;
        fpVar.setOnDismissListener(this);
        kq4Var.j0 = this;
        kq4Var.s0 = true;
        fpVar2.setFocusable(true);
        View view2 = this.g0;
        boolean z = this.i0 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.i0 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.c0);
        }
        view2.addOnAttachStateChangeListener(this.d0);
        kq4Var.i0 = view2;
        kq4Var.f0 = this.m0;
        boolean z2 = this.k0;
        Context context = this.V;
        tp4 tp4Var = this.X;
        if (!z2) {
            this.l0 = eq4.m(tp4Var, context, this.Z);
            this.k0 = true;
        }
        kq4Var.r(this.l0);
        fpVar2.setInputMethodMode(2);
        Rect rect = this.U;
        kq4Var.r0 = rect != null ? new Rect(rect) : null;
        kq4Var.c();
        dk2 dk2Var = kq4Var.W;
        dk2Var.setOnKeyListener(this);
        if (this.n0) {
            wp4 wp4Var = this.W;
            if (wp4Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) dk2Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(wp4Var.m);
                }
                frameLayout.setEnabled(false);
                dk2Var.addHeaderView(frameLayout, null, false);
            }
        }
        kq4Var.p(tp4Var);
        kq4Var.c();
    }

    @Override // defpackage.mq4
    public final void d(lq4 lq4Var) {
        this.h0 = lq4Var;
    }

    @Override // defpackage.yr6
    public final void dismiss() {
        if (a()) {
            this.b0.dismiss();
        }
    }

    @Override // defpackage.mq4
    public final void f() {
        this.k0 = false;
        tp4 tp4Var = this.X;
        if (tp4Var != null) {
            tp4Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.mq4
    public final void g(wp4 wp4Var, boolean z) {
        if (wp4Var != this.W) {
            return;
        }
        dismiss();
        lq4 lq4Var = this.h0;
        if (lq4Var != null) {
            lq4Var.g(wp4Var, z);
        }
    }

    @Override // defpackage.yr6
    public final dk2 h() {
        return this.b0.W;
    }

    @Override // defpackage.mq4
    public final boolean j(j37 j37Var) {
        boolean z;
        if (j37Var.hasVisibleItems()) {
            gq4 gq4Var = new gq4(this.V, j37Var, this.g0, this.Y, this.a0, 0);
            lq4 lq4Var = this.h0;
            gq4Var.h = lq4Var;
            eq4 eq4Var = gq4Var.i;
            if (eq4Var != null) {
                eq4Var.d(lq4Var);
            }
            int size = j37Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = j37Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            gq4Var.g = z;
            eq4 eq4Var2 = gq4Var.i;
            if (eq4Var2 != null) {
                eq4Var2.o(z);
            }
            gq4Var.j = this.e0;
            this.e0 = null;
            this.W.c(false);
            kq4 kq4Var = this.b0;
            int width = kq4Var.Z;
            int iN = kq4Var.n();
            if ((Gravity.getAbsoluteGravity(this.m0, this.f0.getLayoutDirection()) & 7) == 5) {
                width += this.f0.getWidth();
            }
            if (!gq4Var.b()) {
                if (gq4Var.e != null) {
                    gq4Var.d(width, iN, true, true);
                }
            }
            lq4 lq4Var2 = this.h0;
            if (lq4Var2 != null) {
                lq4Var2.C(j37Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.mq4
    public final boolean k() {
        return false;
    }

    @Override // defpackage.eq4
    public final void n(View view) {
        this.f0 = view;
    }

    @Override // defpackage.eq4
    public final void o(boolean z) {
        this.X.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.j0 = true;
        this.W.c(true);
        ViewTreeObserver viewTreeObserver = this.i0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.i0 = this.g0.getViewTreeObserver();
            }
            this.i0.removeGlobalOnLayoutListener(this.c0);
            this.i0 = null;
        }
        this.g0.removeOnAttachStateChangeListener(this.d0);
        PopupWindow.OnDismissListener onDismissListener = this.e0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.eq4
    public final void p(int i) {
        this.m0 = i;
    }

    @Override // defpackage.eq4
    public final void q(int i) {
        this.b0.Z = i;
    }

    @Override // defpackage.eq4
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.e0 = onDismissListener;
    }

    @Override // defpackage.eq4
    public final void s(boolean z) {
        this.n0 = z;
    }

    @Override // defpackage.eq4
    public final void t(int i) {
        this.b0.j(i);
    }

    @Override // defpackage.eq4
    public final void l(wp4 wp4Var) {
    }
}
