package defpackage;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lz5 extends go6 {
    public final List c;
    public final List d;
    public final long e;
    public final float f;

    public lz5(List list, ArrayList arrayList, long j, float f) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = f;
    }

    @Override // defpackage.go6
    public final Shader b(long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j2 = this.e;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long jC = e4a.c(j);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jC >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC & 4294967295L));
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        float fD = this.f;
        if (fD == Float.POSITIVE_INFINITY) {
            fD = ht6.d(j) / 2.0f;
        }
        float f = fD;
        List list = this.c;
        List list2 = this.d;
        m2a.j(list, list2);
        return kf3.a.b(jFloatToRawIntBits, f, m2a.i(list), list2 != null ? df1.k0(list2) : null, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz5)) {
            return false;
        }
        lz5 lz5Var = (lz5) obj;
        return this.c.equals(lz5Var.c) && oz3.d(this.d, lz5Var.d) && p95.c(this.e, lz5Var.e) && this.f == lz5Var.f;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(0) + kq5.d(this.f, uq1.c((iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.e), 31);
    }

    public final String toString() {
        long j = this.e;
        String strO = (9223372034707292159L & j) != 9205357640488583168L ? kq5.o("center=", p95.j(j), ", ") : "";
        float f = this.f;
        String strJ = (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040 ? uq1.j("radius=", f, ", ") : "";
        String strB = dba.b(0);
        StringBuilder sb = new StringBuilder("RadialGradient(colors=");
        sb.append(this.c);
        sb.append(", stops=");
        sb.append(this.d);
        sb.append(", ");
        hi0.w(sb, strO, strJ, "tileMode=", strB);
        sb.append(")");
        return sb.toString();
    }
}
