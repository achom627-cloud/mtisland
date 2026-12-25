package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xv {
    public final z47 a;
    public final int b;
    public final Size c;
    public final ul2 d;
    public final List e;
    public final zl1 f;
    public final int g;
    public final Range h;
    public final boolean i;
    public final int j;

    public xv(z47 z47Var, int i, Size size, ul2 ul2Var, List list, zl1 zl1Var, int i2, Range range, boolean z, int i3) {
        this.a = z47Var;
        this.b = i;
        this.c = size;
        if (ul2Var == null) {
            b66.d("Null dynamicRange");
            throw null;
        }
        this.d = ul2Var;
        this.e = list;
        this.f = zl1Var;
        this.g = i2;
        if (range == null) {
            b66.d("Null targetFrameRate");
            throw null;
        }
        this.h = range;
        this.i = z;
        this.j = i3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xv)) {
            return false;
        }
        xv xvVar = (xv) obj;
        if (!this.a.equals(xvVar.a) || this.b != xvVar.b || !this.c.equals(xvVar.c) || !this.d.equals(xvVar.d) || !this.e.equals(xvVar.e)) {
            return false;
        }
        zl1 zl1Var = xvVar.f;
        zl1 zl1Var2 = this.f;
        if (zl1Var2 == null) {
            if (zl1Var != null) {
                return false;
            }
        } else if (!zl1Var2.equals(zl1Var)) {
            return false;
        }
        return this.g == xvVar.g && this.h.equals(xvVar.h) && this.i == xvVar.i && this.j == xvVar.j;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        zl1 zl1Var = this.f;
        return this.j ^ ((((((((iHashCode ^ (zl1Var == null ? 0 : zl1Var.hashCode())) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ (this.i ? 1231 : 1237)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttachedSurfaceInfo{surfaceConfig=");
        sb.append(this.a);
        sb.append(", imageFormat=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", dynamicRange=");
        sb.append(this.d);
        sb.append(", captureTypes=");
        sb.append(this.e);
        sb.append(", implementationOptions=");
        sb.append(this.f);
        sb.append(", sessionType=");
        sb.append(this.g);
        sb.append(", targetFrameRate=");
        sb.append(this.h);
        sb.append(", strictFrameRateRequired=");
        sb.append(this.i);
        sb.append(", customMaxFrameRate=");
        return hi0.j(this.j, "}", sb);
    }
}
