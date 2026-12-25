package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.pryshedko.mtisland.R;
import defpackage.an4;
import defpackage.cn4;
import defpackage.cq2;
import defpackage.e60;
import defpackage.ev2;
import defpackage.hz5;
import defpackage.i86;
import defpackage.l58;
import defpackage.po6;
import defpackage.t59;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends t59 {
    public final boolean b;
    public int c;
    public boolean d;
    public final cn4 e;
    public final ColorStateList f;
    public final boolean g;
    public final po6 h;
    public boolean i;
    public final ValueAnimator j;
    public final int k;
    public final boolean l;
    public int m;

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        this.b = true;
        new i86(this);
        this.m = 4;
        new ArrayList();
        new ArrayList();
        new SparseIntArray();
        new SparseIntArray();
        new SparseIntArray();
        new Rect();
        context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hz5.a);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f = l58.c(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(24)) {
            this.h = po6.e(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).a();
        }
        po6 po6Var = this.h;
        if (po6Var != null) {
            cn4 cn4Var = new cn4(po6Var);
            this.e = cn4Var;
            cn4Var.V.b = new cq2(context);
            cn4Var.n();
            ColorStateList colorStateList = this.f;
            if (colorStateList != null) {
                cn4 cn4Var2 = this.e;
                an4 an4Var = cn4Var2.V;
                if (an4Var.c != colorStateList) {
                    an4Var.c = colorStateList;
                    cn4Var2.onStateChange(cn4Var2.getState());
                }
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.e.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.j.addUpdateListener(new e60(this));
        typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(12);
        if (typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) {
            c(typedArrayObtainStyledAttributes.getDimensionPixelSize(12, -1));
        } else {
            c(i);
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(10, false);
        if (this.l != z) {
            this.l = z;
            if (!z && this.m == 5 && this.m != 4) {
                this.m = 4;
            }
        }
        typedArrayObtainStyledAttributes.getBoolean(16, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(8, true);
        if (this.b != z2) {
            this.b = z2;
            int i2 = (z2 && this.m == 6) ? 3 : this.m;
            if (this.m != i2) {
                this.m = i2;
            }
            d(this.m);
        }
        typedArrayObtainStyledAttributes.getBoolean(15, false);
        typedArrayObtainStyledAttributes.getBoolean(5, true);
        typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getInt(13, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(9, 0.5f);
        if (f <= 0.0f || f >= 1.0f) {
            ev2.o("ratio must be a float value between 0 and 1");
            throw null;
        }
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(7);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(7, 0);
            if (dimensionPixelOffset < 0) {
                ev2.o("offset must be greater than or equal to 0");
                throw null;
            }
            this.k = dimensionPixelOffset;
            d(this.m);
        } else {
            int i3 = typedValuePeekValue2.data;
            if (i3 < 0) {
                ev2.o("offset must be greater than or equal to 0");
                throw null;
            }
            this.k = i3;
            d(this.m);
        }
        typedArrayObtainStyledAttributes.getInt(14, 500);
        typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.getBoolean(20, false);
        typedArrayObtainStyledAttributes.getBoolean(21, false);
        typedArrayObtainStyledAttributes.getBoolean(22, false);
        typedArrayObtainStyledAttributes.getBoolean(23, true);
        typedArrayObtainStyledAttributes.getBoolean(17, false);
        typedArrayObtainStyledAttributes.getBoolean(18, false);
        typedArrayObtainStyledAttributes.getBoolean(19, false);
        this.g = typedArrayObtainStyledAttributes.getBoolean(26, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public final void c(int i) {
        boolean z = this.d;
        if (i == -1) {
            if (z) {
                return;
            }
            this.d = true;
        } else if (z || this.c != i) {
            this.d = false;
            this.c = Math.max(0, i);
        }
    }

    public final void d(int i) {
        cn4 cn4Var;
        if (i == 2) {
            return;
        }
        boolean z = this.m == 3 && this.g;
        if (this.i == z || (cn4Var = this.e) == null) {
            return;
        }
        this.i = z;
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                valueAnimator.reverse();
                return;
            } else {
                valueAnimator.setFloatValues(cn4Var.V.i, z ? 0.0f : 1.0f);
                valueAnimator.start();
                return;
            }
        }
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        float f = this.i ? 0.0f : 1.0f;
        an4 an4Var = cn4Var.V;
        if (an4Var.i != f) {
            an4Var.i = f;
            cn4Var.Z = true;
            cn4Var.a0 = true;
            cn4Var.invalidateSelf();
        }
    }

    public BottomSheetBehavior() {
        this.b = true;
        new i86(this);
        this.m = 4;
        new ArrayList();
        new ArrayList();
        new SparseIntArray();
        new SparseIntArray();
        new SparseIntArray();
        new Rect();
    }
}
