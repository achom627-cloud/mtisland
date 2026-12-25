package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.dq;
import defpackage.e3;
import defpackage.f3;
import defpackage.iz5;
import defpackage.k3;
import defpackage.nq4;
import defpackage.pg7;
import defpackage.vp4;
import defpackage.wp4;
import defpackage.zp4;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends dq implements nq4, View.OnClickListener, k3 {
    public zp4 d0;
    public CharSequence e0;
    public Drawable f0;
    public vp4 g0;
    public e3 h0;
    public f3 i0;
    public boolean j0;
    public boolean k0;
    public final int l0;
    public int m0;
    public final int n0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.j0 = e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iz5.c, i, 0);
        this.l0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.n0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.m0 = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.nq4
    public final void a(zp4 zp4Var) {
        this.d0 = zp4Var;
        setIcon(zp4Var.getIcon());
        setTitle(zp4Var.getTitleCondensed());
        setId(zp4Var.a);
        setVisibility(zp4Var.isVisible() ? 0 : 8);
        setEnabled(zp4Var.isEnabled());
        if (zp4Var.hasSubMenu() && this.h0 == null) {
            this.h0 = new e3(this);
        }
    }

    @Override // defpackage.k3
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.k3
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.d0.getIcon() == null;
    }

    public final boolean e() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void f() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.e0);
        if (this.f0 != null && ((this.d0.y & 4) != 4 || (!this.j0 && !this.k0))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.e0 : null);
        CharSequence charSequence = this.d0.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.d0.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.d0.r;
        if (TextUtils.isEmpty(charSequence2)) {
            pg7.a(this, z3 ? null : this.d0.e);
        } else {
            pg7.a(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.nq4
    public zp4 getItemData() {
        return this.d0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vp4 vp4Var = this.g0;
        if (vp4Var != null) {
            vp4Var.a(this.d0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.j0 = e();
        f();
    }

    @Override // defpackage.dq, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.m0) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.l0;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.f0 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e3 e3Var;
        if (this.d0.hasSubMenu() && (e3Var = this.h0) != null && e3Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            zp4 zp4Var = this.d0;
            if (zp4Var != null) {
                wp4 wp4Var = zp4Var.n;
                wp4Var.k = true;
                wp4Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.n0;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        f();
    }

    public void setItemInvoker(vp4 vp4Var) {
        this.g0 = vp4Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.m0 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(f3 f3Var) {
        this.i0 = f3Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.e0 = charSequence;
        f();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }
}
