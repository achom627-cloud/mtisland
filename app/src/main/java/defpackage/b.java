package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final byte[] a;
    public static final long[] b;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(fa1.a);
        bytes.getClass();
        a = bytes;
        b = new long[]{-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};
    }

    public static final long a(c90 c90Var, ic0 ic0Var, long j, long j2, int i) {
        ng6 ng6Var;
        long j3 = j;
        long j4 = j2;
        ic0Var.getClass();
        long j5 = i;
        fy9.b(ic0Var.d(), 0L, j5);
        if (i <= 0) {
            ev2.o("byteCount == 0");
            return 0L;
        }
        if (j3 < 0) {
            ev2.g(j33.n(j3, "fromIndex < 0: "));
            return 0L;
        }
        if (j3 > j4) {
            StringBuilder sbS = kq5.s(j3, "fromIndex > toIndex: ", " > ");
            sbS.append(j4);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        long j6 = c90Var.V;
        if (j4 > j6) {
            j4 = j6;
        }
        if (j3 == j4 || (ng6Var = c90Var.U) == null) {
            return -1L;
        }
        long j7 = 0;
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                ng6Var = ng6Var.g;
                ng6Var.getClass();
                j6 -= (long) (ng6Var.c - ng6Var.b);
            }
            byte[] bArrH = ic0Var.h();
            byte b2 = bArrH[0];
            long jMin = Math.min(j4, (c90Var.V - j5) + 1);
            while (j6 < jMin) {
                byte[] bArr = ng6Var.a;
                int iMin = (int) Math.min(ng6Var.c, (((long) ng6Var.b) + jMin) - j6);
                for (int i2 = (int) ((((long) ng6Var.b) + j3) - j6); i2 < iMin; i2++) {
                    if (bArr[i2] == b2 && b(ng6Var, i2 + 1, bArrH, 1, i)) {
                        return ((long) (i2 - ng6Var.b)) + j6;
                    }
                }
                j6 += (long) (ng6Var.c - ng6Var.b);
                ng6Var = ng6Var.f;
                ng6Var.getClass();
                j3 = j6;
            }
            return -1L;
        }
        while (true) {
            long j8 = j7 + ((long) (ng6Var.c - ng6Var.b));
            if (j8 > j3) {
                break;
            }
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j7 = j8;
        }
        byte[] bArrH2 = ic0Var.h();
        byte b3 = bArrH2[0];
        long jMin2 = Math.min(j4, (c90Var.V - j5) + 1);
        while (j7 < jMin2) {
            byte[] bArr2 = ng6Var.a;
            int iMin2 = (int) Math.min(ng6Var.c, (((long) ng6Var.b) + jMin2) - j7);
            for (int i3 = (int) ((((long) ng6Var.b) + j3) - j7); i3 < iMin2; i3++) {
                if (bArr2[i3] == b3 && b(ng6Var, i3 + 1, bArrH2, 1, i)) {
                    return ((long) (i3 - ng6Var.b)) + j7;
                }
            }
            j7 += (long) (ng6Var.c - ng6Var.b);
            ng6Var = ng6Var.f;
            ng6Var.getClass();
            j3 = j7;
        }
        return -1L;
    }

    public static final boolean b(ng6 ng6Var, int i, byte[] bArr, int i2, int i3) {
        int i4 = ng6Var.c;
        byte[] bArr2 = ng6Var.a;
        while (i2 < i3) {
            if (i == i4) {
                ng6Var = ng6Var.f;
                ng6Var.getClass();
                byte[] bArr3 = ng6Var.a;
                bArr2 = bArr3;
                i = ng6Var.b;
                i4 = ng6Var.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String c(long j, c90 c90Var) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (c90Var.r(j2) == 13) {
                String strQ = c90Var.Q(j2, fa1.a);
                c90Var.skip(2L);
                return strQ;
            }
        }
        String strQ2 = c90Var.Q(j, fa1.a);
        c90Var.skip(1L);
        return strQ2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009e A[LOOP:0: B:8:0x0019->B:49:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x009d A[SYNTHETIC] */
    public static final int d(c90 c90Var, rd5 rd5Var, boolean z) {
        int i;
        int i2;
        int i3;
        ng6 ng6Var;
        int i4;
        ng6 ng6Var2 = c90Var.U;
        if (ng6Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = ng6Var2.a;
        int i5 = ng6Var2.b;
        int i6 = ng6Var2.c;
        int[] iArr = rd5Var.V;
        ng6 ng6Var3 = ng6Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (ng6Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            ng6Var3 = ng6Var3.f;
                            ng6Var3.getClass();
                            int i16 = ng6Var3.b;
                            byte[] bArr2 = ng6Var3.a;
                            i2 = ng6Var3.c;
                            if (ng6Var3 == ng6Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                ng6Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        ng6Var3.getClass();
                        ng6 ng6Var4 = ng6Var3.f;
                        ng6Var4.getClass();
                        i3 = ng6Var4.b;
                        byte[] bArr3 = ng6Var4.a;
                        i4 = ng6Var4.c;
                        if (ng6Var4 != ng6Var2) {
                            ng6Var = ng6Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            ng6Var = null;
                        }
                    } else {
                        ng6Var = ng6Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        ng6Var3 = ng6Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    ng6Var3 = ng6Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
