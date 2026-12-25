package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xa9 {
    public static final Object a = new Object();
    public static kt3 b;

    public static final kt3 a() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PersonPinCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.e(-4.2f, 0.0f, -8.0f, 3.22f, -8.0f, 8.2f);
        bj5VarI.e(0.0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.22f);
        bj5VarI.e(0.36f, 0.32f, 0.97f, 0.32f, 1.33f, 0.0f);
        bj5VarI.d(17.55f, 17.12f, 20.0f, 13.38f, 20.0f, 10.2f);
        bj5VarI.d(20.0f, 5.22f, 16.2f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(7.69f, 12.49f);
        bj5VarI.d(8.88f, 11.56f, 10.37f, 11.0f, 12.0f, 11.0f);
        bj5VarI.m(3.12f, 0.56f, 4.31f, 1.49f);
        bj5VarI.d(15.45f, 13.98f, 13.85f, 15.0f, 12.0f, 15.0f);
        bj5VarI.l(8.55f, 13.98f, 7.69f, 12.49f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 6.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.d(10.0f, 6.9f, 10.9f, 6.0f, 12.0f, 6.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static boolean b(String str) {
        String str2 = Build.MANUFACTURER;
        str2.getClass();
        if (str2.equalsIgnoreCase(str)) {
            return true;
        }
        String str3 = Build.BRAND;
        str3.getClass();
        return str3.equalsIgnoreCase(str);
    }

    public static boolean c() {
        if ("Spreadtrum".equalsIgnoreCase(Build.SOC_MANUFACTURER)) {
            return true;
        }
        String str = Build.HARDWARE;
        str.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        if (y27.t(lowerCase, "ums", false)) {
            return true;
        }
        if (b("Itel")) {
            String lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            if (y27.t(lowerCase2, "sp", false)) {
                return true;
            }
        }
        return false;
    }
}
