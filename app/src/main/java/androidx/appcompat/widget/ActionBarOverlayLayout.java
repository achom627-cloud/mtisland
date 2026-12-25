package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.pryshedko.mtisland.R;
import defpackage.a3;
import defpackage.a3a;
import defpackage.az7;
import defpackage.b3;
import defpackage.c3;
import defpackage.cy7;
import defpackage.ev2;
import defpackage.fy4;
import defpackage.hg7;
import defpackage.j25;
import defpackage.j3;
import defpackage.k25;
import defpackage.ky7;
import defpackage.lq4;
import defpackage.ly7;
import defpackage.my7;
import defpackage.nu7;
import defpackage.ny7;
import defpackage.og7;
import defpackage.ow3;
import defpackage.oy7;
import defpackage.qt7;
import defpackage.ut7;
import defpackage.vt7;
import defpackage.wp4;
import defpackage.x82;
import defpackage.xy7;
import defpackage.y2;
import defpackage.z2;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements j25, k25 {
    public static final az7 A0;
    public static final Rect B0;
    public static final int[] z0 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public int U;
    public int V;
    public ContentFrameLayout W;
    public ActionBarContainer a0;
    public x82 b0;
    public Drawable c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public int h0;
    public int i0;
    public final Rect j0;
    public final Rect k0;
    public final Rect l0;
    public final Rect m0;
    public az7 n0;
    public az7 o0;
    public az7 p0;
    public az7 q0;
    public a3 r0;
    public OverScroller s0;
    public ViewPropertyAnimator t0;
    public final y2 u0;
    public final z2 v0;
    public final z2 w0;
    public final fy4 x0;
    public final c3 y0;

    static {
        oy7 ly7Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            ly7Var = new ny7();
        } else if (i >= 35) {
            ly7Var = new my7();
        } else {
            ly7Var = i >= 34 ? new ly7() : new ky7();
        }
        ly7Var.e(ow3.a(0, 1, 0, 1));
        A0 = ly7Var.b();
        B0 = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V = 0;
        this.j0 = new Rect();
        this.k0 = new Rect();
        this.l0 = new Rect();
        this.m0 = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        az7 az7Var = az7.b;
        this.n0 = az7Var;
        this.o0 = az7Var;
        this.p0 = az7Var;
        this.q0 = az7Var;
        this.u0 = new y2(0, this);
        this.v0 = new z2(this, 0);
        this.w0 = new z2(this, 1);
        g(context);
        this.x0 = new fy4(2);
        c3 c3Var = new c3(context);
        c3Var.setWillNotDraw(true);
        this.y0 = c3Var;
        addView(c3Var);
    }

    public static boolean e(View view, Rect rect, boolean z) {
        boolean z2;
        b3 b3Var = (b3) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) b3Var).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) b3Var).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) b3Var).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) b3Var).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) b3Var).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) b3Var).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) b3Var).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) b3Var).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // defpackage.j25
    public final void a(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.j25
    public final void b(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // defpackage.k25
    public final void c(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        d(nestedScrollView, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b3;
    }

    @Override // defpackage.j25
    public final void d(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(nestedScrollView, i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int translationY;
        super.draw(canvas);
        if (this.c0 != null) {
            if (this.a0.getVisibility() == 0) {
                translationY = (int) (this.a0.getTranslationY() + this.a0.getBottom() + 0.5f);
            } else {
                translationY = 0;
            }
            this.c0.setBounds(0, translationY, getWidth(), this.c0.getIntrinsicHeight() + translationY);
            this.c0.draw(canvas);
        }
    }

    public final void f() {
        removeCallbacks(this.v0);
        removeCallbacks(this.w0);
        ViewPropertyAnimator viewPropertyAnimator = this.t0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final void g(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(z0);
        this.U = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.c0 = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.s0 = new OverScroller(context);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b3(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b3(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.a0;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        fy4 fy4Var = this.x0;
        return fy4Var.W | fy4Var.V;
    }

    public CharSequence getTitle() {
        k();
        return ((og7) this.b0).a.getTitle();
    }

    @Override // defpackage.j25
    public final boolean i(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    public final void j(int i) {
        k();
        if (i == 2) {
            ((og7) this.b0).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((og7) this.b0).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public final void k() {
        x82 wrapper;
        if (this.W == null) {
            this.W = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.a0 = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback callbackFindViewById = findViewById(R.id.action_bar);
            if (callbackFindViewById instanceof x82) {
                wrapper = (x82) callbackFindViewById;
            } else {
                if (!(callbackFindViewById instanceof Toolbar)) {
                    ev2.r("Can't make a decor toolbar out of ".concat(callbackFindViewById.getClass().getSimpleName()));
                    return;
                }
                wrapper = ((Toolbar) callbackFindViewById).getWrapper();
            }
            this.b0 = wrapper;
        }
    }

    public final void l(Menu menu, lq4 lq4Var) {
        k();
        og7 og7Var = (og7) this.b0;
        Toolbar toolbar = og7Var.a;
        if (og7Var.m == null) {
            og7Var.m = new j3(toolbar.getContext());
        }
        j3 j3Var = og7Var.m;
        j3Var.Y = lq4Var;
        wp4 wp4Var = (wp4) menu;
        if (wp4Var == null && toolbar.U == null) {
            return;
        }
        toolbar.f();
        wp4 wp4Var2 = toolbar.U.m0;
        if (wp4Var2 == wp4Var) {
            return;
        }
        if (wp4Var2 != null) {
            wp4Var2.r(toolbar.H0);
            wp4Var2.r(toolbar.I0);
        }
        if (toolbar.I0 == null) {
            toolbar.I0 = new hg7(toolbar);
        }
        j3Var.k0 = true;
        Context context = toolbar.g0;
        if (wp4Var != null) {
            wp4Var.b(j3Var, context);
            wp4Var.b(toolbar.I0, toolbar.g0);
        } else {
            j3Var.i(context, null);
            toolbar.I0.i(toolbar.g0, null);
            j3Var.f();
            toolbar.I0.f();
        }
        toolbar.U.setPopupTheme(toolbar.h0);
        toolbar.U.setPresenter(j3Var);
        toolbar.H0 = j3Var;
        toolbar.t();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        k();
        az7 az7VarC = az7.c(this, windowInsets);
        xy7 xy7Var = az7VarC.a;
        boolean zE = e(this.a0, new Rect(xy7Var.n().a, xy7Var.n().b, xy7Var.n().c, xy7Var.n().d), false);
        WeakHashMap weakHashMap = vt7.a;
        Rect rect = this.j0;
        qt7.a(this, az7VarC, rect);
        az7 az7VarR = xy7Var.r(rect.left, rect.top, rect.right, rect.bottom);
        this.n0 = az7VarR;
        boolean z = true;
        if (!this.o0.equals(az7VarR)) {
            this.o0 = this.n0;
            zE = true;
        }
        Rect rect2 = this.k0;
        if (rect2.equals(rect)) {
            z = zE;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return xy7Var.a().a.c().a.b().b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        g(getContext());
        WeakHashMap weakHashMap = vt7.a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                b3 b3Var = (b3) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) b3Var).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) b3Var).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00df  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f9  */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredHeight;
        az7 az7Var;
        int i3;
        oy7 ky7Var;
        k();
        measureChildWithMargins(this.a0, i, 0, i2, 0);
        b3 b3Var = (b3) this.a0.getLayoutParams();
        int iMax = Math.max(0, this.a0.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) b3Var).leftMargin + ((ViewGroup.MarginLayoutParams) b3Var).rightMargin);
        int iMax2 = Math.max(0, this.a0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) b3Var).topMargin + ((ViewGroup.MarginLayoutParams) b3Var).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.a0.getMeasuredState());
        WeakHashMap weakHashMap = vt7.a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            measuredHeight = this.U;
            if (this.e0 && this.a0.getTabContainer() != null) {
                measuredHeight += this.U;
            }
        } else {
            measuredHeight = this.a0.getVisibility() != 8 ? this.a0.getMeasuredHeight() : 0;
        }
        Rect rect = this.j0;
        Rect rect2 = this.l0;
        rect2.set(rect);
        this.p0 = this.n0;
        if (this.d0 || z) {
            ow3 ow3VarA = ow3.a(this.p0.a.n().a, this.p0.a.n().b + measuredHeight, this.p0.a.n().c, this.p0.a.n().d);
            az7Var = this.p0;
            i3 = Build.VERSION.SDK_INT;
            if (i3 >= 36) {
                ky7Var = new ny7(az7Var);
            } else if (i3 >= 35) {
                ky7Var = new my7(az7Var);
            } else if (i3 >= 34) {
                ky7Var = new ly7(az7Var);
            } else {
                ky7Var = new ky7(az7Var);
            }
            ky7Var.e(ow3VarA);
            this.p0 = ky7Var.b();
        } else {
            c3 c3Var = this.y0;
            az7 az7Var2 = A0;
            Rect rect3 = this.m0;
            qt7.a(c3Var, az7Var2, rect3);
            if (rect3.equals(B0)) {
                ow3 ow3VarA2 = ow3.a(this.p0.a.n().a, this.p0.a.n().b + measuredHeight, this.p0.a.n().c, this.p0.a.n().d);
                az7Var = this.p0;
                i3 = Build.VERSION.SDK_INT;
                if (i3 >= 36) {
                    ky7Var = new ny7(az7Var);
                } else if (i3 >= 35) {
                    ky7Var = new my7(az7Var);
                } else if (i3 >= 34) {
                    ky7Var = new ly7(az7Var);
                } else {
                    ky7Var = new ky7(az7Var);
                }
                ky7Var.e(ow3VarA2);
                this.p0 = ky7Var.b();
            } else {
                rect2.top += measuredHeight;
                rect2.bottom = rect2.bottom;
                this.p0 = this.p0.a.r(0, measuredHeight, 0, 0);
            }
        }
        e(this.W, rect2, true);
        if (!this.q0.equals(this.p0)) {
            az7 az7Var3 = this.p0;
            this.q0 = az7Var3;
            ContentFrameLayout contentFrameLayout = this.W;
            WindowInsets windowInsetsB = az7Var3.b();
            if (windowInsetsB != null) {
                WindowInsets windowInsetsA = ut7.a(contentFrameLayout, windowInsetsB);
                if (!windowInsetsA.equals(windowInsetsB)) {
                    az7.c(contentFrameLayout, windowInsetsA);
                }
            }
        }
        measureChildWithMargins(this.W, i, 0, i2, 0);
        b3 b3Var2 = (b3) this.W.getLayoutParams();
        int iMax3 = Math.max(iMax, this.W.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) b3Var2).leftMargin + ((ViewGroup.MarginLayoutParams) b3Var2).rightMargin);
        int iMax4 = Math.max(iMax2, this.W.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) b3Var2).topMargin + ((ViewGroup.MarginLayoutParams) b3Var2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.W.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax3, getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax4, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f0 || !z) {
            return false;
        }
        this.s0.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.s0.getFinalY() > this.a0.getHeight()) {
            f();
            this.w0.run();
        } else {
            f();
            this.v0.run();
        }
        this.g0 = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.h0 + i2;
        this.h0 = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        cy7 cy7Var;
        nu7 nu7Var;
        this.x0.V = i;
        this.h0 = getActionBarHideOffset();
        f();
        a3 a3Var = this.r0;
        if (a3Var == null || (nu7Var = (cy7Var = (cy7) a3Var).s) == null) {
            return;
        }
        nu7Var.a();
        cy7Var.s = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.a0.getVisibility() != 0) {
            return false;
        }
        return this.f0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f0 || this.g0) {
            return;
        }
        if (this.h0 <= this.a0.getHeight()) {
            f();
            postDelayed(this.v0, 600L);
        } else {
            f();
            postDelayed(this.w0, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        k();
        int i2 = this.i0 ^ i;
        this.i0 = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        a3 a3Var = this.r0;
        if (a3Var != null) {
            cy7 cy7Var = (cy7) a3Var;
            cy7Var.o = !z2;
            if (z || !z2) {
                if (cy7Var.p) {
                    cy7Var.p = false;
                    cy7Var.f(true);
                }
            } else if (!cy7Var.p) {
                cy7Var.p = true;
                cy7Var.f(true);
            }
        }
        if ((i2 & 256) == 0 || this.r0 == null) {
            return;
        }
        WeakHashMap weakHashMap = vt7.a;
        requestApplyInsets();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.V = i;
        a3 a3Var = this.r0;
        if (a3Var != null) {
            ((cy7) a3Var).n = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        f();
        this.a0.setTranslationY(-Math.max(0, Math.min(i, this.a0.getHeight())));
    }

    public void setActionBarVisibilityCallback(a3 a3Var) {
        this.r0 = a3Var;
        if (getWindowToken() != null) {
            ((cy7) this.r0).n = this.V;
            int i = this.i0;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = vt7.a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.e0 = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f0) {
            this.f0 = z;
            if (z) {
                return;
            }
            f();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        k();
        og7 og7Var = (og7) this.b0;
        og7Var.d = i != 0 ? a3a.d(og7Var.a.getContext(), i) : null;
        og7Var.c();
    }

    public void setLogo(int i) {
        k();
        og7 og7Var = (og7) this.b0;
        og7Var.e = i != 0 ? a3a.d(og7Var.a.getContext(), i) : null;
        og7Var.c();
    }

    public void setOverlayMode(boolean z) {
        this.d0 = z;
    }

    public void setWindowCallback(Window.Callback callback) {
        k();
        ((og7) this.b0).k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        k();
        og7 og7Var = (og7) this.b0;
        if (og7Var.g) {
            return;
        }
        Toolbar toolbar = og7Var.a;
        og7Var.h = charSequence;
        if ((og7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (og7Var.g) {
                vt7.c(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b3(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        k();
        og7 og7Var = (og7) this.b0;
        og7Var.d = drawable;
        og7Var.c();
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // defpackage.j25
    public final void h(int i, int i2, int i3, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }
}
