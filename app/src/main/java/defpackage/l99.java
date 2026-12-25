package defpackage;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l99 {
    public static final v2 a = new v2("COMPLETING_ALREADY", 2);
    public static final v2 b = new v2("COMPLETING_WAITING_CHILDREN", 2);
    public static final v2 c = new v2("COMPLETING_RETRY", 2);
    public static final v2 d = new v2("TOO_LATE_TO_CANCEL", 2);
    public static final v2 e = new v2("SEALED", 2);
    public static final cr2 f = new cr2(false);
    public static final cr2 g = new cr2(true);
    public static kt3 h;

    public static final kt3 a() {
        kt3 kt3Var = h;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PauseCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(9.0f, 16.0f);
        bj5Var.g(2.0f);
        bj5Var.n(8.0f);
        bj5Var.f(9.0f);
        bj5Var.n(16.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 2.0f);
        bj5Var.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5Var.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5Var.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5Var.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 20.0f);
        bj5Var.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        bj5Var.m(3.59f, -8.0f, 8.0f, -8.0f);
        bj5Var.m(8.0f, 3.59f, 8.0f, 8.0f);
        bj5Var.l(16.41f, 20.0f, 12.0f, 20.0f);
        bj5Var.c();
        bj5Var.j(13.0f, 16.0f);
        bj5Var.g(2.0f);
        bj5Var.n(8.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(16.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        h = kt3VarB;
        return kt3VarB;
    }

    public static final Object b(Object obj) {
        hu3 hu3Var;
        iu3 iu3Var = obj instanceof iu3 ? (iu3) obj : null;
        return (iu3Var == null || (hu3Var = iu3Var.a) == null) ? obj : hu3Var;
    }

    public static int c(String str) {
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && str.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 2048) {
                try {
                    int i4 = qa9.a;
                    int length2 = str.length();
                    while (i2 < length2) {
                        char cCharAt2 = str.charAt(i2);
                        if (cCharAt2 < 2048) {
                            i += (127 - cCharAt2) >>> 31;
                        } else {
                            i += 2;
                            if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i2) < 65536) {
                                    throw new ma9("Unpaired surrogate at index " + i2 + " of " + length2);
                                }
                                i2++;
                            }
                        }
                        i2++;
                    }
                    i3 += i;
                    break;
                } catch (ma9 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            i3 += (127 - cCharAt) >>> 31;
            i2++;
        }
        if (i3 >= length) {
            return i3;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i3) + 4294967296L));
    }
}
