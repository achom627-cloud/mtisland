package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w58 {
    public static final xd1 a = new xd1(null);
    public static kt3 b;
    public static kt3 c;

    public static ko7 a(String str) {
        String str2 = aj5.V;
        StringBuilder sb = new StringBuilder();
        sb.append("file");
        sb.append(':');
        if (str != null) {
            sb.append(str);
        }
        return new ko7(sb.toString(), str2, "file", null, str);
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Filled.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(9.0f, 16.17f));
        arrayList.add(new kj5(4.83f, 12.0f));
        arrayList.add(new sj5(-1.42f, 1.41f));
        arrayList.add(new kj5(9.0f, 19.0f));
        arrayList.add(new kj5(21.0f, 7.0f));
        arrayList.add(new sj5(-1.41f, -1.41f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final String c(ko7 ko7Var) {
        List listE = e(ko7Var);
        String str = ko7Var.b;
        if (listE.isEmpty()) {
            return null;
        }
        String str2 = ko7Var.e;
        str2.getClass();
        if (!y27.t(str2, str, false)) {
            str = "";
        }
        return df1.O(listE, ko7Var.b, str, null, null, 60);
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Memory", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(14.0f, 9.0f, -4.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(4.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(4.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-4.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        uq1.t(bj5VarV, 13.0f, 13.0f, -2.0f, -2.0f);
        uq1.y(bj5VarV, 2.0f, 2.0f, 21.0f, 10.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.g(-1.0f);
        bj5VarV.h(19.0f, 7.0f);
        bj5VarV.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarV.g(-2.0f);
        bj5VarV.h(15.0f, 4.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(1.0f);
        bj5VarV.g(-2.0f);
        bj5VarV.h(11.0f, 4.0f);
        bj5VarV.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.o(1.0f);
        bj5VarV.h(7.0f, 5.0f);
        bj5VarV.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarV.o(2.0f);
        bj5VarV.h(4.0f, 9.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.m(0.45f, 1.0f, 1.0f, 1.0f);
        hi0.u(bj5VarV, 1.0f, 2.0f, 4.0f, 13.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarV.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.g(1.0f);
        bj5VarV.o(2.0f);
        bj5VarV.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarV.g(2.0f);
        bj5VarV.o(1.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-1.0f);
        bj5VarV.g(2.0f);
        bj5VarV.o(1.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarV.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-1.0f);
        bj5VarV.g(2.0f);
        bj5VarV.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarV.o(-2.0f);
        bj5VarV.g(1.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarV.g(-1.0f);
        bj5VarV.o(-2.0f);
        bj5VarV.g(1.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        hi0.y(bj5VarV, 16.0f, 17.0f, 8.0f, 17.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.h(7.0f, 8.0f);
        bj5VarV.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.g(8.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.o(8.0f);
        bj5VarV.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final List e(ko7 ko7Var) {
        String str = ko7Var.e;
        if (str == null) {
            return kr2.U;
        }
        ArrayList arrayList = new ArrayList();
        int i = -1;
        while (i < str.length()) {
            int i2 = i + 1;
            int iD = r27.D(str, '/', i2, 4);
            if (iD == -1) {
                iD = str.length();
            }
            String strSubstring = str.substring(i2, iD);
            if (strSubstring.length() > 0) {
                arrayList.add(strSubstring);
            }
            i = iD;
        }
        return arrayList;
    }

    public static final String f(String str, byte[] bArr) {
        int length = str.length();
        int i = 0;
        int iMax = Math.max(0, length - 2);
        int i2 = 0;
        while (true) {
            if (i >= iMax) {
                if (i == i2) {
                    return str;
                }
                if (i >= length) {
                    return y27.l(bArr, i2, 5);
                }
            } else if (str.charAt(i) == '%') {
                int i3 = i + 3;
                try {
                    String strSubstring = str.substring(i + 1, i3);
                    n58.b(16);
                    bArr[i2] = (byte) Integer.parseInt(strSubstring, 16);
                    i2++;
                    i = i3;
                } catch (NumberFormatException unused) {
                    bArr[i2] = (byte) str.charAt(i);
                    i2++;
                    i++;
                }
            }
            bArr[i2] = (byte) str.charAt(i);
            i2++;
            i++;
        }
    }

    public static ko7 g(String str) {
        String strSubstring;
        String strSubstring2;
        String str2 = aj5.V;
        String strR = !oz3.d(str2, "/") ? y27.r(str, str2, "/") : str;
        int i = 0;
        boolean z = true;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        while (i < strR.length()) {
            char cCharAt = strR.charAt(i);
            if (cCharAt != '#') {
                if (cCharAt != '/') {
                    if (cCharAt != ':') {
                        if (cCharAt == '?' && i4 == -1 && i2 == -1) {
                            i4 = i + 1;
                        }
                    } else if (z && i4 == -1 && i2 == -1) {
                        int i7 = i + 2;
                        if (i7 < str.length() && str.charAt(i + 1) == '/' && str.charAt(i7) == '/' && i3 == -1) {
                            i5 = i + 3;
                            z = false;
                            i6 = i;
                            i = i7;
                        } else if (strR.equals(str)) {
                            i3 = i + 1;
                            i6 = i;
                            i = i3;
                            i5 = i;
                        }
                    }
                } else if (i3 == -1 && i4 == -1 && i2 == -1) {
                    i3 = i5 == -1 ? 0 : i;
                    z = false;
                }
            } else if (i2 == -1) {
                i2 = i + 1;
            }
            i++;
        }
        int iMin = Math.min(i2 == -1 ? Integer.MAX_VALUE : i2 - 1, strR.length());
        int iMin2 = Math.min(i4 == -1 ? Integer.MAX_VALUE : i4 - 1, iMin);
        if (i5 != -1) {
            strSubstring2 = strR.substring(0, i6);
            strSubstring = strR.substring(i5, Math.min(i3 != -1 ? i3 : Integer.MAX_VALUE, iMin2));
        } else {
            strSubstring = null;
            strSubstring2 = null;
        }
        String strSubstring3 = i3 != -1 ? strR.substring(i3, iMin2) : null;
        String strSubstring4 = i4 != -1 ? strR.substring(i4, iMin) : null;
        String strSubstring5 = i2 != -1 ? strR.substring(i2, strR.length()) : null;
        byte[] bArr = new byte[Math.max(0, Math.max(strSubstring2 != null ? strSubstring2.length() : 0, Math.max(strSubstring != null ? strSubstring.length() : 0, Math.max(strSubstring3 != null ? strSubstring3.length() : 0, Math.max(strSubstring4 != null ? strSubstring4.length() : 0, strSubstring5 != null ? strSubstring5.length() : 0)))) - 2)];
        String strF = strSubstring2 != null ? f(strSubstring2, bArr) : null;
        String strF2 = strSubstring != null ? f(strSubstring, bArr) : null;
        String strF3 = strSubstring3 != null ? f(strSubstring3, bArr) : null;
        if (strSubstring4 != null) {
            f(strSubstring4, bArr);
        }
        if (strSubstring5 != null) {
            f(strSubstring5, bArr);
        }
        return new ko7(strR, str2, strF, strF2, strF3);
    }
}
