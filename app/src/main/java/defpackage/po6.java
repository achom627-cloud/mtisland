package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class po6 implements no6 {
    public a69 a;
    public a69 b;
    public a69 c;
    public a69 d;
    public pq1 e;
    public pq1 f;
    public pq1 g;
    public pq1 h;
    public cn2 i;
    public cn2 j;
    public cn2 k;
    public cn2 l;

    public static oo6 e(Context context, AttributeSet attributeSet, int i, int i2) {
        i iVar = new i(0.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hz5.j, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, resourceId);
        if (resourceId2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(resourceId2, true);
        }
        return f(contextThemeWrapper.obtainStyledAttributes(hz5.o), iVar);
    }

    public static oo6 f(TypedArray typedArray, i iVar) {
        try {
            int i = typedArray.getInt(0, 0);
            int i2 = typedArray.getInt(3, i);
            int i3 = typedArray.getInt(4, i);
            int i4 = typedArray.getInt(2, i);
            int i5 = typedArray.getInt(1, i);
            pq1 pq1VarG = g(typedArray, 5, iVar);
            pq1 pq1VarG2 = g(typedArray, 8, pq1VarG);
            pq1 pq1VarG3 = g(typedArray, 9, pq1VarG);
            pq1 pq1VarG4 = g(typedArray, 7, pq1VarG);
            pq1 pq1VarG5 = g(typedArray, 6, pq1VarG);
            oo6 oo6Var = new oo6();
            oo6Var.a = m58.d(i2);
            oo6Var.e = pq1VarG2;
            oo6Var.b = m58.d(i3);
            oo6Var.f = pq1VarG3;
            oo6Var.c = m58.d(i4);
            oo6Var.g = pq1VarG4;
            oo6Var.d = m58.d(i5);
            oo6Var.h = pq1VarG5;
            return oo6Var;
        } finally {
            typedArray.recycle();
        }
    }

    public static pq1 g(TypedArray typedArray, int i, pq1 pq1Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new i(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new y26(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return pq1Var;
    }

    @Override // defpackage.no6
    public final po6 a(float f) {
        oo6 oo6VarI = i();
        oo6VarI.e = new i(f);
        oo6VarI.f = new i(f);
        oo6VarI.g = new i(f);
        oo6VarI.h = new i(f);
        return oo6VarI.a();
    }

    @Override // defpackage.no6
    public final boolean d() {
        return false;
    }

    public final boolean h(RectF rectF) {
        boolean z = this.l.getClass().equals(cn2.class) && this.j.getClass().equals(cn2.class) && this.i.getClass().equals(cn2.class) && this.k.getClass().equals(cn2.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && (this.b instanceof u86) && (this.a instanceof u86) && (this.c instanceof u86) && (this.d instanceof u86);
    }

    public final oo6 i() {
        oo6 oo6Var = new oo6();
        oo6Var.a = this.a;
        oo6Var.b = this.b;
        oo6Var.c = this.c;
        oo6Var.d = this.d;
        oo6Var.e = this.e;
        oo6Var.f = this.f;
        oo6Var.g = this.g;
        oo6Var.h = this.h;
        oo6Var.i = this.i;
        oo6Var.j = this.j;
        oo6Var.k = this.k;
        oo6Var.l = this.l;
        return oo6Var;
    }

    public final String toString() {
        return "[" + this.e + ", " + this.f + ", " + this.g + ", " + this.h + "]";
    }

    @Override // defpackage.no6
    public final po6 b(int[] iArr) {
        return this;
    }

    @Override // defpackage.no6
    public final po6 c() {
        return this;
    }
}
