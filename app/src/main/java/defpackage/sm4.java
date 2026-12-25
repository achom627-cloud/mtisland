package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sm4 extends ao {
    public static final int[] v0 = {R.attr.state_indeterminate};
    public static final int[] w0 = {R.attr.state_error};
    public static final int[][] x0 = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int y0 = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public final LinkedHashSet b0;
    public final LinkedHashSet c0;
    public ColorStateList d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public CharSequence h0;
    public Drawable i0;
    public Drawable j0;
    public boolean k0;
    public ColorStateList l0;
    public ColorStateList m0;
    public PorterDuff.Mode n0;
    public int o0;
    public int[] p0;
    public boolean q0;
    public CharSequence r0;
    public CompoundButton.OnCheckedChangeListener s0;
    public final el t0;
    public final qm4 u0;

    public sm4(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        ColorStateList colorStateListC;
        int resourceId3;
        ColorStateList colorStateListC2;
        int resourceId4;
        int resourceId5;
        super(cb9.c(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]), attributeSet);
        this.b0 = new LinkedHashSet();
        this.c0 = new LinkedHashSet();
        Context context2 = getContext();
        el elVar = new el(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = t56.a;
        Drawable drawable = resources.getDrawable(R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        elVar.U = drawable;
        drawable.setCallback(elVar.Z);
        new dl(elVar.U.getConstantState());
        this.t0 = elVar;
        this.u0 = new qm4(this);
        Context context3 = getContext();
        this.i0 = getButtonDrawable();
        this.l0 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        ut9.a(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        int[] iArr = hz5.h;
        ut9.b(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        this.j0 = (!typedArrayObtainStyledAttributes.hasValue(2) || (resourceId5 = typedArrayObtainStyledAttributes.getResourceId(2, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(2) : a3a.d(context3, resourceId5);
        if (this.i0 != null && g58.d(context3.getTheme(), R.attr.isMaterial3Theme, false)) {
            int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            if (resourceId6 == y0 && resourceId7 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.i0 = a3a.d(context3, R.drawable.mtrl_checkbox_button);
                this.k0 = true;
                if (this.j0 == null) {
                    this.j0 = a3a.d(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        if ((!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId4 = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = a3a.c(context3, resourceId4)) == null) && (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = a3a.c(context3, resourceId)) == null)) {
            colorStateList = typedArrayObtainStyledAttributes.getColorStateList(3);
        }
        this.m0 = colorStateList;
        int i = typedArrayObtainStyledAttributes.getInt(4, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.n0 = h19.b(i);
        this.e0 = typedArrayObtainStyledAttributes.getBoolean(11, false);
        this.f0 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.g0 = typedArrayObtainStyledAttributes.getBoolean(9, false);
        this.h0 = typedArrayObtainStyledAttributes.getText(8);
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            setCheckedState(typedArrayObtainStyledAttributes.getInt(7, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(10)) {
            setRippleColor((!typedArrayObtainStyledAttributes.hasValue(10) || (resourceId3 = typedArrayObtainStyledAttributes.getResourceId(10, 0)) == 0 || (colorStateListC2 = a3a.c(context3, resourceId3)) == null) ? (!typedArrayObtainStyledAttributes.hasValue(10) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(10, 0)) == 0 || (colorStateListC = a3a.c(context3, resourceId2)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(10) : colorStateListC : colorStateListC2);
        }
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    private String getButtonStateDescription() {
        int i = this.o0;
        if (i == 1) {
            return getResources().getString(R.string.mtrl_checkbox_state_description_checked);
        }
        return i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.d0 == null) {
            int iH = k58.h(this, R.attr.colorControlActivated);
            int iH2 = k58.h(this, R.attr.colorError);
            int iH3 = k58.h(this, R.attr.colorSurface);
            int iH4 = k58.h(this, R.attr.colorOnSurface);
            this.d0 = new ColorStateList(x0, new int[]{k58.i(1.0f, iH3, iH2), k58.i(1.0f, iH3, iH), k58.i(0.54f, iH3, iH4), k58.i(0.38f, iH3, iH4), k58.i(0.38f, iH3, iH4)});
        }
        return this.d0;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.l0;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    private void setRippleColor(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof DrawableWrapper) {
            background = ((DrawableWrapper) background).getDrawable();
        }
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        y2 y2Var;
        Drawable drawableMutate = this.i0;
        ColorStateList colorStateList3 = this.l0;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.i0 = drawableMutate;
        Drawable drawableMutate2 = this.j0;
        ColorStateList colorStateList4 = this.m0;
        PorterDuff.Mode mode = this.n0;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
        }
        this.j0 = drawableMutate2;
        if (this.k0) {
            el elVar = this.t0;
            if (elVar != null) {
                cl clVar = elVar.V;
                Drawable drawable = elVar.U;
                qm4 qm4Var = this.u0;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (qm4Var.a == null) {
                        qm4Var.a = new kj(qm4Var);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(qm4Var.a);
                }
                ArrayList arrayList = elVar.Y;
                if (arrayList != null && qm4Var != null) {
                    arrayList.remove(qm4Var);
                    if (elVar.Y.size() == 0 && (y2Var = elVar.X) != null) {
                        clVar.b.removeListener(y2Var);
                        elVar.X = null;
                    }
                }
                Drawable drawable2 = elVar.U;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (qm4Var.a == null) {
                        qm4Var.a = new kj(qm4Var);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(qm4Var.a);
                } else if (qm4Var != null) {
                    if (elVar.Y == null) {
                        elVar.Y = new ArrayList();
                    }
                    if (!elVar.Y.contains(qm4Var)) {
                        elVar.Y.add(qm4Var);
                        if (elVar.X == null) {
                            elVar.X = new y2(1, elVar);
                        }
                        clVar.b.addListener(elVar.X);
                    }
                }
            }
            Drawable drawable3 = this.i0;
            if ((drawable3 instanceof AnimatedStateListDrawable) && elVar != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, elVar, false);
                ((AnimatedStateListDrawable) this.i0).addTransition(R.id.indeterminate, R.id.unchecked, elVar, false);
            }
        }
        Drawable drawable4 = this.i0;
        if (drawable4 != null && (colorStateList2 = this.l0) != null) {
            drawable4.setTintList(colorStateList2);
        }
        Drawable drawable5 = this.j0;
        if (drawable5 != null && (colorStateList = this.m0) != null) {
            drawable5.setTintList(colorStateList);
        }
        Drawable drawable6 = this.i0;
        Drawable drawable7 = this.j0;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.i0;
    }

    public Drawable getButtonIconDrawable() {
        return this.j0;
    }

    public ColorStateList getButtonIconTintList() {
        return this.m0;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.n0;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.l0;
    }

    public int getCheckedState() {
        return this.o0;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.h0;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.o0 == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.e0 && this.l0 == null && this.m0 == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, v0);
        }
        if (this.g0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, w0);
        }
        for (int i2 = 0; i2 < iArrOnCreateDrawableState.length; i2++) {
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
            } else if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
            }
            this.p0 = iArrCopyOf;
            return iArrOnCreateDrawableState;
        }
        iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
        iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
        this.p0 = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f0 || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.g0) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.h0));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof rm4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        rm4 rm4Var = (rm4) parcelable;
        super.onRestoreInstanceState(rm4Var.getSuperState());
        setCheckedState(rm4Var.U);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        rm4 rm4Var = new rm4(super.onSaveInstanceState());
        rm4Var.U = getCheckedState();
        return rm4Var;
    }

    @Override // defpackage.ao, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(a3a.d(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.j0 = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(a3a.d(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.m0 == colorStateList) {
            return;
        }
        this.m0 = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.n0 == mode) {
            return;
        }
        this.n0 = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.l0 == colorStateList) {
            return;
        }
        this.l0 = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.f0 = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.o0 != i) {
            this.o0 = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (this.r0 == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.q0) {
                return;
            }
            this.q0 = true;
            LinkedHashSet linkedHashSet = this.c0;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw uq1.h(it);
                }
            }
            if (this.o0 != 2 && (onCheckedChangeListener = this.s0) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.q0 = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.h0 = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.g0 == z) {
            return;
        }
        this.g0 = z;
        refreshDrawableState();
        Iterator it = this.b0.iterator();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.s0 = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.r0 = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else if (charSequence == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.e0 = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // defpackage.ao, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.i0 = drawable;
        this.k0 = false;
        a();
    }
}
