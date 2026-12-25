package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rn3 {
    static {
        ic0 ic0Var = ic0.X;
        cn2.u("\"\\");
        cn2.u("\t ,=");
    }

    public static final boolean a(w56 w56Var) {
        if (oz3.d(w56Var.U.b, "HEAD")) {
            return false;
        }
        int i = w56Var.X;
        if (((i < 100 || i >= 200) && i != 204 && i != 304) || n18.e(w56Var) != -1) {
            return true;
        }
        String strB = w56Var.Z.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        return "chunked".equalsIgnoreCase(strB);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:18:0x0071  */
    public static final void b(fa6 fa6Var, op3 op3Var, gj3 gj3Var) {
        List listUnmodifiableList;
        up1 up1Var;
        up1 up1Var2;
        String strSubstring;
        fa6Var.getClass();
        op3Var.getClass();
        gj3Var.getClass();
        if (fa6Var == fa6.W) {
            return;
        }
        Pattern pattern = up1.k;
        List listI = gj3Var.i("Set-Cookie");
        int size = listI.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            String str = (String) listI.get(i);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c = ';';
            int iE = l18.e(str, ';', 0, 0, 6);
            char c2 = '=';
            int iE2 = l18.e(str, '=', 0, iE, 2);
            if (iE2 == iE) {
                up1Var = null;
            } else {
                int iH = l18.h(0, iE2, str);
                String strSubstring2 = str.substring(iH, l18.i(iH, iE2, str));
                if (strSubstring2.length() != 0 && l18.g(strSubstring2) == -1) {
                    int iH2 = l18.h(iE2 + 1, iE, str);
                    String strSubstring3 = str.substring(iH2, l18.i(iH2, iE, str));
                    if (l18.g(strSubstring3) == -1) {
                        int i2 = iE + 1;
                        int length = str.length();
                        long j = 253402300799999L;
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        long jC = 253402300799999L;
                        String str2 = null;
                        String strSubstring4 = null;
                        long j2 = -1;
                        boolean z4 = true;
                        String str3 = null;
                        while (true) {
                            if (i2 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    if (j3 >= jCurrentTimeMillis && j3 <= 253402300799999L) {
                                        j = j3;
                                    }
                                } else {
                                    j = jC;
                                }
                                String str4 = op3Var.d;
                                if (str2 != null) {
                                    if (!oz3.d(str4, str2) && (!y27.m(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || j18.a.c(str4))) {
                                        up1Var2 = null;
                                    }
                                    up1Var = up1Var2;
                                    break;
                                }
                                str2 = str4;
                                if (str4.length() == str2.length() || ay5.d.a(str2) != null) {
                                    if (strSubstring4 == null || !y27.t(strSubstring4, "/", false)) {
                                        String strB = op3Var.b();
                                        int iJ = r27.J(strB, '/', 0, 6);
                                        strSubstring4 = iJ != 0 ? strB.substring(0, iJ) : "/";
                                    }
                                    up1Var2 = new up1(strSubstring2, strSubstring3, j, str2, strSubstring4, z, z2, z3, z4, str3);
                                } else {
                                    up1Var2 = null;
                                }
                                up1Var = up1Var2;
                                break;
                            }
                            int iD = l18.d(str, c, i2, length);
                            int iD2 = l18.d(str, c2, i2, iD);
                            int iH3 = l18.h(i2, iD2, str);
                            String strSubstring5 = str.substring(iH3, l18.i(iH3, iD2, str));
                            if (iD2 < iD) {
                                int iH4 = l18.h(iD2 + 1, iD, str);
                                strSubstring = str.substring(iH4, l18.i(iH4, iD, str));
                            } else {
                                strSubstring = "";
                            }
                            if (strSubstring5.equalsIgnoreCase("expires")) {
                                try {
                                    jC = r59.c(strSubstring, strSubstring.length());
                                    z3 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                try {
                                    j2 = Long.parseLong(strSubstring);
                                    if (j2 <= 0) {
                                        j2 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    patternCompile.getClass();
                                    if (!patternCompile.matcher(strSubstring).matches()) {
                                        throw e;
                                    }
                                    j2 = y27.t(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z3 = true;
                            } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                if (y27.m(strSubstring, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strB2 = j18.b(r27.O(".", strSubstring));
                                if (strB2 == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strB2;
                                z4 = false;
                            } else if (strSubstring5.equalsIgnoreCase("path")) {
                                strSubstring4 = strSubstring;
                            } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                z = true;
                            } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                z2 = true;
                            } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                                str3 = strSubstring;
                            }
                            i2 = iD + 1;
                            c = ';';
                            c2 = '=';
                        }
                    } else {
                        up1Var = null;
                    }
                } else {
                    up1Var = null;
                }
            }
            if (up1Var != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(up1Var);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null) {
            listUnmodifiableList = kr2.U;
        }
        listUnmodifiableList.isEmpty();
    }
}
