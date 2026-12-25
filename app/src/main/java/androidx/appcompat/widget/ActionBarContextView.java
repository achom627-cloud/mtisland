package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pryshedko.mtisland.R;
import defpackage.a3a;
import defpackage.ev2;
import defpackage.f;
import defpackage.g3;
import defpackage.iz5;
import defpackage.j3;
import defpackage.mu7;
import defpackage.n3;
import defpackage.oq4;
import defpackage.vt7;
import defpackage.wp4;
import defpackage.x2;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {
    public final f U;
    public final Context V;
    public ActionMenuView W;
    public j3 a0;
    public int b0;
    public mu7 c0;
    public boolean d0;
    public boolean e0;
    public CharSequence f0;
    public CharSequence g0;
    public View h0;
    public View i0;
    public View j0;
    public LinearLayout k0;
    public TextView l0;
    public TextView m0;
    public final int n0;
    public final int o0;
    public boolean p0;
    public final int q0;

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        super(context, attributeSet, i);
        f fVar = new f();
        fVar.c = this;
        fVar.a = false;
        this.U = fVar;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.V = context;
        } else {
            this.V = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iz5.d, i, 0);
        setBackground((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : a3a.d(context, resourceId));
        this.n0 = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.o0 = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.b0 = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.q0 = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static int f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    public static int g(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = ((i3 - measuredHeight) / 2) + i2;
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    public final void c(n3 n3Var) {
        View view = this.h0;
        int i = 0;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.q0, (ViewGroup) this, false);
            this.h0 = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.h0);
        }
        View viewFindViewById = this.h0.findViewById(R.id.action_mode_close_button);
        this.i0 = viewFindViewById;
        viewFindViewById.setOnClickListener(new x2(i, n3Var));
        wp4 wp4VarC = n3Var.c();
        j3 j3Var = this.a0;
        if (j3Var != null) {
            j3Var.c();
            g3 g3Var = j3Var.n0;
            if (g3Var != null && g3Var.b()) {
                g3Var.i.dismiss();
            }
        }
        j3 j3Var2 = new j3(getContext());
        this.a0 = j3Var2;
        j3Var2.f0 = true;
        j3Var2.g0 = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        wp4VarC.b(this.a0, this.V);
        j3 j3Var3 = this.a0;
        oq4 oq4Var = j3Var3.b0;
        if (oq4Var == null) {
            oq4 oq4Var2 = (oq4) j3Var3.X.inflate(j3Var3.Z, (ViewGroup) this, false);
            j3Var3.b0 = oq4Var2;
            oq4Var2.b(j3Var3.W);
            j3Var3.f();
        }
        oq4 oq4Var3 = j3Var3.b0;
        if (oq4Var != oq4Var3) {
            ((ActionMenuView) oq4Var3).setPresenter(j3Var3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) oq4Var3;
        this.W = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.W, layoutParams);
    }

    public final void d() {
        if (this.k0 == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.k0 = linearLayout;
            this.l0 = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.m0 = (TextView) this.k0.findViewById(R.id.action_bar_subtitle);
            int i = this.n0;
            if (i != 0) {
                this.l0.setTextAppearance(getContext(), i);
            }
            int i2 = this.o0;
            if (i2 != 0) {
                this.m0.setTextAppearance(getContext(), i2);
            }
        }
        this.l0.setText(this.f0);
        this.m0.setText(this.g0);
        boolean zIsEmpty = TextUtils.isEmpty(this.f0);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.g0);
        this.m0.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.k0.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.k0.getParent() == null) {
            addView(this.k0);
        }
    }

    public final void e() {
        removeAllViews();
        this.j0 = null;
        this.W = null;
        this.a0 = null;
        View view = this.i0;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.c0 != null ? this.U.b : getVisibility();
    }

    public int getContentHeight() {
        return this.b0;
    }

    public CharSequence getSubtitle() {
        return this.g0;
    }

    public CharSequence getTitle() {
        return this.f0;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            mu7 mu7Var = this.c0;
            if (mu7Var != null) {
                mu7Var.b();
            }
            super.setVisibility(i);
        }
    }

    public final mu7 i(int i, long j) {
        mu7 mu7Var = this.c0;
        if (mu7Var != null) {
            mu7Var.b();
        }
        f fVar = this.U;
        if (i != 0) {
            mu7 mu7VarA = vt7.a(this);
            mu7VarA.a(0.0f);
            mu7VarA.c(j);
            ((ActionBarContextView) fVar.c).c0 = mu7VarA;
            fVar.b = i;
            mu7VarA.d(fVar);
            return mu7VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        mu7 mu7VarA2 = vt7.a(this);
        mu7VarA2.a(1.0f);
        mu7VarA2.c(j);
        ((ActionBarContextView) fVar.c).c0 = mu7VarA2;
        fVar.b = i;
        mu7VarA2.d(fVar);
        return mu7VarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        int i;
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, iz5.a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        j3 j3Var = this.a0;
        if (j3Var != null) {
            Configuration configuration2 = j3Var.V.getResources().getConfiguration();
            int i2 = configuration2.screenWidthDp;
            int i3 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
                i = 5;
            } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
                i = 4;
            } else {
                i = i2 >= 360 ? 3 : 2;
            }
            j3Var.j0 = i;
            wp4 wp4Var = j3Var.W;
            if (wp4Var != null) {
                wp4Var.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j3 j3Var = this.a0;
        if (j3Var != null) {
            j3Var.c();
            g3 g3Var = this.a0.n0;
            if (g3Var == null || !g3Var.b()) {
                return;
            }
            g3Var.i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.e0 = false;
        }
        if (!this.e0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.e0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.e0 = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = getLayoutDirection() == 1;
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.h0;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h0.getLayoutParams();
            int i5 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z2 ? paddingRight - i5 : paddingRight + i5;
            int iG = g(this.h0, i7, paddingTop, paddingTop2, z2) + i7;
            paddingRight = z2 ? iG - i6 : iG + i6;
        }
        LinearLayout linearLayout = this.k0;
        if (linearLayout != null && this.j0 == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(this.k0, paddingRight, paddingTop, paddingTop2, z2);
        }
        View view2 = this.j0;
        if (view2 != null) {
            g(view2, paddingRight, paddingTop, paddingTop2, z2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.W;
        if (actionMenuView != null) {
            g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            ev2.r(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
            return;
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            ev2.r(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.b0;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.h0;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.h0.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.W;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.W, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.k0;
        if (linearLayout != null && this.j0 == null) {
            if (this.p0) {
                this.k0.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.k0.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.k0.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.j0;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width;
            int i4 = i3 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i3 >= 0) {
                paddingLeft = Math.min(i3, paddingLeft);
            }
            int i5 = layoutParams.height;
            int i6 = i5 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i5 >= 0) {
                iMin = Math.min(i5, iMin);
            }
            this.j0.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i4), View.MeasureSpec.makeMeasureSpec(iMin, i6));
        }
        if (this.b0 > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            int measuredHeight = getChildAt(i8).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i7) {
                i7 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.d0 = false;
        }
        if (!this.d0) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.d0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.d0 = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.b0 = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.j0;
        if (view2 != null) {
            removeView(view2);
        }
        this.j0 = view;
        if (view != null && (linearLayout = this.k0) != null) {
            removeView(linearLayout);
            this.k0 = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.g0 = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f0 = charSequence;
        d();
        vt7.c(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.p0) {
            requestLayout();
        }
        this.p0 = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }
}
