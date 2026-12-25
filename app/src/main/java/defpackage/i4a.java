package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i4a {
    public static kt3 a;
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.AttachFile", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(16.5f, 6.0f, 11.5f);
        bj5VarI.e(0.0f, 2.21f, -1.79f, 4.0f, -4.0f, 4.0f);
        bj5VarI.m(-4.0f, -1.79f, -4.0f, -4.0f);
        bj5VarI.n(5.0f);
        bj5VarI.e(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        bj5VarI.m(2.5f, 1.12f, 2.5f, 2.5f);
        bj5VarI.o(10.5f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.n(6.0f);
        bj5VarI.f(10.0f);
        bj5VarI.o(9.5f);
        bj5VarI.e(0.0f, 1.38f, 1.12f, 2.5f, 2.5f, 2.5f);
        bj5VarI.m(2.5f, -1.12f, 2.5f, -2.5f);
        bj5VarI.n(5.0f);
        bj5VarI.e(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.l(7.0f, 2.79f, 7.0f, 5.0f);
        bj5VarI.o(12.5f);
        bj5VarI.e(0.0f, 3.04f, 2.46f, 5.5f, 5.5f, 5.5f);
        bj5VarI.m(5.5f, -2.46f, 5.5f, -5.5f);
        bj5VarI.n(6.0f);
        bj5VarI.g(-1.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SkipPrevious", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(7.0f, 6.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.o(10.0f);
        bj5VarI.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.h(6.0f, 7.0f);
        bj5VarI.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        kq5.C(bj5VarI, 10.66f, 12.82f, 5.77f, 4.07f);
        bj5VarI.e(0.66f, 0.47f, 1.58f, -0.01f, 1.58f, -0.82f);
        bj5VarI.h(18.01f, 7.93f);
        bj5VarI.e(0.0f, -0.81f, -0.91f, -1.28f, -1.58f, -0.82f);
        bj5VarI.i(-5.77f, 4.07f);
        bj5VarI.e(-0.57f, 0.4f, -0.57f, 1.24f, 0.0f, 1.64f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final List c(String str) {
        int i;
        ch5 ch5Var;
        ch5 ch5Var2;
        kr2 kr2Var = kr2.U;
        if (str == null) {
            return kr2Var;
        }
        tj2 tj2Var = new tj2(18);
        ya4 ya4Var = ya4.V;
        m74 m74VarD = u8a.d(ya4Var, tj2Var);
        for (int i2 = 0; i2 <= str.length() - 1; i2 = i) {
            m74 m74VarD2 = u8a.d(ya4Var, new tj2(19));
            Integer numValueOf = null;
            i = i2;
            while (true) {
                if (i > str.length() - 1) {
                    ((ArrayList) m74VarD.getValue()).add(new cj3(r27.Z(str.substring(i2, numValueOf != null ? numValueOf.intValue() : i)).toString(), m74VarD2.e() ? (List) m74VarD2.getValue() : kr2Var));
                    break;
                }
                char cCharAt = str.charAt(i);
                if (cCharAt == ',') {
                    ((ArrayList) m74VarD.getValue()).add(new cj3(r27.Z(str.substring(i2, numValueOf != null ? numValueOf.intValue() : i)).toString(), m74VarD2.e() ? (List) m74VarD2.getValue() : kr2Var));
                    i++;
                    break;
                }
                if (cCharAt == ';') {
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i);
                    }
                    int i3 = i + 1;
                    int i4 = i3;
                    while (true) {
                        if (i4 <= r27.A(str)) {
                            char cCharAt2 = str.charAt(i4);
                            if (cCharAt2 == ',' || cCharAt2 == ';') {
                                d(m74VarD2, str, i3, i4, "");
                            } else {
                                if (cCharAt2 == '=') {
                                    int i5 = i4 + 1;
                                    if (str.length() == i5) {
                                        ch5Var2 = new ch5(Integer.valueOf(i5), "");
                                    } else {
                                        char c = '\"';
                                        if (str.charAt(i5) != '\"') {
                                            int i6 = i5;
                                            while (true) {
                                                if (i6 > str.length() - 1) {
                                                    ch5Var = new ch5(Integer.valueOf(i6), r27.Z(str.substring(i5, i6)).toString());
                                                    break;
                                                }
                                                char cCharAt3 = str.charAt(i6);
                                                if (cCharAt3 == ',' || cCharAt3 == ';') {
                                                    ch5Var = new ch5(Integer.valueOf(i6), r27.Z(str.substring(i5, i6)).toString());
                                                    break;
                                                }
                                                i6++;
                                            }
                                        } else {
                                            int i7 = i4 + 2;
                                            StringBuilder sb = new StringBuilder();
                                            while (true) {
                                                if (i7 > str.length() - 1) {
                                                    ch5Var = new ch5(Integer.valueOf(i7), str.substring(i5, i7));
                                                    break;
                                                }
                                                char cCharAt4 = str.charAt(i7);
                                                if (cCharAt4 == c) {
                                                    int i8 = i7 + 1;
                                                    int i9 = i8;
                                                    while (i9 < str.length() && str.charAt(i9) == ' ') {
                                                        i9++;
                                                    }
                                                    if (i9 == str.length() || str.charAt(i9) == ';' || str.charAt(i9) == ',') {
                                                        ch5Var = new ch5(Integer.valueOf(i8), sb.toString());
                                                        break;
                                                    }
                                                }
                                                if (cCharAt4 != '\\' || i7 >= str.length() - 1) {
                                                    sb.append(cCharAt4);
                                                    i7++;
                                                } else {
                                                    sb.append(str.charAt(i7 + 1));
                                                    i7 += 2;
                                                }
                                                c = '\"';
                                            }
                                        }
                                        ch5Var2 = ch5Var;
                                    }
                                    int iIntValue = ((Number) ch5Var2.U).intValue();
                                    d(m74VarD2, str, i3, i4, (String) ch5Var2.V);
                                    i = iIntValue;
                                    break;
                                }
                                i4++;
                            }
                        } else {
                            d(m74VarD2, str, i3, i4, "");
                        }
                        i = i4;
                        break;
                    }
                }
                i++;
            }
        }
        return m74VarD.e() ? (List) m74VarD.getValue() : kr2Var;
    }

    public static final void d(m74 m74Var, String str, int i, int i2, String str2) {
        String string = r27.Z(str.substring(i, i2)).toString();
        if (string.length() == 0) {
            return;
        }
        ((ArrayList) m74Var.getValue()).add(new dj3(string, str2));
    }
}
