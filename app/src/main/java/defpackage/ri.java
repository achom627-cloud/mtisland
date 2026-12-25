package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ri extends ViewGroup implements k25, fk1, pf5, va5 {
    public static final g1 x0 = new g1(21);
    public final b25 U;
    public final View V;
    public final of5 W;
    public x83 a0;
    public boolean b0;
    public x83 c0;
    public x83 d0;
    public lu4 e0;
    public z83 f0;
    public dc2 g0;
    public z83 h0;
    public fc4 i0;
    public ab6 j0;
    public final int[] k0;
    public long l0;
    public az7 m0;
    public z83 n0;
    public final mi o0;
    public final mi p0;
    public z83 q0;
    public final int[] r0;
    public int s0;
    public int t0;
    public final fy4 u0;
    public boolean v0;
    public final u64 w0;

    public ri(Context context, pa3 pa3Var, int i, b25 b25Var, View view, of5 of5Var) {
        super(context);
        this.U = b25Var;
        this.V = view;
        this.W = of5Var;
        hy4 hy4Var = sz7.a;
        setTag(R.id.androidx_compose_ui_view_composition_context, pa3Var);
        int i2 = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        zt7 zt7Var = (zt7) this;
        vt7.d(this, new oi(zt7Var, i2));
        qt7.b(this, this);
        this.a0 = new e4(12);
        this.c0 = new e4(12);
        this.d0 = new e4(12);
        iu4 iu4Var = iu4.b;
        this.e0 = iu4Var;
        this.g0 = la9.a();
        this.k0 = new int[2];
        this.l0 = 0L;
        this.o0 = new mi(zt7Var, i2);
        int i3 = 1;
        this.p0 = new mi(zt7Var, i3);
        this.r0 = new int[2];
        this.s0 = Integer.MIN_VALUE;
        this.t0 = Integer.MIN_VALUE;
        this.u0 = new fy4(2);
        u64 u64Var = new u64(3);
        u64Var.i0 = zt7Var;
        lu4 lu4VarB = pk6.b(kc9.g(iu4Var, oz3.a, b25Var), true, new g1(22));
        rq5 rq5Var = new rq5();
        rq5Var.b = new ki(zt7Var, 2);
        ng ngVar = new ng();
        ng ngVar2 = rq5Var.c;
        if (ngVar2 != null) {
            ngVar2.V = null;
        }
        rq5Var.c = ngVar;
        ngVar.V = rq5Var;
        setOnRequestDisallowInterceptTouchEvent$ui(ngVar);
        lu4 lu4VarC = ed9.c(d79.b(lu4VarB.c(rq5Var), new ni(zt7Var, u64Var, zt7Var)), new li(zt7Var, u64Var, i3)).c(new a80(new ki(zt7Var, i2)));
        u64Var.e0(this.e0.c(lu4VarC));
        this.f0 = new n(7, u64Var, lu4VarC);
        u64Var.a0(this.g0);
        this.h0 = new x(10, u64Var);
        u64Var.G0 = new li(zt7Var, u64Var, i2);
        u64Var.H0 = new ki(zt7Var, i3);
        u64Var.d0(new pi(zt7Var, u64Var));
        this.w0 = u64Var;
    }

    private final qf5 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            vv3.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((uc) this.W).getSnapshotObserver();
    }

    public static void j(zt7 zt7Var) {
        if (zt7Var.b0 && zt7Var.isAttachedToWindow() && zt7Var.V.getParent() == zt7Var) {
            qf5 snapshotObserver = zt7Var.getSnapshotObserver();
            snapshotObserver.a.d(zt7Var, x0, zt7Var.a0);
        }
    }

    public static final int k(zt7 zt7Var, int i, int i2, int i3) {
        if (i3 >= 0 || i == i2) {
            return View.MeasureSpec.makeMeasureSpec(xu9.c(i3, i, i2), 1073741824);
        }
        if (i3 != -2 || i2 == Integer.MAX_VALUE) {
            return (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    public static ow3 l(ow3 ow3Var, int i, int i2, int i3, int i4) {
        int i5 = ow3Var.a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = ow3Var.b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = ow3Var.c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = ow3Var.d - i4;
        return ow3.a(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    @Override // defpackage.pf5
    public final boolean D() {
        return isAttachedToWindow();
    }

    @Override // defpackage.j25
    public final void a(View view, View view2, int i, int i2) {
        fy4 fy4Var = this.u0;
        if (i2 == 1) {
            fy4Var.W = i;
        } else {
            fy4Var.V = i;
        }
    }

    @Override // defpackage.j25
    public final void b(View view, int i) {
        fy4 fy4Var = this.u0;
        if (i == 1) {
            fy4Var.W = 0;
        } else {
            fy4Var.V = 0;
        }
    }

    @Override // defpackage.k25
    public final void c(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.V.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            f25 f25Var = this.U.a;
            f25 f25VarY0 = f25Var != null ? f25Var.Y0() : null;
            long jS = f25VarY0 != null ? f25VarY0.S(i6, jFloatToRawIntBits, jFloatToRawIntBits2) : 0L;
            iArr[0] = ln4.i(Float.intBitsToFloat((int) (jS >> 32))) * (-1);
            iArr[1] = ln4.i(Float.intBitsToFloat((int) (jS & 4294967295L))) * (-1);
        }
    }

    @Override // defpackage.j25
    public final void d(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4, int i5) {
        if (this.V.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L);
            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(i3 * (-1.0f))) << 32) | (((long) Float.floatToRawIntBits(i4 * (-1.0f))) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            f25 f25Var = this.U.a;
            f25 f25VarY0 = f25Var != null ? f25Var.Y0() : null;
            if (f25VarY0 != null) {
                f25VarY0.S(i6, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
        }
    }

    @Override // defpackage.fk1
    public final void e() {
        this.d0.c();
    }

    @Override // defpackage.va5
    public final az7 f(View view, az7 az7Var) {
        this.m0 = new az7(az7Var);
        return m(az7Var);
    }

    @Override // defpackage.fk1
    public final void g() {
        this.c0.c();
        removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.r0;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final dc2 getDensity() {
        return this.g0;
    }

    public final View getInteropView() {
        return this.V;
    }

    public final u64 getLayoutNode() {
        return this.w0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.V.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final fc4 getLifecycleOwner() {
        return this.i0;
    }

    public final lu4 getModifier() {
        return this.e0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        fy4 fy4Var = this.u0;
        return fy4Var.W | fy4Var.V;
    }

    public final z83 getOnDensityChanged$ui() {
        return this.h0;
    }

    public final z83 getOnModifierChanged$ui() {
        return this.f0;
    }

    public final z83 getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.q0;
    }

    public final x83 getRelease() {
        return this.d0;
    }

    public final x83 getReset() {
        return this.c0;
    }

    public final ab6 getSavedStateRegistryOwner() {
        return this.j0;
    }

    public final x83 getUpdate() {
        return this.a0;
    }

    public final View getView() {
        return this.V;
    }

    @Override // defpackage.j25
    public final void h(int i, int i2, int i3, int[] iArr) {
        if (this.V.isNestedScrollingEnabled()) {
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(i2 * (-1.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits(i * (-1.0f))) << 32);
            int i4 = i3 == 0 ? 1 : 2;
            f25 f25Var = this.U.a;
            f25 f25VarY0 = f25Var != null ? f25Var.Y0() : null;
            long jU0 = f25VarY0 != null ? f25VarY0.u0(i4, jFloatToRawIntBits) : 0L;
            iArr[0] = ln4.i(Float.intBitsToFloat((int) (jU0 >> 32))) * (-1);
            iArr[1] = ln4.i(Float.intBitsToFloat((int) (jU0 & 4294967295L))) * (-1);
        }
    }

    @Override // defpackage.j25
    public final boolean i(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.v0) {
            this.w0.C();
            return null;
        }
        this.V.postOnAnimation(new jc(3, this.p0));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.V.isNestedScrollingEnabled();
    }

    public final az7 m(az7 az7Var) {
        xy7 xy7Var = az7Var.a;
        ow3 ow3VarI = xy7Var.i(-1);
        ow3 ow3Var = ow3.e;
        if (!ow3VarI.equals(ow3Var) || !xy7Var.j(-9).equals(ow3Var) || xy7Var.h() != null) {
            bw3 bw3Var = (bw3) this.w0.z0.d;
            if (bw3Var.W0.h0) {
                long jE = h6a.e(bw3Var.T(0L));
                int i = (int) (jE >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jE & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jS = g8a.d(bw3Var).S();
                int i3 = (int) (jS >> 32);
                int i4 = (int) (jS & 4294967295L);
                long j = bw3Var.W;
                long jE2 = h6a.e(bw3Var.T((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jE2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (4294967295L & jE2));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return az7Var.a.r(i, i2, i5, i7);
                }
            }
        }
        return az7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0.c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.v0) {
            this.w0.C();
        } else {
            this.V.postOnAnimation(new jc(3, this.p0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.V.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.V;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.s0 = i;
        this.t0 = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.V.isNestedScrollingEnabled()) {
            return false;
        }
        t7a.e(this.U.c(), null, null, new qi(z, this, po8.d(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.V.isNestedScrollingEnabled()) {
            return false;
        }
        t7a.e(this.U.c(), null, null, new k8(this, po8.d(f * (-1.0f), f2 * (-1.0f)), (rp1) null, 1), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        z83 z83Var = this.n0;
        if (z83Var == null) {
            return true;
        }
        z83Var.n(rect != null ? new x16(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        z83 z83Var = this.q0;
        if (z83Var != null) {
            z83Var.n(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(dc2 dc2Var) {
        if (dc2Var != this.g0) {
            this.g0 = dc2Var;
            z83 z83Var = this.h0;
            if (z83Var != null) {
                z83Var.n(dc2Var);
            }
        }
    }

    public final void setLifecycleOwner(fc4 fc4Var) {
        if (fc4Var != this.i0) {
            this.i0 = fc4Var;
            setTag(R.id.view_tree_lifecycle_owner, fc4Var);
        }
    }

    public final void setModifier(lu4 lu4Var) {
        if (lu4Var != this.e0) {
            this.e0 = lu4Var;
            z83 z83Var = this.f0;
            if (z83Var != null) {
                z83Var.n(lu4Var);
            }
        }
    }

    public final void setOnDensityChanged$ui(z83 z83Var) {
        this.h0 = z83Var;
    }

    public final void setOnModifierChanged$ui(z83 z83Var) {
        this.f0 = z83Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(z83 z83Var) {
        this.q0 = z83Var;
    }

    public final void setRelease(x83 x83Var) {
        this.d0 = x83Var;
    }

    public final void setReset(x83 x83Var) {
        this.c0 = x83Var;
    }

    public final void setSavedStateRegistryOwner(ab6 ab6Var) {
        if (ab6Var != this.j0) {
            this.j0 = ab6Var;
            setTag(R.id.view_tree_saved_state_registry_owner, ab6Var);
        }
    }

    public final void setUpdate(x83 x83Var) {
        this.a0 = x83Var;
        this.b0 = true;
        this.o0.c();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
