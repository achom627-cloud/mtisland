package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import defpackage.ev2;
import defpackage.hz5;
import defpackage.kq5;
import defpackage.pv9;
import defpackage.q51;
import defpackage.r51;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends pv9 {
    public r51 b;

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        Paint paint = new Paint();
        Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hz5.b);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            d(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void d(int i) {
        q51 q51Var;
        if (i != 0 && i != 1) {
            ev2.o(kq5.n("invalid orientation:", i));
            return;
        }
        r51 r51Var = this.b;
        if (r51Var == null || i != r51Var.U) {
            if (i == 0) {
                q51Var = new q51(0);
            } else {
                if (i != 1) {
                    ev2.o("invalid orientation");
                    return;
                }
                q51Var = new q51(1);
            }
            this.b = q51Var;
        }
    }

    public CarouselLayoutManager() {
        Paint paint = new Paint();
        Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
        d(0);
    }
}
