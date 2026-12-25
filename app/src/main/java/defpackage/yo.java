package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yo {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static yo c;
    public p56 a;

    public static synchronized yo a() {
        try {
            if (c == null) {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized void c() {
        if (c == null) {
            yo yoVar = new yo();
            c = yoVar;
            yoVar.a = p56.c();
            p56 p56Var = c.a;
            xo xoVar = new xo(0);
            synchronized (p56Var) {
                p56Var.e = xoVar;
            }
        }
    }

    public static void d(Drawable drawable, pm1 pm1Var, int[] iArr) {
        PorterDuff.Mode mode = p56.f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = pm1Var.b;
        if (!z && !pm1Var.a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        ColorStateList colorStateList = z ? (ColorStateList) pm1Var.c : null;
        PorterDuff.Mode mode2 = pm1Var.a ? (PorterDuff.Mode) pm1Var.d : p56.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterF = p56.f(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.d(context, i);
    }
}
