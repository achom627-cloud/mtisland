package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k39 {
    public static final ij1 a = new ij1(-569997502, false, new uj1(14));
    public static final ij1 b = new ij1(-961726491, false, new yj1(11));
    public static kt3 c;

    public static String a(Class cls) {
        LinkedHashMap linkedHashMap = t15.b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            r15 r15Var = (r15) cls.getAnnotation(r15.class);
            strValue = r15Var != null ? r15Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                ev2.g("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.WbIncandescent", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(4.25f, 19.79f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.i(0.39f, -0.39f);
        bj5VarI.e(0.39f, -0.39f, 0.38f, -1.02f, 0.0f, -1.4f);
        bj5VarI.i(-0.01f, -0.01f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.i(-0.39f, 0.39f);
        bj5VarI.e(-0.38f, 0.4f, -0.38f, 1.02f, 0.01f, 1.41f);
        hi0.y(bj5VarI, 11.99f, 23.0f, 12.0f, 23.0f);
        bj5VarI.e(0.55f, 0.0f, 0.99f, -0.44f, 0.99f, -0.99f);
        bj5VarI.o(-0.96f);
        bj5VarI.e(0.0f, -0.55f, -0.44f, -0.99f, -0.99f, -0.99f);
        bj5VarI.g(-0.01f);
        bj5VarI.e(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.99f);
        bj5VarI.o(0.96f);
        bj5VarI.e(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        hi0.y(bj5VarI, 3.01f, 11.05f, 1.99f, 11.05f);
        bj5VarI.e(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.99f);
        bj5VarI.o(0.01f);
        bj5VarI.e(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        bj5VarI.h(3.0f, 13.04f);
        bj5VarI.e(0.55f, 0.0f, 0.99f, -0.44f, 0.99f, -0.99f);
        bj5VarI.o(-0.01f);
        bj5VarI.e(0.01f, -0.55f, -0.43f, -0.99f, -0.98f, -0.99f);
        hi0.y(bj5VarI, 15.0f, 6.86f, 15.0f, 3.05f);
        bj5VarI.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarI.g(-4.0f);
        bj5VarI.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarI.o(3.81f);
        bj5VarI.e(-2.04f, 1.18f, -3.32f, 3.52f, -2.93f, 6.13f);
        bj5VarI.e(0.4f, 2.61f, 2.56f, 4.7f, 5.18f, 5.02f);
        bj5VarI.e(3.64f, 0.44f, 6.75f, -2.4f, 6.75f, -5.95f);
        bj5VarI.e(0.0f, -2.23f, -1.21f, -4.16f, -3.0f, -5.2f);
        kq5.u(bj5VarI, 20.0f, 12.04f, 0.01f);
        bj5VarI.e(0.0f, 0.55f, 0.44f, 0.99f, 0.99f, 0.99f);
        bj5VarI.h(22.0f, 13.04f);
        bj5VarI.e(0.55f, 0.0f, 0.99f, -0.44f, 0.99f, -0.99f);
        bj5VarI.o(-0.01f);
        bj5VarI.e(0.0f, -0.55f, -0.44f, -0.99f, -0.99f, -0.99f);
        bj5VarI.g(-1.01f);
        bj5VarI.e(-0.55f, 0.0f, -0.99f, 0.44f, -0.99f, 0.99f);
        kq5.C(bj5VarI, 17.94f, 19.41f, 0.39f, 0.39f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.i(-0.39f, -0.39f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.38f, -1.4f, 0.0f);
        bj5VarI.e(-0.4f, 0.4f, -0.4f, 1.02f, -0.01f, 1.41f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
