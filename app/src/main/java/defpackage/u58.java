package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u58 {
    public static kt3 a;
    public static kt3 b;

    public static lu4 a(lu4 lu4Var, nx4 nx4Var, ru3 ru3Var, boolean z, y76 y76Var, x83 x83Var, int i) {
        lu4 lu4VarC;
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            y76Var = null;
        }
        y76 y76Var2 = y76Var;
        if (ru3Var instanceof ru3) {
            lu4VarC = new xb1(nx4Var, ru3Var, false, z2, null, y76Var2, x83Var);
        } else if (ru3Var == null) {
            lu4VarC = new xb1(nx4Var, null, false, z2, null, y76Var2, x83Var);
        } else {
            iu4 iu4Var = iu4.b;
            lu4VarC = nx4Var != null ? nu3.a(iu4Var, nx4Var, ru3Var).c(new xb1(nx4Var, null, false, z2, null, y76Var2, x83Var)) : x29.a(iu4Var, new yb1(ru3Var, z2, y76Var2, x83Var));
        }
        return lu4Var.c(lu4VarC);
    }

    public static lu4 b(lu4 lu4Var, boolean z, String str, y76 y76Var, x83 x83Var, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        return lu4Var.c(new xb1(null, null, true, z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : y76Var, x83Var));
    }

    public static lu4 c(lu4 lu4Var, nx4 nx4Var, v76 v76Var, x83 x83Var, x83 x83Var2, int i) {
        lu4 lu4VarC;
        if ((i & 64) != 0) {
            x83Var = null;
        }
        x83 x83Var3 = x83Var;
        if (v76Var != null) {
            lu4VarC = new nh1(nx4Var, v76Var, false, x83Var2, x83Var3);
        } else if (v76Var == null) {
            lu4VarC = new nh1(nx4Var, null, false, x83Var2, x83Var3);
        } else {
            iu4 iu4Var = iu4.b;
            lu4VarC = nx4Var != null ? nu3.a(iu4Var, nx4Var, v76Var).c(new nh1(nx4Var, null, false, x83Var2, x83Var3)) : x29.a(iu4Var, new zb1(v76Var, x83Var2, x83Var3));
        }
        return lu4Var.c(lu4VarC);
    }

    public static lu4 d(lu4 lu4Var, x83 x83Var, x83 x83Var2, int i) {
        if ((i & 16) != 0) {
            x83Var = null;
        }
        return lu4Var.c(new nh1(null, null, true, x83Var2, x83Var));
    }

    public static final kt3 e() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Check", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(9.0f, 16.17f));
        arrayList.add(new kj5(4.83f, 12.0f));
        arrayList.add(new sj5(-1.42f, 1.41f));
        arrayList.add(new kj5(9.0f, 19.0f));
        arrayList.add(new kj5(21.0f, 7.0f));
        arrayList.add(new sj5(-1.41f, -1.41f));
        arrayList.add(new kj5(9.0f, 16.17f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 f() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Upload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarV = j33.v(10.0f, 16.0f, 4.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarV.o(-5.0f);
        bj5VarV.g(1.59f);
        bj5VarV.e(0.89f, 0.0f, 1.34f, -1.08f, 0.71f, -1.71f);
        bj5VarV.h(12.71f, 3.7f);
        bj5VarV.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarV.h(6.71f, 8.29f);
        bj5VarV.e(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        bj5VarV.h(9.0f, 10.0f);
        bj5VarV.o(5.0f);
        bj5VarV.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        hi0.t(bj5VarV, 6.0f, 18.0f, 12.0f);
        bj5VarV.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarV.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarV.h(6.0f, 20.0f);
        bj5VarV.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarV.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarV.c();
        jt3.a(jt3Var, bj5VarV.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final boolean g(KeyEvent keyEvent) {
        long jC = e7a.c(keyEvent);
        int i = v34.O;
        return v34.a(jC, v34.h) || v34.a(jC, v34.r) || v34.a(jC, v34.E) || v34.a(jC, v34.q);
    }

    public static yn4 h(sv4 sv4Var, y86 y86Var) {
        List listK;
        y86Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List list = y86Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ny2 ny2Var = (ny2) list.get(i);
            List list2 = ny2Var.a;
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if ((ny2Var instanceof ky2) && i2 == list2.size() / 2) {
                    arrayList2.add(new ch5(ny2Var, Integer.valueOf(arrayList.size())));
                }
                arrayList.add(list2.get(i2));
            }
        }
        Float fValueOf = Float.valueOf(0.0f);
        int iR = ye1.r(arrayList, 9);
        if (iR == 0) {
            listK = qz8.k(fValueOf);
        } else {
            ArrayList arrayList3 = new ArrayList(iR + 1);
            arrayList3.add(fValueOf);
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj = arrayList.get(i3);
                i3++;
                ms1 ms1Var = (ms1) obj;
                float fFloatValue = fValueOf.floatValue();
                ms1Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (sv4.g(ms1Var, Float.POSITIVE_INFINITY) & 4294967295L));
                if (fIntBitsToFloat < 0.0f) {
                    ev2.o("Measured cubic is expected to be greater or equal to zero");
                    return null;
                }
                fValueOf = Float.valueOf(fFloatValue + fIntBitsToFloat);
                arrayList3.add(fValueOf);
            }
            listK = arrayList3;
        }
        float fFloatValue2 = ((Number) df1.P(listK)).floatValue();
        ix4 ix4Var = new ix4(listK.size());
        int size4 = listK.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ix4Var.a(((Number) listK.get(i4)).floatValue() / fFloatValue2);
        }
        pd4 pd4VarG = qz8.g();
        int size5 = arrayList2.size();
        for (int i5 = 0; i5 < size5; i5++) {
            int iIntValue = ((Number) ((ch5) arrayList2.get(i5)).V).intValue();
            pd4VarG.add(new qw5(qq7.c((ix4Var.b(iIntValue + 1) + ix4Var.b(iIntValue)) / 2.0f), (ny2) ((ch5) arrayList2.get(i5)).U));
        }
        return new yn4(sv4Var, qz8.f(pd4VarG), arrayList, ix4Var);
    }
}
