package defpackage;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rf5 {
    public static final byte[] c;
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};
    public static final byte[] b = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};
    public static final byte[] d = new byte[128];
    public static final Charset e = StandardCharsets.ISO_8859_1;

    static {
        byte[] bArr = new byte[128];
        c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr2 = a;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b2 = bArr2[i2];
            if (b2 > 0) {
                c[b2] = (byte) i2;
            }
            i2++;
        }
        Arrays.fill(d, (byte) -1);
        while (true) {
            byte[] bArr3 = b;
            if (i >= bArr3.length) {
                return;
            }
            byte b3 = bArr3[i];
            if (b3 > 0) {
                d[b3] = (byte) i;
            }
            i++;
        }
    }

    public static void a(byte[] bArr, int i, int i2, StringBuilder sb) {
        if (i == 1 && i2 == 0) {
            sb.append((char) 913);
        } else if (i % 6 == 0) {
            sb.append((char) 924);
        } else {
            sb.append((char) 901);
        }
        int i3 = 0;
        if (i >= 6) {
            char[] cArr = new char[5];
            int i4 = 0;
            while (i - i4 >= 6) {
                long j = 0;
                for (int i5 = 0; i5 < 6; i5++) {
                    j = (j << 8) + ((long) (bArr[i4 + i5] & 255));
                }
                for (int i6 = 0; i6 < 5; i6++) {
                    cArr[i6] = (char) (j % 900);
                    j /= 900;
                }
                for (int i7 = 4; i7 >= 0; i7--) {
                    sb.append(cArr[i7]);
                }
                i4 += 6;
            }
            i3 = i4;
        }
        while (i3 < i) {
            sb.append((char) (bArr[i3] & 255));
            i3++;
        }
    }

    public static void b(nn1 nn1Var, int i, int i2, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder((i2 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i3 = 0;
        while (i3 < i2) {
            sb2.setLength(0);
            int iMin = Math.min(44, i2 - i3);
            StringBuilder sb3 = new StringBuilder("1");
            int i4 = i + i3;
            sb3.append((Object) nn1Var.f(i4, i4 + iMin));
            BigInteger bigInteger = new BigInteger(sb3.toString());
            do {
                sb2.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb2.length() - 1; length >= 0; length--) {
                sb.append(sb2.charAt(length));
            }
            i3 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x000e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd A[EDGE_INSN: B:83:0x00fd->B:62:0x00fd BREAK  A[LOOP:0: B:3:0x000e->B:101:0x000e], SYNTHETIC] */
    public static int c(nn1 nn1Var, int i, int i2, StringBuilder sb, int i3) {
        char cCharAt;
        StringBuilder sb2 = new StringBuilder(i2);
        int i4 = i3;
        int i5 = 0;
        while (true) {
            int i6 = i + i5;
            if (!nn1Var.d(i6)) {
                char cA = nn1Var.a(i6);
                byte[] bArr = c;
                byte[] bArr2 = d;
                if (i4 == 0) {
                    if (f(cA)) {
                        if (cA == ' ') {
                            sb2.append((char) 26);
                        } else {
                            sb2.append((char) (cA - 'A'));
                        }
                    } else if (e(cA)) {
                        sb2.append((char) 27);
                        i4 = 1;
                    } else if (bArr[cA] != -1) {
                        sb2.append((char) 28);
                        i4 = 2;
                    } else {
                        sb2.append((char) 29);
                        sb2.append((char) bArr2[cA]);
                    }
                    i5++;
                    if (i5 >= i2) {
                        break;
                        break;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            byte b2 = bArr[cA];
                            if (b2 != -1) {
                                sb2.append((char) b2);
                            } else if (f(cA)) {
                                sb2.append((char) 28);
                                i4 = 0;
                            } else if (e(cA)) {
                                sb2.append((char) 27);
                                i4 = 1;
                            } else {
                                int i7 = i6 + 1;
                                if (i7 >= i2 || nn1Var.d(i7) || bArr2[nn1Var.a(i7)] == -1) {
                                    sb2.append((char) 29);
                                    sb2.append((char) bArr2[cA]);
                                } else {
                                    sb2.append((char) 25);
                                    i4 = 3;
                                }
                            }
                        } else if (bArr2[cA] != -1) {
                            sb2.append((char) bArr2[cA]);
                        } else {
                            sb2.append((char) 29);
                            i4 = 0;
                        }
                    } else if (e(cA)) {
                        if (cA == ' ') {
                            sb2.append((char) 26);
                        } else {
                            sb2.append((char) (cA - 'a'));
                        }
                    } else if (f(cA)) {
                        sb2.append((char) 27);
                        sb2.append((char) (cA - 'A'));
                    } else if (bArr[cA] != -1) {
                        sb2.append((char) 28);
                        i4 = 2;
                    } else {
                        sb2.append((char) 29);
                        sb2.append((char) bArr2[cA]);
                    }
                    i5++;
                    if (i5 >= i2) {
                        break;
                    }
                }
            } else {
                d(nn1Var.c(i6), sb);
                i5++;
            }
        }
        int length = sb2.length();
        char c2 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            if (i8 % 2 != 0) {
                cCharAt = (char) (sb2.charAt(i8) + (c2 * 30));
                sb.append(cCharAt);
            } else {
                cCharAt = sb2.charAt(i8);
            }
            c2 = cCharAt;
        }
        if (length % 2 != 0) {
            sb.append((char) ((c2 * 30) + 29));
        }
        return i4;
    }

    public static void d(int i, StringBuilder sb) {
        if (i >= 0 && i < 900) {
            sb.append((char) 927);
            sb.append((char) i);
        } else if (i < 810900) {
            sb.append((char) 926);
            sb.append((char) ((i / 900) - 1));
            sb.append((char) (i % 900));
        } else {
            if (i >= 811800) {
                throw new k30(kq5.n("ECI number not in valid range from 0..811799, but was ", i));
            }
            sb.append((char) 925);
            sb.append((char) (810900 - i));
        }
    }

    public static boolean e(char c2) {
        if (c2 != ' ') {
            return c2 >= 'a' && c2 <= 'z';
        }
        return true;
    }

    public static boolean f(char c2) {
        if (c2 != ' ') {
            return c2 >= 'A' && c2 <= 'Z';
        }
        return true;
    }
}
