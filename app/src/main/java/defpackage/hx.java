package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hx {
    public final Size a;
    public final Rect b;
    public final oi0 c;
    public final int d;
    public final boolean e;

    public hx(Size size, Rect rect, oi0 oi0Var, int i, boolean z) {
        if (size == null) {
            b66.d("Null inputSize");
            throw null;
        }
        this.a = size;
        if (rect == null) {
            b66.d("Null inputCropRect");
            throw null;
        }
        this.b = rect;
        this.c = oi0Var;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hx) {
            hx hxVar = (hx) obj;
            if (this.a.equals(hxVar.a) && this.b.equals(hxVar.b)) {
                oi0 oi0Var = hxVar.c;
                oi0 oi0Var2 = this.c;
                if (oi0Var2 != null ? oi0Var2.equals(oi0Var) : oi0Var == null) {
                    if (this.d == hxVar.d && this.e == hxVar.e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        oi0 oi0Var = this.c;
        return (this.e ? 1231 : 1237) ^ ((((iHashCode ^ (oi0Var == null ? 0 : oi0Var.hashCode())) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        return "CameraInputInfo{inputSize=" + this.a + ", inputCropRect=" + this.b + ", cameraInternal=" + this.c + ", rotationDegrees=" + this.d + ", mirroring=" + this.e + "}";
    }
}
