package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class up extends Spinner {
    public static final int[] f0 = {R.attr.spinnerMode};
    public final xn U;
    public final Context V;
    public final kp W;
    public SpinnerAdapter a0;
    public final boolean b0;
    public final tp c0;
    public int d0;
    public final Rect e0;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x009d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    public up(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.pryshedko.mtisland.R.attr.spinnerStyle);
        this.e0 = new Rect();
        rd7.a(this, getContext());
        int[] iArr = iz5.u;
        uu4 uu4VarS = uu4.S(context, attributeSet, iArr, com.pryshedko.mtisland.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        this.U = new xn(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.V = new pp1(context, resourceId);
        } else {
            this.V = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f0, com.pryshedko.mtisland.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        np npVar = new np(this);
                        this.c0 = npVar;
                        npVar.W = typedArray.getString(2);
                    } else if (i == 1) {
                        rp rpVar = new rp(this, this.V, attributeSet);
                        uu4 uu4VarS2 = uu4.S(this.V, attributeSet, iArr, com.pryshedko.mtisland.R.attr.spinnerStyle);
                        this.d0 = ((TypedArray) uu4VarS2.W).getLayoutDimension(3, -2);
                        rpVar.g(uu4VarS2.C(1));
                        rpVar.u0 = typedArray.getString(2);
                        uu4VarS2.T();
                        this.c0 = rpVar;
                        this.W = new kp(this, this, rpVar);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.pryshedko.mtisland.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    uu4VarS.T();
                    this.b0 = true;
                    spinnerAdapter = this.a0;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.a0 = null;
                    }
                    this.U.d(attributeSet, com.pryshedko.mtisland.R.attr.spinnerStyle);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            np npVar2 = new np(this);
            this.c0 = npVar2;
            npVar2.W = typedArray.getString(2);
        } else if (i == 1) {
            rp rpVar2 = new rp(this, this.V, attributeSet);
            uu4 uu4VarS3 = uu4.S(this.V, attributeSet, iArr, com.pryshedko.mtisland.R.attr.spinnerStyle);
            this.d0 = ((TypedArray) uu4VarS3.W).getLayoutDimension(3, -2);
            rpVar2.g(uu4VarS3.C(1));
            rpVar2.u0 = typedArray.getString(2);
            uu4VarS3.T();
            this.c0 = rpVar2;
            this.W = new kp(this, this, rpVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.pryshedko.mtisland.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        uu4VarS.T();
        this.b0 = true;
        spinnerAdapter = this.a0;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.a0 = null;
        }
        this.U.d(attributeSet, com.pryshedko.mtisland.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.e0;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        xn xnVar = this.U;
        if (xnVar != null) {
            xnVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        tp tpVar = this.c0;
        return tpVar != null ? tpVar.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        tp tpVar = this.c0;
        return tpVar != null ? tpVar.n() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.c0 != null ? this.d0 : super.getDropDownWidth();
    }

    public final tp getInternalPopup() {
        return this.c0;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        tp tpVar = this.c0;
        return tpVar != null ? tpVar.d() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.V;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        tp tpVar = this.c0;
        return tpVar != null ? tpVar.o() : super.getPrompt();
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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tp tpVar = this.c0;
        if (tpVar == null || !tpVar.a()) {
            return;
        }
        tpVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.c0 == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        sp spVar = (sp) parcelable;
        super.onRestoreInstanceState(spVar.getSuperState());
        if (!spVar.U || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new lp(0, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        sp spVar = new sp(super.onSaveInstanceState());
        tp tpVar = this.c0;
        spVar.U = tpVar != null && tpVar.a();
        return spVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kp kpVar = this.W;
        if (kpVar == null || !kpVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        tp tpVar = this.c0;
        if (tpVar == null) {
            return super.performClick();
        }
        if (tpVar.a()) {
            return true;
        }
        tpVar.m(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.b0) {
            this.a0 = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        tp tpVar = this.c0;
        if (tpVar != null) {
            Context context = this.V;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            op opVar = new op();
            opVar.a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                opVar.b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                mp.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            tpVar.p(opVar);
        }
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

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        tp tpVar = this.c0;
        if (tpVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            tpVar.k(i);
            tpVar.l(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        tp tpVar = this.c0;
        if (tpVar != null) {
            tpVar.j(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.c0 != null) {
            this.d0 = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        tp tpVar = this.c0;
        if (tpVar != null) {
            tpVar.g(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(a3a.d(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        tp tpVar = this.c0;
        if (tpVar != null) {
            tpVar.f(charSequence);
        } else {
            super.setPrompt(charSequence);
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
}
