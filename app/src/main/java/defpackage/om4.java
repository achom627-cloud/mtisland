package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class om4 extends yn implements Checkable, sp6 {
    public static final int[] F0 = {R.attr.state_checkable};
    public static final int[] G0 = {R.attr.state_checked};
    public int A0;
    public int B0;
    public nm4 C0;
    public float D0;
    public float E0;
    public final pm4 a0;
    public final LinkedHashSet b0;
    public PorterDuff.Mode c0;
    public ColorStateList d0;
    public Drawable e0;
    public PorterDuff.Mode f0;
    public ColorStateList g0;
    public Drawable h0;
    public boolean i0;
    public String j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public int o0;
    public int p0;
    public boolean q0;
    public boolean r0;
    public int s0;
    public int t0;
    public int u0;
    public float v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    /* JADX WARN: Code duplicated, block: B:28:0x00f9  */
    public om4(Context context, AttributeSet attributeSet) {
        no6 vz6Var;
        int next;
        int resourceId;
        int resourceId2;
        Drawable drawableD;
        super(cb9.c(context, attributeSet, com.pryshedko.mtisland.R.attr.materialButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_Button, new int[]{com.pryshedko.mtisland.R.attr.materialSizeOverlay}), attributeSet, com.pryshedko.mtisland.R.attr.materialButtonStyle);
        this.b0 = new LinkedHashSet();
        this.q0 = false;
        this.r0 = false;
        this.u0 = Integer.MIN_VALUE;
        this.v0 = -2.14748365E9f;
        this.w0 = Integer.MIN_VALUE;
        this.x0 = Integer.MIN_VALUE;
        this.A0 = Integer.MIN_VALUE;
        this.C0 = nm4.U;
        Context context2 = getContext();
        ut9.a(context2, attributeSet, com.pryshedko.mtisland.R.attr.materialButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_Button);
        int[] iArr = hz5.g;
        ut9.b(context2, attributeSet, iArr, com.pryshedko.mtisland.R.attr.materialButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_Button, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.pryshedko.mtisland.R.attr.materialButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_Button);
        this.n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0);
        int i = typedArrayObtainStyledAttributes.getInt(16, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.c0 = h19.b(i);
        this.d0 = l58.c(getContext(), typedArrayObtainStyledAttributes, 15);
        this.e0 = (!typedArrayObtainStyledAttributes.hasValue(11) || (resourceId2 = typedArrayObtainStyledAttributes.getResourceId(11, 0)) == 0 || (drawableD = a3a.d(getContext(), resourceId2)) == null) ? typedArrayObtainStyledAttributes.getDrawable(11) : drawableD;
        this.s0 = typedArrayObtainStyledAttributes.getInteger(12, 1);
        this.k0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, 0);
        this.f0 = h19.b(typedArrayObtainStyledAttributes.getInt(22, -1));
        this.g0 = typedArrayObtainStyledAttributes.hasValue(21) ? l58.c(getContext(), typedArrayObtainStyledAttributes, 21) : this.d0;
        this.t0 = typedArrayObtainStyledAttributes.getInteger(20, 3);
        Drawable drawable = (!typedArrayObtainStyledAttributes.hasValue(19) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(19, 0)) == 0 || (drawable = a3a.d(getContext(), resourceId)) == null) ? typedArrayObtainStyledAttributes.getDrawable(19) : drawable;
        this.h0 = drawable;
        this.i0 = drawable == null;
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(23, 0);
        if (resourceId3 != 0 && Objects.equals(context2.getResources().getResourceTypeName(resourceId3), "xml")) {
            sf sfVar = new sf();
            sfVar.d();
            try {
                XmlResourceParser xml = context2.getResources().getXml(resourceId3);
                try {
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    if (xml.getName().equals("selector")) {
                        vz6.e(sfVar, context2, xml, attributeSetAsAttributeSet, context2.getTheme());
                    }
                    xml.close();
                    if (sfVar.b == 0) {
                        vz6Var = null;
                    } else {
                        vz6Var = new vz6(sfVar);
                    }
                } catch (Throwable th) {
                    if (xml == null) {
                        throw th;
                    }
                    try {
                        xml.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                sfVar.d();
            }
        } else {
            vz6Var = null;
        }
        vz6Var = vz6Var == null ? po6.e(context2, attributeSet, com.pryshedko.mtisland.R.attr.materialButtonStyle, com.pryshedko.mtisland.R.style.Widget_MaterialComponents_Button).a() : vz6Var;
        boolean z = typedArrayObtainStyledAttributes.getBoolean(17, false);
        pm4 pm4Var = new pm4(this, vz6Var);
        this.a0 = pm4Var;
        pm4Var.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
        pm4Var.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        pm4Var.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        pm4Var.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
        if (typedArrayObtainStyledAttributes.hasValue(9)) {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1);
            pm4Var.i = dimensionPixelSize;
            pm4Var.b = pm4Var.b.a(dimensionPixelSize);
            pm4Var.d();
            pm4Var.r = true;
        }
        pm4Var.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(26, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(8, -1);
        PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
        pm4Var.k = h19.b(i2);
        pm4Var.l = l58.c(getContext(), typedArrayObtainStyledAttributes, 7);
        pm4Var.m = l58.c(getContext(), typedArrayObtainStyledAttributes, 25);
        pm4Var.n = l58.c(getContext(), typedArrayObtainStyledAttributes, 18);
        pm4Var.s = typedArrayObtainStyledAttributes.getBoolean(6, false);
        pm4Var.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        pm4Var.t = typedArrayObtainStyledAttributes.getBoolean(27, true);
        int paddingStart = getPaddingStart();
        int paddingTop = getPaddingTop();
        int paddingEnd = getPaddingEnd();
        int paddingBottom = getPaddingBottom();
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            pm4Var.q = true;
            setSupportBackgroundTintList(pm4Var.l);
            setSupportBackgroundTintMode(pm4Var.k);
        } else {
            pm4Var.c();
        }
        setPaddingRelative(paddingStart + pm4Var.e, paddingTop + pm4Var.g, paddingEnd + pm4Var.f, paddingBottom + pm4Var.h);
        setCheckedInternal(typedArrayObtainStyledAttributes.getBoolean(1, false));
        if (vz6Var instanceof vz6) {
            pm4Var.c = e();
            if (pm4Var.b instanceof vz6) {
                pm4Var.d();
            }
        }
        setOpticalCenterEnabled(z);
        typedArrayObtainStyledAttributes.recycle();
        setCompoundDrawablePadding(this.n0);
        q(this.e0 != null);
        t(this.h0 != null);
    }

    public static /* synthetic */ void a(om4 om4Var) {
        om4Var.z0 = om4Var.getOpticalCenterShift();
        om4Var.s();
        om4Var.invalidate();
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getDisplayedWidthIncrease() {
        return this.D0;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getOpticalCenterShift() {
        return 0;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    private void setCheckedInternal(boolean z) {
        pm4 pm4Var = this.a0;
        if (pm4Var == null || !pm4Var.s || this.q0 == z) {
            return;
        }
        this.q0 = z;
        refreshDrawableState();
        getParent();
        if (this.r0) {
            return;
        }
        this.r0 = true;
        Iterator it = this.b0.iterator();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
        this.r0 = false;
    }

    private void setDisplayedWidthIncrease(float f) {
        if (this.D0 != f) {
            this.D0 = f;
            s();
            invalidate();
            getParent();
        }
    }

    public final boolean c() {
        if (k() && n()) {
            return true;
        }
        if (j() && m()) {
            return true;
        }
        return l() && o();
    }

    public final boolean d(int i) {
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        return i == 1 || i == 3 || (i == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE);
    }

    public final vy6 e() {
        Context context = getContext();
        TypedValue typedValueC = g58.c(context.getTheme(), com.pryshedko.mtisland.R.attr.motionSpringFastSpatial);
        int[] iArr = hz5.k;
        TypedArray typedArrayObtainStyledAttributes = typedValueC == null ? context.obtainStyledAttributes(null, iArr, 0, com.pryshedko.mtisland.R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(typedValueC.resourceId, iArr);
        vy6 vy6Var = new vy6();
        try {
            float f = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f2 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            if (f <= 0.0f) {
                throw new IllegalArgumentException("Spring stiffness constant must be positive.");
            }
            vy6Var.a = Math.sqrt(f);
            vy6Var.c = false;
            if (f2 < 0.0f) {
                throw new IllegalArgumentException("Damping ratio must be non-negative");
            }
            vy6Var.b = f2;
            vy6Var.c = false;
            typedArrayObtainStyledAttributes.recycle();
            return vy6Var;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final int f(int i, int i2) {
        int intrinsicWidth;
        int intrinsicWidth2;
        Drawable drawable = this.e0;
        if (drawable != null) {
            intrinsicWidth = this.k0;
            if (intrinsicWidth == 0) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth = 0;
        }
        Drawable drawable2 = this.h0;
        if (drawable2 != null) {
            intrinsicWidth2 = this.k0;
            if (intrinsicWidth2 == 0) {
                intrinsicWidth2 = drawable2.getIntrinsicWidth();
            }
        } else {
            intrinsicWidth2 = 0;
        }
        int textLayoutWidth = (((((i - getTextLayoutWidth()) - getPaddingEnd()) - intrinsicWidth) - intrinsicWidth2) - this.n0) - getPaddingStart();
        if (getActualTextAlignment() == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        return (getLayoutDirection() == 1) != (i2 == 4) ? -textLayoutWidth : textLayoutWidth;
    }

    public final int g(int i, int i2) {
        return Math.max(0, (((((i - getTextHeight()) - getPaddingTop()) - i2) - this.n0) - getPaddingBottom()) / 2);
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.j0)) {
            return this.j0;
        }
        pm4 pm4Var = this.a0;
        return ((pm4Var == null || !pm4Var.s) ? Button.class : CompoundButton.class).getName();
    }

    public int getAllowedWidthDecrease() {
        return this.A0;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (p()) {
            return this.a0.i;
        }
        return 0;
    }

    public vy6 getCornerSpringForce() {
        return this.a0.c;
    }

    public Drawable getIcon() {
        return this.e0;
    }

    public int getIconGravity() {
        return this.s0;
    }

    public int getIconPadding() {
        return this.n0;
    }

    public int getIconSize() {
        return this.k0;
    }

    public ColorStateList getIconTint() {
        return this.d0;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.c0;
    }

    public int getInsetBottom() {
        return this.a0.h;
    }

    public int getInsetLeft() {
        return this.a0.e;
    }

    public int getInsetRight() {
        return this.a0.f;
    }

    public int getInsetTop() {
        return this.a0.g;
    }

    public ColorStateList getRippleColor() {
        if (p()) {
            return this.a0.n;
        }
        return null;
    }

    public Drawable getSecondaryIcon() {
        return this.h0;
    }

    public int getSecondaryIconGravity() {
        return this.t0;
    }

    public ColorStateList getSecondaryIconTint() {
        return this.g0;
    }

    public PorterDuff.Mode getSecondaryIconTintMode() {
        return this.f0;
    }

    public no6 getShapeAppearance() {
        if (p()) {
            return this.a0.b;
        }
        ev2.r("Attempted to get ShapeAppearance from a MaterialButton which has an overwritten background.");
        return null;
    }

    public po6 getShapeAppearanceModel() {
        if (p()) {
            return this.a0.b.c();
        }
        ev2.r("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
        return null;
    }

    public ColorStateList getStrokeColor() {
        if (p()) {
            return this.a0.m;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (p()) {
            return this.a0.j;
        }
        return 0;
    }

    @Override // defpackage.yn
    public ColorStateList getSupportBackgroundTintList() {
        return p() ? this.a0.l : super.getSupportBackgroundTintList();
    }

    @Override // defpackage.yn
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return p() ? this.a0.k : super.getSupportBackgroundTintMode();
    }

    public final Drawable h(int i) {
        if (i == 0) {
            if (this.h0 == null || !n()) {
                return null;
            }
            return this.h0;
        }
        if (i == 1) {
            if (this.h0 == null || !o()) {
                return null;
            }
            return this.h0;
        }
        if (i == 2 && this.h0 != null && m()) {
            return this.h0;
        }
        return null;
    }

    public final Drawable i(int i) {
        if (i == 0) {
            if (this.e0 == null || !k()) {
                return null;
            }
            return this.e0;
        }
        if (i == 1) {
            if (this.e0 == null || !j()) {
                return null;
            }
            return this.e0;
        }
        if (i == 2 && this.e0 != null && j()) {
            return this.e0;
        }
        return null;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.q0;
    }

    public final boolean j() {
        int i = this.s0;
        return i == 3 || i == 4;
    }

    public final boolean k() {
        int i = this.s0;
        return i == 1 || i == 2;
    }

    public final boolean l() {
        int i = this.s0;
        return i == 16 || i == 32;
    }

    public final boolean m() {
        int i = this.t0;
        return i == 3 || i == 4;
    }

    public final boolean n() {
        int i = this.t0;
        return i == 1 || i == 2;
    }

    public final boolean o() {
        int i = this.t0;
        return i == 16 || i == 32;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (p()) {
            cn4 cn4VarA = this.a0.a(false);
            cq2 cq2Var = cn4VarA.V.b;
            if (cq2Var == null || !cq2Var.a) {
                return;
            }
            float elevation = 0.0f;
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                elevation += ((View) parent).getElevation();
            }
            an4 an4Var = cn4VarA.V;
            if (an4Var.l != elevation) {
                an4Var.l = elevation;
                cn4VarA.n();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        pm4 pm4Var = this.a0;
        if (pm4Var != null && pm4Var.s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F0);
        }
        if (this.q0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // defpackage.yn, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.q0);
    }

    @Override // defpackage.yn, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        pm4 pm4Var = this.a0;
        accessibilityNodeInfo.setCheckable(pm4Var != null && pm4Var.s);
        accessibilityNodeInfo.setChecked(this.q0);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // defpackage.yn, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        r(getMeasuredWidth(), getMeasuredHeight());
        u(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.u0 != i6) {
            this.u0 = i6;
            this.v0 = -2.14748365E9f;
        }
        if (this.v0 == -2.14748365E9f) {
            this.v0 = getMeasuredWidth();
            getParent();
        }
        if (this.A0 == Integer.MIN_VALUE) {
            if (this.e0 == null) {
                i5 = 0;
            } else {
                int iconPadding = getIconPadding();
                int intrinsicWidth = this.k0;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = this.e0.getIntrinsicWidth();
                }
                i5 = iconPadding + intrinsicWidth;
            }
            this.A0 = (getMeasuredWidth() - getTextLayoutWidth()) - i5;
        }
        if (this.w0 == Integer.MIN_VALUE) {
            this.w0 = getPaddingStart();
        }
        if (this.x0 == Integer.MIN_VALUE) {
            this.x0 = getPaddingEnd();
        }
        getParent();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof mm4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        mm4 mm4Var = (mm4) parcelable;
        super.onRestoreInstanceState(mm4Var.U);
        setChecked(mm4Var.W);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        mm4 mm4Var = new mm4(super.onSaveInstanceState());
        mm4Var.W = this.q0;
        return mm4Var;
    }

    @Override // defpackage.yn, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        r(getMeasuredWidth(), getMeasuredHeight());
        u(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean p() {
        pm4 pm4Var = this.a0;
        return (pm4Var == null || pm4Var.q) ? false : true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean z;
        if (isEnabled() && this.a0.t) {
            toggle();
            z = true;
        } else {
            z = false;
        }
        boolean zPerformClick = super.performClick();
        if (z && !zPerformClick) {
            playSoundEffect(0);
        }
        return zPerformClick;
    }

    public final void q(boolean z) {
        Drawable drawable = this.e0;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.e0 = drawableMutate;
            drawableMutate.setTintList(this.d0);
            PorterDuff.Mode mode = this.c0;
            if (mode != null) {
                this.e0.setTintMode(mode);
            }
            int intrinsicWidth = this.k0;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.e0.getIntrinsicWidth();
            }
            int intrinsicHeight = this.k0;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.e0.getIntrinsicHeight();
            }
            Drawable drawable2 = this.e0;
            int i = this.l0;
            int i2 = this.m0;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.e0.setVisible(true, z);
        }
        if (this.e0 != null && this.h0 != null && c()) {
            ev2.o("iconGravity cannot have the same alignment as secondaryIconGravity");
            return;
        }
        if (this.e0 == null && this.h0 != null && c()) {
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (k() && compoundDrawablesRelative[0] != this.e0) || (j() && compoundDrawablesRelative[2] != this.e0) || (l() && compoundDrawablesRelative[1] != this.e0);
        if (z || z2) {
            if (k()) {
                setCompoundDrawablesRelative(this.e0, h(1), h(2), null);
            } else if (j()) {
                setCompoundDrawablesRelative(h(0), h(1), this.e0, null);
            } else if (l()) {
                setCompoundDrawablesRelative(h(0), this.e0, h(2), null);
            }
        }
    }

    public final void r(int i, int i2) {
        if (this.e0 == null || getLayout() == null) {
            return;
        }
        if (k() || j()) {
            this.m0 = 0;
            if (d(this.s0)) {
                this.l0 = 0;
                q(false);
                return;
            }
            int iF = f(i, this.s0);
            if (this.l0 != iF) {
                this.l0 = iF;
                q(false);
                return;
            }
            return;
        }
        if (l()) {
            this.l0 = 0;
            if (this.s0 == 16) {
                this.m0 = 0;
                q(false);
                return;
            }
            int intrinsicHeight = this.k0;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.e0.getIntrinsicHeight();
            }
            int iG = g(i2, intrinsicHeight);
            if (this.m0 != iG) {
                this.m0 = iG;
                q(false);
            }
        }
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.e0 != null) {
            if (this.e0.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public final void s() {
        int i = (int) (this.D0 - this.E0);
        boolean z = getLayoutDirection() == 1;
        int i2 = this.z0;
        if (z) {
            i2 = -i2;
        }
        int i3 = (i / 2) + i2;
        if (getLayoutParams() != null) {
            getLayoutParams().width = (int) (this.v0 + i);
        }
        setPaddingRelative(this.w0 + i3, getPaddingTop(), (this.x0 + i) - i3, getPaddingBottom());
    }

    public void setA11yClassName(String str) {
        this.j0 = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!p()) {
            super.setBackgroundColor(i);
            return;
        }
        pm4 pm4Var = this.a0;
        if (pm4Var.a(false) != null) {
            pm4Var.a(false).setTint(i);
        }
    }

    @Override // defpackage.yn, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!p()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        pm4 pm4Var = this.a0;
        pm4Var.q = true;
        om4 om4Var = pm4Var.a;
        om4Var.setSupportBackgroundTintList(pm4Var.l);
        om4Var.setSupportBackgroundTintMode(pm4Var.k);
        super.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.yn, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? a3a.d(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (p()) {
            this.a0.s = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedInternal(z);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int i) {
        if (getCompoundDrawablePadding() != i) {
            this.v0 = -2.14748365E9f;
        }
        super.setCompoundDrawablePadding(i);
    }

    public void setCornerRadius(int i) {
        if (p()) {
            pm4 pm4Var = this.a0;
            if (pm4Var.r && pm4Var.i == i) {
                return;
            }
            pm4Var.i = i;
            pm4Var.r = true;
            pm4Var.b = pm4Var.b.a(i);
            pm4Var.d();
        }
    }

    public void setCornerRadiusResource(int i) {
        if (p()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCornerSpringForce(vy6 vy6Var) {
        pm4 pm4Var = this.a0;
        pm4Var.c = vy6Var;
        if (pm4Var.b instanceof vz6) {
            pm4Var.d();
        }
    }

    public void setDisplayedWidthDecrease(int i) {
        this.E0 = Math.min(i, this.A0);
        s();
        invalidate();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (p()) {
            cn4 cn4VarA = this.a0.a(false);
            an4 an4Var = cn4VarA.V;
            if (an4Var.m != f) {
                an4Var.m = f;
                cn4VarA.n();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.e0 != drawable) {
            this.v0 = -2.14748365E9f;
            this.e0 = drawable;
            q(true);
            r(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.s0 != i) {
            if (this.e0 != null && this.h0 != null && c()) {
                ev2.o("iconGravity cannot have the same alignment as secondaryIconGravity");
            } else {
                this.s0 = i;
                r(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void setIconPadding(int i) {
        if (this.n0 != i) {
            this.n0 = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? a3a.d(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            ev2.o("iconSize cannot be less than 0");
        } else if (this.k0 != i) {
            this.v0 = -2.14748365E9f;
            this.k0 = i;
            q(true);
            t(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.d0 != colorStateList) {
            this.d0 = colorStateList;
            q(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.c0 != mode) {
            this.c0 = mode;
            q(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(a3a.c(getContext(), i));
    }

    public void setInsetBottom(int i) {
        pm4 pm4Var = this.a0;
        pm4Var.b(pm4Var.e, pm4Var.g, pm4Var.f, i);
    }

    public void setInsetLeft(int i) {
        pm4 pm4Var = this.a0;
        pm4Var.b(i, pm4Var.g, pm4Var.f, pm4Var.h);
    }

    public void setInsetRight(int i) {
        pm4 pm4Var = this.a0;
        pm4Var.b(pm4Var.e, pm4Var.g, i, pm4Var.h);
    }

    public void setInsetTop(int i) {
        pm4 pm4Var = this.a0;
        pm4Var.b(pm4Var.e, i, pm4Var.f, pm4Var.h);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOpticalCenterEnabled(boolean z) {
        if (this.y0 != z) {
            this.y0 = z;
            pm4 pm4Var = this.a0;
            if (z) {
                tq1 tq1Var = new tq1(10, this);
                pm4Var.d = tq1Var;
                cn4 cn4VarA = pm4Var.a(false);
                if (cn4VarA != null) {
                    cn4VarA.v0 = tq1Var;
                }
            } else {
                pm4Var.d = null;
                cn4 cn4VarA2 = pm4Var.a(false);
                if (cn4VarA2 != null) {
                    cn4VarA2.v0 = null;
                }
            }
            post(new b0(20, this));
        }
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (p()) {
            pm4 pm4Var = this.a0;
            om4 om4Var = pm4Var.a;
            if (pm4Var.n != colorStateList) {
                pm4Var.n = colorStateList;
                if (om4Var.getBackground() instanceof RippleDrawable) {
                    RippleDrawable rippleDrawable = (RippleDrawable) om4Var.getBackground();
                    if (colorStateList == null) {
                        colorStateList = ColorStateList.valueOf(0);
                    }
                    rippleDrawable.setColor(colorStateList);
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (p()) {
            setRippleColor(a3a.c(getContext(), i));
        }
    }

    public void setSecondaryIcon(Drawable drawable) {
        if (this.h0 != drawable) {
            this.v0 = -2.14748365E9f;
            this.h0 = drawable;
            this.i0 = false;
            t(true);
            u(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setSecondaryIconGravity(int i) {
        if (this.t0 != i) {
            if (this.h0 != null && this.e0 != null && c()) {
                ev2.o("secondaryIconGravity cannot have the same alignment as iconGravity");
            } else {
                this.t0 = i;
                u(getMeasuredWidth(), getMeasuredHeight());
            }
        }
    }

    public void setSecondaryIconResource(int i) {
        setSecondaryIcon(i != 0 ? a3a.d(getContext(), i) : null);
    }

    public void setSecondaryIconTint(ColorStateList colorStateList) {
        if (this.g0 != colorStateList) {
            this.g0 = colorStateList;
            t(false);
        }
    }

    public void setSecondaryIconTintMode(PorterDuff.Mode mode) {
        if (this.f0 != mode) {
            this.f0 = mode;
            t(false);
        }
    }

    public void setSecondaryIconTintResource(int i) {
        setSecondaryIconTint(a3a.c(getContext(), i));
    }

    public void setShapeAppearance(no6 no6Var) {
        if (!p()) {
            ev2.r("Attempted to set ShapeAppearance on a MaterialButton which has an overwritten background.");
            return;
        }
        pm4 pm4Var = this.a0;
        if (pm4Var.c == null && no6Var.d()) {
            pm4Var.c = e();
            if (pm4Var.b instanceof vz6) {
                pm4Var.d();
            }
        }
        pm4Var.b = no6Var;
        pm4Var.d();
    }

    @Override // defpackage.sp6
    public void setShapeAppearanceModel(po6 po6Var) {
        if (!p()) {
            ev2.r("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
            return;
        }
        pm4 pm4Var = this.a0;
        pm4Var.b = po6Var;
        pm4Var.d();
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (p()) {
            pm4 pm4Var = this.a0;
            pm4Var.p = z;
            pm4Var.e();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (p()) {
            pm4 pm4Var = this.a0;
            if (pm4Var.m != colorStateList) {
                pm4Var.m = colorStateList;
                pm4Var.e();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (p()) {
            setStrokeColor(a3a.c(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (p()) {
            pm4 pm4Var = this.a0;
            if (pm4Var.j != i) {
                pm4Var.j = i;
                pm4Var.e();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (p()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // defpackage.yn
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!p()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        pm4 pm4Var = this.a0;
        if (pm4Var.l != colorStateList) {
            pm4Var.l = colorStateList;
            if (pm4Var.a(false) != null) {
                pm4Var.a(false).setTintList(pm4Var.l);
            }
        }
    }

    @Override // defpackage.yn
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!p()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        pm4 pm4Var = this.a0;
        if (pm4Var.k != mode) {
            pm4Var.k = mode;
            if (pm4Var.a(false) == null || pm4Var.k == null) {
                return;
            }
            pm4Var.a(false).setTintMode(pm4Var.k);
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.v0 = -2.14748365E9f;
        super.setText(charSequence, bufferType);
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        r(getMeasuredWidth(), getMeasuredHeight());
        u(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // defpackage.yn, android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        this.v0 = -2.14748365E9f;
        super.setTextAppearance(context, i);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        this.v0 = -2.14748365E9f;
        super.setTextSize(i, f);
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.a0.t = z;
    }

    @Override // android.widget.TextView
    public void setWidth(int i) {
        this.v0 = -2.14748365E9f;
        super.setWidth(i);
    }

    public void setWidthChangeDirection(nm4 nm4Var) {
        if (this.C0 != nm4Var) {
            this.C0 = nm4Var;
        }
    }

    public void setWidthChangeMax(int i) {
        if (this.B0 != i) {
            this.B0 = i;
        }
    }

    public final void t(boolean z) {
        Drawable drawable = this.h0;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.h0 = drawableMutate;
            drawableMutate.setTintList(this.g0);
            PorterDuff.Mode mode = this.f0;
            if (mode != null) {
                this.h0.setTintMode(mode);
            }
            int intrinsicWidth = this.k0;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.h0.getIntrinsicWidth();
            }
            int intrinsicHeight = this.k0;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.h0.getIntrinsicHeight();
            }
            Drawable drawable2 = this.h0;
            int i = this.o0;
            int i2 = this.p0;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.h0.setVisible(true, z);
        }
        if (this.h0 != null && this.e0 != null && c()) {
            ev2.o("secondaryIconGravity cannot have the same alignment as iconGravity");
            return;
        }
        if (this.h0 == null) {
            if (this.i0) {
                return;
            }
            if (this.e0 != null && c()) {
                return;
            }
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        boolean z2 = (n() && compoundDrawablesRelative[0] != this.h0) || (m() && compoundDrawablesRelative[2] != this.h0) || (o() && compoundDrawablesRelative[1] != this.h0);
        if (z || z2) {
            if (n()) {
                setCompoundDrawablesRelative(this.h0, i(1), i(2), null);
            } else if (m()) {
                setCompoundDrawablesRelative(i(0), i(1), this.h0, null);
            } else if (o()) {
                setCompoundDrawablesRelative(i(0), this.h0, i(2), null);
            }
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.q0);
    }

    public final void u(int i, int i2) {
        if (this.h0 == null || getLayout() == null) {
            return;
        }
        if (n() || m()) {
            this.p0 = 0;
            if (d(this.t0)) {
                this.o0 = 0;
                t(false);
                return;
            }
            int iF = f(i, this.t0);
            if (this.o0 != iF) {
                this.o0 = iF;
                t(false);
                return;
            }
            return;
        }
        if (o()) {
            this.o0 = 0;
            if (this.t0 == 16) {
                this.p0 = 0;
                t(false);
                return;
            }
            int intrinsicHeight = this.k0;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.h0.getIntrinsicHeight();
            }
            int iG = g(i2, intrinsicHeight);
            if (this.p0 != iG) {
                this.p0 = iG;
                t(false);
            }
        }
    }

    public void setOnPressedChangeListenerInternal(lm4 lm4Var) {
    }

    public void setSizeChange(wz6 wz6Var) {
    }
}
