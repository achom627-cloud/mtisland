package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.pryshedko.mtisland.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jp extends fw3 {
    public final ip Z;
    public Drawable a0;
    public ColorStateList b0;
    public PorterDuff.Mode c0;
    public boolean d0;
    public boolean e0;

    public jp(ip ipVar) {
        super(1, ipVar);
        this.b0 = null;
        this.c0 = null;
        this.d0 = false;
        this.e0 = false;
        this.Z = ipVar;
    }

    public final void B() {
        Drawable drawable = this.a0;
        if (drawable != null) {
            if (this.d0 || this.e0) {
                Drawable drawableMutate = drawable.mutate();
                this.a0 = drawableMutate;
                if (this.d0) {
                    drawableMutate.setTintList(this.b0);
                }
                if (this.e0) {
                    this.a0.setTintMode(this.c0);
                }
                if (this.a0.isStateful()) {
                    this.a0.setState(this.Z.getDrawableState());
                }
            }
        }
    }

    public final void C(Canvas canvas) {
        if (this.a0 != null) {
            ip ipVar = this.Z;
            int max = ipVar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.a0.getIntrinsicWidth();
                int intrinsicHeight = this.a0.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.a0.setBounds(-i, -i2, i, i2);
                float width = ((ipVar.getWidth() - ipVar.getPaddingLeft()) - ipVar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(ipVar.getPaddingLeft(), ipVar.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.a0.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // defpackage.fw3
    public final void o(AttributeSet attributeSet, int i) {
        super.o(attributeSet, R.attr.seekBarStyle);
        ip ipVar = this.Z;
        Context context = ipVar.getContext();
        int[] iArr = iz5.g;
        uu4 uu4VarS = uu4.S(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        Context context2 = ipVar.getContext();
        TypedArray typedArray2 = (TypedArray) uu4VarS.W;
        WeakHashMap weakHashMap = vt7.a;
        tt7.b(ipVar, context2, iArr, attributeSet, typedArray2, R.attr.seekBarStyle, 0);
        Drawable drawableD = uu4VarS.D(0);
        if (drawableD != null) {
            ipVar.setThumb(drawableD);
        }
        Drawable drawableC = uu4VarS.C(1);
        Drawable drawable = this.a0;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.a0 = drawableC;
        if (drawableC != null) {
            drawableC.setCallback(ipVar);
            drawableC.setLayoutDirection(ipVar.getLayoutDirection());
            if (drawableC.isStateful()) {
                drawableC.setState(ipVar.getDrawableState());
            }
            B();
        }
        ipVar.invalidate();
        if (typedArray.hasValue(3)) {
            this.c0 = wj2.a(typedArray.getInt(3, -1), this.c0);
            this.e0 = true;
        }
        if (typedArray.hasValue(2)) {
            this.b0 = uu4VarS.B(2);
            this.d0 = true;
        }
        uu4VarS.T();
        B();
    }
}
