package defpackage;

import android.media.ImageReader;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g5a {
    public static final /* synthetic */ int a = 0;

    public static x8a a(int i, int i2, int i3, int i4) {
        return new x8a(ImageReader.newInstance(i, i2, i3, i4));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[EDGE_INSN: B:32:0x0082->B:64:0x010f BREAK  A[LOOP:2: B:33:0x0086->B:43:0x00bb]] */
    public static long b(jx6 jx6Var, byte b, long j, int i) {
        long j2;
        StringBuilder sbS;
        String str;
        mg6 mg6Var;
        long j3;
        long j4;
        long j5;
        long j6 = (i & 4) != 0 ? Long.MAX_VALUE : j;
        jx6Var.getClass();
        long j7 = 0;
        if (0 > j6) {
            if (j6 < 0) {
                j2 = 0;
                sbS = kq5.s(0L, "startIndex (", ") and endIndex (");
                str = ") should be non negative";
            } else {
                j2 = 0;
                sbS = kq5.s(0L, "startIndex (", ") is not within the range [0..endIndex(");
                str = "))";
            }
            ev2.g(j33.p(sbS, j6, str));
            return j2;
        }
        if (0 == j6) {
            return -1L;
        }
        long j8 = 0;
        while (j8 < j6 && jx6Var.e(1 + j8)) {
            d90 d90VarD = jx6Var.d();
            long jMin = Math.min(j6, jx6Var.d().W);
            d90VarD.getClass();
            long jMin2 = Math.min(jMin, d90VarD.W);
            mw9.a(d90VarD.W, j8, jMin2);
            if (j8 == jMin2 || (mg6Var = d90VarD.U) == null) {
                j4 = j7;
                j3 = -1;
                j5 = -1;
            } else {
                j3 = -1;
                long jB = d90VarD.W;
                String str2 = "Check failed.";
                j4 = j7;
                if (jB - j8 < j8) {
                    mg6 mg6Var2 = d90VarD.V;
                    while (mg6Var2 != null && jB > j8) {
                        jB -= (long) (mg6Var2.c - mg6Var2.b);
                        if (jB <= j8) {
                            break;
                        }
                        mg6Var2 = mg6Var2.g;
                    }
                    if (jB == -1) {
                        j5 = -1;
                        break;
                    }
                    while (true) {
                        if (jMin2 <= jB) {
                            ev2.r(str2);
                            return j4;
                        }
                        mg6Var2.getClass();
                        String str3 = str2;
                        int iB = z0a.b(mg6Var2, b, Math.max((int) (j8 - jB), 0), Math.min(mg6Var2.b(), (int) (jMin2 - jB)));
                        if (iB != -1) {
                            j5 = jB + ((long) iB);
                            break;
                        }
                        jB += (long) mg6Var2.b();
                        mg6Var2 = mg6Var2.f;
                        if (mg6Var2 == null || jB >= jMin2) {
                            j5 = -1;
                            break;
                        }
                        str2 = str3;
                    }
                } else {
                    long jB2 = j4;
                    while (mg6Var != null) {
                        long j9 = ((long) (mg6Var.c - mg6Var.b)) + jB2;
                        if (j9 > j8) {
                            break;
                        }
                        mg6Var = mg6Var.f;
                        jB2 = j9;
                    }
                    if (jB2 == -1) {
                        j5 = -1;
                        break;
                    }
                    while (true) {
                        if (jMin2 <= jB2) {
                            ev2.r("Check failed.");
                            return j4;
                        }
                        mg6Var.getClass();
                        int iB2 = z0a.b(mg6Var, b, Math.max((int) (j8 - jB2), 0), Math.min(mg6Var.b(), (int) (jMin2 - jB2)));
                        if (iB2 != -1) {
                            j5 = ((long) iB2) + jB2;
                            break;
                        }
                        jB2 += (long) mg6Var.b();
                        mg6Var = mg6Var.f;
                        if (mg6Var == null || jB2 >= jMin2) {
                            j5 = -1;
                            break;
                        }
                    }
                }
            }
            if (j5 != j3) {
                return j5;
            }
            j8 = jx6Var.d().W;
            j7 = j4;
        }
        return -1L;
    }

    public static final byte[] c(jx6 jx6Var, int i) {
        jx6Var.getClass();
        long j = i;
        if (j >= 0) {
            return d(jx6Var, i);
        }
        ev2.g(kq5.m(j, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] d(jx6 jx6Var, int i) throws EOFException {
        if (i == -1) {
            for (long j = 2147483647L; jx6Var.d().W < 2147483647L && jx6Var.e(j); j *= 2) {
            }
            if (jx6Var.d().W >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + jx6Var.d().W).toString());
            }
            i = (int) jx6Var.d().W;
        } else {
            jx6Var.n(i);
        }
        byte[] bArr = new byte[i];
        d90 d90VarD = jx6Var.d();
        d90VarD.getClass();
        long j2 = i;
        mw9.a(j2, 0L, j2);
        int i2 = 0;
        while (i2 < i) {
            int iH = d90VarD.h(bArr, i2, i);
            if (iH == -1) {
                throw new EOFException(kq5.k(i, iH, "Source exhausted before reading ", " bytes. Only ", " bytes were read."));
            }
            i2 += iH;
        }
        return bArr;
    }
}
