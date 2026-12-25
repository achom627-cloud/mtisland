package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.pryshedko.mtisland.R;
import defpackage.a3a;
import defpackage.cp;
import defpackage.dp;
import defpackage.dq;
import defpackage.f47;
import defpackage.fg7;
import defpackage.gg7;
import defpackage.hg7;
import defpackage.i96;
import defpackage.ic1;
import defpackage.ig7;
import defpackage.iz5;
import defpackage.j3;
import defpackage.jg7;
import defpackage.kg7;
import defpackage.l73;
import defpackage.mg7;
import defpackage.o83;
import defpackage.og7;
import defpackage.pg7;
import defpackage.rc;
import defpackage.tt7;
import defpackage.uu4;
import defpackage.vt7;
import defpackage.wp4;
import defpackage.x2;
import defpackage.x82;
import defpackage.zm4;
import defpackage.zp4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public final ArrayList A0;
    public final ArrayList B0;
    public final int[] C0;
    public final ic1 D0;
    public ArrayList E0;
    public final o83 F0;
    public og7 G0;
    public j3 H0;
    public hg7 I0;
    public boolean J0;
    public OnBackInvokedCallback K0;
    public OnBackInvokedDispatcher L0;
    public boolean M0;
    public final rc N0;
    public ActionMenuView U;
    public dq V;
    public dq W;
    public cp a0;
    public dp b0;
    public final Drawable c0;
    public final CharSequence d0;
    public cp e0;
    public View f0;
    public Context g0;
    public int h0;
    public int i0;
    public int j0;
    public final int k0;
    public final int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public i96 q0;
    public int r0;
    public int s0;
    public final int t0;
    public CharSequence u0;
    public CharSequence v0;
    public ColorStateList w0;
    public ColorStateList x0;
    public boolean y0;
    public boolean z0;

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t0 = 8388627;
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new int[2];
        this.D0 = new ic1(new fg7(this, 1));
        this.E0 = new ArrayList();
        this.F0 = new o83(this);
        this.N0 = new rc(14, this);
        Context context2 = getContext();
        int[] iArr = iz5.w;
        uu4 uu4VarS = uu4.S(context2, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        WeakHashMap weakHashMap = vt7.a;
        tt7.b(this, context, iArr, attributeSet, typedArray, i, 0);
        TypedArray typedArray2 = (TypedArray) uu4VarS.W;
        this.i0 = typedArray2.getResourceId(28, 0);
        this.j0 = typedArray2.getResourceId(19, 0);
        this.t0 = typedArray2.getInteger(0, 8388627);
        this.k0 = typedArray2.getInteger(2, 48);
        int dimensionPixelOffset = typedArray2.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray2.hasValue(27) ? typedArray2.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.p0 = dimensionPixelOffset;
        this.o0 = dimensionPixelOffset;
        this.n0 = dimensionPixelOffset;
        this.m0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray2.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.m0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray2.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.n0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray2.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.o0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray2.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.p0 = dimensionPixelOffset5;
        }
        this.l0 = typedArray2.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray2.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray2.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray2.getDimensionPixelSize(8, 0);
        d();
        i96 i96Var = this.q0;
        i96Var.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            i96Var.e = dimensionPixelSize;
            i96Var.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            i96Var.f = dimensionPixelSize2;
            i96Var.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            i96Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.r0 = typedArray2.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.s0 = typedArray2.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.c0 = uu4VarS.C(4);
        this.d0 = typedArray2.getText(3);
        CharSequence text = typedArray2.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray2.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.g0 = getContext();
        setPopupTheme(typedArray2.getResourceId(17, 0));
        Drawable drawableC = uu4VarS.C(16);
        if (drawableC != null) {
            setNavigationIcon(drawableC);
        }
        CharSequence text3 = typedArray2.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableC2 = uu4VarS.C(11);
        if (drawableC2 != null) {
            setLogo(drawableC2);
        }
        CharSequence text4 = typedArray2.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray2.hasValue(29)) {
            setTitleTextColor(uu4VarS.B(29));
        }
        if (typedArray2.hasValue(20)) {
            setSubtitleTextColor(uu4VarS.B(20));
        }
        if (typedArray2.hasValue(14)) {
            getMenuInflater().inflate(typedArray2.getResourceId(14, 0), getMenu());
        }
        uu4VarS.T();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new f47(getContext());
    }

    public static ig7 h() {
        ig7 ig7Var = new ig7(-2, -2);
        ig7Var.b = 0;
        ig7Var.a = 8388627;
        return ig7Var;
    }

    public static ig7 i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof ig7;
        if (z) {
            ig7 ig7Var = (ig7) layoutParams;
            ig7 ig7Var2 = new ig7(ig7Var);
            ig7Var2.b = 0;
            ig7Var2.b = ig7Var.b;
            return ig7Var2;
        }
        if (z) {
            ig7 ig7Var3 = new ig7((ig7) layoutParams);
            ig7Var3.b = 0;
            return ig7Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ig7 ig7Var4 = new ig7(layoutParams);
            ig7Var4.b = 0;
            return ig7Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ig7 ig7Var5 = new ig7(marginLayoutParams);
        ig7Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) ig7Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) ig7Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) ig7Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) ig7Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return ig7Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                ig7 ig7Var = (ig7) childAt.getLayoutParams();
                if (ig7Var.b == 0 && s(childAt)) {
                    int i3 = ig7Var.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            ig7 ig7Var2 = (ig7) childAt2.getLayoutParams();
            if (ig7Var2.b == 0 && s(childAt2)) {
                int i5 = ig7Var2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        ig7 ig7VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            ig7VarI = h();
        } else {
            ig7VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (ig7) layoutParams;
        }
        ig7VarI.b = 1;
        if (!z || this.f0 == null) {
            addView(view, ig7VarI);
        } else {
            view.setLayoutParams(ig7VarI);
            this.B0.add(view);
        }
    }

    public final void c() {
        if (this.e0 == null) {
            cp cpVar = new cp(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.e0 = cpVar;
            cpVar.setImageDrawable(this.c0);
            this.e0.setContentDescription(this.d0);
            ig7 ig7VarH = h();
            ig7VarH.a = (this.k0 & 112) | 8388611;
            ig7VarH.b = 2;
            this.e0.setLayoutParams(ig7VarH);
            this.e0.setOnClickListener(new x2(2, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof ig7);
    }

    public final void d() {
        if (this.q0 == null) {
            i96 i96Var = new i96();
            i96Var.a = 0;
            i96Var.b = 0;
            i96Var.c = Integer.MIN_VALUE;
            i96Var.d = Integer.MIN_VALUE;
            i96Var.e = 0;
            i96Var.f = 0;
            i96Var.g = false;
            i96Var.h = false;
            this.q0 = i96Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.U;
        if (actionMenuView.m0 == null) {
            wp4 wp4Var = (wp4) actionMenuView.getMenu();
            if (this.I0 == null) {
                this.I0 = new hg7(this);
            }
            this.U.setExpandedActionViewsExclusive(true);
            wp4Var.b(this.I0, this.g0);
            t();
        }
    }

    public final void f() {
        if (this.U == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.U = actionMenuView;
            actionMenuView.setPopupTheme(this.h0);
            this.U.setOnMenuItemClickListener(this.F0);
            ActionMenuView actionMenuView2 = this.U;
            zm4 zm4Var = new zm4(this);
            actionMenuView2.getClass();
            actionMenuView2.r0 = zm4Var;
            ig7 ig7VarH = h();
            ig7VarH.a = (this.k0 & 112) | 8388613;
            this.U.setLayoutParams(ig7VarH);
            b(this.U, false);
        }
    }

    public final void g() {
        if (this.a0 == null) {
            this.a0 = new cp(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            ig7 ig7VarH = h();
            ig7VarH.a = (this.k0 & 112) | 8388611;
            this.a0.setLayoutParams(ig7VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ig7 ig7Var = new ig7(context, attributeSet);
        ig7Var.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iz5.b);
        ig7Var.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ig7Var.b = 0;
        return ig7Var;
    }

    public CharSequence getCollapseContentDescription() {
        cp cpVar = this.e0;
        if (cpVar != null) {
            return cpVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        cp cpVar = this.e0;
        if (cpVar != null) {
            return cpVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        i96 i96Var = this.q0;
        if (i96Var != null) {
            return i96Var.g ? i96Var.a : i96Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.s0;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        i96 i96Var = this.q0;
        if (i96Var != null) {
            return i96Var.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        i96 i96Var = this.q0;
        if (i96Var != null) {
            return i96Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        i96 i96Var = this.q0;
        if (i96Var != null) {
            return i96Var.g ? i96Var.b : i96Var.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.r0;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        wp4 wp4Var;
        ActionMenuView actionMenuView = this.U;
        return (actionMenuView == null || (wp4Var = actionMenuView.m0) == null || !wp4Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.s0, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.r0, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        dp dpVar = this.b0;
        if (dpVar != null) {
            return dpVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        dp dpVar = this.b0;
        if (dpVar != null) {
            return dpVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.U.getMenu();
    }

    public View getNavButtonView() {
        return this.a0;
    }

    public CharSequence getNavigationContentDescription() {
        cp cpVar = this.a0;
        if (cpVar != null) {
            return cpVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        cp cpVar = this.a0;
        if (cpVar != null) {
            return cpVar.getDrawable();
        }
        return null;
    }

    public j3 getOuterActionMenuPresenter() {
        return this.H0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.U.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.g0;
    }

    public int getPopupTheme() {
        return this.h0;
    }

    public CharSequence getSubtitle() {
        return this.v0;
    }

    public final TextView getSubtitleTextView() {
        return this.W;
    }

    public CharSequence getTitle() {
        return this.u0;
    }

    public int getTitleMarginBottom() {
        return this.p0;
    }

    public int getTitleMarginEnd() {
        return this.n0;
    }

    public int getTitleMarginStart() {
        return this.m0;
    }

    public int getTitleMarginTop() {
        return this.o0;
    }

    public final TextView getTitleTextView() {
        return this.V;
    }

    public x82 getWrapper() {
        Drawable drawable;
        if (this.G0 == null) {
            og7 og7Var = new og7();
            og7Var.n = 0;
            og7Var.a = this;
            og7Var.h = getTitle();
            og7Var.i = getSubtitle();
            og7Var.g = og7Var.h != null;
            og7Var.f = getNavigationIcon();
            uu4 uu4VarS = uu4.S(getContext(), null, iz5.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) uu4VarS.W;
            og7Var.o = uu4VarS.C(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                og7Var.g = true;
                og7Var.h = text;
                if ((og7Var.b & 8) != 0) {
                    setTitle(text);
                    if (og7Var.g) {
                        vt7.c(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                og7Var.i = text2;
                if ((og7Var.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableC = uu4VarS.C(20);
            if (drawableC != null) {
                og7Var.e = drawableC;
                og7Var.c();
            }
            Drawable drawableC2 = uu4VarS.C(17);
            if (drawableC2 != null) {
                og7Var.d = drawableC2;
                og7Var.c();
            }
            if (og7Var.f == null && (drawable = og7Var.o) != null) {
                og7Var.f = drawable;
                if ((og7Var.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            og7Var.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = og7Var.c;
                if (view != null && (og7Var.b & 16) != 0) {
                    removeView(view);
                }
                og7Var.c = viewInflate;
                if (viewInflate != null && (og7Var.b & 16) != 0) {
                    addView(viewInflate);
                }
                og7Var.a(og7Var.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.q0.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.i0 = resourceId2;
                dq dqVar = this.V;
                if (dqVar != null) {
                    dqVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.j0 = resourceId3;
                dq dqVar2 = this.W;
                if (dqVar2 != null) {
                    dqVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            uu4VarS.T();
            if (R.string.abc_action_bar_up_description != og7Var.n) {
                og7Var.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = og7Var.n;
                    og7Var.j = i != 0 ? getContext().getString(i) : null;
                    og7Var.b();
                }
            }
            og7Var.j = getNavigationContentDescription();
            setNavigationOnClickListener(new mg7(og7Var));
            this.G0 = og7Var;
        }
        return this.G0;
    }

    public final int j(View view, int i) {
        ig7 ig7Var = (ig7) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = ig7Var.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.t0 & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) ig7Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) ig7Var).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) ig7Var).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final void m() {
        ArrayList arrayList = this.E0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.D0.W).iterator();
        while (it.hasNext()) {
            ((l73) it.next()).a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.E0 = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.B0.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        ig7 ig7Var = (ig7) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) ig7Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) ig7Var).rightMargin + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.N0);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.z0 = false;
        }
        if (!this.z0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.z0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.z0 = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0270  */
    /* JADX WARN: Code duplicated, block: B:105:0x0273  */
    /* JADX WARN: Code duplicated, block: B:108:0x0285 A[LOOP:0: B:107:0x0283->B:108:0x0285, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x029d A[LOOP:1: B:110:0x029b->B:111:0x029d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd A[LOOP:2: B:113:0x02bb->B:114:0x02bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0303 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0305  */
    /* JADX WARN: Code duplicated, block: B:120:0x0309  */
    /* JADX WARN: Code duplicated, block: B:123:0x0310 A[LOOP:3: B:122:0x030e->B:123:0x0310, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:56:0x0127  */
    /* JADX WARN: Code duplicated, block: B:59:0x0139  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0171  */
    /* JADX WARN: Code duplicated, block: B:75:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0193  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:89:0x0203  */
    /* JADX WARN: Code duplicated, block: B:91:0x0206  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:96:0x0214  */
    /* JADX WARN: Code duplicated, block: B:99:0x0228  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iO;
        int iP;
        int iMax;
        int iMin;
        boolean zS;
        boolean zS2;
        int measuredHeight;
        dq dqVar;
        dq dqVar2;
        ig7 ig7Var;
        ig7 ig7Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int paddingTop;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int size;
        int iO2;
        int i18;
        int size2;
        int i19;
        int i20;
        int size3;
        int i21;
        int i22;
        int measuredWidth;
        int i23;
        int i24;
        int i25;
        int size4;
        dp dpVar;
        View view;
        ActionMenuView actionMenuView;
        cp cpVar;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.C0;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = vt7.a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (s(this.a0)) {
            cp cpVar2 = this.a0;
            if (z3) {
                iP = p(cpVar2, i26, iMin2, iArr);
                iO = paddingLeft;
            } else {
                iO = o(cpVar2, paddingLeft, iMin2, iArr);
            }
            if (s(this.e0)) {
                cpVar = this.e0;
                if (z3) {
                    iP = p(cpVar, iP, iMin2, iArr);
                } else {
                    iO = o(cpVar, iO, iMin2, iArr);
                }
            }
            if (s(this.U)) {
                actionMenuView = this.U;
                if (z3) {
                    iO = o(actionMenuView, iO, iMin2, iArr);
                } else {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iO);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iP));
            iMax = Math.max(iO, currentContentInsetLeft);
            iMin = Math.min(iP, i26 - currentContentInsetRight);
            if (s(this.f0)) {
                view = this.f0;
                if (z3) {
                    iMin = p(view, iMin, iMin2, iArr);
                } else {
                    iMax = o(view, iMax, iMin2, iArr);
                }
            }
            if (s(this.b0)) {
                dpVar = this.b0;
                if (z3) {
                    iMin = p(dpVar, iMin, iMin2, iArr);
                } else {
                    iMax = o(dpVar, iMax, iMin2, iArr);
                }
            }
            zS = s(this.V);
            zS2 = s(this.W);
            if (zS) {
                ig7 ig7Var3 = (ig7) this.V.getLayoutParams();
                measuredHeight = this.V.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ig7Var3).topMargin + ((ViewGroup.MarginLayoutParams) ig7Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zS2) {
                ig7 ig7Var4 = (ig7) this.W.getLayoutParams();
                measuredHeight = this.W.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ig7Var4).topMargin + ((ViewGroup.MarginLayoutParams) ig7Var4).bottomMargin + measuredHeight;
            }
            if (zS || zS2) {
                if (zS) {
                    dqVar = this.V;
                } else {
                    dqVar = this.W;
                }
                if (zS2) {
                    dqVar2 = this.W;
                } else {
                    dqVar2 = this.V;
                }
                ig7Var = (ig7) dqVar.getLayoutParams();
                ig7Var2 = (ig7) dqVar2.getLayoutParams();
                i5 = measuredHeight;
                z2 = (!zS && this.V.getMeasuredWidth() > 0) || (zS2 && this.W.getMeasuredWidth() > 0);
                i6 = this.t0 & 112;
                i7 = iMax;
                if (i6 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) ig7Var).topMargin + this.o0;
                } else if (i6 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) ig7Var).topMargin + this.o0;
                    if (iMax2 < i14) {
                        iMax2 = i14;
                    } else {
                        i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                        i16 = ((ViewGroup.MarginLayoutParams) ig7Var).bottomMargin;
                        i17 = this.p0;
                        if (i15 < i16 + i17) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) ig7Var2).bottomMargin + i17) - i15));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) ig7Var2).bottomMargin) - this.p0) - i5;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.m0;
                    } else {
                        i11 = 0;
                    }
                    int i27 = i11 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zS) {
                        ig7 ig7Var5 = (ig7) this.V.getLayoutParams();
                        int measuredWidth2 = iMin - this.V.getMeasuredWidth();
                        int measuredHeight2 = this.V.getMeasuredHeight() + paddingTop;
                        this.V.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth2 - this.n0;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) ig7Var5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zS2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ig7) this.W.getLayoutParams())).topMargin;
                        this.W.layout(iMin - this.W.getMeasuredWidth(), i28, iMin, this.W.getMeasuredHeight() + i28);
                        i13 = iMin - this.n0;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = i7;
                } else {
                    if (z2) {
                        i8 = this.m0;
                    } else {
                        i8 = 0;
                    }
                    int i29 = i8 - iArr[0];
                    iMax = Math.max(0, i29) + i7;
                    iArr[0] = Math.max(0, -i29);
                    if (zS) {
                        ig7 ig7Var6 = (ig7) this.V.getLayoutParams();
                        int measuredWidth3 = this.V.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.V.getMeasuredHeight() + paddingTop;
                        this.V.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i9 = measuredWidth3 + this.n0;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) ig7Var6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zS2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ig7) this.W.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.W.getMeasuredWidth() + iMax;
                        this.W.layout(iMax, i30, measuredWidth4, this.W.getMeasuredHeight() + i30);
                        i10 = measuredWidth4 + this.n0;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
            }
            arrayList = this.A0;
            a(3, arrayList);
            size = arrayList.size();
            iO2 = iMax;
            for (i18 = 0; i18 < size; i18++) {
                iO2 = o((View) arrayList.get(i18), iO2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i19 = 0; i19 < size2; i19++) {
                iMin = p((View) arrayList.get(i19), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i31 = iArr[0];
            i20 = iArr[1];
            size3 = arrayList.size();
            i21 = i31;
            i22 = 0;
            measuredWidth = 0;
            while (i22 < size3) {
                View view2 = (View) arrayList.get(i22);
                ig7 ig7Var7 = (ig7) view2.getLayoutParams();
                int i32 = i20;
                int i33 = ((ViewGroup.MarginLayoutParams) ig7Var7).leftMargin - i21;
                int i34 = ((ViewGroup.MarginLayoutParams) ig7Var7).rightMargin - i32;
                int iMax3 = Math.max(0, i33);
                int iMax4 = Math.max(0, i34);
                int iMax5 = Math.max(0, -i33);
                int iMax6 = Math.max(0, -i34);
                measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                i22++;
                i21 = iMax5;
                i20 = iMax6;
            }
            i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i25 = measuredWidth + i24;
            if (i24 >= iO2) {
                if (i25 > iMin) {
                    iO2 = i24 - (i25 - iMin);
                } else {
                    iO2 = i24;
                }
            }
            size4 = arrayList.size();
            for (i23 = 0; i23 < size4; i23++) {
                iO2 = o((View) arrayList.get(i23), iO2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iO = paddingLeft;
        iP = i26;
        if (s(this.e0)) {
            cpVar = this.e0;
            if (z3) {
                iP = p(cpVar, iP, iMin2, iArr);
            } else {
                iO = o(cpVar, iO, iMin2, iArr);
            }
        }
        if (s(this.U)) {
            actionMenuView = this.U;
            if (z3) {
                iO = o(actionMenuView, iO, iMin2, iArr);
            } else {
                iP = p(actionMenuView, iP, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iO);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iP));
        iMax = Math.max(iO, currentContentInsetLeft2);
        iMin = Math.min(iP, i26 - currentContentInsetRight2);
        if (s(this.f0)) {
            view = this.f0;
            if (z3) {
                iMin = p(view, iMin, iMin2, iArr);
            } else {
                iMax = o(view, iMax, iMin2, iArr);
            }
        }
        if (s(this.b0)) {
            dpVar = this.b0;
            if (z3) {
                iMin = p(dpVar, iMin, iMin2, iArr);
            } else {
                iMax = o(dpVar, iMax, iMin2, iArr);
            }
        }
        zS = s(this.V);
        zS2 = s(this.W);
        if (zS) {
            ig7 ig7Var8 = (ig7) this.V.getLayoutParams();
            measuredHeight = this.V.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ig7Var8).topMargin + ((ViewGroup.MarginLayoutParams) ig7Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zS2) {
            ig7 ig7Var9 = (ig7) this.W.getLayoutParams();
            measuredHeight = this.W.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ig7Var9).topMargin + ((ViewGroup.MarginLayoutParams) ig7Var9).bottomMargin + measuredHeight;
        }
        if (zS) {
            if (zS) {
                dqVar = this.V;
            } else {
                dqVar = this.W;
            }
            if (zS2) {
                dqVar2 = this.W;
            } else {
                dqVar2 = this.V;
            }
            ig7Var = (ig7) dqVar.getLayoutParams();
            ig7Var2 = (ig7) dqVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zS) {
            }
            i6 = this.t0 & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) ig7Var).topMargin + this.o0;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) ig7Var).topMargin + this.o0;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) ig7Var).bottomMargin;
                    i17 = this.p0;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) ig7Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) ig7Var2).bottomMargin) - this.p0) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.m0;
                } else {
                    i11 = 0;
                }
                int i210 = i11 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zS) {
                    ig7 ig7Var10 = (ig7) this.V.getLayoutParams();
                    int measuredWidth5 = iMin - this.V.getMeasuredWidth();
                    int measuredHeight4 = this.V.getMeasuredHeight() + paddingTop;
                    this.V.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth5 - this.n0;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) ig7Var10).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zS2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ig7) this.W.getLayoutParams())).topMargin;
                    this.W.layout(iMin - this.W.getMeasuredWidth(), i211, iMin, this.W.getMeasuredHeight() + i211);
                    i13 = iMin - this.n0;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.m0;
                } else {
                    i8 = 0;
                }
                int i212 = i8 - iArr[0];
                iMax = Math.max(0, i212) + i7;
                iArr[0] = Math.max(0, -i212);
                if (zS) {
                    ig7 ig7Var11 = (ig7) this.V.getLayoutParams();
                    int measuredWidth6 = this.V.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.V.getMeasuredHeight() + paddingTop;
                    this.V.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i9 = measuredWidth6 + this.n0;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) ig7Var11).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zS2) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ig7) this.W.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.W.getMeasuredWidth() + iMax;
                    this.W.layout(iMax, i35, measuredWidth7, this.W.getMeasuredHeight() + i35);
                    i10 = measuredWidth7 + this.n0;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zS) {
                dqVar = this.V;
            } else {
                dqVar = this.W;
            }
            if (zS2) {
                dqVar2 = this.W;
            } else {
                dqVar2 = this.V;
            }
            ig7Var = (ig7) dqVar.getLayoutParams();
            ig7Var2 = (ig7) dqVar2.getLayoutParams();
            i5 = measuredHeight;
            if (zS) {
            }
            i6 = this.t0 & 112;
            i7 = iMax;
            if (i6 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) ig7Var).topMargin + this.o0;
            } else if (i6 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i5) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) ig7Var).topMargin + this.o0;
                if (iMax2 < i14) {
                    iMax2 = i14;
                } else {
                    i15 = (((height - paddingBottom) - i5) - iMax2) - paddingTop2;
                    i16 = ((ViewGroup.MarginLayoutParams) ig7Var).bottomMargin;
                    i17 = this.p0;
                    if (i15 < i16 + i17) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) ig7Var2).bottomMargin + i17) - i15));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) ig7Var2).bottomMargin) - this.p0) - i5;
            }
            if (z3) {
                if (z2) {
                    i11 = this.m0;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zS) {
                    ig7 ig7Var12 = (ig7) this.V.getLayoutParams();
                    int measuredWidth8 = iMin - this.V.getMeasuredWidth();
                    int measuredHeight6 = this.V.getMeasuredHeight() + paddingTop;
                    this.V.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth8 - this.n0;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) ig7Var12).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zS2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ig7) this.W.getLayoutParams())).topMargin;
                    this.W.layout(iMin - this.W.getMeasuredWidth(), i214, iMin, this.W.getMeasuredHeight() + i214);
                    i13 = iMin - this.n0;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = i7;
            } else {
                if (z2) {
                    i8 = this.m0;
                } else {
                    i8 = 0;
                }
                int i215 = i8 - iArr[0];
                iMax = Math.max(0, i215) + i7;
                iArr[0] = Math.max(0, -i215);
                if (zS) {
                    ig7 ig7Var13 = (ig7) this.V.getLayoutParams();
                    int measuredWidth9 = this.V.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.V.getMeasuredHeight() + paddingTop;
                    this.V.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i9 = measuredWidth9 + this.n0;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) ig7Var13).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zS2) {
                    int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ig7) this.W.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.W.getMeasuredWidth() + iMax;
                    this.W.layout(iMax, i36, measuredWidth10, this.W.getMeasuredHeight() + i36);
                    i10 = measuredWidth10 + this.n0;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        arrayList = this.A0;
        a(3, arrayList);
        size = arrayList.size();
        iO2 = iMax;
        while (i18 < size) {
            iO2 = o((View) arrayList.get(i18), iO2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i19 < size2) {
            iMin = p((View) arrayList.get(i19), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i37 = iArr[0];
        i20 = iArr[1];
        size3 = arrayList.size();
        i21 = i37;
        i22 = 0;
        measuredWidth = 0;
        while (i22 < size3) {
            View view3 = (View) arrayList.get(i22);
            ig7 ig7Var14 = (ig7) view3.getLayoutParams();
            int i38 = i20;
            int i39 = ((ViewGroup.MarginLayoutParams) ig7Var14).leftMargin - i21;
            int i310 = ((ViewGroup.MarginLayoutParams) ig7Var14).rightMargin - i38;
            int iMax7 = Math.max(0, i39);
            int iMax8 = Math.max(0, i310);
            int iMax9 = Math.max(0, -i39);
            int iMax10 = Math.max(0, -i310);
            measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
            i22++;
            i21 = iMax9;
            i20 = iMax10;
        }
        i24 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i25 = measuredWidth + i24;
        if (i24 >= iO2) {
            if (i25 > iMin) {
                iO2 = i24 - (i25 - iMin);
            } else {
                iO2 = i24;
            }
        }
        size4 = arrayList.size();
        while (i23 < size4) {
            iO2 = o((View) arrayList.get(i23), iO2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (s(this.a0)) {
            r(this.a0, i, 0, i2, this.l0);
            iK = k(this.a0) + this.a0.getMeasuredWidth();
            iMax = Math.max(0, l(this.a0) + this.a0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.a0.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (s(this.e0)) {
            r(this.e0, i, 0, i2, this.l0);
            iK = k(this.e0) + this.e0.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.e0) + this.e0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.e0.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.C0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (s(this.U)) {
            r(this.U, i, iMax3, i2, this.l0);
            iK2 = k(this.U) + this.U.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.U) + this.U.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.U.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (s(this.f0)) {
            iMax5 += q(this.f0, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.f0) + this.f0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f0.getMeasuredState());
        }
        if (s(this.b0)) {
            iMax5 += q(this.b0, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.b0) + this.b0.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.b0.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((ig7) childAt.getLayoutParams()).b == 0 && s(childAt)) {
                iMax5 += q(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.o0 + this.p0;
        int i7 = this.m0 + this.n0;
        if (s(this.V)) {
            q(this.V, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.V) + this.V.getMeasuredWidth();
            iL = l(this.V) + this.V.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.V.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (s(this.W)) {
            iMax2 = Math.max(iMax2, q(this.W, i, i5 + i7, i2, i6 + iL, iArr));
            iL += l(this.W) + this.W.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.W.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.J0) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (s(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof kg7)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kg7 kg7Var = (kg7) parcelable;
        super.onRestoreInstanceState(kg7Var.U);
        ActionMenuView actionMenuView = this.U;
        wp4 wp4Var = actionMenuView != null ? actionMenuView.m0 : null;
        int i = kg7Var.W;
        if (i != 0 && this.I0 != null && wp4Var != null && (menuItemFindItem = wp4Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (kg7Var.X) {
            rc rcVar = this.N0;
            removeCallbacks(rcVar);
            post(rcVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        i96 i96Var = this.q0;
        boolean z = i == 1;
        if (z == i96Var.g) {
            return;
        }
        i96Var.g = z;
        if (!i96Var.h) {
            i96Var.a = i96Var.e;
            i96Var.b = i96Var.f;
            return;
        }
        if (z) {
            int i2 = i96Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = i96Var.e;
            }
            i96Var.a = i2;
            int i3 = i96Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = i96Var.f;
            }
            i96Var.b = i3;
            return;
        }
        int i4 = i96Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = i96Var.e;
        }
        i96Var.a = i4;
        int i5 = i96Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = i96Var.f;
        }
        i96Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        j3 j3Var;
        zp4 zp4Var;
        kg7 kg7Var = new kg7(super.onSaveInstanceState());
        hg7 hg7Var = this.I0;
        if (hg7Var != null && (zp4Var = hg7Var.V) != null) {
            kg7Var.W = zp4Var.a;
        }
        ActionMenuView actionMenuView = this.U;
        kg7Var.X = (actionMenuView == null || (j3Var = actionMenuView.q0) == null || !j3Var.h()) ? false : true;
        return kg7Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.y0 = false;
        }
        if (!this.y0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.y0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.y0 = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        ig7 ig7Var = (ig7) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) ig7Var).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) ig7Var).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.M0 != z) {
            this.M0 = z;
            t();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        cp cpVar = this.e0;
        if (cpVar != null) {
            cpVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.e0.setImageDrawable(drawable);
        } else {
            cp cpVar = this.e0;
            if (cpVar != null) {
                cpVar.setImageDrawable(this.c0);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.J0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.s0) {
            this.s0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.r0) {
            this.r0 = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        dp dpVar = this.b0;
        if (drawable != null) {
            if (dpVar == null) {
                this.b0 = new dp(getContext(), null, 0);
            }
            if (!n(this.b0)) {
                b(this.b0, true);
            }
        } else if (dpVar != null && n(dpVar)) {
            removeView(this.b0);
            this.B0.remove(this.b0);
        }
        dp dpVar2 = this.b0;
        if (dpVar2 != null) {
            dpVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.b0 == null) {
            this.b0 = new dp(getContext(), null, 0);
        }
        dp dpVar = this.b0;
        if (dpVar != null) {
            dpVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        cp cpVar = this.a0;
        if (cpVar != null) {
            cpVar.setContentDescription(charSequence);
            pg7.a(this.a0, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.a0)) {
                b(this.a0, true);
            }
        } else {
            cp cpVar = this.a0;
            if (cpVar != null && n(cpVar)) {
                removeView(this.a0);
                this.B0.remove(this.a0);
            }
        }
        cp cpVar2 = this.a0;
        if (cpVar2 != null) {
            cpVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.a0.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.U.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.h0 != i) {
            this.h0 = i;
            if (i == 0) {
                this.g0 = getContext();
            } else {
                this.g0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        dq dqVar = this.W;
        if (!zIsEmpty) {
            if (dqVar == null) {
                Context context = getContext();
                dq dqVar2 = new dq(context, null);
                this.W = dqVar2;
                dqVar2.setSingleLine();
                this.W.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.j0;
                if (i != 0) {
                    this.W.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.x0;
                if (colorStateList != null) {
                    this.W.setTextColor(colorStateList);
                }
            }
            if (!n(this.W)) {
                b(this.W, true);
            }
        } else if (dqVar != null && n(dqVar)) {
            removeView(this.W);
            this.B0.remove(this.W);
        }
        dq dqVar3 = this.W;
        if (dqVar3 != null) {
            dqVar3.setText(charSequence);
        }
        this.v0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.x0 = colorStateList;
        dq dqVar = this.W;
        if (dqVar != null) {
            dqVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        dq dqVar = this.V;
        if (!zIsEmpty) {
            if (dqVar == null) {
                Context context = getContext();
                dq dqVar2 = new dq(context, null);
                this.V = dqVar2;
                dqVar2.setSingleLine();
                this.V.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.i0;
                if (i != 0) {
                    this.V.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.w0;
                if (colorStateList != null) {
                    this.V.setTextColor(colorStateList);
                }
            }
            if (!n(this.V)) {
                b(this.V, true);
            }
        } else if (dqVar != null && n(dqVar)) {
            removeView(this.V);
            this.B0.remove(this.V);
        }
        dq dqVar3 = this.V;
        if (dqVar3 != null) {
            dqVar3.setText(charSequence);
        }
        this.u0 = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.p0 = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.n0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.m0 = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.o0 = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.w0 = colorStateList;
        dq dqVar = this.V;
        if (dqVar != null) {
            dqVar.setTextColor(colorStateList);
        }
    }

    public final void t() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = gg7.a(this);
            hg7 hg7Var = this.I0;
            int i = 0;
            boolean z = (hg7Var == null || hg7Var.V == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.M0) ? false : true;
            if (z && this.L0 == null) {
                if (this.K0 == null) {
                    this.K0 = gg7.b(new fg7(this, i));
                }
                gg7.c(onBackInvokedDispatcherA, this.K0);
                this.L0 = onBackInvokedDispatcherA;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.L0) == null) {
                return;
            }
            gg7.d(onBackInvokedDispatcher, this.K0);
            this.L0 = null;
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(a3a.d(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(a3a.d(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(a3a.d(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    public void setOnMenuItemClickListener(jg7 jg7Var) {
    }
}
