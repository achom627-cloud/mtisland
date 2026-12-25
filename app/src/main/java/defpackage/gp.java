package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class gp extends RadioButton implements nf7 {
    public final co U;
    public final xn V;
    public final aq W;
    public bp a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        lf7.a(context);
        rd7.a(this, getContext());
        co coVar = new co(this);
        this.U = coVar;
        coVar.c(attributeSet, R.attr.radioButtonStyle);
        xn xnVar = new xn(this);
        this.V = xnVar;
        xnVar.d(attributeSet, R.attr.radioButtonStyle);
        aq aqVar = new aq(this);
        this.W = aqVar;
        aqVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private bp getEmojiTextViewHelper() {
        if (this.a0 == null) {
            this.a0 = new bp(this);
        }
        return this.a0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xn xnVar = this.V;
        if (xnVar != null) {
            xnVar.a();
        }
        aq aqVar = this.W;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        xn xnVar = this.V;
        if (xnVar != null) {
            return xnVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        xn xnVar = this.V;
        if (xnVar != null) {
            return xnVar.c();
        }
        return null;
    }

    @Override // defpackage.nf7
    public ColorStateList getSupportButtonTintList() {
        co coVar = this.U;
        if (coVar != null) {
            return coVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        co coVar = this.U;
        if (coVar != null) {
            return coVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.W.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.W.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        xn xnVar = this.V;
        if (xnVar != null) {
            xnVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        xn xnVar = this.V;
        if (xnVar != null) {
            xnVar.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        co coVar = this.U;
        if (coVar != null) {
            if (coVar.e) {
                coVar.e = false;
            } else {
                coVar.e = true;
                coVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        aq aqVar = this.W;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        aq aqVar = this.W;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((gs9) getEmojiTextViewHelper().b.V).l(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        xn xnVar = this.V;
        if (xnVar != null) {
            xnVar.j(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        xn xnVar = this.V;
        if (xnVar != null) {
            xnVar.k(mode);
        }
    }

    @Override // defpackage.nf7
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        co coVar = this.U;
        if (coVar != null) {
            coVar.a = colorStateList;
            coVar.c = true;
            coVar.a();
        }
    }

    @Override // defpackage.nf7
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        co coVar = this.U;
        if (coVar != null) {
            coVar.b = mode;
            coVar.d = true;
            coVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        aq aqVar = this.W;
        aqVar.h(colorStateList);
        aqVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        aq aqVar = this.W;
        aqVar.i(mode);
        aqVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(a3a.d(getContext(), i));
    }
}
