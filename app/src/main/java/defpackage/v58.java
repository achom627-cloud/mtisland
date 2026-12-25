package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v58 {
    public static final g68 a;
    public static final g68 b;
    public static final g68 c;
    public static final g68 d;
    public static final g68 e;
    public static kt3 f;
    public static kt3 g;

    static {
        int i = 15;
        a = new g68(i);
        b = new g68(i);
        c = new g68(i);
        d = new g68(i);
        e = new g68(i);
    }

    public static qp4 a(String str) {
        str.getClass();
        hm4 hm4VarA = qp4.b.a(str, 0);
        if (hm4VarA == null) {
            ev2.o(uq1.i('\"', "No subtype found for: \"", str));
            return null;
        }
        String str2 = (String) ((fm4) hm4VarA.a()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = ((String) ((fm4) hm4VarA.a()).get(2)).toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        int i = hm4VarA.b().V;
        while (true) {
            int i2 = i + 1;
            if (i2 >= str.length()) {
                return new qp4(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            hm4 hm4VarA2 = qp4.c.a(str, i2);
            if (hm4VarA2 == null) {
                e83.n("Parameter is not formatted correctly: \"", str.substring(i2), "\" for: \"", str, 34);
                return null;
            }
            gm4 gm4Var = hm4VarA2.c;
            em4 em4VarC = gm4Var.c(1);
            String str3 = em4VarC != null ? em4VarC.a : null;
            if (str3 == null) {
                i = hm4VarA2.b().V;
            } else {
                em4 em4VarC2 = gm4Var.c(2);
                String strSubstring = em4VarC2 != null ? em4VarC2.a : null;
                if (strSubstring == null) {
                    em4 em4VarC3 = gm4Var.c(3);
                    em4VarC3.getClass();
                    strSubstring = em4VarC3.a;
                } else if (strSubstring.length() > 0 && n58.c(strSubstring.charAt(0), '\'', false) && strSubstring.length() > 0 && n58.c(strSubstring.charAt(strSubstring.length() - 1), '\'', false) && strSubstring.length() > 2) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                arrayList.add(str3);
                arrayList.add(strSubstring);
                i = hm4VarA2.b().V;
            }
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = f;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(9.0f, 16.17f, 5.53f, 12.7f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarK.i(4.18f, 4.18f);
        bj5VarK.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarK.h(20.29f, 7.71f);
        bj5VarK.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarK.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarK.h(9.0f, 16.17f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        f = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = g;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Upload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(9.0f, 16.0f);
        bj5Var.g(6.0f);
        bj5Var.o(-6.0f);
        bj5Var.g(4.0f);
        bj5Var.i(-7.0f, -7.0f);
        bj5Var.i(-7.0f, 7.0f);
        bj5Var.g(4.0f);
        bj5Var.o(6.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 5.83f);
        bj5Var.h(14.17f, 8.0f);
        kq5.B(bj5Var, 13.0f, 8.0f, 6.0f, -2.0f);
        bj5Var.h(11.0f, 8.0f);
        hi0.A(bj5Var, 9.83f, 8.0f, 12.0f, 5.83f);
        hi0.B(bj5Var, 5.0f, 18.0f, 14.0f, 2.0f);
        bj5Var.h(5.0f, 20.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        g = kt3VarB;
        return kt3VarB;
    }
}
