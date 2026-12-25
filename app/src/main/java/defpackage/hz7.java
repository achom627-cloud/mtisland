package defpackage;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hz7 {
    public final l70 a;
    public final float b;

    public hz7(Rect rect, float f) {
        this.a = new l70(rect.left, rect.top, rect.right, rect.bottom);
        this.b = f;
    }

    public final Rect a() {
        l70 l70Var = this.a;
        l70Var.getClass();
        return new Rect(l70Var.a, l70Var.b, l70Var.c, l70Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!hz7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        hz7 hz7Var = (hz7) obj;
        return oz3.d(this.a, hz7Var.a) && this.b == hz7Var.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WindowMetrics(_bounds=" + this.a + ", density=" + this.b + ')';
    }
}
