package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class r27 extends y27 {
    public static int A(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static final int B(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? C(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int C(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        mx3 mx3Var;
        CharSequence charSequence3 = charSequence2;
        int i3 = i;
        int i4 = i2;
        if (z2) {
            int iA = A(charSequence);
            if (i3 > iA) {
                i3 = iA;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            mx3Var = new mx3(i3, i4, -1);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length = charSequence.length();
            if (i4 > length) {
                i4 = length;
            }
            mx3Var = new ox3(i3, i4, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i5 = mx3Var.W;
        int i6 = mx3Var.V;
        int i7 = mx3Var.U;
        if (z3 && (charSequence3 instanceof String)) {
            if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
                int i8 = i7;
                while (true) {
                    String str = (String) charSequence3;
                    if (y27.p(str, 0, (String) charSequence, i8, str.length(), z)) {
                        return i8;
                    }
                    if (i8 != i6) {
                        i8 += i5;
                    }
                }
            }
        } else if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
            int i9 = i7;
            while (!N(charSequence3, 0, charSequence, i9, charSequence3.length(), z)) {
                if (i9 != i6) {
                    i9 += i5;
                    charSequence3 = charSequence2;
                }
            }
            return i9;
        }
        return -1;
    }

    public static int D(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? F(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int E(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return B(charSequence, str, i, z);
    }

    public static final int F(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        char c = 0;
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                b66.l("Array is empty.");
            } else if (length == 1) {
                c = cArr[0];
            } else {
                ev2.o("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(c, i);
        }
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length() - 1;
        if (i > length2) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c2 : cArr) {
                if (n58.c(c2, cCharAt, z)) {
                    return i;
                }
            }
            if (i == length2) {
                return -1;
            }
            i++;
        }
    }

    public static boolean G(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!n58.d(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char H(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        b66.l("Char sequence is empty.");
        return (char) 0;
    }

    public static int I(int i, String str, String str2) {
        int iA = (i & 2) != 0 ? A(str) : 0;
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, iA);
    }

    public static int J(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = A(str);
        }
        str.getClass();
        return str.lastIndexOf(c, i);
    }

    public static List K(String str) {
        id4 id4Var = new id4(str);
        if (!id4Var.hasNext()) {
            return kr2.U;
        }
        Object next = id4Var.next();
        if (!id4Var.hasNext()) {
            return qz8.k(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (id4Var.hasNext()) {
            arrayList.add(id4Var.next());
        }
        return arrayList;
    }

    public static String L(String str, int i) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            ev2.o(j33.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(' ');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String M(String str, int i) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            ev2.o(j33.m(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static final boolean N(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!n58.c(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String O(CharSequence charSequence, String str) {
        charSequence.getClass();
        return S(str, charSequence, false) ? str.substring(charSequence.length()) : str;
    }

    public static final List P(CharSequence charSequence, String str) {
        int iB = B(charSequence, str, 0, false);
        if (iB == -1) {
            return qz8.k(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int length = 0;
        do {
            arrayList.add(charSequence.subSequence(length, iB).toString());
            length = str.length() + iB;
            iB = B(charSequence, str, length, false);
        } while (iB != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static List Q(CharSequence charSequence, char[] cArr) {
        charSequence.getClass();
        int i = 1;
        if (cArr.length == 1) {
            return P(charSequence, String.valueOf(cArr[0]));
        }
        mu3 mu3Var = new mu3(i, new bc2(charSequence, new aw4(19, cArr)));
        ArrayList arrayList = new ArrayList(ye1.r(mu3Var, 10));
        Iterator it = mu3Var.iterator();
        while (true) {
            ac2 ac2Var = (ac2) it;
            if (!ac2Var.hasNext()) {
                return arrayList;
            }
            ox3 ox3Var = (ox3) ac2Var.next();
            ox3Var.getClass();
            arrayList.add(charSequence.subSequence(ox3Var.U, ox3Var.V + 1).toString());
        }
    }

    public static List R(CharSequence charSequence, String[] strArr) {
        charSequence.getClass();
        int i = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return P(charSequence, str);
            }
        }
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        mu3 mu3Var = new mu3(i, new bc2(charSequence, new j64(i, listAsList)));
        ArrayList arrayList = new ArrayList(ye1.r(mu3Var, 10));
        Iterator it = mu3Var.iterator();
        while (true) {
            ac2 ac2Var = (ac2) it;
            if (!ac2Var.hasNext()) {
                return arrayList;
            }
            ox3 ox3Var = (ox3) ac2Var.next();
            ox3Var.getClass();
            arrayList.add(charSequence.subSequence(ox3Var.U, ox3Var.V + 1).toString());
        }
    }

    public static boolean S(String str, CharSequence charSequence, boolean z) {
        charSequence.getClass();
        return (z || !(charSequence instanceof String)) ? N(str, 0, charSequence, 0, charSequence.length(), z) : y27.t(str, (String) charSequence, false);
    }

    public static String T(String str, String str2, String str3) {
        int iE = E(str, str2, 0, false, 6);
        return iE == -1 ? str3 : str.substring(str2.length() + iE, str.length());
    }

    public static String U(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iJ = J(str, c, 0, 6);
        return iJ == -1 ? str2 : str.substring(iJ + 1, str.length());
    }

    public static String V(String str, char c) {
        str.getClass();
        str.getClass();
        int iD = D(str, c, 0, 6);
        return iD == -1 ? str : str.substring(0, iD);
    }

    public static String W(String str, char c) {
        int iJ = J(str, c, 0, 6);
        return iJ == -1 ? str : str.substring(0, iJ);
    }

    public static CharSequence X(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            ev2.g(j33.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String Y(String str, int i) {
        str.getClass();
        if (i < 0) {
            ev2.g(j33.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence Z(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zD = n58.d(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zD) {
                    break;
                }
                length--;
            } else if (zD) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String a0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = str.charAt(length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (cCharAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            if (i2 < 0) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static boolean w(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (E(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (C(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean x(CharSequence charSequence, char c) {
        charSequence.getClass();
        return D(charSequence, c, 0, 2) >= 0;
    }

    public static String y(String str, int i) {
        str.getClass();
        if (i < 0) {
            ev2.g(j33.m(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static boolean z(CharSequence charSequence, String str) {
        return charSequence instanceof String ? y27.m((String) charSequence, str, false) : N(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }
}
