package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s7a {
    public static kt3 a;

    public static final void a(StringBuilder sb, Class cls) {
        while (cls.isArray()) {
            sb.append("[");
            cls = cls.getComponentType();
            cls.getClass();
        }
        if (cls.equals(Void.TYPE)) {
            sb.append("V");
            return;
        }
        if (cls.equals(Integer.TYPE)) {
            sb.append("I");
            return;
        }
        if (cls.equals(Long.TYPE)) {
            sb.append("J");
            return;
        }
        if (cls.equals(Short.TYPE)) {
            sb.append("S");
            return;
        }
        if (cls.equals(Byte.TYPE)) {
            sb.append("B");
            return;
        }
        if (cls.equals(Boolean.TYPE)) {
            sb.append("Z");
            return;
        }
        if (cls.equals(Character.TYPE)) {
            sb.append("C");
            return;
        }
        if (cls.equals(Float.TYPE)) {
            sb.append("F");
            return;
        }
        if (cls.equals(Double.TYPE)) {
            sb.append("D");
            return;
        }
        sb.append("L");
        String strReplace = cls.getName().replace('.', '/');
        strReplace.getClass();
        sb.append((CharSequence) strReplace);
        sb.append(";");
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Build", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(22.61f, 18.99f, -9.08f, -9.08f);
        bj5VarW.e(0.93f, -2.34f, 0.45f, -5.1f, -1.44f, -7.0f);
        bj5VarW.d(9.79f, 0.61f, 6.21f, 0.4f, 3.66f, 2.26f);
        bj5VarW.h(7.5f, 6.11f);
        bj5VarW.h(6.08f, 7.52f);
        bj5VarW.h(2.25f, 3.69f);
        bj5VarW.d(0.39f, 6.23f, 0.6f, 9.82f, 2.9f, 12.11f);
        bj5VarW.e(1.86f, 1.86f, 4.57f, 2.35f, 6.89f, 1.48f);
        bj5VarW.i(9.11f, 9.11f);
        bj5VarW.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarW.i(2.3f, -2.3f);
        bj5VarW.e(0.4f, -0.38f, 0.4f, -1.01f, 0.0f, -1.41f);
        kq5.C(bj5VarW, 19.61f, 20.59f, -9.46f, -9.46f);
        bj5VarW.e(-0.61f, 0.45f, -1.29f, 0.72f, -2.0f, 0.82f);
        bj5VarW.e(-1.36f, 0.2f, -2.79f, -0.21f, -3.83f, -1.25f);
        bj5VarW.d(3.37f, 9.76f, 2.93f, 8.5f, 3.0f, 7.26f);
        bj5VarW.i(3.09f, 3.09f);
        bj5VarW.i(4.24f, -4.24f);
        bj5VarW.i(-3.09f, -3.09f);
        bj5VarW.e(1.24f, -0.07f, 2.49f, 0.37f, 3.44f, 1.31f);
        bj5VarW.e(1.08f, 1.08f, 1.49f, 2.57f, 1.24f, 3.96f);
        bj5VarW.e(-0.12f, 0.71f, -0.42f, 1.37f, -0.88f, 1.96f);
        j33.t(bj5VarW, 9.45f, 9.45f, -0.88f, 0.89f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final ra4 c(int i, ra3 ra3Var, boolean z) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = z;
        i07 i07Var = jn4.a;
        return new ra4(new ef1(((hn4) ra3Var.j(i07Var)).a.a), null, new ef1(((hn4) ra3Var.j(i07Var)).a.h), null, null, new ch2(8.0f), null, z2, 186);
    }
}
