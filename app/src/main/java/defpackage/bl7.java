package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl7 {
    public static final List a = qz8.k("");

    public static final int a(int i, int i2, String str) {
        boolean z = false;
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != ':') {
                if (cCharAt == '[') {
                    z = true;
                } else if (cCharAt == ']') {
                    z = false;
                }
            } else if (!z) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int b(al7 al7Var, String str, int i, int i2) {
        int i3 = i + 1;
        if (i3 == i2) {
            al7Var.b = true;
            return i2;
        }
        int iD = r27.D(str, '#', i3, 4);
        Integer numValueOf = Integer.valueOf(iD);
        if (iD <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            i2 = numValueOf.intValue();
        }
        st9.i(str.substring(i3, i2)).d(new aw4(22, al7Var));
        return i2;
    }

    public static final void c(al7 al7Var, String str) {
        al7Var.getClass();
        str.getClass();
        if (r27.G(str)) {
            return;
        }
        try {
            d(al7Var, str);
        } catch (Throwable th) {
            throw new cc1(7, "Fail to parse url: ".concat(str), th);
        }
    }

    public static final void d(al7 al7Var, String str) {
        int i;
        int i2;
        int i3;
        int iB;
        int iIntValue;
        al7Var.getClass();
        str.getClass();
        int length = str.length();
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                i4 = -1;
                break;
            } else if (!n58.d(str.charAt(i4))) {
                break;
            } else {
                i4++;
            }
        }
        int length2 = str.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i5 = length2 - 1;
            if (!n58.d(str.charAt(length2))) {
                break;
            }
            if (i5 < 0) {
                length2 = -1;
                break;
            }
            length2 = i5;
        }
        int i6 = length2 + 1;
        char cCharAt = str.charAt(i4);
        char c = 'A';
        if (('a' > cCharAt || cCharAt >= '{') && ('A' > cCharAt || cCharAt >= '[')) {
            i = i4;
            i2 = i;
        } else {
            i = i4;
            i2 = -1;
        }
        while (true) {
            if (i < i6) {
                char cCharAt2 = str.charAt(i);
                if (cCharAt2 == ':') {
                    if (i2 == -1) {
                        i3 = i - i4;
                        break;
                    } else {
                        ev2.o(kq5.n("Illegal character in scheme at position ", i2));
                        return;
                    }
                }
                if (cCharAt2 != '#' && cCharAt2 != '/' && cCharAt2 != '?') {
                    if (i2 == -1 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && (('0' > cCharAt2 || cCharAt2 >= ':') && cCharAt2 != '.' && cCharAt2 != '+' && cCharAt2 != '-')))) {
                        i2 = i;
                    }
                    i++;
                }
            }
            i3 = -1;
            break;
        }
        if (i3 > 0) {
            String strSubstring = str.substring(i4, i4 + i3);
            cl7 cl7Var = cl7.W;
            int length3 = strSubstring.length();
            int i7 = 0;
            while (true) {
                if (i7 >= length3) {
                    i7 = -1;
                    break;
                }
                char cCharAt3 = strSubstring.charAt(i7);
                if ((('A' > cCharAt3 || cCharAt3 >= '[') ? (cCharAt3 < 0 || cCharAt3 >= 128) ? Character.toLowerCase(cCharAt3) : cCharAt3 : (char) (cCharAt3 + ' ')) != cCharAt3) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 != -1) {
                StringBuilder sb = new StringBuilder(strSubstring.length());
                sb.append((CharSequence) strSubstring, 0, i7);
                int length4 = strSubstring.length() - 1;
                if (i7 <= length4) {
                    while (true) {
                        char cCharAt4 = strSubstring.charAt(i7);
                        if (c <= cCharAt4 && cCharAt4 < '[') {
                            cCharAt4 = (char) (cCharAt4 + ' ');
                        } else if (cCharAt4 < 0 || cCharAt4 >= 128) {
                            cCharAt4 = Character.toLowerCase(cCharAt4);
                        }
                        sb.append(cCharAt4);
                        if (i7 == length4) {
                            break;
                        }
                        i7++;
                        c = 'A';
                    }
                }
                strSubstring = sb.toString();
            }
            cl7 cl7Var2 = (cl7) cl7.X.get(strSubstring);
            if (cl7Var2 == null) {
                cl7Var2 = new cl7(strSubstring, 0);
            }
            al7Var.d = cl7Var2;
            i4 += i3 + 1;
        }
        if (al7Var.d().U.equals("data")) {
            al7Var.a = str.substring(i4, i6);
            return;
        }
        int i8 = 0;
        while (true) {
            iB = i4 + i8;
            if (iB >= i6 || str.charAt(iB) != '/') {
                break;
            } else {
                i8++;
            }
        }
        if (al7Var.d().U.equals("file")) {
            if (i8 == 1) {
                al7Var.a = "";
            } else if (i8 == 2) {
                int iF = r27.F(str, p58.i("/?#"), iB, false);
                Integer numValueOf = Integer.valueOf(iF);
                if (iB > iF || iF >= i6) {
                    numValueOf = null;
                }
                int iIntValue2 = numValueOf != null ? numValueOf.intValue() : i6;
                al7Var.a = str.substring(iB, iIntValue2);
                iB = iIntValue2;
            } else {
                if (i8 != 3) {
                    ev2.o("Invalid file url: ".concat(str));
                    return;
                }
                al7Var.a = "";
            }
            int iF2 = r27.F(str, p58.i("?#"), iB, false);
            Integer numValueOf2 = iF2 >= 0 ? Integer.valueOf(iF2) : null;
            int iIntValue3 = numValueOf2 != null ? numValueOf2.intValue() : i6;
            String strG = je1.g(str.substring(iB, iIntValue3), 1);
            if (i8 == 3) {
                strG = "/".concat(strG);
            }
            b58.h(al7Var, strG);
            if (iIntValue3 < i6 && str.charAt(iIntValue3) == '?') {
                iIntValue3 = b(al7Var, str, iIntValue3, i6);
            }
            if (iIntValue3 >= i6 || str.charAt(iIntValue3) != '#') {
                return;
            }
            al7Var.g = str.substring(iIntValue3 + 1, i6);
            return;
        }
        if (al7Var.d().U.equals("mailto")) {
            if (i8 != 0) {
                ev2.o("Failed requirement.");
                return;
            }
            int iE = r27.E(str, "@", iB, false, 4);
            if (iE == -1) {
                ev2.o(kq5.o("Invalid mailto url: ", str, ", it should contain '@'."));
                return;
            }
            String strD = je1.d(str.substring(iB, iE));
            al7Var.e = strD != null ? je1.f(strD, false) : null;
            al7Var.a = str.substring(iE + 1, i6);
            return;
        }
        if (al7Var.d().U.equals("about")) {
            if (i8 == 0) {
                al7Var.a = str.substring(iB, i6);
                return;
            } else {
                ev2.o("Failed requirement.");
                return;
            }
        }
        if (al7Var.d().U.equals("tel")) {
            if (i8 == 0) {
                al7Var.a = str.substring(iB, i6);
                return;
            } else {
                ev2.o("Failed requirement.");
                return;
            }
        }
        if (i8 >= 2) {
            while (true) {
                int iF3 = r27.F(str, p58.i("@/\\?#"), iB, false);
                Integer numValueOf3 = Integer.valueOf(iF3);
                if (iF3 <= 0) {
                    numValueOf3 = null;
                }
                iIntValue = numValueOf3 != null ? numValueOf3.intValue() : i6;
                if (iIntValue >= i6 || str.charAt(iIntValue) != '@') {
                    break;
                }
                int iA = a(iB, iIntValue, str);
                if (iA != -1) {
                    al7Var.e = str.substring(iB, iA);
                    al7Var.f = str.substring(iA + 1, iIntValue);
                } else {
                    al7Var.e = str.substring(iB, iIntValue);
                }
                iB = iIntValue + 1;
            }
            int iA2 = a(iB, iIntValue, str);
            Integer numValueOf4 = Integer.valueOf(iA2);
            if (iA2 <= 0) {
                numValueOf4 = null;
            }
            int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : iIntValue;
            String strSubstring2 = str.substring(iB, iIntValue4);
            for (int i9 = 0; i9 < strSubstring2.length(); i9++) {
                if (n58.d(strSubstring2.charAt(i9))) {
                    ev2.g(uq1.i('\"', "Host cannot contain whitespace characters: \"", strSubstring2));
                    return;
                }
            }
            al7Var.a = strSubstring2;
            int i10 = iIntValue4 + 1;
            al7Var.f(i10 < iIntValue ? Integer.parseInt(str.substring(i10, iIntValue)) : 0);
            iB = iIntValue;
        }
        List list = a;
        kr2 kr2Var = kr2.U;
        if (iB >= i6) {
            if (str.charAt(length2) != '/') {
                list = kr2Var;
            }
            al7Var.e(list);
            return;
        }
        int iF4 = r27.F(str, p58.i("?#"), iB, false);
        Integer numValueOf5 = iF4 >= 0 ? Integer.valueOf(iF4) : null;
        int iIntValue5 = numValueOf5 != null ? numValueOf5.intValue() : i6;
        if (iIntValue5 > iB) {
            al7Var.h = i8 == 0 ? df1.B(al7Var.h) : kr2Var;
            String strG2 = je1.g(str.substring(iB, iIntValue5), 1);
            List list2 = (al7Var.h.size() == 1 && ((CharSequence) df1.F(al7Var.h)).length() == 0) ? kr2Var : al7Var.h;
            List listQ = strG2.equals("/") ? list : r27.Q(strG2, new char[]{'/'});
            if (i8 != 1) {
                list = kr2Var;
            }
            al7Var.h = df1.U(list2, df1.U(list, listQ));
            iB = iIntValue5;
        } else if (i8 == 0 && al7Var.h.isEmpty() && str.charAt(iB) == '?') {
            al7Var.e(list);
        } else if (i8 > 0) {
            al7Var.h = kr2Var;
        }
        if (iB < i6 && str.charAt(iB) == '?') {
            iB = b(al7Var, str, iB, i6);
        }
        if (iB >= i6 || str.charAt(iB) != '#') {
            return;
        }
        al7Var.g = str.substring(iB + 1, i6);
    }
}
