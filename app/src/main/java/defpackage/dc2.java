package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface dc2 {
    default long A(float f) {
        float[] fArr = h63.a;
        if (o() < 1.03f) {
            return jaa.g(f / o(), 4294967296L);
        }
        g63 g63VarA = h63.a(o());
        return jaa.g(g63VarA != null ? g63VarA.a(f) : f / o(), 4294967296L);
    }

    default float A0(int i) {
        return i / b();
    }

    default long B(long j) {
        if (j != 9205357640488583168L) {
            return ee9.a(F0(Float.intBitsToFloat((int) (j >> 32))), F0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    default float C(float f) {
        return b() * f;
    }

    default float F0(float f) {
        return f / b();
    }

    default int N(long j) {
        return Math.round(k0(j));
    }

    default float P(long j) {
        if (!ld7.a(kd7.b(j), 4294967296L)) {
            xv3.b("Only Sp can convert to Px");
        }
        float[] fArr = h63.a;
        if (o() < 1.03f) {
            return o() * kd7.c(j);
        }
        g63 g63VarA = h63.a(o());
        if (g63VarA != null) {
            return g63VarA.b(kd7.c(j));
        }
        return o() * kd7.c(j);
    }

    default int W(float f) {
        float fC = C(f);
        if (Float.isInfinite(fC)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fC);
    }

    float b();

    default long g0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fC = C(fh2.b(j));
        float fC2 = C(fh2.a(j));
        return (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC2)) & 4294967295L);
    }

    default float k0(long j) {
        if (!ld7.a(kd7.b(j), 4294967296L)) {
            xv3.b("Only Sp can convert to Px");
        }
        return C(P(j));
    }

    float o();

    default long s0(float f) {
        return A(F0(f));
    }
}
