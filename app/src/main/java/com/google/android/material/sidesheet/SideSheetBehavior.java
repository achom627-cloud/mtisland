package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.pryshedko.mtisland.R;
import defpackage.an4;
import defpackage.cn4;
import defpackage.cq2;
import defpackage.hz5;
import defpackage.l58;
import defpackage.o83;
import defpackage.po6;
import defpackage.t59;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends t59 {
    public final cn4 b;
    public final ColorStateList c;
    public final po6 d;
    public int e;

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        new o83((SideSheetBehavior) this);
        this.e = 5;
        new LinkedHashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hz5.p);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.c = l58.c(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.d = po6.e(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            typedArrayObtainStyledAttributes.getResourceId(5, -1);
        }
        po6 po6Var = this.d;
        if (po6Var != null) {
            cn4 cn4Var = new cn4(po6Var);
            this.b = cn4Var;
            cn4Var.V.b = new cq2(context);
            cn4Var.n();
            ColorStateList colorStateList = this.c;
            if (colorStateList != null) {
                cn4 cn4Var2 = this.b;
                an4 an4Var = cn4Var2.V;
                if (an4Var.c != colorStateList) {
                    an4Var.c = colorStateList;
                    cn4Var2.onStateChange(cn4Var2.getState());
                }
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.b.setTint(typedValue.data);
            }
        }
        typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    public SideSheetBehavior() {
        new o83((SideSheetBehavior) this);
        this.e = 5;
        new LinkedHashSet();
    }
}
