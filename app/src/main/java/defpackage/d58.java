package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d58 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static kt3 e;

    public static o90 a(int i, f90 f90Var, z83 z83Var, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        int i3 = i2 & 2;
        f90 f90Var2 = f90.U;
        if (i3 != 0) {
            f90Var = f90Var2;
        }
        if ((i2 & 4) != 0) {
            z83Var = null;
        }
        if (i == -2) {
            if (f90Var != f90Var2) {
                return new em1(1, f90Var, z83Var);
            }
            q81.g.getClass();
            return new o90(p81.b, z83Var);
        }
        if (i == -1) {
            if (f90Var == f90Var2) {
                return new em1(1, f90.V, z83Var);
            }
            ev2.o("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i == 0) {
            return f90Var == f90Var2 ? new o90(0, z83Var) : new em1(1, f90Var, z83Var);
        }
        if (i != Integer.MAX_VALUE) {
            return f90Var == f90Var2 ? new o90(i, z83Var) : new em1(i, f90Var, z83Var);
        }
        return new o90(Integer.MAX_VALUE, z83Var);
    }

    public static final void b(StringBuilder sb, String str, ci5 ci5Var, boolean z) {
        List listK;
        str.getClass();
        ci5Var.getClass();
        if (!r27.G(str) && !y27.t(str, "/", false)) {
            sb.append('/');
        }
        sb.append((CharSequence) str);
        if (!ci5Var.isEmpty() || z) {
            sb.append("?");
        }
        Set setA = ci5Var.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = setA.iterator();
        while (true) {
            int i = 10;
            if (!it.hasNext()) {
                df1.N(arrayList, sb, "&", new wa7(i), 60);
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listK = qz8.k(new ch5(str2, null));
            } else {
                ArrayList arrayList2 = new ArrayList(ye1.r(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new ch5(str2, (String) it2.next()));
                }
                listK = arrayList2;
            }
            df1.w(arrayList, listK);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Map", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(20.5f, 3.0f, -0.16f, 0.03f);
        bj5VarW.h(15.0f, 5.1f);
        bj5VarW.h(9.0f, 3.0f);
        bj5VarW.h(3.36f, 4.9f);
        bj5VarW.e(-0.21f, 0.07f, -0.36f, 0.25f, -0.36f, 0.48f);
        bj5VarW.h(3.0f, 20.5f);
        bj5VarW.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        bj5VarW.i(0.16f, -0.03f);
        bj5VarW.h(9.0f, 18.9f);
        bj5VarW.i(6.0f, 2.1f);
        bj5VarW.i(5.64f, -1.9f);
        bj5VarW.e(0.21f, -0.07f, 0.36f, -0.25f, 0.36f, -0.48f);
        bj5VarW.h(21.0f, 3.5f);
        bj5VarW.e(0.0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f);
        kq5.C(bj5VarW, 10.0f, 5.47f, 4.0f, 1.4f);
        bj5VarW.o(11.66f);
        j33.x(bj5VarW, -4.0f, -1.4f, 10.0f, 5.47f);
        bj5VarW.j(5.0f, 6.46f);
        bj5VarW.i(3.0f, -1.01f);
        bj5VarW.o(11.7f);
        j33.x(bj5VarW, -3.0f, 1.16f, 5.0f, 6.46f);
        bj5VarW.j(19.0f, 17.54f);
        bj5VarW.i(-3.0f, 1.01f);
        bj5VarW.h(16.0f, 6.86f);
        bj5VarW.i(3.0f, -1.16f);
        bj5VarW.o(11.84f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }

    public static int d(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return ng1.b(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static float e(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final void f(al7 al7Var, al7 al7Var2) {
        al7Var.getClass();
        al7Var2.getClass();
        al7Var.d = al7Var2.d;
        String str = al7Var2.a;
        str.getClass();
        al7Var.a = str;
        al7Var.f(al7Var2.c);
        al7Var.e(al7Var2.h);
        al7Var.e = al7Var2.e;
        al7Var.f = al7Var2.f;
        ij3 ij3Var = new ij3(1);
        q6a.a(ij3Var, al7Var2.i);
        al7Var.i = ij3Var;
        al7Var.j = new kl0((ci5) ij3Var);
        String str2 = al7Var2.g;
        str2.getClass();
        al7Var.g = str2;
        al7Var.b = al7Var2.b;
    }

    public static float g() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }
}
