package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class dp extends ImageView {
    public final xn U;
    public final cf V;
    public boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        lf7.a(context);
        this.W = false;
        rd7.a(this, getContext());
        xn xnVar = new xn(this);
        this.U = xnVar;
        xnVar.d(attributeSet, i);
        cf cfVar = new cf(this);
        this.V = cfVar;
        cfVar.q(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.a();
        }
        cf cfVar = this.V;
        if (cfVar != null) {
            cfVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        xn xnVar = this.U;
        if (xnVar != null) {
            return xnVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        xn xnVar = this.U;
        if (xnVar != null) {
            return xnVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        pm1 pm1Var;
        cf cfVar = this.V;
        if (cfVar == null || (pm1Var = (pm1) cfVar.X) == null) {
            return null;
        }
        return (ColorStateList) pm1Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        pm1 pm1Var;
        cf cfVar = this.V;
        if (cfVar == null || (pm1Var = (pm1) cfVar.X) == null) {
            return null;
        }
        return (PorterDuff.Mode) pm1Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.V.W).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        cf cfVar = this.V;
        if (cfVar != null) {
            cfVar.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cf cfVar = this.V;
        if (cfVar != null && drawable != null && !this.W) {
            cfVar.V = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (cfVar != null) {
            cfVar.b();
            if (this.W) {
                return;
            }
            ImageView imageView = (ImageView) cfVar.W;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(cfVar.V);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.W = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        cf cfVar = this.V;
        if (cfVar != null) {
            ImageView imageView = (ImageView) cfVar.W;
            if (i != 0) {
                Drawable drawableD = a3a.d(imageView.getContext(), i);
                if (drawableD != null) {
                    int i2 = wj2.a;
                }
                imageView.setImageDrawable(drawableD);
            } else {
                imageView.setImageDrawable(null);
            }
            cfVar.b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        cf cfVar = this.V;
        if (cfVar != null) {
            cfVar.b();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.j(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.k(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        cf cfVar = this.V;
        if (cfVar != null) {
            if (((pm1) cfVar.X) == null) {
                cfVar.X = new pm1();
            }
            pm1 pm1Var = (pm1) cfVar.X;
            pm1Var.c = colorStateList;
            pm1Var.b = true;
            cfVar.b();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        cf cfVar = this.V;
        if (cfVar != null) {
            if (((pm1) cfVar.X) == null) {
                cfVar.X = new pm1();
            }
            pm1 pm1Var = (pm1) cfVar.X;
            pm1Var.d = mode;
            pm1Var.a = true;
            cfVar.b();
        }
    }
}
