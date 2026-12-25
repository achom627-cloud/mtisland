package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class j3 implements mq4 {
    public final Context U;
    public Context V;
    public wp4 W;
    public final LayoutInflater X;
    public lq4 Y;
    public oq4 b0;
    public i3 c0;
    public Drawable d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public int i0;
    public int j0;
    public boolean k0;
    public g3 m0;
    public g3 n0;
    public ca3 o0;
    public h3 p0;
    public final int Z = R.layout.abc_action_menu_layout;
    public final int a0 = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray l0 = new SparseBooleanArray();
    public final i36 q0 = new i36(4, this);

    public j3(Context context) {
        this.U = context;
        this.X = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(zp4 zp4Var, View view, ViewGroup viewGroup) {
        View actionView = zp4Var.getActionView();
        if (actionView == null || zp4Var.e()) {
            nq4 nq4Var = view instanceof nq4 ? (nq4) view : (nq4) this.X.inflate(this.a0, viewGroup, false);
            nq4Var.a(zp4Var);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) nq4Var;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.b0);
            if (this.p0 == null) {
                this.p0 = new h3(this);
            }
            actionMenuItemView.setPopupCallback(this.p0);
            actionView = (View) nq4Var;
        }
        actionView.setVisibility(zp4Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof l3)) {
            actionView.setLayoutParams(ActionMenuView.j(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.mq4
    public final boolean b(zp4 zp4Var) {
        return false;
    }

    public final boolean c() {
        Object obj;
        ca3 ca3Var = this.o0;
        if (ca3Var != null && (obj = this.b0) != null) {
            ((View) obj).removeCallbacks(ca3Var);
            this.o0 = null;
            return true;
        }
        g3 g3Var = this.m0;
        if (g3Var == null) {
            return false;
        }
        if (g3Var.b()) {
            g3Var.i.dismiss();
        }
        return true;
    }

    @Override // defpackage.mq4
    public final void d(lq4 lq4Var) {
        throw null;
    }

    @Override // defpackage.mq4
    public final boolean e(zp4 zp4Var) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mq4
    public final void f() {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.b0;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            wp4 wp4Var = this.W;
            if (wp4Var != null) {
                wp4Var.i();
                ArrayList arrayListL = this.W.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    zp4 zp4Var = (zp4) arrayListL.get(i2);
                    if ((zp4Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        zp4 itemData = childAt instanceof nq4 ? ((nq4) childAt).getItemData() : null;
                        View viewA = a(zp4Var, childAt, viewGroup);
                        if (zp4Var != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.b0).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.c0) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.b0).requestLayout();
        wp4 wp4Var2 = this.W;
        if (wp4Var2 != null) {
            wp4Var2.i();
            ArrayList arrayList2 = wp4Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                aq4 aq4Var = ((zp4) arrayList2.get(i3)).A;
            }
        }
        wp4 wp4Var3 = this.W;
        if (wp4Var3 != null) {
            wp4Var3.i();
            arrayList = wp4Var3.j;
        }
        if (this.f0 && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((zp4) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z = true;
            }
        }
        i3 i3Var = this.c0;
        if (z) {
            if (i3Var == null) {
                this.c0 = new i3(this, this.U);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.c0.getParent();
            if (viewGroup3 != this.b0) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.c0);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.b0;
                i3 i3Var2 = this.c0;
                actionMenuView.getClass();
                l3 l3VarI = ActionMenuView.i();
                l3VarI.a = true;
                actionMenuView.addView(i3Var2, l3VarI);
            }
        } else if (i3Var != null) {
            Object parent = i3Var.getParent();
            Object obj = this.b0;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.c0);
            }
        }
        ((ActionMenuView) this.b0).setOverflowReserved(this.f0);
    }

    @Override // defpackage.mq4
    public final void g(wp4 wp4Var, boolean z) {
        c();
        g3 g3Var = this.n0;
        if (g3Var != null && g3Var.b()) {
            g3Var.i.dismiss();
        }
        lq4 lq4Var = this.Y;
        if (lq4Var != null) {
            lq4Var.g(wp4Var, z);
        }
    }

    public final boolean h() {
        g3 g3Var = this.m0;
        return g3Var != null && g3Var.b();
    }

    @Override // defpackage.mq4
    public final void i(Context context, wp4 wp4Var) {
        this.V = context;
        LayoutInflater.from(context);
        this.W = wp4Var;
        Resources resources = context.getResources();
        if (!this.g0) {
            this.f0 = true;
        }
        int i = 2;
        this.h0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.j0 = i;
        int measuredWidth = this.h0;
        if (this.f0) {
            if (this.c0 == null) {
                i3 i3Var = new i3(this, this.U);
                this.c0 = i3Var;
                if (this.e0) {
                    i3Var.setImageDrawable(this.d0);
                    this.d0 = null;
                    this.e0 = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.c0.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.c0.getMeasuredWidth();
        } else {
            this.c0 = null;
        }
        this.i0 = measuredWidth;
        float f = resources.getDisplayMetrics().density;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mq4
    public final boolean j(j37 j37Var) {
        boolean z;
        if (j37Var.hasVisibleItems()) {
            j37 j37Var2 = j37Var;
            while (true) {
                wp4 wp4Var = j37Var2.z;
                if (wp4Var == this.W) {
                    break;
                }
                j37Var2 = (j37) wp4Var;
            }
            zp4 zp4Var = j37Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.b0;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof nq4) && ((nq4) childAt).getItemData() == zp4Var) {
                        view = childAt;
                        break;
                    }
                }
            }
            if (view != null) {
                j37Var.A.getClass();
                int size = j37Var.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = j37Var.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i2++;
                }
                g3 g3Var = new g3(this, this.V, j37Var, view);
                this.n0 = g3Var;
                g3Var.g = z;
                eq4 eq4Var = g3Var.i;
                if (eq4Var != null) {
                    eq4Var.o(z);
                }
                g3 g3Var2 = this.n0;
                if (!g3Var2.b()) {
                    if (g3Var2.e == null) {
                        ev2.r("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    g3Var2.d(0, 0, false, false);
                }
                lq4 lq4Var = this.Y;
                if (lq4Var != null) {
                    lq4Var.C(j37Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mq4
    public final boolean k() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z;
        j3 j3Var = this;
        wp4 wp4Var = j3Var.W;
        if (wp4Var != null) {
            arrayListL = wp4Var.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = j3Var.j0;
        int i3 = j3Var.i0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) j3Var.b0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z = true;
            if (i4 >= size) {
                break;
            }
            zp4 zp4Var = (zp4) arrayListL.get(i4);
            int i7 = zp4Var.y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z2 = true;
            }
            if (j3Var.k0 && zp4Var.C) {
                i2 = 0;
            }
            i4++;
        }
        if (j3Var.f0 && (z2 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = j3Var.l0;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            zp4 zp4Var2 = (zp4) arrayListL.get(i9);
            int i11 = zp4Var2.y;
            boolean z3 = (i11 & 2) == i ? z : false;
            int i12 = zp4Var2.b;
            if (z3) {
                View viewA = j3Var.a(zp4Var2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z);
                }
                zp4Var2.f(z);
            } else {
                if ((i11 & 1) == z) {
                    boolean z4 = sparseBooleanArray.get(i12);
                    boolean z5 = ((i8 > 0 || z4) && i3 > 0) ? z : false;
                    if (z5) {
                        View viewA2 = j3Var.a(zp4Var2, null, viewGroup);
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewA2.getMeasuredWidth();
                        i3 -= measuredWidth2;
                        if (i10 == 0) {
                            i10 = measuredWidth2;
                        }
                        z5 &= i3 + i10 > 0;
                    }
                    if (z5 && i12 != 0) {
                        sparseBooleanArray.put(i12, true);
                    } else if (z4) {
                        sparseBooleanArray.put(i12, false);
                        for (int i13 = 0; i13 < i9; i13++) {
                            zp4 zp4Var3 = (zp4) arrayListL.get(i13);
                            if (zp4Var3.b == i12) {
                                if ((zp4Var3.x & 32) == 32) {
                                    i8++;
                                }
                                zp4Var3.f(false);
                            }
                        }
                    }
                    if (z5) {
                        i8--;
                    }
                    zp4Var2.f(z5);
                } else {
                    zp4Var2.f(false);
                }
                i9++;
                i = 2;
                j3Var = this;
                z = true;
            }
            i9++;
            i = 2;
            j3Var = this;
            z = true;
        }
        return z;
    }

    public final boolean l() {
        wp4 wp4Var;
        boolean z = false;
        if (this.f0 && !h() && (wp4Var = this.W) != null && this.b0 != null && this.o0 == null) {
            wp4Var.i();
            if (!wp4Var.j.isEmpty()) {
                ca3 ca3Var = new ca3(this, new g3(this, this.V, this.W, this.c0), z, 1);
                this.o0 = ca3Var;
                ((View) this.b0).post(ca3Var);
                return true;
            }
        }
        return false;
    }
}
