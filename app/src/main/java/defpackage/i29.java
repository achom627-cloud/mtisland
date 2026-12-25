package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i29 {
    public static final ij1 a = new ij1(-1068412630, false, new lj1(24));
    public static kt3 b;

    public static final int a(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.VolumeOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(4.34f, 2.93f, 2.93f, 4.34f);
        bj5VarK.h(7.29f, 8.7f);
        bj5VarK.h(7.0f, 9.0f);
        kq5.B(bj5VarK, 3.0f, 9.0f, 6.0f, 4.0f);
        bj5VarK.i(5.0f, 5.0f);
        bj5VarK.o(-6.59f);
        bj5VarK.i(4.18f, 4.18f);
        bj5VarK.e(-0.65f, 0.49f, -1.38f, 0.88f, -2.18f, 1.11f);
        bj5VarK.o(2.06f);
        bj5VarK.e(1.34f, -0.3f, 2.57f, -0.92f, 3.61f, -1.75f);
        bj5VarK.i(2.05f, 2.05f);
        j33.x(bj5VarK, 1.41f, -1.41f, 4.34f, 2.93f);
        bj5VarK.j(10.0f, 15.17f);
        bj5VarK.h(7.83f, 13.0f);
        kq5.B(bj5VarK, 5.0f, 13.0f, -2.0f, 2.83f);
        bj5VarK.i(0.88f, -0.88f);
        j33.s(bj5VarK, 10.0f, 11.41f, 3.76f);
        bj5VarK.j(19.0f, 12.0f);
        bj5VarK.e(0.0f, 0.82f, -0.15f, 1.61f, -0.41f, 2.34f);
        bj5VarK.i(1.53f, 1.53f);
        bj5VarK.e(0.56f, -1.17f, 0.88f, -2.48f, 0.88f, -3.87f);
        bj5VarK.e(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        bj5VarK.o(2.06f);
        bj5VarK.e(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        kq5.C(bj5VarK, 12.0f, 4.0f, -1.88f, 1.88f);
        hi0.z(bj5VarK, 12.0f, 7.76f, 16.5f, 12.0f);
        bj5VarK.e(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        bj5VarK.o(1.79f);
        bj5VarK.i(2.48f, 2.48f);
        bj5VarK.e(0.01f, -0.08f, 0.02f, -0.16f, 0.02f, -0.24f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final ij1 c(int i, j93 j93Var, ra3 ra3Var) {
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = new ij1(i, true, j93Var);
            ra3Var.k0(objO);
        }
        ij1 ij1Var = (ij1) objO;
        if (!ij1Var.W.equals(j93Var)) {
            ij1Var.W = j93Var;
            if (ij1Var.V) {
                m16 m16Var = ij1Var.X;
                if (m16Var != null) {
                    il1 il1Var = m16Var.a;
                    if (il1Var != null) {
                        il1Var.s(m16Var, null);
                    }
                    ij1Var.X = null;
                }
                ArrayList arrayList = ij1Var.Y;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        m16 m16Var2 = (m16) arrayList.get(i2);
                        il1 il1Var2 = m16Var2.a;
                        if (il1Var2 != null) {
                            il1Var2.s(m16Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return ij1Var;
    }

    public static final q05 d(s15[] s15VarArr, ra3 ra3Var) {
        Context context = (Context) ra3Var.j(id.b);
        Object[] objArrCopyOf = Arrays.copyOf(s15VarArr, s15VarArr.length);
        int i = 0;
        e26 e26Var = new e26(4, new r05(i), new s05(context, i));
        boolean zH = ra3Var.h(context);
        Object objO = ra3Var.O();
        if (zH || objO == wk1.a) {
            objO = new v1(context, 6);
            ra3Var.k0(objO);
        }
        q05 q05Var = (q05) iw9.e(objArrCopyOf, e26Var, (x83) objO, ra3Var, 0, 4);
        int length = s15VarArr.length;
        while (i < length) {
            q05Var.b.s.a(s15VarArr[i]);
            i++;
        }
        return q05Var;
    }
}
