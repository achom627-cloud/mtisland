package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.pryshedko.mtisland.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends ViewGroup {
    public WeakReference U;
    public IBinder V;
    public f08 W;
    public dl1 a0;
    public uk1 b0;
    public x83 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;

    public c0(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        wt7 wt7Var = new wt7(this, 1);
        addOnAttachStateChangeListener(wt7Var);
        b66 b66Var = new b66(22);
        wg9.d(this).a.add(b66Var);
        this.c0 = new sm5(13, this, wt7Var, b66Var);
    }

    private final void setParentContext(dl1 dl1Var) {
        if (this.a0 != dl1Var) {
            this.a0 = dl1Var;
            if (dl1Var != null) {
                this.U = null;
            }
            f08 f08Var = this.W;
            if (f08Var != null) {
                f08Var.a();
                this.W = null;
                if (isAttachedToWindow()) {
                    g();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.V != iBinder) {
            this.V = iBinder;
            this.U = null;
        }
    }

    public abstract void a(int i, ra3 ra3Var);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.b0 == null) {
                uc ucVar = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof uc) {
                        ucVar = (uc) childAt;
                    }
                }
                if (ucVar != null) {
                    ucVar.setComposeViewContext(l(u29.b(this), ucVar.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                g();
            }
        }
    }

    public final void c() {
        if (this.e0) {
            return;
        }
        b66.o(kq5.o("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported"));
    }

    public final void d() {
        uk1 uk1Var;
        View view;
        if (this.a0 == null && !isAttachedToWindow() && ((uk1Var = this.b0) == null || (view = uk1Var.a) == null || !view.isAttachedToWindow())) {
            ev2.r("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        } else {
            g();
        }
    }

    public final void e() {
        View childAt = getChildAt(0);
        uc ucVar = childAt instanceof uc ? (uc) childAt : null;
        if (ucVar != null && ucVar.w1) {
            ucVar.getComposeViewContext().b();
            ucVar.w1 = false;
        }
        f08 f08Var = this.W;
        if (f08Var != null) {
            f08Var.a();
        }
        this.W = null;
        requestLayout();
    }

    public final void g() {
        if (this.W == null) {
            int i = 0;
            try {
                this.e0 = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    uk1 uk1VarJ = this.b0;
                    if (uk1VarJ == null) {
                        uk1VarJ = j();
                    }
                    this.W = i08.a(this, uk1VarJ, new ij1(1003123809, true, new a0(i, this)));
                    Trace.endSection();
                    this.e0 = false;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                this.e0 = false;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m0getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        kv kvVar = tag instanceof kv ? (kv) tag : null;
        if (kvVar != null) {
            return kvVar.a;
        }
        return 1;
    }

    public final uk1 getComposeViewContext$ui() {
        return this.b0;
    }

    public final boolean getHasComposition() {
        return this.W != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.d0;
    }

    public void h(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void i(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.f0 || super.isTransitionGroup();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0007  */
    public final uk1 j() {
        uk1 composeViewContext;
        ju7 ju7Var;
        ju7 ju7Var2 = null;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            uc ucVar = childAt instanceof uc ? (uc) childAt : null;
            if (ucVar != null) {
                composeViewContext = ucVar.getComposeViewContext();
            } else {
                composeViewContext = null;
            }
        }
        View viewB = u29.b(this);
        uk1 uk1VarC = u29.c(viewB);
        if (uk1VarC != null) {
            return l(viewB, uk1VarC);
        }
        dl1 dl1VarK = k();
        fc4 fc4VarB = b19.b(viewB);
        if (fc4VarB == null) {
            fc4VarB = composeViewContext != null ? composeViewContext.d() : null;
            if (fc4VarB == null) {
                ev2.r("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        fc4 fc4Var = fc4VarB;
        ab6 ab6VarF = d19.f(viewB);
        if (ab6VarF == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                ab6VarF = composeViewContext.e;
                ab6VarF.getClass();
            } else {
                ab6VarF = null;
            }
            if (ab6VarF == null) {
                ev2.r("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        ab6 ab6Var = ab6VarF;
        ju7 ju7VarA = g19.a(viewB);
        if (ju7VarA == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                ju7Var2 = composeViewContext.f;
            }
            ju7Var = ju7Var2;
        } else {
            ju7Var = ju7VarA;
        }
        uk1 uk1Var = new uk1(u29.c(u29.b(viewB)), viewB, dl1VarK, fc4Var, ab6Var, ju7Var);
        viewB.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(uk1Var));
        return uk1Var;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [dl1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [dl1] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [dl1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [s16] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    public final dl1 k() {
        dl1 dl1Var;
        ?? A = this.a0;
        if (A == 0) {
            A = sz7.a(this);
            if (A == 0) {
                Object parent = getParent();
                A = A;
                while (A == 0 && (parent instanceof View)) {
                    View view = (View) parent;
                    dl1 dl1VarA = sz7.a(view);
                    parent = s09.b(view);
                    A = dl1VarA;
                }
            }
            p16 p16Var = p16.V;
            if (A != 0) {
                ?? r3 = (!(A instanceof s16) || ((p16) ((s16) A).u.getValue()).compareTo(p16Var) > 0) ? A : 0;
                if (r3 != 0) {
                    this.U = new WeakReference(r3);
                }
            } else {
                A = 0;
            }
            if (A == 0) {
                WeakReference weakReference = this.U;
                if (weakReference == null || (dl1Var = (dl1) weakReference.get()) == null) {
                    A = 0;
                } else {
                    boolean z = dl1Var instanceof s16;
                    A = dl1Var;
                    if (z) {
                        int iCompareTo = ((p16) ((s16) dl1Var).u.getValue()).compareTo(p16Var);
                        A = dl1Var;
                        if (iCompareTo <= 0) {
                            A = 0;
                        }
                    }
                }
                if (A == 0) {
                    A = sz7.b(this);
                    ?? r2 = ((p16) A.u.getValue()).compareTo(p16Var) > 0 ? A : 0;
                    if (r2 != 0) {
                        this.U = new WeakReference(r2);
                    }
                }
            }
        }
        return A;
    }

    public final uk1 l(View view, uk1 uk1Var) {
        dl1 dl1VarK = k();
        fc4 fc4VarB = b19.b(view);
        ju7 ju7VarA = g19.a(view);
        ab6 ab6VarF = d19.f(view);
        if (dl1VarK == uk1Var.c() && fc4VarB == uk1Var.d()) {
            uk1Var.g();
            if (ju7VarA == uk1Var.f) {
                uk1Var.g();
                ab6 ab6Var = uk1Var.e;
                ab6Var.getClass();
                if (ab6VarF == ab6Var) {
                    return uk1Var;
                }
            }
        }
        if (dl1VarK.j() != uk1Var.c().j()) {
            e();
        }
        if (fc4VarB == null) {
            fc4VarB = uk1Var.d();
        }
        fc4 fc4Var = fc4VarB;
        if (ab6VarF == null) {
            uk1Var.g();
            ab6VarF = uk1Var.e;
            ab6VarF.getClass();
        }
        uk1 uk1Var2 = new uk1(uk1Var, view, dl1VarK, fc4Var, ab6VarF, ju7VarA);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(uk1Var2));
        return uk1Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hy4 hy4Var = sz7.a;
        Object objB = s09.b(this);
        View view = this;
        while (objB instanceof View) {
            View view2 = (View) objB;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objB = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new b0(0, this));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        g();
        i(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX INFO: renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m1setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, new kv(i));
    }

    public final void setComposeViewContext$ui(uk1 uk1Var) {
        if (this.b0 != uk1Var) {
            if (uk1Var == null) {
                e();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                uc ucVar = childAt instanceof uc ? (uc) childAt : null;
                if (ucVar != null) {
                    if (ucVar.getCoroutineContext() != uk1Var.c().j()) {
                        e();
                    }
                    ucVar.setComposeViewContext(uk1Var);
                }
            }
            this.b0 = uk1Var;
        }
    }

    public final void setParentCompositionContext(dl1 dl1Var) {
        setParentContext(dl1Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.d0 = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((uc) ((of5) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.f0 = true;
    }

    public final void setViewCompositionStrategy(xt7 xt7Var) {
        x83 x83Var = this.c0;
        if (x83Var != null) {
            x83Var.c();
        }
        this.c0 = xt7Var.g(this);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        c();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        c();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        c();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
