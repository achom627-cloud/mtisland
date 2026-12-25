package defpackage;

import android.util.Range;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gx {
    public static final Range h = new Range(0, 0);
    public final Size a;
    public final Size b;
    public final ul2 c;
    public final int d;
    public final Range e;
    public final zl1 f;
    public final boolean g;

    public gx(Size size, Size size2, ul2 ul2Var, int i, Range range, zl1 zl1Var, boolean z) {
        this.a = size;
        this.b = size2;
        this.c = ul2Var;
        this.d = i;
        this.e = range;
        this.f = zl1Var;
        this.g = z;
    }

    public static uw a(Size size) {
        uw uwVar = new uw(1);
        if (size == null) {
            b66.d("Null resolution");
            return null;
        }
        uwVar.c = size;
        uwVar.d = size;
        uwVar.b = 0;
        Range range = h;
        if (range == null) {
            b66.d("Null expectedFrameRateRange");
            return null;
        }
        uwVar.f = range;
        uwVar.e = ul2.d;
        uwVar.h = Boolean.FALSE;
        return uwVar;
    }

    public final uw b() {
        uw uwVar = new uw(1);
        uwVar.c = this.a;
        uwVar.d = this.b;
        uwVar.e = this.c;
        uwVar.b = Integer.valueOf(this.d);
        uwVar.f = this.e;
        uwVar.g = this.f;
        uwVar.h = Boolean.valueOf(this.g);
        return uwVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gx) {
            gx gxVar = (gx) obj;
            if (this.a.equals(gxVar.a) && this.b.equals(gxVar.b) && this.c.equals(gxVar.c) && this.d == gxVar.d && this.e.equals(gxVar.e)) {
                zl1 zl1Var = gxVar.f;
                zl1 zl1Var2 = this.f;
                if (zl1Var2 != null ? zl1Var2.equals(zl1Var) : zl1Var == null) {
                    if (this.g == gxVar.g) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        zl1 zl1Var = this.f;
        return (this.g ? 1231 : 1237) ^ ((iHashCode ^ (zl1Var == null ? 0 : zl1Var.hashCode())) * 1000003);
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.a + ", originalConfiguredResolution=" + this.b + ", dynamicRange=" + this.c + ", sessionType=" + this.d + ", expectedFrameRateRange=" + this.e + ", implementationOptions=" + this.f + ", zslDisabled=" + this.g + "}";
    }
}
