package com.google.android.material.theme;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.ao;
import defpackage.cb9;
import defpackage.dq;
import defpackage.g58;
import defpackage.gn4;
import defpackage.gp;
import defpackage.hz5;
import defpackage.jm4;
import defpackage.kq;
import defpackage.om4;
import defpackage.sm4;
import defpackage.wn;
import defpackage.ym4;
import defpackage.yn;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends kq {
    @Override // defpackage.kq
    public final wn a(Context context, AttributeSet attributeSet) {
        return new jm4(context, attributeSet);
    }

    @Override // defpackage.kq
    public final yn b(Context context, AttributeSet attributeSet) {
        return new om4(context, attributeSet);
    }

    @Override // defpackage.kq
    public final ao c(Context context, AttributeSet attributeSet) {
        return new sm4(context, attributeSet);
    }

    @Override // defpackage.kq
    public final gp d(Context context, AttributeSet attributeSet) {
        return new ym4(context, attributeSet);
    }

    @Override // defpackage.kq
    public final dq e(Context context, AttributeSet attributeSet) {
        gn4 gn4Var = new gn4(cb9.c(context, attributeSet, R.attr.textViewStyle, 0, new int[0]), attributeSet, R.attr.textViewStyle);
        Context context2 = gn4Var.getContext();
        if (g58.d(context2.getTheme(), com.pryshedko.mtisland.R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = hz5.m;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
            int iE = gn4.e(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iE == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, hz5.l);
                    int iE2 = gn4.e(gn4Var.getContext(), typedArrayObtainStyledAttributes3, 2, 4);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iE2 >= 0) {
                        gn4Var.setLineHeight(iE2);
                    }
                }
            }
        }
        return gn4Var;
    }
}
