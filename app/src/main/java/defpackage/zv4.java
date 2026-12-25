package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zv4 {
    public static final long a = jaa.f(14);

    public static final long a(long j, long j2) {
        if (!kd7.d(j2)) {
            ev2.o(kq5.o("The multiplier must be in em, but was ", kd7.f(j2), "."));
            return 0L;
        }
        if (kd7.d(j)) {
            ev2.r(kq5.o("Cannot convert Em to Px when style.fontSize is Em (", kd7.f(j2), "). Please declare the style.fontSize with Sp units instead."));
            return 0L;
        }
        long j3 = j & 1095216660480L;
        if (j3 != 0) {
            float fC = kd7.c(j2);
            jaa.a(j);
            return jaa.g(kd7.c(j) * fC, j3);
        }
        float fC2 = kd7.c(j2);
        long j4 = a;
        jaa.a(j4);
        return jaa.g(kd7.c(j4) * fC2, 1095216660480L & j4);
    }
}
