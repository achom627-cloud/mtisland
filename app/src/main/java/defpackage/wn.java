package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class wn extends AutoCompleteTextView {
    public static final int[] a0 = {R.attr.popupBackground};
    public final xn U;
    public final aq V;
    public final fw3 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        lf7.a(context);
        rd7.a(this, getContext());
        uu4 uu4VarS = uu4.S(getContext(), attributeSet, a0, i);
        if (((TypedArray) uu4VarS.W).hasValue(0)) {
            setDropDownBackgroundDrawable(uu4VarS.C(0));
        }
        uu4VarS.T();
        xn xnVar = new xn(this);
        this.U = xnVar;
        xnVar.d(attributeSet, i);
        aq aqVar = new aq(this);
        this.V = aqVar;
        aqVar.f(attributeSet, i);
        aqVar.b();
        fw3 fw3Var = new fw3((EditText) this);
        this.W = fw3Var;
        fw3Var.o(attributeSet, i);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerN = fw3Var.n(keyListener);
        if (keyListenerN == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerN);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.a();
        }
        aq aqVar = this.V;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.V.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.V.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        z2a.b(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.W.u(inputConnectionOnCreateInputConnection, editorInfo);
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

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        aq aqVar = this.V;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        aq aqVar = this.V;
        if (aqVar != null) {
            aqVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(a3a.d(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.W.z(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.W.n(keyListener));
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        aq aqVar = this.V;
        aqVar.h(colorStateList);
        aqVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        aq aqVar = this.V;
        aqVar.i(mode);
        aqVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        aq aqVar = this.V;
        if (aqVar != null) {
            aqVar.g(context, i);
        }
    }
}
