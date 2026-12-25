package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cx3 implements p34 {
    public static final cx3 a = new cx3();
    public static final ku5 b = new ku5("kotlin.time.Instant", hu5.j);

    /* JADX WARN: Code duplicated, block: B:194:0x0466 A[EDGE_INSN: B:194:0x0466->B:196:0x048e BREAK  A[LOOP:1: B:54:0x012d->B:58:0x0144]] */
    /* JADX WARN: Code duplicated, block: B:195:0x047c A[EDGE_INSN: B:195:0x047c->B:196:0x048e BREAK  A[LOOP:1: B:54:0x012d->B:58:0x0144]] */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x047c, please report this as an issue */
    @Override // defpackage.p34
    public final Object b(v82 v82Var) {
        int i;
        bx3 bx3VarE;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        yw3 yw3Var = yw3.W;
        String strX = v82Var.x();
        strX.getClass();
        if (strX.length() == 0) {
            bx3VarE = new ze3(1, "An empty string is not a valid Instant", strX);
        } else {
            char cCharAt3 = strX.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i5 = i;
            while (i5 < strX.length() && '0' <= (cCharAt2 = strX.charAt(i5)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strX.charAt(i5) - '0');
                i5++;
            }
            int i6 = i5 - i;
            if (i6 > 10) {
                bx3VarE = h99.f(strX, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            } else if (i6 == 10 && strX.charAt(i) >= '2') {
                bx3VarE = h99.f(strX, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            } else if (i6 < 4) {
                bx3VarE = h99.f(strX, "The year number must be padded to 4 digits, got " + i6 + " digits");
            } else if (cCharAt3 == '+' && i6 == 4) {
                bx3VarE = h99.f(strX, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i6 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i7 = i5 + 16;
                if (strX.length() >= i7) {
                    ze3 ze3VarE = h99.e(strX, "'-'", i5, new an3(15));
                    if (ze3VarE != null) {
                        bx3VarE = ze3VarE;
                        break;
                    }
                    bx3VarE = h99.e(strX, "'-'", i5 + 3, new an3(16));
                    if (bx3VarE == null && (bx3VarE = h99.e(strX, "'T' or 't'", i5 + 6, new an3(17))) == null && (bx3VarE = h99.e(strX, "':'", i5 + 9, new an3(18))) == null && (bx3VarE = h99.e(strX, "':'", i5 + 12, new an3(19))) == null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 >= 10) {
                                int iG = h99.g(strX, i5 + 1);
                                int iG2 = h99.g(strX, i5 + 4);
                                int iG3 = h99.g(strX, i5 + 7);
                                int iG4 = h99.g(strX, i5 + 10);
                                int iG5 = h99.g(strX, i5 + 13);
                                int i9 = i5 + 15;
                                if (strX.charAt(i9) == '.') {
                                    i9 = i7;
                                    int iCharAt2 = 0;
                                    while (i9 < strX.length() && '0' <= (cCharAt = strX.charAt(i9)) && cCharAt < ':') {
                                        iCharAt2 = (iCharAt2 * 10) + (strX.charAt(i9) - '0');
                                        i9++;
                                    }
                                    int i10 = i9 - i7;
                                    if (1 > i10 || i10 >= 10) {
                                        bx3VarE = h99.f(strX, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                                        break;
                                    }
                                    i2 = iCharAt2 * h99.a[9 - i10];
                                } else {
                                    i2 = 0;
                                }
                                if (i9 < strX.length()) {
                                    char cCharAt4 = strX.charAt(i9);
                                    if (cCharAt4 != '+' && cCharAt4 != '-') {
                                        if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                                            bx3VarE = h99.f(strX, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                                            break;
                                        }
                                        int i11 = i9 + 1;
                                        if (strX.length() != i11) {
                                            bx3VarE = h99.f(strX, "Extra text after the instant at position " + i11);
                                            break;
                                        }
                                        i3 = 0;
                                        if (1 <= iG) {
                                            bx3VarE = h99.f(strX, "Expected a month number in 1..12, got " + iG);
                                            break;
                                        }
                                        bx3VarE = h99.f(strX, "Expected a month number in 1..12, got " + iG);
                                        break;
                                    }
                                    int length = strX.length() - i9;
                                    if (length <= 9) {
                                        if (length % 3 == 0) {
                                            int i12 = 0;
                                            for (int i13 = 2; i12 < i13; i13 = 2) {
                                                int i14 = i9 + h99.c[i12];
                                                if (i14 >= strX.length()) {
                                                    break;
                                                }
                                                if (strX.charAt(i14) != ':') {
                                                    StringBuilder sbO = hi0.o(i14, "Expected ':' at index ", ", got '");
                                                    sbO.append(strX.charAt(i14));
                                                    sbO.append('\'');
                                                    bx3VarE = h99.f(strX, sbO.toString());
                                                    break;
                                                }
                                                i12++;
                                            }
                                            int i15 = 0;
                                            while (i15 < 6 && (i4 = h99.d[i15] + i9) < strX.length()) {
                                                char cCharAt5 = strX.charAt(i4);
                                                int i16 = i15;
                                                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                    StringBuilder sbO2 = hi0.o(i4, "Expected an ASCII digit at index ", ", got '");
                                                    sbO2.append(strX.charAt(i4));
                                                    sbO2.append('\'');
                                                    bx3VarE = h99.f(strX, sbO2.toString());
                                                    break;
                                                }
                                                i15 = i16 + 1;
                                            }
                                            int iG6 = h99.g(strX, i9 + 1);
                                            int iG7 = length > 3 ? h99.g(strX, i9 + 4) : 0;
                                            int iG8 = length > 6 ? h99.g(strX, i9 + 7) : 0;
                                            if (iG7 <= 59) {
                                                if (iG8 <= 59) {
                                                    if (iG6 > 17 && (iG6 != 18 || iG7 != 0 || iG8 != 0)) {
                                                        bx3VarE = h99.f(strX, "Expected an offset in -18:00..+18:00, got " + strX.subSequence(i9, strX.length()).toString());
                                                        break;
                                                    }
                                                    i3 = ((iG7 * 60) + (iG6 * 3600) + iG8) * (cCharAt4 == '-' ? -1 : 1);
                                                    if (1 <= iG && iG < 13) {
                                                        if (1 <= iG2) {
                                                            int i17 = iCharAt & 3;
                                                            if (iG2 > (iG != 2 ? (iG == 4 || iG == 6 || iG == 9 || iG == 11) ? 30 : 31 : i17 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                                StringBuilder sbN = hi0.n(iG, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                                sbN.append(iG2);
                                                                bx3VarE = h99.f(strX, sbN.toString());
                                                                break;
                                                            }
                                                            if (iG3 <= 23) {
                                                                if (iG4 <= 59) {
                                                                    if (iG5 <= 59) {
                                                                        long j = iCharAt;
                                                                        long j2 = 365 * j;
                                                                        long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iG * 367) - 362) / 12)) + ((long) (iG2 - 1));
                                                                        if (iG > 2) {
                                                                            j3 = (i17 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                                        }
                                                                        bx3VarE = new ax3(i2, (((j3 - 719528) * 86400) + ((long) (((iG4 * 60) + (iG3 * 3600)) + iG5))) - ((long) i3));
                                                                        break;
                                                                    }
                                                                    bx3VarE = h99.f(strX, "Expected second-of-minute in 0..59, got " + iG5);
                                                                    break;
                                                                }
                                                                bx3VarE = h99.f(strX, "Expected minute-of-hour in 0..59, got " + iG4);
                                                                break;
                                                            }
                                                            bx3VarE = h99.f(strX, "Expected hour in 0..23, got " + iG3);
                                                            break;
                                                        }
                                                        StringBuilder sbN2 = hi0.n(iG, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                        sbN2.append(iG2);
                                                        bx3VarE = h99.f(strX, sbN2.toString());
                                                        break;
                                                    }
                                                    bx3VarE = h99.f(strX, "Expected a month number in 1..12, got " + iG);
                                                    break;
                                                }
                                                bx3VarE = h99.f(strX, "Expected offset-second-of-minute in 0..59, got " + iG8);
                                                break;
                                            }
                                            bx3VarE = h99.f(strX, "Expected offset-minute-of-hour in 0..59, got " + iG7);
                                            break;
                                        }
                                        bx3VarE = h99.f(strX, "Invalid UTC offset string \"" + strX.subSequence(i9, strX.length()).toString() + '\"');
                                        break;
                                    }
                                    bx3VarE = h99.f(strX, "The UTC offset string \"" + h99.j(strX.subSequence(i9, strX.length()).toString(), 16) + "\" is too long");
                                    break;
                                }
                                bx3VarE = h99.f(strX, "The UTC offset at the end of the string is missing");
                                break;
                            }
                            ze3VarE = h99.e(strX, "an ASCII digit", h99.b[i8] + i5, new an3(20));
                            if (ze3VarE != null) {
                                bx3VarE = ze3VarE;
                                break;
                            }
                            i8++;
                        }
                    }
                } else {
                    bx3VarE = h99.f(strX, "The input string is too short");
                }
            } else {
                bx3VarE = h99.f(strX, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return bx3VarE.toInstant();
    }

    @Override // defpackage.p34
    public final rl6 c() {
        return b;
    }

    @Override // defpackage.p34
    public final void d(e27 e27Var, Object obj) {
        yw3 yw3Var = (yw3) obj;
        yw3Var.getClass();
        e27Var.u(yw3Var.toString());
    }
}
