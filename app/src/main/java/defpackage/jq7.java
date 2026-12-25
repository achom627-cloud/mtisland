package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jq7 {
    public static final ij1 b = new ij1(-1131826196, false, new lj1(1));
    public static final /* synthetic */ int c = 0;
    public static kt3 d;
    public final /* synthetic */ int a;

    public /* synthetic */ jq7(int i) {
        this.a = i;
    }

    public static int c(String str, byte[] bArr, int i, int i2) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length - i > i2) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i, bytes.length);
        return i + bytes.length;
    }

    public static final kt3 d() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Mic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 14.0f);
        bj5VarI.e(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        bj5VarI.h(15.0f, 5.0f);
        bj5VarI.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarI.l(9.0f, 3.34f, 9.0f, 5.0f);
        bj5VarI.o(6.0f);
        bj5VarI.e(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.c();
        bj5VarI.j(17.91f, 11.0f);
        bj5VarI.e(-0.49f, 0.0f, -0.9f, 0.36f, -0.98f, 0.85f);
        bj5VarI.d(16.52f, 14.2f, 14.47f, 16.0f, 12.0f, 16.0f);
        bj5VarI.m(-4.52f, -1.8f, -4.93f, -4.15f);
        bj5VarI.e(-0.08f, -0.49f, -0.49f, -0.85f, -0.98f, -0.85f);
        bj5VarI.e(-0.61f, 0.0f, -1.09f, 0.54f, -1.0f, 1.14f);
        bj5VarI.e(0.49f, 3.0f, 2.89f, 5.35f, 5.91f, 5.78f);
        bj5VarI.h(11.0f, 20.0f);
        bj5VarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarI.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarI.o(-2.08f);
        bj5VarI.e(3.02f, -0.43f, 5.42f, -2.78f, 5.91f, -5.78f);
        bj5VarI.e(0.1f, -0.6f, -0.39f, -1.14f, -1.0f, -1.14f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[SYNTHETIC] */
    public final String a(byte[] bArr, int i, int i2) {
        int i3;
        byte b2;
        int i4;
        byte b3;
        byte b4;
        byte b5;
        switch (this.a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
                }
                int i5 = i + i2;
                char[] cArr = new char[i2];
                int i6 = 0;
                while (i < i5) {
                    byte b6 = bArr[i];
                    if (b6 < 0) {
                        while (i < i5) {
                            i3 = i + 1;
                            b2 = bArr[i];
                            if (b2 < 0) {
                                i4 = i6 + 1;
                                cArr[i6] = (char) b2;
                                while (i3 < i5) {
                                    b3 = bArr[i3];
                                    if (b3 >= 0) {
                                        i3++;
                                        cArr[i4] = (char) b3;
                                        i4++;
                                    } else {
                                        i6 = i4;
                                        i = i3;
                                    }
                                }
                                i6 = i4;
                                i = i3;
                            } else if (b2 < -32) {
                                if (i3 < i5) {
                                    throw yz3.b();
                                }
                                i += 2;
                                byte b7 = bArr[i3];
                                int i7 = i6 + 1;
                                if (b2 >= -62 || tg8.b(b7)) {
                                    throw yz3.b();
                                }
                                cArr[i6] = (char) ((b7 & 63) | ((b2 & 31) << 6));
                                i6 = i7;
                            } else {
                                if (b2 >= -16) {
                                    if (i3 < i5 - 2) {
                                        throw yz3.b();
                                    }
                                    b5 = bArr[i3];
                                    int i8 = i + 3;
                                    byte b8 = bArr[i + 2];
                                    i += 4;
                                    byte b9 = bArr[i8];
                                    int i9 = i6 + 1;
                                    if (!tg8.b(b5)) {
                                        if ((((b5 + 112) + (b2 << 28)) >> 30) != 0 && !tg8.b(b8) && !tg8.b(b9)) {
                                            int i10 = ((b5 & 63) << 12) | ((b2 & 7) << 18) | ((b8 & 63) << 6) | (b9 & 63);
                                            cArr[i6] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i6 += 2;
                                        }
                                    }
                                    throw yz3.b();
                                }
                                if (i3 < i5 - 1) {
                                    throw yz3.b();
                                }
                                int i11 = i + 2;
                                b4 = bArr[i3];
                                i += 3;
                                byte b10 = bArr[i11];
                                int i12 = i6 + 1;
                                if (!tg8.b(b4) || ((b2 == -32 && b4 < -96) || ((b2 == -19 && b4 >= -96) || tg8.b(b10)))) {
                                    throw yz3.b();
                                }
                                cArr[i6] = (char) (((b4 & 63) << 6) | ((b2 & 15) << 12) | (b10 & 63));
                                i6 = i12;
                            }
                        }
                        return new String(cArr, 0, i6);
                    }
                    i++;
                    cArr[i6] = (char) b6;
                    i6++;
                }
                while (i < i5) {
                    i3 = i + 1;
                    b2 = bArr[i];
                    if (b2 < 0) {
                        if (b2 < -32) {
                            if (i3 < i5) {
                                throw yz3.b();
                            }
                            i += 2;
                            byte b11 = bArr[i3];
                            int i13 = i6 + 1;
                            if (b2 >= -62) {
                            }
                            throw yz3.b();
                        }
                        if (b2 >= -16) {
                            if (i3 < i5 - 1) {
                                throw yz3.b();
                            }
                            int i14 = i + 2;
                            b4 = bArr[i3];
                            i += 3;
                            byte b12 = bArr[i14];
                            int i15 = i6 + 1;
                            if (tg8.b(b4)) {
                            }
                            throw yz3.b();
                        }
                        if (i3 < i5 - 2) {
                            throw yz3.b();
                        }
                        b5 = bArr[i3];
                        int i16 = i + 3;
                        byte b13 = bArr[i + 2];
                        i += 4;
                        byte b14 = bArr[i16];
                        int i17 = i6 + 1;
                        if (!tg8.b(b5)) {
                            if ((((b5 + 112) + (b2 << 28)) >> 30) != 0) {
                            }
                        }
                        throw yz3.b();
                    }
                    i4 = i6 + 1;
                    cArr[i6] = (char) b2;
                    while (i3 < i5) {
                        b3 = bArr[i3];
                        if (b3 >= 0) {
                            i3++;
                            cArr[i4] = (char) b3;
                            i4++;
                        } else {
                            i6 = i4;
                            i = i3;
                        }
                    }
                    i6 = i4;
                    i = i3;
                }
                return new String(cArr, 0, i6);
            default:
                Charset charset = StandardCharsets.UTF_8;
                String str = new String(bArr, i, i2, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw yz3.b();
                }
                return str;
        }
    }

    public final int b(String str, byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        char cCharAt;
        switch (this.a) {
            case 0:
                int length = str.length();
                int i5 = i + i2;
                int i6 = 0;
                while (i6 < length && (i4 = i6 + i) < i5 && (cCharAt = str.charAt(i6)) < 128) {
                    bArr[i4] = (byte) cCharAt;
                    i6++;
                }
                if (i6 == length) {
                    return i + length;
                }
                int i7 = i + i6;
                while (i6 < length) {
                    char cCharAt2 = str.charAt(i6);
                    if (cCharAt2 < 128 && i7 < i5) {
                        bArr[i7] = (byte) cCharAt2;
                        i7++;
                    } else if (cCharAt2 < 2048 && i7 <= i5 - 2) {
                        int i8 = i7 + 1;
                        bArr[i7] = (byte) ((cCharAt2 >>> 6) | 960);
                        i7 += 2;
                        bArr[i8] = (byte) ((cCharAt2 & '?') | 128);
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i7 > i5 - 3) {
                            if (i7 > i5 - 4) {
                                if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i3 = i6 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i3)))) {
                                    throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                                }
                                return c(str, bArr, i, i2);
                            }
                            i6++;
                            if (i6 != str.length()) {
                                char cCharAt3 = str.charAt(i6);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    bArr[i7] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i7 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i9 = i7 + 3;
                                    bArr[i7 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i7 += 4;
                                    bArr[i9] = (byte) ((codePoint & 63) | 128);
                                }
                            }
                            return c(str, bArr, i, i2);
                        }
                        bArr[i7] = (byte) ((cCharAt2 >>> '\f') | 480);
                        int i10 = i7 + 2;
                        bArr[i7 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                        i7 += 3;
                        bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
                    }
                    i6++;
                }
                return i7;
            default:
                return c(str, bArr, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    public final boolean e(byte[] bArr, int i, int i2) {
        int i3;
        long j;
        long j2;
        int i4;
        long j3;
        long j4;
        byte bG;
        long j5;
        byte bG2;
        long j6;
        int i5 = i;
        switch (this.a) {
            case 0:
                break;
            default:
                if ((i5 | i2 | (bArr.length - i2)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i2)));
                }
                long j7 = i5;
                int i6 = i2 - i5;
                if (i6 < 16) {
                    i3 = 0;
                    j2 = j7;
                    j = 1;
                } else {
                    int i7 = 8 - (((int) j7) & 7);
                    i3 = 0;
                    long j8 = j7;
                    j = 1;
                    while (true) {
                        if (i3 < i7) {
                            long j9 = j8 + 1;
                            if (tn7.g(bArr, j8) < 0) {
                                j2 = j7;
                            } else {
                                i3++;
                                j8 = j9;
                            }
                        } else {
                            while (true) {
                                int i8 = i3 + 8;
                                if (i8 <= i6) {
                                    j2 = j7;
                                    if ((tn7.c.h(tn7.f + j8, bArr) & (-9187201950435737472L)) == 0) {
                                        j8 += 8;
                                        i3 = i8;
                                        j7 = j2;
                                    }
                                } else {
                                    j2 = j7;
                                }
                            }
                            while (true) {
                                if (i3 < i6) {
                                    long j10 = j8 + 1;
                                    if (tn7.g(bArr, j8) >= 0) {
                                        i3++;
                                        j8 = j10;
                                    }
                                } else {
                                    i3 = i6;
                                }
                            }
                        }
                    }
                }
                int i9 = i6 - i3;
                long j11 = j2 + ((long) i3);
                while (true) {
                    byte b2 = 0;
                    while (i9 > 0) {
                        long j12 = j11 + j;
                        byte bG3 = tn7.g(bArr, j11);
                        if (bG3 >= 0) {
                            i9--;
                            j11 = j12;
                            b2 = bG3;
                        } else {
                            j11 = j12;
                            b2 = bG3;
                            if (i9 == 0) {
                                return true;
                            }
                            i4 = i9 - 1;
                            if (b2 < -32) {
                                if (i4 == 0) {
                                    return false;
                                }
                                i9 -= 2;
                                if (b2 >= -62) {
                                    return false;
                                }
                                j3 = j11 + j;
                                if (tn7.g(bArr, j11) > -65) {
                                    return false;
                                }
                                j11 = j3;
                            } else if (b2 < -16) {
                                if (i4 < 2) {
                                    return false;
                                }
                                i9 -= 3;
                                j4 = j11 + j;
                                bG = tn7.g(bArr, j11);
                                if (bG <= -65) {
                                    return false;
                                }
                                if (b2 != -32 && bG < -96) {
                                    return false;
                                }
                                if (b2 != -19 && bG >= -96) {
                                    return false;
                                }
                                j11 += 2;
                                if (tn7.g(bArr, j4) > -65) {
                                    return false;
                                }
                            } else {
                                if (i4 < 3) {
                                    return false;
                                }
                                i9 -= 4;
                                j5 = j11 + j;
                                bG2 = tn7.g(bArr, j11);
                                if (bG2 <= -65) {
                                    return false;
                                }
                                if ((((bG2 + 112) + (b2 << 28)) >> 30) == 0) {
                                    return false;
                                }
                                j6 = j11 + 2;
                                if (tn7.g(bArr, j5) <= -65) {
                                    return false;
                                }
                                j11 += 3;
                                if (tn7.g(bArr, j6) > -65) {
                                    return false;
                                }
                            }
                        }
                    }
                    if (i9 == 0) {
                        return true;
                    }
                    i4 = i9 - 1;
                    if (b2 < -32) {
                        if (i4 == 0) {
                            return false;
                        }
                        i9 -= 2;
                        if (b2 >= -62) {
                            return false;
                        }
                        j3 = j11 + j;
                        if (tn7.g(bArr, j11) > -65) {
                            return false;
                        }
                        j11 = j3;
                    } else if (b2 < -16) {
                        if (i4 < 2) {
                            return false;
                        }
                        i9 -= 3;
                        j4 = j11 + j;
                        bG = tn7.g(bArr, j11);
                        if (bG <= -65) {
                            return false;
                        }
                        if (b2 != -32) {
                        }
                        if (b2 != -19) {
                        }
                        j11 += 2;
                        if (tn7.g(bArr, j4) > -65) {
                            return false;
                        }
                    } else {
                        if (i4 < 3) {
                            return false;
                        }
                        i9 -= 4;
                        j5 = j11 + j;
                        bG2 = tn7.g(bArr, j11);
                        if (bG2 <= -65) {
                            return false;
                        }
                        if ((((bG2 + 112) + (b2 << 28)) >> 30) == 0) {
                            return false;
                        }
                        j6 = j11 + 2;
                        if (tn7.g(bArr, j5) <= -65) {
                            return false;
                        }
                        j11 += 3;
                        if (tn7.g(bArr, j6) > -65) {
                            return false;
                        }
                    }
                }
                break;
        }
        while (i5 < i2 && bArr[i5] >= 0) {
            i5++;
        }
        if (i5 < i2) {
            while (i5 < i2) {
                int i10 = i5 + 1;
                byte b3 = bArr[i5];
                if (b3 >= 0) {
                    i5 = i10;
                } else if (b3 < -32) {
                    if (i10 >= i2 || b3 < -62) {
                        return false;
                    }
                    i5 += 2;
                    if (bArr[i10] > -65) {
                        return false;
                    }
                } else if (b3 < -16) {
                    if (i10 >= i2 - 1) {
                        return false;
                    }
                    int i11 = i5 + 2;
                    byte b4 = bArr[i10];
                    if (b4 > -65) {
                        return false;
                    }
                    if (b3 == -32 && b4 < -96) {
                        return false;
                    }
                    if (b3 == -19 && b4 >= -96) {
                        return false;
                    }
                    i5 += 3;
                    if (bArr[i11] > -65) {
                        return false;
                    }
                } else {
                    if (i10 >= i2 - 2) {
                        return false;
                    }
                    int i12 = i5 + 2;
                    byte b5 = bArr[i10];
                    if (b5 > -65) {
                        return false;
                    }
                    if ((((b5 + 112) + (b3 << 28)) >> 30) != 0) {
                        return false;
                    }
                    int i13 = i5 + 3;
                    if (bArr[i12] > -65) {
                        return false;
                    }
                    i5 += 4;
                    if (bArr[i13] > -65) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
