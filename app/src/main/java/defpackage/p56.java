package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.pryshedko.mtisland.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p56 {
    public static p56 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public xo e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final o56 h = new o56(6);

    public static synchronized p56 c() {
        try {
            if (g == null) {
                g = new p56();
            }
        } catch (Throwable th) {
            throw th;
        }
        return g;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        o56 o56Var = h;
        o56Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) o56Var.c(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        if (this.a == null) {
            this.a = new WeakHashMap();
        }
        hy6 hy6Var = (hy6) this.a.get(context);
        if (hy6Var == null) {
            hy6Var = new hy6(0);
            this.a.put(context, hy6Var);
        }
        int i2 = hy6Var.X;
        if (i2 != 0 && i <= hy6Var.V[i2 - 1]) {
            hy6Var.d(i, colorStateList);
            return;
        }
        if (hy6Var.U && i2 >= hy6Var.V.length) {
            us9.b(hy6Var);
        }
        int i3 = hy6Var.X;
        if (i3 >= hy6Var.V.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            hy6Var.V = Arrays.copyOf(hy6Var.V, i7);
            hy6Var.W = Arrays.copyOf(hy6Var.W, i7);
        }
        hy6Var.V[i3] = i;
        hy6Var.W[i3] = colorStateList;
        hy6Var.X = i3 + 1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    public final Drawable b(Context context, int i) {
        Object obj;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        LayerDrawable layerDrawableF;
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            wg4 wg4Var = (wg4) this.b.get(context);
            obj = null;
            if (wg4Var != null && (weakReference = (WeakReference) wg4Var.c(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    wg4Var.f(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e == null) {
            layerDrawableF = null;
        } else if (i == R.drawable.abc_cab_background_top_material) {
            layerDrawableF = new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, 2131165255)});
        } else if (i == R.drawable.abc_ratingbar_material) {
            layerDrawableF = xo.f(this, context, R.dimen.abc_star_big);
        } else if (i == R.drawable.abc_ratingbar_indicator_material) {
            layerDrawableF = xo.f(this, context, R.dimen.abc_star_medium);
        } else if (i == R.drawable.abc_ratingbar_small_material) {
            layerDrawableF = xo.f(this, context, R.dimen.abc_star_small);
        } else {
            layerDrawableF = null;
        }
        if (layerDrawableF == null) {
            return layerDrawableF;
        }
        layerDrawableF.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableF.getConstantState();
                if (constantState2 == null) {
                    return layerDrawableF;
                }
                wg4 wg4Var2 = (wg4) this.b.get(context);
                if (wg4Var2 == null) {
                    wg4Var2 = new wg4(obj);
                    this.b.put(context, wg4Var2);
                }
                wg4Var2.e(j, new WeakReference(constantState2));
                return layerDrawableF;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i, false);
    }

    public final synchronized Drawable e(Context context, int i, boolean z) {
        Drawable drawableB;
        try {
            if (!this.d) {
                this.d = true;
                Drawable drawableD = d(context, R.drawable.abc_vector_test);
                if (drawableD == null || (!(drawableD instanceof xr7) && !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName()))) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableB = b(context, i);
            if (drawableB == null) {
                drawableB = context.getDrawable(i);
            }
            if (drawableB != null) {
                drawableB = h(context, i, z, drawableB);
            }
            if (drawableB != null) {
                int i2 = wj2.a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        hy6 hy6Var;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateListG = null;
        colorStateList = (weakHashMap == null || (hy6Var = (hy6) weakHashMap.get(context)) == null) ? null : (ColorStateList) hy6Var.b(i);
        if (colorStateList == null) {
            xo xoVar = this.e;
            if (xoVar != null) {
                colorStateListG = xoVar.g(context, i);
            }
            if (colorStateListG != null) {
                a(context, i, colorStateListG);
            }
            colorStateList = colorStateListG;
        }
        return colorStateList;
    }

    public final Drawable h(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int iRound;
        PorterDuffColorFilter porterDuffColorFilterF;
        ColorStateList colorStateListG = g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListG);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        xo xoVar = this.e;
        int i2 = R.attr.colorControlNormal;
        if (xoVar != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = rd7.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = yo.b;
                xo.i(drawableFindDrawableByLayerId, iC, mode2);
                xo.i(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), rd7.c(context, R.attr.colorControlNormal), mode2);
                xo.i(layerDrawable.findDrawableByLayerId(android.R.id.progress), rd7.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = rd7.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = yo.b;
                xo.i(drawableFindDrawableByLayerId2, iB, mode3);
                xo.i(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), rd7.c(context, R.attr.colorControlActivated), mode3);
                xo.i(layerDrawable2.findDrawableByLayerId(android.R.id.progress), rd7.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        xo xoVar2 = this.e;
        boolean z3 = false;
        if (xoVar2 != null) {
            PorterDuff.Mode mode4 = yo.b;
            if (xo.c((int[]) xoVar2.a, i)) {
                z2 = true;
                iRound = -1;
            } else {
                if (xo.c((int[]) xoVar2.c, i)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean zC = xo.c((int[]) xoVar2.d, i);
                    i2 = android.R.attr.colorBackground;
                    if (zC) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == 2131165275) {
                        iRound = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                        z2 = true;
                    } else {
                        if (i != R.drawable.abc_dialog_material_background) {
                            z2 = false;
                            i2 = 0;
                        }
                        iRound = -1;
                    }
                }
                z2 = true;
                iRound = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                int iC2 = rd7.c(context, i2);
                synchronized (yo.class) {
                    porterDuffColorFilterF = f(iC2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterF);
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }
}
