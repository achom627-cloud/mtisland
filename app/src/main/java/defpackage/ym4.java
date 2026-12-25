package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ym4 extends gp {
    public static final int[][] d0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList b0;
    public boolean c0;

    public ym4(Context context, AttributeSet attributeSet) {
        super(cb9.c(context, attributeSet, com.pryshedko.mtisland.R.attr.radioButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]), attributeSet);
        Context context2 = getContext();
        ut9.a(context2, attributeSet, com.pryshedko.mtisland.R.attr.radioButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_CompoundButton_RadioButton);
        int[] iArr = hz5.i;
        ut9.b(context2, attributeSet, iArr, com.pryshedko.mtisland.R.attr.radioButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.pryshedko.mtisland.R.attr.radioButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_CompoundButton_RadioButton);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setButtonTintList(l58.c(context2, typedArrayObtainStyledAttributes, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            setRippleColor(l58.c(context2, typedArrayObtainStyledAttributes, 1));
        }
        this.c0 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.b0 == null) {
            int iH = k58.h(this, com.pryshedko.mtisland.R.attr.colorControlActivated);
            int iH2 = k58.h(this, com.pryshedko.mtisland.R.attr.colorOnSurface);
            int iH3 = k58.h(this, com.pryshedko.mtisland.R.attr.colorSurface);
            this.b0 = new ColorStateList(d0, new int[]{k58.i(1.0f, iH3, iH), k58.i(0.54f, iH3, iH2), k58.i(0.38f, iH3, iH2), k58.i(0.38f, iH3, iH2)});
        }
        return this.b0;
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

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.c0 && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.c0 = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
