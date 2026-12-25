package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iq3 extends ac5 {
    public static final int[] W = {1, 1, 1, 1};
    public static final int[] X = {3, 1, 1};
    public static final int[][] Y = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public final /* synthetic */ int V;

    public /* synthetic */ iq3(int i) {
        this.V = i;
    }

    public static void g(boolean[] zArr, int i, int i2) {
        for (int i3 = 0; i3 < 9; i3++) {
            boolean z = true;
            int i4 = i + i3;
            if (((1 << (8 - i3)) & i2) == 0) {
                z = false;
            }
            zArr[i4] = z;
        }
    }

    public static int h(String str, int i) {
        int iIndexOf = 0;
        int i2 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i2;
            i2++;
            if (i2 > i) {
                i2 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static int i(String str, int i) {
        char cCharAt;
        int length = str.length();
        if (i < length) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 == 241) {
                return 4;
            }
            if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                int i2 = i + 1;
                return (i2 < length && (cCharAt = str.charAt(i2)) >= '0' && cCharAt <= '9') ? 3 : 2;
            }
        }
        return 1;
    }

    public static void j(int[] iArr, int i) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0257  */
    @Override // defpackage.ac5
    public final boolean[] c(String str) {
        int length;
        String string;
        char c = 26;
        char c2 = '@';
        char c3 = ' ';
        switch (this.V) {
            case 0:
                int length2 = str.length();
                if (length2 % 2 != 0) {
                    ev2.o("The length of the input should be even");
                    return null;
                }
                if (length2 > 80) {
                    ev2.o(kq5.n("Requested contents should be less than 80 digits long, but got ", length2));
                    return null;
                }
                ac5.b(str);
                boolean[] zArr = new boolean[(length2 * 9) + 9];
                int iA = ac5.a(zArr, 0, W, true);
                for (int i = 0; i < length2; i += 2) {
                    int iDigit = Character.digit(str.charAt(i), 10);
                    int iDigit2 = Character.digit(str.charAt(i + 1), 10);
                    int[] iArr = new int[10];
                    for (int i2 = 0; i2 < 5; i2++) {
                        int i3 = i2 * 2;
                        int[][] iArr2 = Y;
                        iArr[i3] = iArr2[iDigit][i2];
                        iArr[i3 + 1] = iArr2[iDigit2][i2];
                    }
                    iA += ac5.a(zArr, iA, iArr, true);
                }
                ac5.a(zArr, iA, X, true);
                return zArr;
            case 1:
                return d(str);
            case 2:
                int length3 = str.length();
                if (length3 > 80) {
                    ev2.o(kq5.n("Requested contents should be less than 80 digits long, but got ", length3));
                    return null;
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= length3) {
                        length = length3;
                        string = str;
                    } else if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i4)) < 0) {
                        int length4 = str.length();
                        StringBuilder sb = new StringBuilder();
                        int i5 = 0;
                        while (i5 < length4) {
                            char cCharAt = str.charAt(i5);
                            if (cCharAt == 0) {
                                sb.append("%U");
                            } else if (cCharAt == c3) {
                                sb.append(cCharAt);
                            } else if (cCharAt == c2) {
                                sb.append("%V");
                            } else if (cCharAt == '`') {
                                sb.append("%W");
                            } else if (cCharAt == '-' || cCharAt == '.') {
                                sb.append(cCharAt);
                            } else if (cCharAt <= 26) {
                                sb.append('$');
                                sb.append((char) (cCharAt + '@'));
                            } else if (cCharAt < c3) {
                                sb.append('%');
                                sb.append((char) (cCharAt + '&'));
                            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                                sb.append('/');
                                sb.append((char) (cCharAt + ' '));
                            } else if (cCharAt <= '9') {
                                sb.append(cCharAt);
                            } else if (cCharAt <= '?') {
                                sb.append('%');
                                sb.append((char) (cCharAt + 11));
                            } else if (cCharAt <= 'Z') {
                                sb.append(cCharAt);
                            } else if (cCharAt <= '_') {
                                sb.append('%');
                                sb.append((char) (cCharAt - 16));
                            } else if (cCharAt <= 'z') {
                                sb.append('+');
                                sb.append((char) (cCharAt - ' '));
                            } else {
                                if (cCharAt > 127) {
                                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i5) + "'");
                                }
                                sb.append('%');
                                sb.append((char) (cCharAt - '+'));
                            }
                            i5++;
                            c2 = '@';
                            c3 = ' ';
                        }
                        string = sb.toString();
                        length = string.length();
                        if (length > 80) {
                            ev2.o(j33.m(length, "Requested contents should be less than 80 digits long, but got ", " (extended full ASCII mode)"));
                            return null;
                        }
                    } else {
                        i4++;
                        c2 = '@';
                        c3 = ' ';
                    }
                }
                int[] iArr3 = new int[9];
                boolean[] zArr2 = new boolean[(length * 13) + 25];
                j(iArr3, 148);
                boolean z = false;
                int iA2 = ac5.a(zArr2, 0, iArr3, true);
                int[] iArr4 = {1};
                int iA3 = ac5.a(zArr2, iA2, iArr4, false) + iA2;
                int i6 = 0;
                while (i6 < length) {
                    j(iArr3, ge1.d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i6))]);
                    int iA4 = ac5.a(zArr2, iA3, iArr3, true) + iA3;
                    iA3 = ac5.a(zArr2, iA4, iArr4, z) + iA4;
                    i6++;
                    z = false;
                }
                j(iArr3, 148);
                ac5.a(zArr2, iA3, iArr3, true);
                return zArr2;
            default:
                int length5 = str.length();
                StringBuilder sb2 = new StringBuilder(length5 * 2);
                int i7 = 0;
                while (i7 < length5) {
                    char cCharAt2 = str.charAt(i7);
                    if (cCharAt2 == 0) {
                        sb2.append("bU");
                    } else if (cCharAt2 <= c) {
                        sb2.append('a');
                        sb2.append((char) (cCharAt2 + '@'));
                    } else if (cCharAt2 <= 31) {
                        sb2.append('b');
                        sb2.append((char) (cCharAt2 + '&'));
                    } else if (cCharAt2 == ' ' || cCharAt2 == '$' || cCharAt2 == '%' || cCharAt2 == '+') {
                        sb2.append(cCharAt2);
                    } else if (cCharAt2 <= ',') {
                        sb2.append('c');
                        sb2.append((char) (cCharAt2 + ' '));
                    } else if (cCharAt2 <= '9') {
                        sb2.append(cCharAt2);
                    } else if (cCharAt2 == ':') {
                        sb2.append("cZ");
                    } else if (cCharAt2 <= '?') {
                        sb2.append('b');
                        sb2.append((char) (cCharAt2 + 11));
                    } else if (cCharAt2 == '@') {
                        sb2.append("bV");
                    } else if (cCharAt2 <= 'Z') {
                        sb2.append(cCharAt2);
                    } else if (cCharAt2 <= '_') {
                        sb2.append('b');
                        sb2.append((char) (cCharAt2 - 16));
                    } else if (cCharAt2 == '`') {
                        sb2.append("bW");
                    } else if (cCharAt2 <= 'z') {
                        sb2.append('d');
                        sb2.append((char) (cCharAt2 - ' '));
                    } else {
                        if (cCharAt2 > 127) {
                            throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt2 + "'");
                        }
                        sb2.append('b');
                        sb2.append((char) (cCharAt2 - '+'));
                    }
                    i7++;
                    c = 26;
                }
                String string2 = sb2.toString();
                int length6 = string2.length();
                if (length6 > 80) {
                    ev2.o(kq5.n("Requested contents should be less than 80 digits long after converting to extended encoding, but got ", length6));
                    return null;
                }
                boolean[] zArr3 = new boolean[((string2.length() + 4) * 9) + 1];
                g(zArr3, 0, ie1.b);
                int i8 = 9;
                for (int i9 = 0; i9 < length6; i9++) {
                    g(zArr3, i8, ie1.a["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(string2.charAt(i9))]);
                    i8 += 9;
                }
                int iH = h(string2, 20);
                int[] iArr5 = ie1.a;
                g(zArr3, i8, iArr5[iH]);
                g(zArr3, i8 + 9, iArr5[h(string2 + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iH), 15)]);
                g(zArr3, i8 + 18, ie1.b);
                zArr3[i8 + 27] = true;
                return zArr3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    @Override // defpackage.ac5
    public boolean[] d(String str) {
        int i;
        int i2;
        int i3;
        char cCharAt;
        int i4;
        switch (this.V) {
            case 1:
                int length = str.length();
                for (int i5 = 0; i5 < length; i5++) {
                    char cCharAt2 = str.charAt(i5);
                    switch (cCharAt2) {
                        case 241:
                        case 242:
                        case 243:
                        case 244:
                            continue;
                            break;
                        default:
                            if (cCharAt2 > 127) {
                                ev2.o(kq5.n("Bad character in input: ASCII value=", cCharAt2));
                                return null;
                            }
                            break;
                            break;
                    }
                }
                int length2 = str.length();
                ArrayList arrayList = new ArrayList();
                int i6 = 1;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                while (i7 < length2) {
                    int i10 = i(str, i7);
                    int iCharAt = 96;
                    if (i10 == 2) {
                        if (i9 == 101) {
                        }
                        i = 103;
                    } else {
                        if (i10 == 1) {
                            i2 = (i7 >= str.length() || ((cCharAt = str.charAt(i7)) >= ' ' && (i9 != 101 || (cCharAt >= '`' && (cCharAt < 241 || cCharAt > 244))))) ? 100 : 101;
                            i = 103;
                        } else if (i9 != 101 || i10 != 4) {
                            i = 103;
                            i2 = 99;
                            if (i9 != 99) {
                                if (i9 == 100) {
                                    if (i10 != 4 && (i3 = i(str, i7 + 2)) != 1 && i3 != 2) {
                                        if (i3 != 4) {
                                            int i11 = i7 + 4;
                                            while (true) {
                                                int i12 = i(str, i11);
                                                if (i12 == 3) {
                                                    i11 += 2;
                                                } else if (i12 != 2) {
                                                    i2 = 99;
                                                }
                                            }
                                        } else if (i(str, i7 + 3) == 3) {
                                            i2 = 99;
                                        }
                                    }
                                    i2 = 100;
                                } else {
                                    if (i10 == 4) {
                                        i10 = i(str, i7 + 1);
                                    }
                                    if (i10 == 3) {
                                        i2 = 99;
                                    } else {
                                        i2 = 100;
                                    }
                                }
                            }
                        }
                        i = 103;
                    }
                    if (i2 == i9) {
                        switch (str.charAt(i7)) {
                            case 241:
                                iCharAt = 102;
                                i7++;
                                break;
                            case 242:
                                iCharAt = 97;
                                i7++;
                                break;
                            case 243:
                                i7++;
                                break;
                            case 244:
                                iCharAt = i9 == 101 ? 101 : 100;
                                i7++;
                                break;
                            default:
                                if (i9 == 100) {
                                    iCharAt = str.charAt(i7) - ' ';
                                } else if (i9 != 101) {
                                    int i13 = i7 + 1;
                                    if (i13 == length2) {
                                        ev2.o("Bad number of characters for digit only encoding.");
                                        return null;
                                    }
                                    iCharAt = Integer.parseInt(str.substring(i7, i7 + 2));
                                    i7 = i13;
                                } else {
                                    char cCharAt3 = str.charAt(i7);
                                    iCharAt = cCharAt3 - ' ';
                                    if (iCharAt < 0) {
                                        iCharAt = cCharAt3 + '@';
                                    }
                                }
                                i7++;
                                break;
                        }
                    } else {
                        if (i9 != 0) {
                            i4 = i2;
                        } else if (i2 != 100) {
                            i4 = i2 != 101 ? 105 : i;
                        } else {
                            i4 = 104;
                        }
                        iCharAt = i4;
                        i9 = i2;
                    }
                    arrayList.add(ge1.c[iCharAt]);
                    i8 += iCharAt * i6;
                    if (i7 != 0) {
                        i6++;
                    }
                }
                int i14 = i8 % 103;
                if (i14 < 0) {
                    ev2.o("Unable to compute a valid input checksum");
                    return null;
                }
                int[][] iArr = ge1.c;
                arrayList.add(iArr[i14]);
                arrayList.add(iArr[106]);
                int size = arrayList.size();
                int i15 = 0;
                int i16 = 0;
                while (i16 < size) {
                    Object obj = arrayList.get(i16);
                    i16++;
                    for (int i17 : (int[]) obj) {
                        i15 += i17;
                    }
                }
                boolean[] zArr = new boolean[i15];
                int size2 = arrayList.size();
                int iA = 0;
                int i18 = 0;
                while (i18 < size2) {
                    Object obj2 = arrayList.get(i18);
                    i18++;
                    iA += ac5.a(zArr, iA, (int[]) obj2, true);
                }
                return zArr;
            default:
                return super.d(str);
        }
    }

    @Override // defpackage.ac5
    public final Set f() {
        switch (this.V) {
            case 0:
                return Collections.singleton(uz.c0);
            case 1:
                return Collections.singleton(uz.Y);
            case 2:
                return Collections.singleton(uz.W);
            default:
                return Collections.singleton(uz.X);
        }
    }
}
