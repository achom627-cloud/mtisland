package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ur2 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    public static void a(String str, gu4 gu4Var, b40 b40Var, Charset charset) throws k30 {
        int i;
        int iOrdinal = gu4Var.ordinal();
        int i2 = 0;
        if (iOrdinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int iCharAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    b40Var.b(((str.charAt(i2 + 1) - '0') * 10) + (iCharAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        b40Var.b((iCharAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        b40Var.b(iCharAt, 4);
                    }
                }
            }
            return;
        }
        if (iOrdinal == 2) {
            int length2 = str.length();
            while (i2 < length2) {
                char cCharAt = str.charAt(i2);
                int[] iArr = a;
                int i4 = cCharAt < '`' ? iArr[cCharAt] : -1;
                if (i4 == -1) {
                    throw new k30();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char cCharAt2 = str.charAt(i5);
                    int i6 = cCharAt2 < '`' ? iArr[cCharAt2] : -1;
                    if (i6 == -1) {
                        throw new k30();
                    }
                    b40Var.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    b40Var.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (iOrdinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                b40Var.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (iOrdinal != 6) {
            throw new k30("Invalid mode: " + gu4Var);
        }
        Charset charset2 = m27.b;
        if (charset2 == null) {
            throw new k30("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new k30("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 >= 33088 && i7 <= 40956) {
                i = i7 - i8;
            } else if (i7 < 57408 || i7 > 60351) {
                i = -1;
            } else {
                i8 = 49472;
                i = i7 - i8;
            }
            if (i == -1) {
                throw new k30("Invalid byte sequence");
            }
            b40Var.b(((i >> 8) * 192) + (i & 255), 13);
            i2 += 2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0202  */
    /* JADX WARN: Code duplicated, block: B:105:0x0218  */
    /* JADX WARN: Code duplicated, block: B:109:0x0230  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:219:0x047b  */
    /* JADX WARN: Code duplicated, block: B:276:0x0532  */
    /* JADX WARN: Code duplicated, block: B:279:0x053c A[LOOP:24: B:275:0x0530->B:279:0x053c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x054c  */
    /* JADX WARN: Code duplicated, block: B:321:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:322:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:354:0x0692 A[LOOP:30: B:108:0x022e->B:354:0x0692, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:357:0x06a3 A[LOOP:29: B:103:0x0212->B:357:0x06a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:421:0x0541 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:422:0x0546 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:0x06ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:430:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:431:0x069d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:432:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Multi-variable type inference failed */
    public static p01 b(String str, rt2 rt2Var, Map map) throws k30 {
        boolean z;
        boolean z2;
        Charset charsetForName;
        int i;
        int i2;
        gu4 gu4Var;
        int i3;
        int iA;
        int i4;
        us7 us7VarA;
        int iA2;
        int i5;
        us7 us7VarA2;
        us7 us7VarA3;
        us7 us7Var;
        b40 b40Var;
        s91 s91VarA;
        int i6;
        int i7;
        int i8;
        byte[][] bArr;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        char c;
        int i21 = 0;
        int i22 = 1;
        if (map != null) {
            rr2 rr2Var = rr2.a0;
            if (map.containsKey(rr2Var) && Boolean.parseBoolean(map.get(rr2Var).toString())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (map != null) {
            rr2 rr2Var2 = rr2.Z;
            if (map.containsKey(rr2Var2) && Boolean.parseBoolean(map.get(rr2Var2).toString())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        rr2 rr2Var3 = rr2.V;
        boolean z3 = map != null && map.containsKey(rr2Var3);
        Charset charset = b;
        if (z3) {
            try {
                charsetForName = Charset.forName(map.get(rr2Var3).toString());
            } catch (UnsupportedCharsetException unused) {
                charsetForName = charset;
            }
        } else {
            charsetForName = charset;
        }
        gu4 gu4Var2 = gu4.BYTE;
        int i23 = 8;
        int i24 = 4;
        if (z2) {
            if (charsetForName.equals(charset)) {
                charsetForName = null;
            }
            j30 j30Var = new j30(str, charsetForName, z, rt2Var);
            rt2 rt2Var2 = (rt2) j30Var.e;
            us7[] us7VarArr = {j30.g(1), j30.g(2), j30.g(3)};
            ic1[] ic1VarArr = {j30Var.e(us7VarArr[0]), j30Var.e(us7VarArr[1]), j30Var.e(us7VarArr[2])};
            int i25 = 0;
            int i26 = -1;
            int i27 = Integer.MAX_VALUE;
            for (int i28 = 3; i25 < i28; i28 = 3) {
                ic1 ic1Var = ic1VarArr[i25];
                int i29 = i22;
                int iV = ic1Var.v((us7) ic1Var.W);
                if (d(iV, us7VarArr[i25], rt2Var2) && iV < i27) {
                    i27 = iV;
                    i26 = i25;
                }
                i25++;
                i22 = i29;
            }
            i2 = i22;
            if (i26 < 0) {
                throw new k30("Data too big for any version");
            }
            ic1 ic1Var2 = ic1VarArr[i26];
            b40 b40Var2 = new b40();
            ArrayList arrayList = (ArrayList) ic1Var2.V;
            int size = arrayList.size();
            int i30 = 0;
            while (i30 < size) {
                Object obj = arrayList.get(i30);
                i30++;
                qs4 qs4Var = (qs4) obj;
                int i31 = qs4Var.c;
                ic1 ic1Var3 = qs4Var.e;
                int i32 = i21;
                j30 j30Var2 = (j30) ic1Var3.X;
                gu4 gu4Var3 = qs4Var.a;
                b40Var2.b(gu4Var3.V, i24);
                int i33 = qs4Var.d;
                if (i33 > 0) {
                    b40Var2.b(qs4Var.a(), gu4Var3.a((us7) ic1Var3.W));
                }
                if (gu4Var3 == gu4.ECI) {
                    b40Var2.b(s91.a(((jm2) j30Var2.d).a[i31].charset()).U[i32], 8);
                } else if (i33 > 0) {
                    String str2 = (String) j30Var2.c;
                    int i34 = qs4Var.b;
                    a(str2.substring(i34, i33 + i34), gu4Var3, b40Var2, ((jm2) j30Var2.d).a[i31].charset());
                }
                i21 = i32;
                i24 = 4;
            }
            i = i21;
            us7Var = (us7) ic1Var2.W;
            b40Var = b40Var2;
        } else {
            i = 0;
            i2 = 1;
            Charset charset2 = m27.b;
            if (charset2 == null || !charset2.equals(charsetForName) || !c(str)) {
                boolean z4 = false;
                boolean z5 = false;
                int i35 = 0;
                while (true) {
                    if (i35 < str.length()) {
                        char cCharAt = str.charAt(i35);
                        if (cCharAt >= '0' && cCharAt <= '9') {
                            z5 = true;
                        } else if ((cCharAt < '`' ? a[cCharAt] : -1) != -1) {
                            z4 = true;
                        }
                        i35++;
                    } else {
                        if (z4) {
                            gu4Var = gu4.ALPHANUMERIC;
                            break;
                        }
                        if (z5) {
                            gu4Var = gu4.NUMERIC;
                            break;
                        }
                    }
                    gu4Var = gu4Var2;
                    break;
                }
            }
            gu4Var = gu4.KANJI;
            b40 b40Var3 = new b40();
            if (gu4Var == gu4Var2 && z3 && (s91VarA = s91.a(charsetForName)) != null) {
                i3 = 4;
                b40Var3.b(7, 4);
                b40Var3.b(s91VarA.U[0], 8);
            } else {
                i3 = 4;
            }
            if (z) {
                b40Var3.b(5, i3);
            }
            b40Var3.b(gu4Var.V, i3);
            b40 b40Var4 = new b40();
            a(str, gu4Var, b40Var4, charsetForName);
            if (map != null) {
                rr2 rr2Var4 = rr2.X;
                if (map.containsKey(rr2Var4)) {
                    us7VarA3 = us7.a(Integer.parseInt(map.get(rr2Var4).toString()));
                    if (!d(gu4Var.a(us7VarA3) + b40Var3.V + b40Var4.V, us7VarA3, rt2Var)) {
                        throw new k30("Data too big for requested version");
                    }
                } else {
                    iA = gu4Var.a(us7.a(1)) + b40Var3.V + b40Var4.V;
                    i4 = 1;
                    while (true) {
                        if (i4 <= 40) {
                            throw new k30("Data too big");
                        }
                        us7VarA = us7.a(i4);
                        if (d(iA, us7VarA, rt2Var)) {
                            iA2 = gu4Var.a(us7VarA) + b40Var3.V + b40Var4.V;
                            i5 = 1;
                            while (true) {
                                if (i5 <= 40) {
                                    throw new k30("Data too big");
                                }
                                us7VarA2 = us7.a(i5);
                                if (d(iA2, us7VarA2, rt2Var)) {
                                    us7VarA3 = us7VarA2;
                                    break;
                                }
                                i5++;
                                i23 = 8;
                            }
                        } else {
                            i4++;
                            i23 = 8;
                        }
                    }
                }
            } else {
                iA = gu4Var.a(us7.a(1)) + b40Var3.V + b40Var4.V;
                i4 = 1;
                while (true) {
                    if (i4 <= 40) {
                        throw new k30("Data too big");
                    }
                    us7VarA = us7.a(i4);
                    if (d(iA, us7VarA, rt2Var)) {
                        iA2 = gu4Var.a(us7VarA) + b40Var3.V + b40Var4.V;
                        i5 = 1;
                        while (true) {
                            if (i5 <= 40) {
                                throw new k30("Data too big");
                            }
                            us7VarA2 = us7.a(i5);
                            if (d(iA2, us7VarA2, rt2Var)) {
                                us7VarA3 = us7VarA2;
                                break;
                            }
                            i5++;
                            i23 = 8;
                        }
                    } else {
                        i4++;
                        i23 = 8;
                    }
                }
            }
            b40 b40Var5 = new b40();
            int i36 = b40Var3.V;
            b40Var5.c(i36);
            for (int i37 = 0; i37 < i36; i37++) {
                b40Var5.a(b40Var3.d(i37));
            }
            int iE = gu4Var == gu4Var2 ? b40Var4.e() : str.length();
            int iA3 = gu4Var.a(us7VarA3);
            int i38 = 1 << iA3;
            if (iE >= i38) {
                StringBuilder sb = new StringBuilder();
                sb.append(iE);
                sb.append(" is bigger than ");
                sb.append(i38 - 1);
                throw new k30(sb.toString());
            }
            b40Var5.b(iE, iA3);
            int i39 = b40Var4.V;
            b40Var5.c(b40Var5.V + i39);
            for (int i40 = 0; i40 < i39; i40++) {
                b40Var5.a(b40Var4.d(i40));
            }
            gu4Var2 = gu4Var;
            us7Var = us7VarA3;
            b40Var = b40Var5;
        }
        ts8 ts8Var = us7Var.b[rt2Var.ordinal()];
        int i41 = us7Var.c;
        int i42 = ts8Var.b;
        fy4[] fy4VarArr = (fy4[]) ts8Var.c;
        int length = fy4VarArr.length;
        int i43 = i;
        int i44 = i43;
        while (i43 < length) {
            i44 += fy4VarArr[i43].V;
            i43++;
        }
        int i45 = i41 - (i44 * i42);
        int i46 = i45 * 8;
        if (b40Var.V > i46) {
            throw new k30("data bits cannot fit in the QR Code" + b40Var.V + " > " + i46);
        }
        for (int i47 = i; i47 < 4 && b40Var.V < i46; i47++) {
            b40Var.a(i);
        }
        boolean z6 = i;
        int i48 = b40Var.V & 7;
        if (i48 > 0) {
            while (i48 < i23) {
                b40Var.a(z6);
                i48++;
                z6 = 0;
            }
        }
        int iE2 = i45 - b40Var.e();
        for (int i49 = 0; i49 < iE2; i49++) {
            b40Var.b((i49 & 1) == 0 ? 236 : 17, i23);
        }
        if (b40Var.V != i46) {
            throw new k30("Bits size does not equal capacity");
        }
        int i50 = 0;
        for (fy4 fy4Var : fy4VarArr) {
            i50 += fy4Var.V;
        }
        if (b40Var.e() != i45) {
            throw new k30("Number of bits and data bytes does not match");
        }
        ArrayList arrayList2 = new ArrayList(i50);
        int i51 = 0;
        int i52 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i51 < i50) {
            int i53 = i2;
            int[] iArr = new int[i53];
            int[] iArr2 = new int[i53];
            if (i51 >= i50) {
                throw new k30("Block ID too large");
            }
            int i54 = i41 % i50;
            int i55 = i50 - i54;
            int i56 = i41 / i50;
            int i57 = i45 / i50;
            int i58 = i57 + 1;
            int i59 = i56 - i57;
            int i60 = (i56 + 1) - i58;
            if (i59 != i60) {
                throw new k30("EC bytes mismatch");
            }
            if (i50 != i55 + i54) {
                throw new k30("RS blocks mismatch");
            }
            if (i41 != ((i58 + i60) * i54) + ((i57 + i59) * i55)) {
                throw new k30("Total bytes mismatch");
            }
            if (i51 < i55) {
                c = 0;
                iArr[0] = i57;
                iArr2[0] = i59;
            } else {
                c = 0;
                iArr[0] = i58;
                iArr2[0] = i60;
            }
            int i61 = iArr[c];
            byte[] bArr2 = new byte[i61];
            int i62 = i52 * 8;
            int i63 = i51;
            int i64 = 0;
            while (i64 < i61) {
                int i65 = i64;
                int i66 = i50;
                int i67 = 0;
                for (int i68 = 0; i68 < 8; i68++) {
                    if (b40Var.d(i62)) {
                        i67 = (1 << (7 - i68)) | i67;
                    }
                    i62++;
                }
                bArr2[i65] = (byte) i67;
                i64 = i65 + 1;
                i50 = i66;
            }
            int i69 = i50;
            int i70 = iArr2[0];
            int[] iArr3 = new int[i61 + i70];
            for (int i71 = 0; i71 < i61; i71++) {
                iArr3[i71] = bArr2[i71] & 255;
            }
            new e26(mb3.k).k(iArr3, i70);
            byte[] bArr3 = new byte[i70];
            int i72 = 0;
            while (i72 < i70) {
                int[] iArr4 = iArr3;
                bArr3[i72] = (byte) iArr4[i61 + i72];
                i72++;
                iArr3 = iArr4;
            }
            arrayList2.add(new r40(bArr2, bArr3));
            iMax = Math.max(iMax, i61);
            iMax2 = Math.max(iMax2, i70);
            i52 += iArr[0];
            i51 = i63 + 1;
            i50 = i69;
            i2 = 1;
        }
        if (i45 != i52) {
            throw new k30("Data bytes does not match offset");
        }
        b40 b40Var6 = new b40();
        for (int i73 = 0; i73 < iMax; i73++) {
            int size2 = arrayList2.size();
            int i74 = 0;
            while (i74 < size2) {
                Object obj2 = arrayList2.get(i74);
                i74++;
                byte[] bArr4 = ((r40) obj2).a;
                if (i73 < bArr4.length) {
                    b40Var6.b(bArr4[i73], 8);
                }
            }
        }
        for (int i75 = 0; i75 < iMax2; i75++) {
            int size3 = arrayList2.size();
            int i76 = 0;
            while (i76 < size3) {
                Object obj3 = arrayList2.get(i76);
                i76++;
                byte[] bArr5 = ((r40) obj3).b;
                if (i75 < bArr5.length) {
                    b40Var6.b(bArr5[i75], 8);
                }
            }
        }
        if (i41 != b40Var6.e()) {
            StringBuilder sbO = hi0.o(i41, "Interleaving error: ", " and ");
            sbO.append(b40Var6.e());
            sbO.append(" differ.");
            throw new k30(sbO.toString());
        }
        p01 p01Var = new p01(4);
        p01Var.c = -1;
        p01Var.d = rt2Var;
        p01Var.b = gu4Var2;
        p01Var.e = us7Var;
        int i77 = (us7Var.a * 4) + 17;
        lb0 lb0Var = new lb0(i77, i77);
        if (map != null) {
            rr2 rr2Var5 = rr2.Y;
            if (map.containsKey(rr2Var5)) {
                i7 = Integer.parseInt(map.get(rr2Var5).toString());
                i6 = 8;
                if (i7 < 0 || i7 >= 8) {
                }
            } else {
                i6 = 8;
            }
            i7 = -1;
        } else {
            i6 = 8;
            i7 = -1;
        }
        if (i7 == -1) {
            int i78 = -1;
            int i79 = 0;
            int i80 = Integer.MAX_VALUE;
            while (i79 < i6) {
                db9.a(b40Var6, rt2Var, us7Var, i79, lb0Var);
                int iS = f58.s(lb0Var, false) + f58.s(lb0Var, true);
                int i81 = 0;
                int i82 = 0;
                while (true) {
                    i8 = lb0Var.c;
                    int i83 = i8 - 1;
                    bArr = lb0Var.a;
                    i9 = lb0Var.b;
                    if (i81 >= i83) {
                        break;
                    }
                    byte[] bArr6 = bArr[i81];
                    int i84 = 0;
                    while (i84 < i9 - 1) {
                        byte b2 = bArr6[i84];
                        int i85 = i84 + 1;
                        int i86 = i81;
                        if (b2 == bArr6[i85]) {
                            byte[] bArr7 = bArr[i86 + 1];
                            if (b2 == bArr7[i84] && b2 == bArr7[i85]) {
                                i82++;
                            }
                        }
                        i84 = i85;
                        i81 = i86;
                    }
                    i81++;
                }
                int i87 = (i82 * 3) + iS;
                int i88 = 0;
                int i89 = 0;
                while (i88 < i8) {
                    int i90 = 0;
                    while (i90 < i9) {
                        byte[] bArr8 = bArr[i88];
                        int i91 = i89;
                        int i92 = i90 + 6;
                        if (i92 < i9) {
                            i10 = i87;
                            if (bArr8[i90] == 1 && bArr8[i90 + 1] == 0 && bArr8[i90 + 2] == 1 && bArr8[i90 + 3] == 1 && bArr8[i90 + 4] == 1 && bArr8[i90 + 5] == 0 && bArr8[i92] == 1) {
                                int i93 = i90 - 4;
                                if (i93 < 0 || bArr8.length < i90) {
                                    i16 = i90 + 7;
                                    i17 = i90 + 11;
                                    if (i16 >= 0 && bArr8.length >= i17) {
                                        i18 = i16;
                                        while (true) {
                                            if (i18 < i17) {
                                                i19 = i18;
                                                i20 = i17;
                                                if (bArr8[i19] == 1) {
                                                    i18 = i19 + 1;
                                                    i17 = i20;
                                                }
                                            } else {
                                                i11 = i91 + 1;
                                            }
                                        }
                                    }
                                } else {
                                    while (true) {
                                        if (i93 < i90) {
                                            int i94 = i93;
                                            if (bArr8[i93] == 1) {
                                                i16 = i90 + 7;
                                                i17 = i90 + 11;
                                                if (i16 >= 0) {
                                                    i18 = i16;
                                                    while (true) {
                                                        if (i18 < i17) {
                                                            i19 = i18;
                                                            i20 = i17;
                                                            if (bArr8[i19] == 1) {
                                                                i18 = i19 + 1;
                                                                i17 = i20;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                i93 = i94 + 1;
                                            }
                                        }
                                        i11 = i91 + 1;
                                    }
                                }
                            }
                            i12 = i88 + 6;
                            if (i12 < i8) {
                                i14 = i11;
                                byte b3 = 1;
                                if (bArr[i88][i90] != 1 && bArr[i88 + 1][i90] == 0 && bArr[i88 + 2][i90] == 1 && bArr[i88 + 3][i90] == 1 && bArr[i88 + 4][i90] == 1 && bArr[i88 + 5][i90] == 0 && bArr[i12][i90] == 1) {
                                    int i95 = i88 - 4;
                                    if (i95 < 0 || bArr.length < i88) {
                                        i15 = i88 + 7;
                                        int i96 = i88 + 11;
                                        if (i15 >= 0 || bArr.length < i96) {
                                            i13 = i88;
                                        } else {
                                            while (true) {
                                                if (i15 < i96) {
                                                    i13 = i88;
                                                    if (bArr[i15][i90] != 1) {
                                                        i15++;
                                                        i88 = i13;
                                                    }
                                                } else {
                                                    i13 = i88;
                                                    i89 = i14 + 1;
                                                }
                                            }
                                        }
                                    } else {
                                        while (true) {
                                            if (i95 < i88) {
                                                if (bArr[i95][i90] == b3) {
                                                    i15 = i88 + 7;
                                                    int i97 = i88 + 11;
                                                    if (i15 >= 0) {
                                                        i13 = i88;
                                                    } else {
                                                        i13 = i88;
                                                    }
                                                } else {
                                                    i95++;
                                                    b3 = 1;
                                                }
                                            }
                                            i13 = i88;
                                            i89 = i14 + 1;
                                        }
                                    }
                                } else {
                                    i13 = i88;
                                }
                                i90++;
                                i87 = i10;
                                i88 = i13;
                            } else {
                                i13 = i88;
                                i14 = i11;
                            }
                            i89 = i14;
                            i90++;
                            i87 = i10;
                            i88 = i13;
                        } else {
                            i10 = i87;
                        }
                        i11 = i91;
                        i12 = i88 + 6;
                        if (i12 < i8) {
                            i14 = i11;
                            byte b4 = 1;
                            if (bArr[i88][i90] != 1) {
                                i13 = i88;
                            } else {
                                i13 = i88;
                            }
                            i90++;
                            i87 = i10;
                            i88 = i13;
                        } else {
                            i13 = i88;
                            i14 = i11;
                        }
                        i89 = i14;
                        i90++;
                        i87 = i10;
                        i88 = i13;
                    }
                    i88++;
                }
                int i98 = (i89 * 40) + i87;
                int i99 = 0;
                int i100 = 0;
                while (i99 < i8) {
                    byte[] bArr9 = bArr[i99];
                    int i101 = 0;
                    while (i101 < i9) {
                        int i102 = i9;
                        int i103 = i99;
                        if (bArr9[i101] == 1) {
                            i100++;
                        }
                        i101++;
                        i9 = i102;
                        i99 = i103;
                    }
                    i99++;
                }
                int i104 = i8 * i9;
                int iAbs = (((Math.abs((i100 * 2) - i104) * 10) / i104) * 10) + i98;
                if (iAbs < i80) {
                    i80 = iAbs;
                    i78 = i79;
                }
                i79++;
                i6 = 8;
            }
            i7 = i78;
        }
        p01Var.c = i7;
        db9.a(b40Var6, rt2Var, us7Var, i7, lb0Var);
        p01Var.f = lb0Var;
        return p01Var;
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(m27.b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(int i, us7 us7Var, rt2 rt2Var) {
        int i2 = us7Var.c;
        ts8 ts8Var = us7Var.b[rt2Var.ordinal()];
        int i3 = ts8Var.b;
        int i4 = 0;
        for (fy4 fy4Var : (fy4[]) ts8Var.c) {
            i4 += fy4Var.V;
        }
        return i2 - (i4 * i3) >= (i + 7) / 8;
    }
}
