package defpackage;

import java.text.Normalizer;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uo8 {
    public static final ij1 a = new ij1(-1313721414, false, new sj1(24));
    public static kt3 b;
    public static kt3 c;

    public static final boolean a(String str, List list) {
        list.getClass();
        String strD = d(str);
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (r27.w(strD, d((String) it.next()), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.MobileFriendly", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarJ = j33.j(19.0f, 1.0f, 9.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(3.0f);
        bj5VarJ.g(2.0f);
        bj5VarJ.n(4.0f);
        bj5VarJ.g(10.0f);
        bj5VarJ.o(16.0f);
        bj5VarJ.f(9.0f);
        bj5VarJ.o(-2.0f);
        bj5VarJ.f(7.0f);
        bj5VarJ.o(3.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(10.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.n(3.0f);
        bj5VarJ.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.C(bj5VarJ, 7.01f, 13.47f, -2.55f, -2.55f);
        bj5VarJ.i(-1.27f, 1.27f);
        bj5VarJ.h(7.0f, 16.0f);
        bj5VarJ.i(7.19f, -7.19f);
        j33.t(bj5VarJ, -1.27f, -1.27f, -5.91f, 5.93f);
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Verified", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(23.0f, 12.0f, -2.44f, -2.79f);
        bj5VarW.i(0.34f, -3.69f);
        bj5VarW.i(-3.61f, -0.82f);
        bj5VarW.h(15.4f, 1.5f);
        bj5VarW.h(12.0f, 2.96f);
        bj5VarW.h(8.6f, 1.5f);
        bj5VarW.h(6.71f, 4.69f);
        bj5VarW.h(3.1f, 5.5f);
        bj5VarW.h(3.44f, 9.2f);
        bj5VarW.h(1.0f, 12.0f);
        bj5VarW.i(2.44f, 2.79f);
        bj5VarW.i(-0.34f, 3.7f);
        bj5VarW.i(3.61f, 0.82f);
        bj5VarW.h(8.6f, 22.5f);
        bj5VarW.i(3.4f, -1.47f);
        bj5VarW.i(3.4f, 1.46f);
        bj5VarW.i(1.89f, -3.19f);
        bj5VarW.i(3.61f, -0.82f);
        j33.x(bj5VarW, -0.34f, -3.69f, 23.0f, 12.0f);
        bj5VarW.j(9.38f, 16.01f);
        bj5VarW.h(7.0f, 13.61f);
        bj5VarW.e(-0.39f, -0.39f, -0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarW.i(0.07f, -0.07f);
        bj5VarW.e(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0.0f);
        bj5VarW.i(1.61f, 1.62f);
        bj5VarW.i(5.15f, -5.16f);
        bj5VarW.e(0.39f, -0.39f, 1.03f, -0.39f, 1.42f, 0.0f);
        bj5VarW.i(0.07f, 0.07f);
        bj5VarW.e(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW.i(-5.92f, 5.94f);
        bj5VarW.d(10.41f, 16.4f, 9.78f, 16.4f, 9.38f, 16.01f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final String d(String str) {
        str.getClass();
        String string = r27.Z(str).toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        for (int i = 0; i < lowerCase.length(); i++) {
            char cCharAt = lowerCase.charAt(i);
            if ('a' <= cCharAt && cCharAt < '{') {
                String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFKD);
                strNormalize.getClass();
                Pattern patternCompile = Pattern.compile("\\p{Mn}+");
                patternCompile.getClass();
                String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll("");
                strReplaceAll.getClass();
                return strReplaceAll;
            }
        }
        return lowerCase;
    }
}
