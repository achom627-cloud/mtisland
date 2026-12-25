package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u51 extends eq4 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final Context V;
    public final int W;
    public final int X;
    public final boolean Y;
    public final Handler Z;
    public View h0;
    public View i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public int m0;
    public int n0;
    public boolean p0;
    public lq4 q0;
    public ViewTreeObserver r0;
    public PopupWindow.OnDismissListener s0;
    public boolean t0;
    public final ArrayList a0 = new ArrayList();
    public final ArrayList b0 = new ArrayList();
    public final lp c0 = new lp(2, this);
    public final ve d0 = new ve(1, this);
    public final i86 e0 = new i86(15, this);
    public int f0 = 0;
    public int g0 = 0;
    public boolean o0 = false;

    public u51(Context context, View view, int i, boolean z) {
        this.V = context;
        this.h0 = view;
        this.X = i;
        this.Y = z;
        this.j0 = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.W = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.Z = new Handler();
    }

    @Override // defpackage.yr6
    public final boolean a() {
        ArrayList arrayList = this.b0;
        return arrayList.size() > 0 && ((t51) arrayList.get(0)).a.t0.isShowing();
    }

    @Override // defpackage.yr6
    public final void c() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u((wp4) obj);
        }
        arrayList.clear();
        View view = this.h0;
        this.i0 = view;
        if (view != null) {
            boolean z = this.r0 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.r0 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.c0);
            }
            this.i0.addOnAttachStateChangeListener(this.d0);
        }
    }

    @Override // defpackage.mq4
    public final void d(lq4 lq4Var) {
        this.q0 = lq4Var;
    }

    @Override // defpackage.yr6
    public final void dismiss() {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        if (size > 0) {
            t51[] t51VarArr = (t51[]) arrayList.toArray(new t51[size]);
            for (int i = size - 1; i >= 0; i--) {
                t51 t51Var = t51VarArr[i];
                if (t51Var.a.t0.isShowing()) {
                    t51Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.mq4
    public final void f() {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((t51) obj).a.W.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((tp4) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.mq4
    public final void g(wp4 wp4Var, boolean z) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (wp4Var == ((t51) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((t51) arrayList.get(i2)).b.c(false);
        }
        t51 t51Var = (t51) arrayList.remove(i);
        wp4 wp4Var2 = t51Var.b;
        kq4 kq4Var = t51Var.a;
        fp fpVar = kq4Var.t0;
        wp4Var2.r(this);
        if (this.t0) {
            hq4.b(fpVar, null);
            fpVar.setAnimationStyle(0);
        }
        kq4Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.j0 = ((t51) arrayList.get(size2 - 1)).c;
        } else {
            this.j0 = this.h0.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((t51) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        lq4 lq4Var = this.q0;
        if (lq4Var != null) {
            lq4Var.g(wp4Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.r0;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.r0.removeGlobalOnLayoutListener(this.c0);
            }
            this.r0 = null;
        }
        this.i0.removeOnAttachStateChangeListener(this.d0);
        this.s0.onDismiss();
    }

    @Override // defpackage.yr6
    public final dk2 h() {
        ArrayList arrayList = this.b0;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((t51) arrayList.get(arrayList.size() - 1)).a.W;
    }

    @Override // defpackage.mq4
    public final boolean j(j37 j37Var) {
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t51 t51Var = (t51) obj;
            if (j37Var == t51Var.b) {
                t51Var.a.W.requestFocus();
                return true;
            }
        }
        if (!j37Var.hasVisibleItems()) {
            return false;
        }
        l(j37Var);
        lq4 lq4Var = this.q0;
        if (lq4Var != null) {
            lq4Var.C(j37Var);
        }
        return true;
    }

    @Override // defpackage.mq4
    public final boolean k() {
        return false;
    }

    @Override // defpackage.eq4
    public final void l(wp4 wp4Var) {
        wp4Var.b(this, this.V);
        if (a()) {
            u(wp4Var);
        } else {
            this.a0.add(wp4Var);
        }
    }

    @Override // defpackage.eq4
    public final void n(View view) {
        if (this.h0 != view) {
            this.h0 = view;
            this.g0 = Gravity.getAbsoluteGravity(this.f0, view.getLayoutDirection());
        }
    }

    @Override // defpackage.eq4
    public final void o(boolean z) {
        this.o0 = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        t51 t51Var;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                t51Var = null;
                break;
            }
            t51Var = (t51) arrayList.get(i);
            if (!t51Var.a.t0.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (t51Var != null) {
            t51Var.b.c(false);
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
        if (this.f0 != i) {
            this.f0 = i;
            this.g0 = Gravity.getAbsoluteGravity(i, this.h0.getLayoutDirection());
        }
    }

    @Override // defpackage.eq4
    public final void q(int i) {
        this.k0 = true;
        this.m0 = i;
    }

    @Override // defpackage.eq4
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.s0 = onDismissListener;
    }

    @Override // defpackage.eq4
    public final void s(boolean z) {
        this.p0 = z;
    }

    @Override // defpackage.eq4
    public final void t(int i) {
        this.l0 = true;
        this.n0 = i;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014b  */
    public final void u(wp4 wp4Var) {
        boolean z;
        int i;
        View childAt;
        t51 t51Var;
        int i2;
        int i3;
        MenuItem item;
        tp4 tp4Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.V;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        tp4 tp4Var2 = new tp4(wp4Var, layoutInflaterFrom, this.Y, R.layout.abc_cascading_menu_item_layout);
        int i4 = 1;
        if (!a() && this.o0) {
            tp4Var2.c = true;
        } else if (a()) {
            int size = wp4Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = wp4Var.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            tp4Var2.c = z;
        }
        int iM = eq4.m(tp4Var2, context, this.W);
        kq4 kq4Var = new kq4(context, null, this.X, 0);
        kq4Var.u0 = this.e0;
        kq4Var.j0 = this;
        fp fpVar = kq4Var.t0;
        fpVar.setOnDismissListener(this);
        kq4Var.i0 = this.h0;
        kq4Var.f0 = this.g0;
        kq4Var.s0 = true;
        fpVar.setFocusable(true);
        fpVar.setInputMethodMode(2);
        kq4Var.p(tp4Var2);
        kq4Var.r(iM);
        kq4Var.f0 = this.g0;
        ArrayList arrayList = this.b0;
        if (arrayList.size() > 0) {
            t51Var = (t51) arrayList.get(arrayList.size() - 1);
            wp4 wp4Var2 = t51Var.b;
            int size2 = wp4Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = wp4Var2.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (wp4Var == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                dk2 dk2Var = t51Var.a.W;
                ListAdapter adapter = dk2Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    tp4Var = (tp4) headerViewListAdapter.getWrappedAdapter();
                } else {
                    tp4Var = (tp4) adapter;
                    headersCount = 0;
                }
                int count = tp4Var.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == tp4Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - dk2Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < dk2Var.getChildCount()) ? dk2Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            i = 1;
            childAt = null;
            t51Var = null;
        }
        if (childAt != null) {
            iq4.a(fpVar, false);
            hq4.a(fpVar, null);
            dk2 dk2Var2 = ((t51) arrayList.get(arrayList.size() - 1)).a.W;
            int[] iArr = new int[2];
            dk2Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.i0.getWindowVisibleDisplayFrame(rect);
            if (this.j0 == i) {
                if (dk2Var2.getWidth() + iArr[0] + iM > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iM < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.j0 = i2;
            kq4Var.i0 = childAt;
            if ((this.g0 & 5) != 5) {
                i3 = 0;
                iM = z2 ? childAt.getWidth() : 0 - iM;
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                iM = 0 - childAt.getWidth();
            }
            kq4Var.Z = iM;
            kq4Var.e0 = true;
            kq4Var.d0 = true;
            kq4Var.j(i3);
        } else {
            if (this.k0) {
                kq4Var.Z = this.m0;
            }
            if (this.l0) {
                kq4Var.j(this.n0);
            }
            Rect rect2 = this.U;
            kq4Var.r0 = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new t51(kq4Var, wp4Var, this.j0));
        kq4Var.c();
        dk2 dk2Var3 = kq4Var.W;
        dk2Var3.setOnKeyListener(this);
        if (t51Var == null && this.p0 && wp4Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) dk2Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(wp4Var.m);
            dk2Var3.addHeaderView(frameLayout, null, false);
            kq4Var.c();
        }
    }
}
