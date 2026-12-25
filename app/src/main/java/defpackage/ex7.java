package defpackage;

import android.content.ComponentName;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ex7 {
    public final String a;
    public final String b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final boolean j;
    public final Drawable k;
    public final Drawable l;
    public final boolean m;
    public final ComponentName n;
    public final ComponentName o;

    public ex7(String str, String str2, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, Drawable drawable, Drawable drawable2, boolean z3, ComponentName componentName, ComponentName componentName2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = z;
        this.j = z2;
        this.k = drawable;
        this.l = drawable2;
        this.m = z3;
        this.n = componentName;
        this.o = componentName2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex7)) {
            return false;
        }
        ex7 ex7Var = (ex7) obj;
        return oz3.d(this.a, ex7Var.a) && oz3.d(this.b, ex7Var.b) && this.c == ex7Var.c && this.d == ex7Var.d && this.e == ex7Var.e && this.f == ex7Var.f && this.g == ex7Var.g && this.h == ex7Var.h && this.i == ex7Var.i && this.j == ex7Var.j && oz3.d(this.k, ex7Var.k) && oz3.d(this.l, ex7Var.l) && this.m == ex7Var.m && this.n.equals(ex7Var.n) && oz3.d(this.o, ex7Var.o);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iG = kq5.g(kq5.g(hi0.x(this.h, hi0.x(this.g, hi0.x(this.f, hi0.x(this.e, hi0.x(this.d, hi0.x(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31, this.i), 31, this.j);
        Drawable drawable = this.k;
        int iHashCode2 = (iG + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.l;
        int iHashCode3 = (this.n.hashCode() + kq5.g((iHashCode2 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31, 31, this.m)) * 31;
        ComponentName componentName = this.o;
        return iHashCode3 + (componentName != null ? componentName.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("Widget(appName=", this.a, ", widgetTitle=", this.b, ", widgetSizeWidth=");
        sbO.append(this.c);
        sbO.append(", widgetSizeHeight=");
        sbO.append(this.d);
        sbO.append(", widgetMinSizeWidth=");
        sbO.append(this.e);
        sbO.append(", widgetMinSizeHeight=");
        sbO.append(this.f);
        sbO.append(", widgetMaxSizeWidth=");
        sbO.append(this.g);
        sbO.append(", widgetMaxSizeHeight=");
        sbO.append(this.h);
        sbO.append(", canResizeWidth=");
        sbO.append(this.i);
        sbO.append(", canResizeHeight=");
        sbO.append(this.j);
        sbO.append(", appIconDrawable=");
        sbO.append(this.k);
        sbO.append(", previewDrawable=");
        sbO.append(this.l);
        sbO.append(", needConfiguration=");
        sbO.append(this.m);
        sbO.append(", provider=");
        sbO.append(this.n);
        sbO.append(", configurationComponentName=");
        sbO.append(this.o);
        sbO.append(")");
        return sbO.toString();
    }
}
