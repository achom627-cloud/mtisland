package defpackage;

import android.graphics.drawable.Drawable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sx7 {
    public final String a;
    public final String b;
    public final Drawable c;
    public final ArrayList d;

    public sx7(String str, String str2, Drawable drawable, ArrayList arrayList) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = drawable;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx7)) {
            return false;
        }
        sx7 sx7Var = (sx7) obj;
        return this.a.equals(sx7Var.a) && oz3.d(this.b, sx7Var.b) && oz3.d(this.c, sx7Var.c) && this.d.equals(sx7Var.d);
    }

    public final int hashCode() {
        int iF = kq5.f(this.a.hashCode() * 31, 31, this.b);
        Drawable drawable = this.c;
        return this.d.hashCode() + ((iF + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = uq1.o("WidgetsApp(packageName=", this.a, ", appName=", this.b, ", appIconResourceDrawable=");
        sbO.append(this.c);
        sbO.append(", widgets=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
