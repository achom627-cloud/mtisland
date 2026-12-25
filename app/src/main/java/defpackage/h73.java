package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h73 extends FrameLayout {
    public final ArrayList U;
    public final ArrayList V;
    public View.OnApplyWindowInsetsListener W;
    public boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h73(Context context, AttributeSet attributeSet, r73 r73Var) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.U = new ArrayList();
        this.V = new ArrayList();
        this.a0 = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fz5.b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        e73 e73VarA = r73Var.A(id);
        if (classAttribute != null && e73VarA == null) {
            if (id == -1) {
                ev2.r(kq5.o("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                throw null;
            }
            m73 m73VarC = r73Var.C();
            context.getClassLoader();
            e73 e73VarA2 = m73VarC.a(classAttribute);
            e73VarA2.getClass();
            e73VarA2.w0 = true;
            g73 g73Var = e73VarA2.m0;
            if ((g73Var == null ? null : g73Var.V) != null) {
                e73VarA2.w0 = true;
            }
            ry ryVar = new ry(r73Var);
            ryVar.o = true;
            e73VarA2.x0 = this;
            ryVar.e(getId(), e73VarA2, string);
            if (ryVar.g) {
                ev2.r("This transaction is already being added to the back stack");
                throw null;
            }
            r73 r73Var2 = ryVar.p;
            if (r73Var2.t != null && !r73Var2.G) {
                r73Var2.x(true);
                ryVar.a(r73Var2.I, r73Var2.J);
                r73Var2.b = true;
                try {
                    r73Var2.P(r73Var2.I, r73Var2.J);
                    r73Var2.d();
                    r73Var2.a0();
                    r73Var2.u();
                    ((HashMap) r73Var2.c.W).values().removeAll(Collections.singleton(null));
                } catch (Throwable th) {
                    r73Var2.d();
                    throw th;
                }
            }
        }
        ArrayList arrayListX = r73Var.c.x();
        int size = arrayListX.size();
        while (i < size) {
            Object obj = arrayListX.get(i);
            i++;
            int i2 = ((x73) obj).c.q0;
            getId();
        }
    }

    public final void a(View view) {
        if (this.V.contains(view)) {
            this.U.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof e73 ? (e73) tag : null) != null) {
            super.addView(view, i, layoutParams);
        } else {
            ev2.p("Views added to a FragmentContainerView must be associated with a Fragment. View ", view, " is not associated with a Fragment.");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        az7 az7VarC;
        windowInsets.getClass();
        az7 az7VarC2 = az7.c(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.W;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            az7VarC = az7.c(null, windowInsetsOnApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = vt7.a;
            WindowInsets windowInsetsB = az7VarC2.b();
            if (windowInsetsB != null && !windowInsetsB.equals(windowInsetsB)) {
                az7VarC2 = az7.c(this, windowInsetsB);
            }
            az7VarC = az7VarC2;
        }
        if (!az7VarC.a.s()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                WeakHashMap weakHashMap2 = vt7.a;
                WindowInsets windowInsetsB2 = az7VarC.b();
                if (windowInsetsB2 != null) {
                    WindowInsets windowInsetsA = ut7.a(childAt, windowInsetsB2);
                    if (!windowInsetsA.equals(windowInsetsB2)) {
                        az7.c(childAt, windowInsetsA);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.a0) {
            ArrayList arrayList = this.U;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        canvas.getClass();
        view.getClass();
        if (this.a0) {
            ArrayList arrayList = this.U;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        view.getClass();
        this.V.remove(view);
        if (this.U.remove(view)) {
            this.a0 = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends e73> F getFragment() {
        e73 e73Var;
        vn vnVar;
        r73 r73VarG;
        View view = this;
        while (true) {
            if (view == null) {
                e73Var = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            e73Var = tag instanceof e73 ? (e73) tag : null;
            if (e73Var != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (e73Var == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    vnVar = null;
                    break;
                }
                if (context instanceof vn) {
                    vnVar = (vn) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (vnVar == null) {
                ev2.s("View ", this, " is not within a subclass of FragmentActivity.");
                return null;
            }
            r73VarG = ((g73) vnVar.p0.V).Y;
        } else {
            if (e73Var.m0 == null || !e73Var.e0) {
                throw new IllegalStateException("The Fragment " + e73Var + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            r73VarG = e73Var.g();
        }
        return (F) r73VarG.A(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        view.getClass();
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        childAt.getClass();
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        view.getClass();
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            childAt.getClass();
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z) {
        this.a0 = z;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.W = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.V.add(view);
        }
        super.startViewTransition(view);
    }
}
