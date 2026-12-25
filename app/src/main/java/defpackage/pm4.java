package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.focus.FocusRingDrawable;
import com.pryshedko.mtisland.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pm4 {
    public final om4 a;
    public no6 b;
    public vy6 c;
    public tq1 d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public PorterDuff.Mode k;
    public ColorStateList l;
    public ColorStateList m;
    public ColorStateList n;
    public cn4 o;
    public boolean s;
    public RippleDrawable u;
    public int v;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean t = true;

    public pm4(om4 om4Var, no6 no6Var) {
        this.a = om4Var;
        this.b = no6Var;
    }

    public final cn4 a(boolean z) {
        RippleDrawable rippleDrawable = this.u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (cn4) ((LayerDrawable) ((InsetDrawable) this.u.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void b(int i, int i2, int i3, int i4) {
        om4 om4Var = this.a;
        int paddingStart = om4Var.getPaddingStart();
        int paddingTop = om4Var.getPaddingTop();
        int paddingEnd = om4Var.getPaddingEnd();
        int paddingBottom = om4Var.getPaddingBottom();
        int i5 = this.e;
        int i6 = this.g;
        int i7 = this.f;
        int i8 = this.h;
        this.e = i;
        this.g = i2;
        this.f = i3;
        this.h = i4;
        if (!this.q) {
            c();
        }
        om4Var.setPaddingRelative((paddingStart + i) - i5, (paddingTop + i2) - i6, (paddingEnd + i3) - i7, (paddingBottom + i4) - i8);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0128  */
    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0134  */
    /* JADX WARN: Code duplicated, block: B:57:0x0140 A[LOOP:0: B:52:0x012e->B:57:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0143 A[EDGE_INSN: B:58:0x0143->B:59:0x0144 BREAK  A[LOOP:0: B:52:0x012e->B:57:0x0140]] */
    /* JADX WARN: Code duplicated, block: B:62:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x013c A[SYNTHETIC] */
    public final void c() {
        FocusRingDrawable focusRingDrawable;
        LayerDrawable layerDrawable;
        Drawable drawable;
        cn4 cn4Var = new cn4(this.b);
        vy6 vy6Var = this.c;
        if (vy6Var != null) {
            cn4Var.i(vy6Var);
        }
        tq1 tq1Var = this.d;
        if (tq1Var != null) {
            cn4Var.v0 = tq1Var;
        }
        om4 om4Var = this.a;
        Context context = om4Var.getContext();
        cn4Var.V.b = new cq2(context);
        cn4Var.n();
        cn4Var.setTintList(this.l);
        PorterDuff.Mode mode = this.k;
        if (mode != null) {
            cn4Var.setTintMode(mode);
        }
        float f = this.j;
        ColorStateList colorStateList = this.m;
        cn4Var.V.j = f;
        cn4Var.invalidateSelf();
        an4 an4Var = cn4Var.V;
        if (an4Var.d != colorStateList) {
            an4Var.d = colorStateList;
            cn4Var.onStateChange(cn4Var.getState());
        }
        cn4 cn4Var2 = new cn4(this.b);
        vy6 vy6Var2 = this.c;
        if (vy6Var2 != null) {
            cn4Var2.i(vy6Var2);
        }
        int i = 0;
        cn4Var2.setTint(0);
        float f2 = this.j;
        int iH = this.p ? k58.h(om4Var, R.attr.colorSurface) : 0;
        cn4Var2.V.j = f2;
        cn4Var2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iH);
        an4 an4Var2 = cn4Var2.V;
        if (an4Var2.d != colorStateListValueOf) {
            an4Var2.d = colorStateListValueOf;
            cn4Var2.onStateChange(cn4Var2.getState());
        }
        cn4 cn4Var3 = new cn4(this.b);
        this.o = cn4Var3;
        vy6 vy6Var3 = this.c;
        if (vy6Var3 != null) {
            cn4Var3.i(vy6Var3);
        }
        this.o.setTint(-1);
        ColorStateList colorStateListValueOf2 = this.n;
        if (colorStateListValueOf2 == null) {
            colorStateListValueOf2 = ColorStateList.valueOf(0);
        }
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf2, new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{cn4Var2, cn4Var}), this.e, this.g, this.f, this.h), this.o);
        this.u = rippleDrawable;
        ColorDrawable colorDrawable = FocusRingDrawable.j0;
        if (g58.d(context.getTheme(), R.attr.focusRingsEnabled, false)) {
            FocusRingDrawable focusRingDrawable2 = new FocusRingDrawable(context, FocusRingDrawable.j0);
            rippleDrawable.addLayer(focusRingDrawable2);
            focusRingDrawable2.setCallback(rippleDrawable);
        }
        om4Var.setInternalBackground(this.u);
        cn4 cn4VarA = a(false);
        if (cn4VarA != null) {
            float f3 = this.v;
            an4 an4Var3 = cn4VarA.V;
            if (an4Var3.m != f3) {
                an4Var3.m = f3;
                cn4VarA.n();
            }
            cn4VarA.setState(om4Var.getDrawableState());
        }
        Drawable background = om4Var.getBackground();
        if (!(background instanceof FocusRingDrawable)) {
            if (!(background instanceof DrawableWrapper)) {
                if (background instanceof LayerDrawable) {
                    focusRingDrawable = null;
                    break;
                }
                layerDrawable = (LayerDrawable) background;
                while (true) {
                    if (i < layerDrawable.getNumberOfLayers()) {
                        focusRingDrawable = null;
                        break;
                    }
                    drawable = layerDrawable.getDrawable(i);
                    if (drawable instanceof FocusRingDrawable) {
                        focusRingDrawable = (FocusRingDrawable) drawable;
                        break;
                    }
                    i++;
                }
            } else {
                Drawable drawable2 = ((DrawableWrapper) background).getDrawable();
                if (!(drawable2 instanceof FocusRingDrawable)) {
                    if (background instanceof LayerDrawable) {
                        focusRingDrawable = null;
                        break;
                    }
                    layerDrawable = (LayerDrawable) background;
                    while (true) {
                        if (i < layerDrawable.getNumberOfLayers()) {
                            focusRingDrawable = null;
                            break;
                        }
                        drawable = layerDrawable.getDrawable(i);
                        if (drawable instanceof FocusRingDrawable) {
                            focusRingDrawable = (FocusRingDrawable) drawable;
                            break;
                        }
                        i++;
                    }
                } else {
                    focusRingDrawable = (FocusRingDrawable) drawable2;
                }
            }
        } else {
            focusRingDrawable = (FocusRingDrawable) background;
        }
        if (focusRingDrawable != null) {
            focusRingDrawable.b0 = new WeakReference(cn4VarA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    public final void d() {
        sp6 sp6Var;
        cn4 cn4VarA = a(false);
        if (cn4VarA != null) {
            cn4VarA.j(this.b);
            vy6 vy6Var = this.c;
            if (vy6Var != null) {
                cn4VarA.i(vy6Var);
            }
        }
        cn4 cn4VarA2 = a(true);
        if (cn4VarA2 != null) {
            cn4VarA2.j(this.b);
            vy6 vy6Var2 = this.c;
            if (vy6Var2 != null) {
                cn4VarA2.i(vy6Var2);
            }
        }
        RippleDrawable rippleDrawable = this.u;
        if (rippleDrawable != null) {
            Object objFindDrawableByLayerId = rippleDrawable.findDrawableByLayerId(android.R.id.mask);
            if (objFindDrawableByLayerId instanceof sp6) {
                sp6Var = (sp6) objFindDrawableByLayerId;
            } else {
                sp6Var = null;
            }
        } else {
            sp6Var = null;
        }
        if (sp6Var != null) {
            boolean z = sp6Var instanceof cn4;
            no6 no6Var = this.b;
            if (!z) {
                sp6Var.setShapeAppearanceModel(no6Var.c());
                return;
            }
            cn4 cn4Var = (cn4) sp6Var;
            cn4Var.j(no6Var);
            vy6 vy6Var3 = this.c;
            if (vy6Var3 != null) {
                cn4Var.i(vy6Var3);
            }
        }
    }

    public final void e() {
        cn4 cn4VarA = a(false);
        cn4 cn4VarA2 = a(true);
        if (cn4VarA != null) {
            float f = this.j;
            ColorStateList colorStateList = this.m;
            cn4VarA.V.j = f;
            cn4VarA.invalidateSelf();
            an4 an4Var = cn4VarA.V;
            if (an4Var.d != colorStateList) {
                an4Var.d = colorStateList;
                cn4VarA.onStateChange(cn4VarA.getState());
            }
            if (cn4VarA2 != null) {
                float f2 = this.j;
                int iH = this.p ? k58.h(this.a, R.attr.colorSurface) : 0;
                cn4VarA2.V.j = f2;
                cn4VarA2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iH);
                an4 an4Var2 = cn4VarA2.V;
                if (an4Var2.d != colorStateListValueOf) {
                    an4Var2.d = colorStateListValueOf;
                    cn4VarA2.onStateChange(cn4VarA2.getState());
                }
            }
        }
    }
}
