package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import defpackage.fd4;
import defpackage.g3;
import defpackage.gd4;
import defpackage.i3;
import defpackage.i86;
import defpackage.j3;
import defpackage.k3;
import defpackage.k6a;
import defpackage.l3;
import defpackage.m3;
import defpackage.oq4;
import defpackage.vp4;
import defpackage.wp4;
import defpackage.zm4;
import defpackage.zp4;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends gd4 implements vp4, oq4 {
    public wp4 m0;
    public Context n0;
    public int o0;
    public boolean p0;
    public j3 q0;
    public zm4 r0;
    public boolean s0;
    public int t0;
    public final int u0;
    public final int v0;
    public m3 w0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.u0 = (int) (56.0f * f);
        this.v0 = (int) (f * 4.0f);
        this.n0 = context;
        this.o0 = 0;
    }

    public static l3 i() {
        l3 l3Var = new l3(-2, -2);
        l3Var.a = false;
        ((LinearLayout.LayoutParams) l3Var).gravity = 16;
        return l3Var;
    }

    public static l3 j(ViewGroup.LayoutParams layoutParams) {
        l3 l3Var;
        if (layoutParams == null) {
            return i();
        }
        if (layoutParams instanceof l3) {
            l3 l3Var2 = (l3) layoutParams;
            l3Var = new l3(l3Var2);
            l3Var.a = l3Var2.a;
        } else {
            l3Var = new l3(layoutParams);
        }
        if (((LinearLayout.LayoutParams) l3Var).gravity <= 0) {
            ((LinearLayout.LayoutParams) l3Var).gravity = 16;
        }
        return l3Var;
    }

    @Override // defpackage.vp4
    public final boolean a(zp4 zp4Var) {
        return this.m0.q(zp4Var, null, 0);
    }

    @Override // defpackage.oq4
    public final void b(wp4 wp4Var) {
        this.m0 = wp4Var;
    }

    @Override // defpackage.gd4, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof l3;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // defpackage.gd4
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ fd4 generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.gd4
    /* JADX INFO: renamed from: f */
    public final fd4 generateLayoutParams(AttributeSet attributeSet) {
        return new l3(getContext(), attributeSet);
    }

    @Override // defpackage.gd4
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ fd4 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    @Override // defpackage.gd4, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return i();
    }

    @Override // defpackage.gd4, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new l3(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.m0 == null) {
            Context context = getContext();
            wp4 wp4Var = new wp4(context);
            this.m0 = wp4Var;
            wp4Var.e = new i86(4, this);
            j3 j3Var = new j3(context);
            this.q0 = j3Var;
            j3Var.f0 = true;
            j3Var.g0 = true;
            j3Var.Y = new k6a(9);
            this.m0.b(j3Var, this.n0);
            j3 j3Var2 = this.q0;
            j3Var2.b0 = this;
            this.m0 = j3Var2.W;
        }
        return this.m0;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        j3 j3Var = this.q0;
        i3 i3Var = j3Var.c0;
        if (i3Var != null) {
            return i3Var.getDrawable();
        }
        if (j3Var.e0) {
            return j3Var.d0;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.o0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean k(int i) {
        boolean zB = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof k3)) {
            zB = ((k3) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof k3)) ? zB : ((k3) childAt2).c() | zB;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        j3 j3Var = this.q0;
        if (j3Var != null) {
            j3Var.f();
            if (this.q0.h()) {
                this.q0.c();
                this.q0.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j3 j3Var = this.q0;
        if (j3Var != null) {
            j3Var.c();
            g3 g3Var = j3Var.n0;
            if (g3Var == null || !g3Var.b()) {
                return;
            }
            g3Var.i.dismiss();
        }
    }

    @Override // defpackage.gd4, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int paddingLeft;
        if (!this.s0) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i5 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i6 = i3 - i;
        int paddingRight = (i6 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = getLayoutDirection() == 1;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                l3 l3Var = (l3) childAt.getLayoutParams();
                if (l3Var.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (k(i9)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z2) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) l3Var).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) l3Var).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i10 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i10, width, measuredHeight + i10);
                    paddingRight -= measuredWidth;
                    i7 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) l3Var).leftMargin) + ((LinearLayout.LayoutParams) l3Var).rightMargin;
                    k(i9);
                    i8++;
                }
            }
        }
        if (childCount == 1 && i7 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i11 = (i6 / 2) - (measuredWidth2 / 2);
            int i12 = i5 - (measuredHeight2 / 2);
            childAt2.layout(i11, i12, measuredWidth2 + i11, measuredHeight2 + i12);
            return;
        }
        int i13 = i8 - (i7 ^ 1);
        int iMax = Math.max(0, i13 > 0 ? paddingRight / i13 : 0);
        if (z2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                l3 l3Var2 = (l3) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !l3Var2.a) {
                    int i15 = width2 - ((LinearLayout.LayoutParams) l3Var2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i16 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i15 - measuredWidth3, i16, i15, measuredHeight3 + i16);
                    width2 = i15 - ((measuredWidth3 + ((LinearLayout.LayoutParams) l3Var2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt4 = getChildAt(i17);
            l3 l3Var3 = (l3) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !l3Var3.a) {
                int i18 = paddingLeft2 + ((LinearLayout.LayoutParams) l3Var3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth4, measuredHeight4 + i19);
                paddingLeft2 = measuredWidth4 + ((LinearLayout.LayoutParams) l3Var3).rightMargin + iMax + i18;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // defpackage.gd4, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        wp4 wp4Var;
        boolean z = this.s0;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.s0 = z2;
        if (z != z2) {
            this.t0 = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.s0 && (wp4Var = this.m0) != null && size != this.t0) {
            this.t0 = size;
            wp4Var.p(true);
        }
        int childCount = getChildCount();
        if (!this.s0 || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                l3 l3Var = (l3) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) l3Var).rightMargin = 0;
                ((LinearLayout.LayoutParams) l3Var).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.u0;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int iMax = 0;
        int i13 = 0;
        int iMax2 = 0;
        int i14 = 0;
        boolean z3 = false;
        int i15 = 0;
        long j = 0;
        while (true) {
            i3 = this.v0;
            if (i14 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i14);
            int i16 = size3;
            int i17 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i13++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                l3 l3Var2 = (l3) childAt.getLayoutParams();
                l3Var2.f = false;
                l3Var2.c = 0;
                l3Var2.b = 0;
                l3Var2.d = false;
                ((LinearLayout.LayoutParams) l3Var2).leftMargin = 0;
                ((LinearLayout.LayoutParams) l3Var2).rightMargin = 0;
                l3Var2.e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i18 = l3Var2.a ? 1 : i10;
                l3 l3Var3 = (l3) childAt.getLayoutParams();
                int i19 = i10;
                i5 = i12;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i17, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i18 <= 0 || (z5 && i18 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i18, Integer.MIN_VALUE), iMakeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                l3Var3.d = !l3Var3.a && z6;
                l3Var3.b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), iMakeMeasureSpec);
                iMax2 = Math.max(iMax2, i6);
                if (l3Var2.d) {
                    i15++;
                }
                if (l3Var2.a) {
                    z3 = true;
                }
                i10 = i19 - i6;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= (long) (1 << i14);
                }
            }
            i14++;
            size3 = i16;
            paddingBottom = i17;
            i12 = i5;
        }
        int i20 = size3;
        int i21 = i10;
        int i22 = i12;
        boolean z7 = z3 && i13 == 2;
        int i23 = i21;
        boolean z8 = false;
        while (true) {
            if (i15 <= 0 || i23 <= 0) {
                i4 = iMax;
                break;
            }
            int i24 = Integer.MAX_VALUE;
            long j2 = 0;
            int i25 = 0;
            int i26 = 0;
            while (i26 < childCount2) {
                int i27 = iMax;
                l3 l3Var4 = (l3) getChildAt(i26).getLayoutParams();
                boolean z9 = z7;
                if (l3Var4.d) {
                    int i28 = l3Var4.b;
                    if (i28 < i24) {
                        j2 = 1 << i26;
                        i24 = i28;
                        i25 = 1;
                    } else if (i28 == i24) {
                        j2 |= 1 << i26;
                        i25++;
                    }
                }
                i26++;
                z7 = z9;
                iMax = i27;
            }
            i4 = iMax;
            boolean z10 = z7;
            j |= j2;
            if (i25 > i23) {
                break;
            }
            int i29 = i24 + 1;
            int i30 = 0;
            while (i30 < childCount2) {
                View childAt2 = getChildAt(i30);
                l3 l3Var5 = (l3) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i30;
                if ((j2 & j3) != 0) {
                    if (z10 && l3Var5.e) {
                        r11 = 1;
                        r11 = 1;
                        if (i23 == 1) {
                            childAt2.setPadding(i3 + i22, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    l3Var5.b += r11;
                    l3Var5.f = r11;
                    i23--;
                } else if (l3Var5.b == i29) {
                    j |= j3;
                }
                i30++;
                z3 = z11;
            }
            z7 = z10;
            iMax = i4;
            z8 = true;
        }
        boolean z12 = !z3 && i13 == 1;
        if (i23 > 0 && j != 0 && (i23 < i13 - 1 || z12 || iMax2 > 1)) {
            float fBitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((l3) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                int i31 = childCount2 - 1;
                if ((j & ((long) (1 << i31))) != 0 && !((l3) getChildAt(i31).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i32 = fBitCount > 0.0f ? (int) ((i23 * i22) / fBitCount) : 0;
            boolean z13 = z8;
            for (int i33 = 0; i33 < childCount2; i33++) {
                if ((j & ((long) (1 << i33))) != 0) {
                    View childAt3 = getChildAt(i33);
                    l3 l3Var6 = (l3) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        l3Var6.c = i32;
                        l3Var6.f = true;
                        if (i33 == 0 && !l3Var6.e) {
                            ((LinearLayout.LayoutParams) l3Var6).leftMargin = (-i32) / 2;
                        }
                        z13 = true;
                    } else if (l3Var6.a) {
                        l3Var6.c = i32;
                        l3Var6.f = true;
                        ((LinearLayout.LayoutParams) l3Var6).rightMargin = (-i32) / 2;
                        z13 = true;
                    } else {
                        if (i33 != 0) {
                            ((LinearLayout.LayoutParams) l3Var6).leftMargin = i32 / 2;
                        }
                        if (i33 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) l3Var6).rightMargin = i32 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i34 = 0; i34 < childCount2; i34++) {
                View childAt4 = getChildAt(i34);
                l3 l3Var7 = (l3) childAt4.getLayoutParams();
                if (l3Var7.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((l3Var7.b * i22) + l3Var7.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i20);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.q0.k0 = z;
    }

    public void setOnMenuItemClickListener(m3 m3Var) {
        this.w0 = m3Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        j3 j3Var = this.q0;
        i3 i3Var = j3Var.c0;
        if (i3Var != null) {
            i3Var.setImageDrawable(drawable);
        } else {
            j3Var.e0 = true;
            j3Var.d0 = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.p0 = z;
    }

    public void setPopupTheme(int i) {
        if (this.o0 != i) {
            this.o0 = i;
            if (i == 0) {
                this.n0 = getContext();
            } else {
                this.n0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(j3 j3Var) {
        this.q0 = j3Var;
        j3Var.b0 = this;
        this.m0 = j3Var.W;
    }

    @Override // defpackage.gd4, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return j(layoutParams);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }
}
