package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m59 implements Closeable {
    public final StringReader U;
    public long c0;
    public int d0;
    public String e0;
    public int[] f0;
    public String[] h0;
    public int[] i0;
    public final char[] V = new char[1024];
    public int W = 0;
    public int X = 0;
    public long Y = 0;
    public int Z = 0;
    public int a0 = 0;
    public int b0 = 0;
    public int g0 = 1;

    public m59(StringReader stringReader) {
        int[] iArr = new int[32];
        this.f0 = iArr;
        iArr[0] = 6;
        this.h0 = new String[32];
        this.i0 = new int[32];
        this.U = stringReader;
    }

    public final void E(int i) throws ae1 {
        int i2 = this.g0;
        if (i2 - 1 >= 1280) {
            String strM = m();
            throw new ae1(kq5.q(new StringBuilder(strM.length() + 26), "Nesting limit 1280 reached", strM));
        }
        int[] iArr = this.f0;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.f0 = Arrays.copyOf(iArr, i3);
            this.i0 = Arrays.copyOf(this.i0, i3);
            this.h0 = (String[]) Arrays.copyOf(this.h0, i3);
        }
        int[] iArr2 = this.f0;
        int i4 = this.g0;
        this.g0 = i4 + 1;
        iArr2[i4] = i;
    }

    public final boolean F(int i) throws IOException {
        int i2;
        int i3 = this.a0;
        int i4 = this.W;
        this.a0 = i3 - i4;
        this.Y += (long) i4;
        int i5 = this.X;
        char[] cArr = this.V;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.X = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.X = 0;
        }
        this.W = 0;
        do {
            int i7 = this.X;
            int i8 = this.U.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.X + i8;
            this.X = i2;
            if (this.Y == 0 && this.W == 0 && i2 > 0 && cArr[0] == 65279) {
                this.W = 1;
                this.a0++;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final int G(boolean z) throws IOException {
        int i = this.W;
        int i2 = this.X;
        while (true) {
            if (i == i2) {
                this.W = i;
                if (!F(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(m()));
                    }
                    return -1;
                }
                i = this.W;
                i2 = this.X;
            }
            int i3 = i + 1;
            char c = this.V[i];
            if (c == '\n') {
                this.Z++;
                this.a0 = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c != '/') {
                    if (c != '#') {
                        this.W = i3;
                        return c;
                    }
                    this.W = i3;
                    Q("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
                    throw null;
                }
                this.W = i3;
                if (i3 == i2) {
                    this.W = i;
                    boolean zF = F(2);
                    this.W++;
                    if (!zF) {
                        return 47;
                    }
                }
                Q("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
                throw null;
            }
            i = i3;
        }
    }

    public final String I() {
        StringBuilder sb = new StringBuilder("$");
        for (int i = 0; i < this.g0; i++) {
            int i2 = this.f0[i];
            switch (i2) {
                case 1:
                case 2:
                    int i3 = this.i0[i];
                    sb.append('[');
                    sb.append(i3);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.h0[i];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(kq5.l(i2, "Unknown scope value: ", new StringBuilder(String.valueOf(i2).length() + 21)));
            }
        }
        return sb.toString();
    }

    public final void Q(String str) throws ae1 {
        String strM = m();
        throw new ae1(kq5.r(new StringBuilder(str.length() + strM.length() + 79), str, strM, "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json"));
    }

    public final IllegalStateException R(String str) throws IOException {
        String str2;
        int iR = r();
        switch (r()) {
            case 1:
                str2 = "BEGIN_ARRAY";
                break;
            case 2:
                str2 = "END_ARRAY";
                break;
            case 3:
                str2 = "BEGIN_OBJECT";
                break;
            case 4:
                str2 = "END_OBJECT";
                break;
            case 5:
                str2 = "NAME";
                break;
            case 6:
                str2 = "STRING";
                break;
            case 7:
                str2 = "NUMBER";
                break;
            case 8:
                str2 = "BOOLEAN";
                break;
            case 9:
                str2 = "NULL";
                break;
            default:
                str2 = "END_DOCUMENT";
                break;
        }
        String strM = m();
        int length = str2.length() + str.length() + 18 + strM.length();
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iR == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb = new StringBuilder(strConcat.length() + length + 5);
        hi0.w(sb, "Expected ", str, " but was ", str2);
        return new IllegalStateException(kq5.r(sb, strM, "\nSee ", strConcat));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b0 = 0;
        this.f0[0] = 8;
        this.g0 = 1;
        this.U.close();
    }

    public final boolean g() throws IOException {
        int iH = this.b0;
        if (iH == 0) {
            iH = h();
        }
        return (iH == 2 || iH == 4 || iH == 17) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0131  */
    /* JADX WARN: Code duplicated, block: B:105:0x0146  */
    /* JADX WARN: Code duplicated, block: B:108:0x0157  */
    /* JADX WARN: Code duplicated, block: B:111:0x015e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0168  */
    /* JADX WARN: Code duplicated, block: B:115:0x016c A[PHI: r1 r3
      0x016c: PHI (r1v25 int) = (r1v24 int), (r1v39 int) binds: [B:107:0x0155, B:114:0x0168] A[DONT_GENERATE, DONT_INLINE]
      0x016c: PHI (r3v6 int) = (r3v5 int), (r3v8 int) binds: [B:107:0x0155, B:114:0x0168] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x0174  */
    /* JADX WARN: Code duplicated, block: B:119:0x0178  */
    /* JADX WARN: Code duplicated, block: B:161:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:164:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:170:0x01f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x020a A[DONT_INVERT, PHI: r5
      0x020a: PHI (r5v24 char) = (r5v9 char), (r5v27 char) binds: [B:160:0x01e2, B:166:0x01ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:178:0x020c  */
    /* JADX WARN: Code duplicated, block: B:191:0x022c  */
    /* JADX WARN: Code duplicated, block: B:193:0x0232 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x0236  */
    /* JADX WARN: Code duplicated, block: B:197:0x023c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0246 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:201:0x0247  */
    /* JADX WARN: Code duplicated, block: B:203:0x0251  */
    /* JADX WARN: Code duplicated, block: B:205:0x0257  */
    /* JADX WARN: Code duplicated, block: B:207:0x025b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:208:0x025c  */
    /* JADX WARN: Code duplicated, block: B:209:0x025e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0261  */
    /* JADX WARN: Code duplicated, block: B:212:0x0263  */
    /* JADX WARN: Code duplicated, block: B:214:0x0267 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:220:0x0274  */
    /* JADX WARN: Code duplicated, block: B:222:0x0278  */
    /* JADX WARN: Code duplicated, block: B:230:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x015b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0089  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x0111  */
    /* JADX WARN: Code duplicated, block: B:98:0x0129  */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x01f7, code lost:
    
        if (r11 == false) goto L174;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m59.h():int");
    }

    public final String m() {
        int i = this.Z + 1;
        int i2 = this.W - this.a0;
        String strI = I();
        int length = String.valueOf(i).length();
        int i3 = i2 + 1;
        StringBuilder sb = new StringBuilder(length + 17 + String.valueOf(i3).length() + 6 + strI.length());
        sb.append(" at line ");
        sb.append(i);
        sb.append(" column ");
        sb.append(i3);
        return kq5.q(sb, " path ", strI);
    }

    public final int r() throws IOException {
        int iH = this.b0;
        if (iH == 0) {
            iH = h();
        }
        switch (iH) {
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
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    public final String toString() {
        return m59.class.getSimpleName().concat(m());
    }

    public final boolean v(char c) throws ae1 {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        Q("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    public final String y(char c) throws ae1 {
        char[] cArr;
        int i;
        StringBuilder sb = null;
        do {
            int i2 = this.W;
            int i3 = this.X;
            int i4 = i2;
            while (true) {
                cArr = this.V;
                if (i2 < i3) {
                    int i5 = i2 + 1;
                    char c2 = cArr[i2];
                    if (c2 == c) {
                        int i6 = (i5 - i4) - 1;
                        this.W = i5;
                        if (sb == null) {
                            return new String(cArr, i4, i6);
                        }
                        sb.append(cArr, i4, i6);
                        return sb.toString();
                    }
                    char c3 = '\n';
                    if (c2 == '\\') {
                        int i7 = i5 - i4;
                        int i8 = i7 - 1;
                        this.W = i5;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i7 + i7, 16));
                        }
                        sb.append(cArr, i4, i8);
                        if (this.W == this.X && !F(1)) {
                            Q("Unterminated escape sequence");
                            throw null;
                        }
                        int i9 = this.W;
                        int i10 = i9 + 1;
                        this.W = i10;
                        char c4 = cArr[i9];
                        if (c4 != '\n') {
                            if (c4 != '\"' && c4 != '\'' && c4 != '/' && c4 != '\\') {
                                if (c4 == 'b') {
                                    c3 = '\b';
                                } else if (c4 == 'f') {
                                    c3 = '\f';
                                } else if (c4 != 'n') {
                                    if (c4 == 'r') {
                                        c3 = '\r';
                                    } else if (c4 == 't') {
                                        c3 = '\t';
                                    } else {
                                        if (c4 != 'u') {
                                            Q("Invalid escape sequence");
                                            throw null;
                                        }
                                        if (i9 + 5 > this.X && !F(4)) {
                                            Q("Unterminated escape sequence");
                                            throw null;
                                        }
                                        int i11 = this.W;
                                        int i12 = i11 + 4;
                                        int i13 = 0;
                                        while (i11 < i12) {
                                            int i14 = i13 << 4;
                                            char c5 = cArr[i11];
                                            if (c5 >= '0' && c5 <= '9') {
                                                i = c5 - '0';
                                            } else if (c5 >= 'a' && c5 <= 'f') {
                                                i = c5 - 'W';
                                            } else {
                                                if (c5 < 'A' || c5 > 'F') {
                                                    Q("Malformed Unicode escape \\u".concat(new String(cArr, this.W, 4)));
                                                    throw null;
                                                }
                                                i = c5 - '7';
                                            }
                                            i13 = i + i14;
                                            i11++;
                                        }
                                        this.W += 4;
                                        c3 = (char) i13;
                                    }
                                }
                            }
                            sb.append(c3);
                            i4 = this.W;
                            i3 = this.X;
                            i2 = i4;
                        } else {
                            this.Z++;
                            this.a0 = i10;
                        }
                        c3 = c4;
                        sb.append(c3);
                        i4 = this.W;
                        i3 = this.X;
                        i2 = i4;
                    } else {
                        if (c2 == '\n') {
                            this.Z++;
                            this.a0 = i5;
                        }
                        i2 = i5;
                    }
                }
            }
            int i15 = i2 - i4;
            if (sb == null) {
                sb = new StringBuilder(Math.max(i15 + i15, 16));
            }
            sb.append(cArr, i4, i15);
            this.W = i2;
        } while (F(1));
        Q("Unterminated string");
        throw null;
    }

    public final String z() throws ae1 {
        char[] cArr;
        String string;
        int i = 0;
        int i2 = 0;
        StringBuilder sb = null;
        while (true) {
            int i3 = this.W + i2;
            int i4 = this.X;
            cArr = this.V;
            if (i3 < i4) {
                char c = cArr[i3];
                if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                    if (c != '#') {
                        if (c != ',') {
                            if (c != '/' && c != '=') {
                                if (c != '{' && c != '}' && c != ':') {
                                    if (c != ';') {
                                        switch (c) {
                                            case '[':
                                            case ']':
                                                break;
                                            case '\\':
                                                break;
                                            default:
                                                i2++;
                                                continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Q("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
                    throw null;
                }
                i = i2;
            } else if (i2 >= 1024) {
                if (sb == null) {
                    sb = new StringBuilder(Math.max(i2, 16));
                }
                sb.append(cArr, this.W, i2);
                this.W += i2;
                if (F(1)) {
                    i2 = 0;
                }
            } else if (!F(i2 + 1)) {
                i = i2;
            }
        }
        int i5 = this.W;
        if (sb == null) {
            string = new String(cArr, i5, i);
        } else {
            sb.append(cArr, i5, i);
            string = sb.toString();
        }
        this.W += i;
        return string;
    }
}
