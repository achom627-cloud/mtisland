package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lr9 {
    public static final v2 a = new v2("STATE_REG", 2);
    public static final v2 b = new v2("STATE_COMPLETED", 2);
    public static final v2 c = new v2("STATE_CANCELLED", 2);
    public static final v2 d = new v2("NO_RESULT", 2);
    public static final v2 e = new v2("PARAM_CLAUSE_0", 2);

    public static final void a(kx4 kx4Var, int i) {
        if (kx4Var.b == 0 || !(kx4Var.c(0) == i || kx4Var.c(kx4Var.b - 1) == i)) {
            int i2 = kx4Var.b;
            kx4Var.a(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iC = kx4Var.c(i3);
                if (i <= iC) {
                    break;
                }
                kx4Var.g(i2, iC);
                i2 = i3;
            }
            kx4Var.g(i2, i);
        }
    }

    public static final int b(kx4 kx4Var) {
        int iC;
        int i = kx4Var.b;
        int iC2 = kx4Var.c(0);
        while (kx4Var.b != 0 && kx4Var.c(0) == iC2) {
            kx4Var.g(0, kx4Var.d());
            kx4Var.f(kx4Var.b - 1);
            int i2 = kx4Var.b;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int iC3 = kx4Var.c(i4);
                int i5 = (i4 + 1) * 2;
                int i6 = i5 - 1;
                int iC4 = kx4Var.c(i6);
                if (i5 < i2 && (iC = kx4Var.c(i5)) > iC4) {
                    if (iC <= iC3) {
                        break;
                    }
                    kx4Var.g(i4, iC);
                    kx4Var.g(i5, iC3);
                    i4 = i5;
                } else {
                    if (iC4 <= iC3) {
                        break;
                    }
                    kx4Var.g(i4, iC4);
                    kx4Var.g(i6, iC3);
                    i4 = i6;
                }
            }
        }
        return iC2;
    }

    public static final long c(long j, long j2) {
        int iD;
        int iF = ad7.f(j);
        int iE = ad7.e(j);
        if ((ad7.f(j2) < ad7.e(j)) && (ad7.f(j) < ad7.e(j2))) {
            if ((ad7.f(j2) <= ad7.f(j)) && (ad7.e(j) <= ad7.e(j2))) {
                iF = ad7.f(j2);
                iE = iF;
            } else {
                if ((ad7.f(j) <= ad7.f(j2)) && (ad7.e(j2) <= ad7.e(j))) {
                    iD = ad7.d(j2);
                } else {
                    int iF2 = ad7.f(j2);
                    if (iF >= ad7.e(j2) || iF2 > iF) {
                        iE = ad7.f(j2);
                    } else {
                        iF = ad7.f(j2);
                        iD = ad7.d(j2);
                    }
                }
                iE -= iD;
            }
        } else if (iE > ad7.f(j2)) {
            iF -= ad7.d(j2);
            iD = ad7.d(j2);
            iE -= iD;
        }
        return faa.a(iF, iE);
    }
}
