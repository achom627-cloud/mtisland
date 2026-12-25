package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rk2 implements Comparable {
    public static final wd1 V = new wd1(15);
    public static final long W = ag9.f(4611686018427387903L);
    public static final long X = ag9.f(-4611686018427387903L);
    public static final long Y = 9223372036854759646L;
    public final long U;

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jA = ag9.a(j, j3);
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return ag9.f(jA);
        }
        long j4 = ((jA * 1000000) + (j2 - (j3 * 1000000))) << 1;
        int i = tk2.a;
        return j4;
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strM = r27.M(String.valueOf(i2), i3);
            int i4 = -1;
            int length = strM.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strM.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strM, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strM, 0, i6);
            }
        }
        sb.append(str);
    }

    public static final long c(long j) {
        return ((((int) j) & 1) != 1 || e(j)) ? g(j, wk2.MILLISECONDS) : j >> 1;
    }

    public static final int d(long j) {
        if (e(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final boolean e(long j) {
        return j == W || j == X;
    }

    public static final long f(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            if (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) {
                return ag9.f(j3 / 1000000);
            }
            long j4 = j3 << 1;
            int i2 = tk2.a;
            return j4;
        }
        long jA = ag9.a(j >> 1, j2 >> 1);
        if (jA == 9223372036854759646L) {
            ev2.o("Summing infinite durations of different signs yields an undefined result.");
            return 0L;
        }
        if (jA == 4611686018427387903L || jA == -4611686018427387903L) {
            return ag9.f(jA);
        }
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return ag9.f(xu9.d(jA, -4611686018427387903L, 4611686018427387903L));
        }
        long j5 = (jA * 1000000) << 1;
        int i3 = tk2.a;
        return j5;
    }

    public static final long g(long j, wk2 wk2Var) {
        if (j == W) {
            return Long.MAX_VALUE;
        }
        if (j == X) {
            return Long.MIN_VALUE;
        }
        return wk2Var.U.convert(j >> 1, ((((int) j) & 1) == 0 ? wk2.NANOSECONDS : wk2.MILLISECONDS).U);
    }

    public static final long h(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        int i = tk2.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((rk2) obj).U;
        long j2 = this.U;
        long j3 = j2 ^ j;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return oz3.f(j2, j);
        }
        int i = (((int) j2) & 1) - (((int) j) & 1);
        return j2 < 0 ? -i : i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rk2) {
            return this.U == ((rk2) obj).U;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.U);
    }

    public final String toString() {
        long jH = this.U;
        if (jH == 0) {
            return "0s";
        }
        if (jH == W) {
            return "Infinity";
        }
        if (jH == X) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = jH < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (jH < 0) {
            jH = h(jH);
        }
        long jG = g(jH, wk2.DAYS);
        int iG = e(jH) ? 0 : (int) (g(jH, wk2.HOURS) % 24);
        int iG2 = e(jH) ? 0 : (int) (g(jH, wk2.MINUTES) % 60);
        int iG3 = e(jH) ? 0 : (int) (g(jH, wk2.SECONDS) % 60);
        int iD = d(jH);
        boolean z2 = jG != 0;
        boolean z3 = iG != 0;
        boolean z4 = iG2 != 0;
        boolean z5 = (iG3 == 0 && iD == 0) ? false : true;
        if (z2) {
            sb.append(jG);
            sb.append('d');
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i2 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iG);
            sb.append('h');
            i = i2;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iG2);
            sb.append('m');
            i = i3;
        }
        if (z5) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (iG3 != 0 || z2 || z3 || z4) {
                b(sb, iG3, iD, 9, "s", false);
            } else if (iD >= 1000000) {
                b(sb, iD / 1000000, iD % 1000000, 6, "ms", false);
            } else if (iD >= 1000) {
                b(sb, iD / 1000, iD % 1000, 3, "us", false);
            } else {
                sb.append(iD);
                sb.append("ns");
            }
            i = i4;
        }
        if (z && i > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
