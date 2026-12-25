package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z24 extends u24 {
    public static final ic0 f0;
    public static final ic0 g0;
    public static final ic0 h0;
    public final k06 Z;
    public final c90 a0;
    public int b0;
    public long c0;
    public int d0;
    public String e0;

    static {
        ic0 ic0Var = ic0.X;
        f0 = cn2.u("'\\");
        g0 = cn2.u("\"\\");
        h0 = cn2.u("{}[]:, \n\t\r\f/\\;#=");
        cn2.u("\n\r");
        cn2.u("*/");
    }

    public z24(k06 k06Var) {
        this.V = new int[32];
        this.W = new String[32];
        this.X = new int[32];
        this.b0 = 0;
        this.Z = k06Var;
        this.a0 = k06Var.V;
        Q(6);
    }

    @Override // defpackage.u24
    public final double E() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 == 16) {
            this.b0 = 0;
            int[] iArr = this.X;
            int i = this.U - 1;
            iArr[i] = iArr[i] + 1;
            return this.c0;
        }
        if (iB0 == 17) {
            long j = this.d0;
            c90 c90Var = this.a0;
            c90Var.getClass();
            this.e0 = c90Var.Q(j, fa1.a);
        } else if (iB0 == 9) {
            this.e0 = t0(g0);
        } else if (iB0 == 8) {
            this.e0 = t0(f0);
        } else if (iB0 == 10) {
            this.e0 = u0();
        } else if (iB0 != 11) {
            e83.l("Expected a double but was ", j33.y(I()), v());
            return 0.0d;
        }
        this.b0 = 11;
        try {
            double d = Double.parseDouble(this.e0);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                throw new ae1("JSON forbids NaN and infinities: " + d + " at path " + v());
            }
            this.e0 = null;
            this.b0 = 0;
            int[] iArr2 = this.X;
            int i2 = this.U - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            e83.l("Expected a double but was ", this.e0, v());
            return 0.0d;
        }
    }

    @Override // defpackage.u24
    public final int F() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 == 16) {
            long j = this.c0;
            int i = (int) j;
            if (j == i) {
                this.b0 = 0;
                int[] iArr = this.X;
                int i2 = this.U - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new ii1("Expected an int but was " + this.c0 + " at path " + v());
        }
        if (iB0 == 17) {
            long j2 = this.d0;
            c90 c90Var = this.a0;
            c90Var.getClass();
            this.e0 = c90Var.Q(j2, fa1.a);
        } else if (iB0 == 9 || iB0 == 8) {
            String strT0 = iB0 == 9 ? t0(g0) : t0(f0);
            this.e0 = strT0;
            try {
                int i3 = Integer.parseInt(strT0);
                this.b0 = 0;
                int[] iArr2 = this.X;
                int i4 = this.U - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iB0 != 11) {
            e83.l("Expected an int but was ", j33.y(I()), v());
            return 0;
        }
        this.b0 = 11;
        try {
            double d = Double.parseDouble(this.e0);
            int i5 = (int) d;
            if (i5 != d) {
                e83.l("Expected an int but was ", this.e0, v());
                return 0;
            }
            this.e0 = null;
            this.b0 = 0;
            int[] iArr3 = this.X;
            int i6 = this.U - 1;
            iArr3[i6] = iArr3[i6] + 1;
            return i5;
        } catch (NumberFormatException unused2) {
            e83.l("Expected an int but was ", this.e0, v());
            return 0;
        }
    }

    @Override // defpackage.u24
    public final String G() {
        String strQ;
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 == 10) {
            strQ = u0();
        } else if (iB0 == 9) {
            strQ = t0(g0);
        } else if (iB0 == 8) {
            strQ = t0(f0);
        } else if (iB0 == 11) {
            strQ = this.e0;
            this.e0 = null;
        } else if (iB0 == 16) {
            strQ = Long.toString(this.c0);
        } else {
            if (iB0 != 17) {
                e83.l("Expected a string but was ", j33.y(I()), v());
                return null;
            }
            long j = this.d0;
            c90 c90Var = this.a0;
            c90Var.getClass();
            strQ = c90Var.Q(j, fa1.a);
        }
        this.b0 = 0;
        int[] iArr = this.X;
        int i = this.U - 1;
        iArr[i] = iArr[i] + 1;
        return strQ;
    }

    @Override // defpackage.u24
    public final int I() throws ae1, EOFException {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        switch (iB0) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
            case 15:
                return 5;
            case 16:
            case 17:
                return 7;
            case 18:
                return 10;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.u24
    public final int R(ds1 ds1Var) {
        int iD;
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 < 12 || iB0 > 15) {
            return -1;
        }
        if (iB0 == 15) {
            return d0(this.e0, ds1Var);
        }
        rd5 rd5Var = (rd5) ds1Var.W;
        k06 k06Var = this.Z;
        c90 c90Var = k06Var.V;
        if (k06Var.W) {
            ev2.r("closed");
            return 0;
        }
        while (true) {
            iD = b.d(c90Var, rd5Var, true);
            if (iD != -2) {
                if (iD != -1) {
                    c90Var.skip(rd5Var.U[iD].d());
                    break;
                }
            } else if (k06Var.U.K(8192L, c90Var) == -1) {
            }
            iD = -1;
            break;
        }
        if (iD != -1) {
            this.b0 = 0;
            this.W[this.U - 1] = ((String[]) ds1Var.V)[iD];
            return iD;
        }
        String str = this.W[this.U - 1];
        String strO0 = o0();
        int iD0 = d0(strO0, ds1Var);
        if (iD0 == -1) {
            this.b0 = 15;
            this.e0 = strO0;
            this.W[this.U - 1] = str;
        }
        return iD0;
    }

    @Override // defpackage.u24
    public final void T() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 == 14) {
            long jH = this.Z.h(h0);
            c90 c90Var = this.a0;
            if (jH == -1) {
                jH = c90Var.V;
            }
            c90Var.skip(jH);
        } else if (iB0 == 13) {
            w0(g0);
        } else if (iB0 == 12) {
            w0(f0);
        } else if (iB0 != 15) {
            e83.l("Expected a name but was ", j33.y(I()), v());
            return;
        }
        this.b0 = 0;
        this.W[this.U - 1] = "null";
    }

    @Override // defpackage.u24
    public final void U() {
        int i = 0;
        do {
            int iB0 = this.b0;
            if (iB0 == 0) {
                iB0 = b0();
            }
            if (iB0 == 3) {
                Q(1);
            } else {
                if (iB0 == 1) {
                    Q(3);
                } else if (iB0 == 4) {
                    i--;
                    if (i < 0) {
                        e83.l("Expected a value but was ", j33.y(I()), v());
                        return;
                    }
                    this.U--;
                } else if (iB0 == 2) {
                    i--;
                    if (i < 0) {
                        e83.l("Expected a value but was ", j33.y(I()), v());
                        return;
                    }
                    this.U--;
                } else {
                    c90 c90Var = this.a0;
                    if (iB0 == 14 || iB0 == 10) {
                        long jH = this.Z.h(h0);
                        if (jH == -1) {
                            jH = c90Var.V;
                        }
                        c90Var.skip(jH);
                    } else if (iB0 == 9 || iB0 == 13) {
                        w0(g0);
                    } else if (iB0 == 8 || iB0 == 12) {
                        w0(f0);
                    } else if (iB0 == 17) {
                        c90Var.skip(this.d0);
                    } else if (iB0 == 18) {
                        e83.l("Expected a value but was ", j33.y(I()), v());
                        return;
                    }
                }
                this.b0 = 0;
            }
            i++;
            this.b0 = 0;
        } while (i != 0);
        int[] iArr = this.X;
        int i2 = this.U - 1;
        iArr[i2] = iArr[i2] + 1;
        this.W[i2] = "null";
    }

    public final void Z() throws ae1 {
        V("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0207  */
    /* JADX WARN: Code duplicated, block: B:177:0x020d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    public final int b0() throws ae1, EOFException {
        int i;
        String str;
        String str2;
        long j;
        char cR;
        int i2;
        int i3;
        int i4;
        int i5;
        byte bR;
        int i6;
        int[] iArr = this.V;
        int i7 = this.U - 1;
        int i8 = iArr[i7];
        int i9 = 0;
        c90 c90Var = this.a0;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else if (i8 == 2) {
            int iS0 = s0(true);
            c90Var.readByte();
            if (iS0 != 44) {
                if (iS0 == 59) {
                    Z();
                    throw null;
                }
                if (iS0 == 93) {
                    this.b0 = 4;
                    return 4;
                }
                V("Unterminated array");
                throw null;
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7] = 4;
                if (i8 == 5) {
                    int iS1 = s0(true);
                    c90Var.readByte();
                    if (iS1 != 44) {
                        if (iS1 == 59) {
                            Z();
                            throw null;
                        }
                        if (iS1 == 125) {
                            this.b0 = 2;
                            return 2;
                        }
                        V("Unterminated object");
                        throw null;
                    }
                }
                int iS2 = s0(true);
                if (iS2 == 34) {
                    c90Var.readByte();
                    this.b0 = 13;
                    return 13;
                }
                if (iS2 == 39) {
                    c90Var.readByte();
                    Z();
                    throw null;
                }
                if (iS2 != 125) {
                    Z();
                    throw null;
                }
                if (i8 == 5) {
                    V("Expected name");
                    throw null;
                }
                c90Var.readByte();
                this.b0 = 2;
                return 2;
            }
            if (i8 == 4) {
                iArr[i7] = 5;
                int iS3 = s0(true);
                c90Var.readByte();
                if (iS3 != 58) {
                    if (iS3 != 61) {
                        V("Expected ':'");
                        throw null;
                    }
                    Z();
                    throw null;
                }
            } else if (i8 == 6) {
                iArr[i7] = 7;
            } else {
                if (i8 == 7) {
                    if (s0(false) == -1) {
                        this.b0 = 18;
                        return 18;
                    }
                    Z();
                    throw null;
                }
                if (i8 == 8) {
                    ev2.r("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iS4 = s0(true);
        if (iS4 == 34) {
            c90Var.readByte();
            this.b0 = 9;
            return 9;
        }
        if (iS4 == 39) {
            Z();
            throw null;
        }
        if (iS4 != 44 && iS4 != 59) {
            if (iS4 == 91) {
                c90Var.readByte();
                this.b0 = 3;
                return 3;
            }
            if (iS4 != 93) {
                if (iS4 == 123) {
                    c90Var.readByte();
                    this.b0 = 1;
                    return 1;
                }
                byte bR2 = c90Var.r(0L);
                k06 k06Var = this.Z;
                if (bR2 == 116 || bR2 == 84) {
                    i = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bR2 != 102 && bR2 != 70) {
                        if (bR2 == 110 || bR2 == 78) {
                            i = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j = 0;
                            i = 0;
                            i9 = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        int i10 = 1;
                        i2 = i9;
                        i3 = i2;
                        int i11 = i3;
                        long j2 = j;
                        while (true) {
                            i4 = i3 + 1;
                            if (k06Var.e(i4)) {
                                bR = c90Var.r(i3);
                                if (bR != 43) {
                                    if (bR != 69 || bR == 101) {
                                        i6 = 6;
                                        if (i2 != 2 || i2 == 4) {
                                            i2 = 5;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    } else if (bR == 45) {
                                        i6 = 6;
                                        if (i2 == 0) {
                                            i2 = 1;
                                            i11 = 1;
                                        } else {
                                            if (i2 != 5) {
                                                i5 = i9;
                                            }
                                            i2 = i6;
                                        }
                                        i3 = i4;
                                    } else if (bR != 46) {
                                        if (bR >= 48 && bR <= 57) {
                                            if (i2 == 1 || i2 == 0) {
                                                i6 = 6;
                                                j2 = -(bR - 48);
                                                i2 = 2;
                                            } else {
                                                if (i2 == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (bR - 48));
                                                        i10 &= (j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2)) ? 1 : i9;
                                                        j2 = j3;
                                                    }
                                                } else if (i2 == 3) {
                                                    i2 = 4;
                                                } else {
                                                    i6 = 6;
                                                    if (i2 == 5 || i2 == 6) {
                                                        i2 = 7;
                                                    }
                                                }
                                                i6 = 6;
                                                i3 = i4;
                                            }
                                            i3 = i4;
                                        } else if (!g0(bR)) {
                                        }
                                        i5 = i9;
                                    } else {
                                        i6 = 6;
                                        if (i2 == 2) {
                                            i2 = 3;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    }
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (g0(c90Var.r(j))) {
                                        Z();
                                        throw null;
                                    }
                                    V("Expected value");
                                    throw null;
                                }
                                i6 = 6;
                                if (i2 != 5) {
                                    i5 = i9;
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (g0(c90Var.r(j))) {
                                        V("Expected value");
                                        throw null;
                                    }
                                    Z();
                                    throw null;
                                }
                                i2 = i6;
                                i3 = i4;
                            }
                            if (i2 != 2 && i10 != 0 && ((j2 != Long.MIN_VALUE || i11 != 0) && (j2 != j || i11 == 0))) {
                                if (i11 == 0) {
                                    j2 = -j2;
                                }
                                this.c0 = j2;
                                c90Var.skip(i3);
                                i5 = 16;
                                this.b0 = 16;
                            } else if (i2 != 2 || i2 == 4 || i2 == 7) {
                                this.d0 = i3;
                                i5 = 17;
                                this.b0 = 17;
                            } else {
                                i5 = i9;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (g0(c90Var.r(j))) {
                                V("Expected value");
                                throw null;
                            }
                            Z();
                            throw null;
                        }
                    }
                    i = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i12 = 1;
                while (true) {
                    if (i12 >= length) {
                        if (!k06Var.e(length + 1) || !g0(c90Var.r(length))) {
                            c90Var.skip(length);
                            this.b0 = i;
                            break;
                        }
                    } else {
                        int i13 = i12 + 1;
                        if (k06Var.e(i13) && ((cR = c90Var.r(i12)) == str2.charAt(i12) || cR == str.charAt(i12))) {
                            i12 = i13;
                        }
                    }
                    i = i9;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                int i14 = 1;
                i2 = i9;
                i3 = i2;
                int i15 = i3;
                long j4 = j;
                while (true) {
                    i4 = i3 + 1;
                    if (k06Var.e(i4)) {
                        bR = c90Var.r(i3);
                        if (bR != 43) {
                            if (bR != 69) {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            } else {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (g0(c90Var.r(j))) {
                                V("Expected value");
                                throw null;
                            }
                            Z();
                            throw null;
                        }
                        i6 = 6;
                        if (i2 != 5) {
                            i5 = i9;
                            if (i5 != 0) {
                                return i5;
                            }
                            if (g0(c90Var.r(j))) {
                                V("Expected value");
                                throw null;
                            }
                            Z();
                            throw null;
                        }
                        i2 = i6;
                        i3 = i4;
                    }
                    if (i2 != 2) {
                        if (i2 != 2) {
                        }
                        this.d0 = i3;
                        i5 = 17;
                        this.b0 = 17;
                    } else {
                        if (i2 != 2) {
                        }
                        this.d0 = i3;
                        i5 = 17;
                        this.b0 = 17;
                    }
                    if (i5 != 0) {
                        return i5;
                    }
                    if (g0(c90Var.r(j))) {
                        V("Expected value");
                        throw null;
                    }
                    Z();
                    throw null;
                }
            }
            if (i8 == 1) {
                c90Var.readByte();
                this.b0 = 4;
                return 4;
            }
        }
        if (i8 == 1 || i8 == 2) {
            Z();
            throw null;
        }
        V("Unexpected value");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b0 = 0;
        this.V[0] = 8;
        this.U = 1;
        this.a0.g();
        this.Z.close();
    }

    public final int d0(String str, ds1 ds1Var) {
        int length = ((String[]) ds1Var.V).length;
        for (int i = 0; i < length; i++) {
            if (str.equals(((String[]) ds1Var.V)[i])) {
                this.b0 = 0;
                this.W[this.U - 1] = str;
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.u24
    public final void g() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 != 3) {
            e83.l("Expected BEGIN_ARRAY but was ", j33.y(I()), v());
            return;
        }
        Q(1);
        this.X[this.U - 1] = 0;
        this.b0 = 0;
    }

    public final boolean g0(int i) throws ae1 {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        Z();
        throw null;
    }

    @Override // defpackage.u24
    public final void h() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 != 1) {
            e83.l("Expected BEGIN_OBJECT but was ", j33.y(I()), v());
        } else {
            Q(3);
            this.b0 = 0;
        }
    }

    @Override // defpackage.u24
    public final void m() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 != 4) {
            e83.l("Expected END_ARRAY but was ", j33.y(I()), v());
            return;
        }
        int i = this.U;
        this.U = i - 1;
        int[] iArr = this.X;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.b0 = 0;
    }

    public final String o0() {
        String strT0;
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 == 14) {
            strT0 = u0();
        } else if (iB0 == 13) {
            strT0 = t0(g0);
        } else if (iB0 == 12) {
            strT0 = t0(f0);
        } else {
            if (iB0 != 15) {
                e83.l("Expected a name but was ", j33.y(I()), v());
                return null;
            }
            strT0 = this.e0;
        }
        this.b0 = 0;
        this.W[this.U - 1] = strT0;
        return strT0;
    }

    @Override // defpackage.u24
    public final void r() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 != 2) {
            e83.l("Expected END_OBJECT but was ", j33.y(I()), v());
            return;
        }
        int i = this.U;
        int i2 = i - 1;
        this.U = i2;
        this.W[i2] = null;
        int[] iArr = this.X;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.b0 = 0;
    }

    public final int s0(boolean z) throws ae1, EOFException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            k06 k06Var = this.Z;
            if (!k06Var.e(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            c90 c90Var = this.a0;
            byte bR = c90Var.r(j);
            if (bR != 10 && bR != 32 && bR != 13 && bR != 9) {
                c90Var.skip(j);
                if (bR == 47) {
                    if (k06Var.e(2L)) {
                        Z();
                        throw null;
                    }
                } else if (bR == 35) {
                    Z();
                    throw null;
                }
                return bR;
            }
            i = i2;
        }
    }

    public final String t0(ic0 ic0Var) throws ae1, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jH = this.Z.h(ic0Var);
            if (jH == -1) {
                V("Unterminated string");
                throw null;
            }
            c90 c90Var = this.a0;
            if (c90Var.r(jH) != 92) {
                if (sb == null) {
                    String strQ = c90Var.Q(jH, fa1.a);
                    c90Var.readByte();
                    return strQ;
                }
                sb.append(c90Var.Q(jH, fa1.a));
                c90Var.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(c90Var.Q(jH, fa1.a));
            c90Var.readByte();
            sb.append(v0());
        }
    }

    public final String toString() {
        return "JsonReader(" + this.Z + ")";
    }

    public final String u0() {
        long jH = this.Z.h(h0);
        c90 c90Var = this.a0;
        if (jH == -1) {
            return c90Var.R();
        }
        c90Var.getClass();
        return c90Var.Q(jH, fa1.a);
    }

    public final char v0() throws ae1, EOFException {
        int i;
        k06 k06Var = this.Z;
        if (!k06Var.e(1L)) {
            V("Unterminated escape sequence");
            throw null;
        }
        c90 c90Var = this.a0;
        byte b = c90Var.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            V("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!k06Var.e(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(v()));
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bR = c90Var.r(i2);
            char c2 = (char) (c << 4);
            if (bR >= 48 && bR <= 57) {
                i = bR - 48;
            } else if (bR >= 97 && bR <= 102) {
                i = bR - 87;
            } else {
                if (bR < 65 || bR > 70) {
                    V("\\u".concat(c90Var.Q(4L, fa1.a)));
                    throw null;
                }
                i = bR - 55;
            }
            c = (char) (i + c2);
        }
        c90Var.skip(4L);
        return c;
    }

    public final void w0(ic0 ic0Var) throws ae1, EOFException {
        while (true) {
            long jH = this.Z.h(ic0Var);
            if (jH == -1) {
                V("Unterminated string");
                throw null;
            }
            c90 c90Var = this.a0;
            if (c90Var.r(jH) != 92) {
                c90Var.skip(jH + 1);
                return;
            } else {
                c90Var.skip(jH + 1);
                v0();
            }
        }
    }

    @Override // defpackage.u24
    public final boolean y() throws ae1, EOFException {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        return (iB0 == 2 || iB0 == 4 || iB0 == 18) ? false : true;
    }

    @Override // defpackage.u24
    public final boolean z() {
        int iB0 = this.b0;
        if (iB0 == 0) {
            iB0 = b0();
        }
        if (iB0 == 5) {
            this.b0 = 0;
            int[] iArr = this.X;
            int i = this.U - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iB0 != 6) {
            e83.l("Expected a boolean but was ", j33.y(I()), v());
            return false;
        }
        this.b0 = 0;
        int[] iArr2 = this.X;
        int i2 = this.U - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }
}
