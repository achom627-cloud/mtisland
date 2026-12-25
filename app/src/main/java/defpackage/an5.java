package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class an5 {
    public final String a;
    public final int b;
    public final Drawable c;
    public final x83 d;

    public an5(String str, int i, Drawable drawable, x83 x83Var) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = drawable;
        this.d = x83Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an5)) {
            return false;
        }
        an5 an5Var = (an5) obj;
        return oz3.d(this.a, an5Var.a) && this.b == an5Var.b;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    public final String toString() {
        return "PlayerButton(actionName=" + this.a + ", drawableId=" + this.b + ", drawable=" + this.c + ", action=" + this.d + ")";
    }
}
