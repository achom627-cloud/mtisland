package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xn {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public xn() {
        this.b = new gl3[32];
        this.c = new float[32];
        this.d = new byte[32];
        iy4 iy4Var = sb6.a;
        this.e = new iy4();
        this.f = new iy4();
    }

    public void a() {
        View view = (View) this.b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((pm1) this.d) != null) {
                if (((pm1) this.f) == null) {
                    this.f = new pm1();
                }
                pm1 pm1Var = (pm1) this.f;
                pm1Var.c = null;
                pm1Var.b = false;
                pm1Var.d = null;
                pm1Var.a = false;
                WeakHashMap weakHashMap = vt7.a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    pm1Var.b = true;
                    pm1Var.c = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    pm1Var.a = true;
                    pm1Var.d = backgroundTintMode;
                }
                if (pm1Var.b || pm1Var.a) {
                    yo.d(background, pm1Var, view.getDrawableState());
                    return;
                }
            }
            pm1 pm1Var2 = (pm1) this.e;
            if (pm1Var2 != null) {
                yo.d(background, pm1Var2, view.getDrawableState());
                return;
            }
            pm1 pm1Var3 = (pm1) this.d;
            if (pm1Var3 != null) {
                yo.d(background, pm1Var3, view.getDrawableState());
            }
        }
    }

    public ColorStateList b() {
        pm1 pm1Var = (pm1) this.e;
        if (pm1Var != null) {
            return (ColorStateList) pm1Var.c;
        }
        return null;
    }

    public PorterDuff.Mode c() {
        pm1 pm1Var = (pm1) this.e;
        if (pm1Var != null) {
            return (PorterDuff.Mode) pm1Var.d;
        }
        return null;
    }

    public void d(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListG;
        View view = (View) this.b;
        Context context = view.getContext();
        int[] iArr = iz5.y;
        uu4 uu4VarS = uu4.S(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) uu4VarS.W;
        View view2 = (View) this.b;
        Context context2 = view2.getContext();
        TypedArray typedArray2 = (TypedArray) uu4VarS.W;
        WeakHashMap weakHashMap = vt7.a;
        tt7.b(view2, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.a = typedArray.getResourceId(0, -1);
                yo yoVar = (yo) this.c;
                Context context3 = view.getContext();
                int i2 = this.a;
                synchronized (yoVar) {
                    colorStateListG = yoVar.a.g(context3, i2);
                }
                if (colorStateListG != null) {
                    i(colorStateListG);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(uu4VarS.B(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(wj2.a(typedArray.getInt(2, -1), null));
            }
            uu4VarS.T();
        } catch (Throwable th) {
            uu4VarS.T();
            throw th;
        }
    }

    public i05 e(String str) {
        h05 h05Var;
        str.getClass();
        g77 g77Var = (g77) this.f;
        if (g77Var == null || (h05Var = (h05) g77Var.getValue()) == null) {
            return null;
        }
        int i = j05.Y;
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Bundle bundleD = h05Var.d(uri, (LinkedHashMap) this.d);
        if (bundleD == null) {
            return null;
        }
        return new i05((j05) this.b, bundleD, h05Var.l, h05Var.b(uri), false);
    }

    public void f() {
        this.a = -1;
        i(null);
        a();
    }

    public void g(int i) {
        ColorStateList colorStateListG;
        this.a = i;
        yo yoVar = (yo) this.c;
        if (yoVar != null) {
            Context context = ((View) this.b).getContext();
            synchronized (yoVar) {
                colorStateListG = yoVar.a.g(context, i);
            }
        } else {
            colorStateListG = null;
        }
        i(colorStateListG);
        a();
    }

    public void h(gl3 gl3Var) {
        int iC = bt.C((gl3[]) this.b, gl3Var);
        if (iC >= 0) {
            gl3[] gl3VarArr = (gl3[]) this.b;
            int i = iC + 1;
            bt.k(iC, i, this.a, gl3VarArr, gl3VarArr);
            gl3[] gl3VarArr2 = (gl3[]) this.b;
            int i2 = this.a;
            gl3VarArr2[i2 - 1] = null;
            float[] fArr = (float[]) this.c;
            bt.l(fArr, fArr, iC, i, i2);
            byte[] bArr = (byte[]) this.d;
            bt.i(iC, i, this.a, bArr, bArr);
            this.a--;
        }
    }

    public void i(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((pm1) this.d) == null) {
                this.d = new pm1();
            }
            pm1 pm1Var = (pm1) this.d;
            pm1Var.c = colorStateList;
            pm1Var.b = true;
        } else {
            this.d = null;
        }
        a();
    }

    public void j(ColorStateList colorStateList) {
        if (((pm1) this.e) == null) {
            this.e = new pm1();
        }
        pm1 pm1Var = (pm1) this.e;
        pm1Var.c = colorStateList;
        pm1Var.b = true;
        a();
    }

    public void k(PorterDuff.Mode mode) {
        if (((pm1) this.e) == null) {
            this.e = new pm1();
        }
        pm1 pm1Var = (pm1) this.e;
        pm1Var.d = mode;
        pm1Var.a = true;
        a();
    }

    public xn(View view) {
        this.a = -1;
        this.b = view;
        this.c = yo.a();
    }
}
