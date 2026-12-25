package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.pryshedko.mtisland.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bo extends CheckedTextView {
    public final co U;
    public final xn V;
    public final aq W;
    public bp a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        lf7.a(context);
        rd7.a(this, getContext());
        aq aqVar = new aq(this);
        this.W = aqVar;
        aqVar.f(attributeSet, R.attr.checkedTextViewStyle);
        aqVar.b();
        xn xnVar = new xn(this);
        this.V = xnVar;
        xnVar.d(attributeSet, R.attr.checkedTextViewStyle);
        this.U = new co(this);
        Context context2 = getContext();
        int[] iArr = iz5.l;
        uu4 uu4VarS = uu4.S(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        Context context3 = getContext();
        TypedArray typedArray2 = (TypedArray) uu4VarS.W;
        WeakHashMap weakHashMap = vt7.a;
        tt7.b(this, context3, iArr, attributeSet, typedArray2, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(a3a.d(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(a3a.d(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(a3a.d(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(uu4VarS.B(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(wj2.a(typedArray.getInt(3, -1), null));
            }
            uu4VarS.T();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            uu4VarS.T();
            throw th;
        }
    }

    private bp getEmojiTextViewHelper() {
        if (this.a0 == null) {
            this.a0 = new bp(this);
        }
        return this.a0;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        aq aqVar = this.W;
        if (aqVar != null) {
            aqVar.b();
        }
        xn xnVar = this.V;
        if (xnVar != null) {
            xnVar.a();
        }
        co coVar = this.U;
        if (coVar != null) {
            coVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    public ColorStateList getSupportCheckMarkTintList() {
        co coVar = this.U;
        if (coVar != null) {
            return coVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        z2a.b(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        co coVar = this.U;
        if (coVar != null) {
            if (coVar.e) {
                coVar.e = false;
            } else {
                coVar.e = true;
                coVar.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        co coVar = this.U;
        if (coVar != null) {
            coVar.a = colorStateList;
            coVar.c = true;
            coVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        co coVar = this.U;
        if (coVar != null) {
            coVar.b = mode;
            coVar.d = true;
            coVar.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        aq aqVar = this.W;
        if (aqVar != null) {
            aqVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(a3a.d(getContext(), i));
    }
}
