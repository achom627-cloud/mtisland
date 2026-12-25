package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t4a {
    public static kt3 a;

    public static final void a(dr3 dr3Var, q05 q05Var, ra3 ra3Var, int i) {
        dr3 dr3Var2;
        int i2;
        q05Var.getClass();
        ra3Var.c0(-1474873845);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 18;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    dr3Var2 = (dr3) fz8.c(m26.a(dr3.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                dr3Var2 = dr3Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(dr3Var2.f, ra3Var);
            oy4 oy4VarC2 = a5a.c(dr3Var2.g, ra3Var);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            xl4.b(dr3Var2.c, q05Var, ra3Var, i2 & 112);
            boolean zH = ra3Var.h(q05Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new u5(q05Var, 26);
                ra3Var.k0(objO);
            }
            gb9.a((x83) objO, 0.0f, false, i29.c(627528854, new vq3(oy4VarC2, dr3Var2, oy4VarC, dt7Var), ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
            dr3Var2 = dr3Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, dr3Var2, q05Var, i4);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.AutoFixHigh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarW = j33.w(20.45f, 6.0f, 0.49f, -1.06f);
        bj5VarW.h(22.0f, 4.45f);
        bj5VarW.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        bj5VarW.i(-1.06f, -0.49f);
        bj5VarW.h(20.45f, 2.0f);
        bj5VarW.e(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        bj5VarW.i(-0.49f, 1.06f);
        bj5VarW.h(18.0f, 3.55f);
        bj5VarW.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        bj5VarW.i(1.06f, 0.49f);
        bj5VarW.h(19.55f, 6.0f);
        bj5VarW.d(19.72f, 6.39f, 20.28f, 6.39f, 20.45f, 6.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarW2 = j33.w(8.95f, 6.0f, 0.49f, -1.06f);
        bj5VarW2.i(1.06f, -0.49f);
        bj5VarW2.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        bj5VarW2.h(9.44f, 3.06f);
        bj5VarW2.h(8.95f, 2.0f);
        bj5VarW2.d(8.78f, 1.61f, 8.22f, 1.61f, 8.05f, 2.0f);
        bj5VarW2.h(7.56f, 3.06f);
        bj5VarW2.h(6.5f, 3.55f);
        bj5VarW2.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        bj5VarW2.i(1.06f, 0.49f);
        bj5VarW2.h(8.05f, 6.0f);
        bj5VarW2.d(8.22f, 6.39f, 8.78f, 6.39f, 8.95f, 6.0f);
        bj5VarW2.c();
        jt3.a(jt3Var, bj5VarW2.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarW3 = j33.w(19.55f, 13.5f, -0.49f, 1.06f);
        bj5VarW3.h(18.0f, 15.05f);
        bj5VarW3.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        bj5VarW3.i(1.06f, 0.49f);
        bj5VarW3.i(0.49f, 1.06f);
        bj5VarW3.e(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        bj5VarW3.i(0.49f, -1.06f);
        bj5VarW3.h(22.0f, 15.95f);
        bj5VarW3.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        bj5VarW3.i(-1.06f, -0.49f);
        bj5VarW3.i(-0.49f, -1.06f);
        bj5VarW3.d(20.28f, 13.11f, 19.72f, 13.11f, 19.55f, 13.5f);
        bj5VarW3.c();
        jt3.a(jt3Var, bj5VarW3.a, 0, ex6Var3);
        ex6 ex6Var4 = new ex6(j);
        bj5 bj5VarW4 = j33.w(17.71f, 9.12f, -2.83f, -2.83f);
        bj5VarW4.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarW4.h(2.29f, 17.46f);
        bj5VarW4.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarW4.i(2.83f, 2.83f);
        bj5VarW4.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarW4.i(11.17f, -11.17f);
        bj5VarW4.d(18.1f, 10.15f, 18.1f, 9.51f, 17.71f, 9.12f);
        kq5.C(bj5VarW4, 14.21f, 11.21f, -1.41f, -1.41f);
        bj5VarW4.i(1.38f, -1.38f);
        j33.x(bj5VarW4, 1.41f, 1.41f, 14.21f, 11.21f);
        jt3.a(jt3Var, bj5VarW4.a, 0, ex6Var4);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static List c(mv6 mv6Var, int i, mv6 mv6Var2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iU = mv6Var.u(i);
        int i2 = i + iU;
        int iF = mv6Var.f(i);
        int iF2 = mv6Var.f(i2);
        int i3 = iF2 - iF;
        boolean z5 = i >= 0 && (mv6Var.b[(mv6Var.r(i) * 5) + 1] & 201326592) != 0;
        mv6Var2.w(iU);
        mv6Var2.x(i3, mv6Var2.t);
        if (mv6Var.g < i2) {
            mv6Var.B(i2);
        }
        if (mv6Var.k < iF2) {
            mv6Var.C(iF2, i2);
        }
        int[] iArr = mv6Var2.b;
        int i4 = mv6Var2.t;
        int i5 = i4 * 5;
        bt.j(i5, i * 5, i2 * 5, mv6Var.b, iArr);
        Object[] objArr = mv6Var2.c;
        int i6 = mv6Var2.i;
        System.arraycopy(mv6Var.c, iF, objArr, i6, i3);
        int i7 = mv6Var2.v;
        iArr[i5 + 2] = i7;
        int i8 = i4 - i;
        int i9 = i4 + iU;
        int iG = i6 - mv6Var2.g(iArr, i4);
        int i10 = mv6Var2.m;
        int i11 = mv6Var2.l;
        int length = objArr.length;
        boolean z6 = z5;
        int i12 = i10;
        int i13 = i4;
        while (i13 < i9) {
            if (i13 != i4) {
                int i14 = (i13 * 5) + 2;
                iArr[i14] = iArr[i14] + i8;
            }
            int[] iArr2 = iArr;
            iArr2[(i13 * 5) + 4] = mv6.i(mv6Var2.g(iArr, i13) + iG, i12 < i13 ? 0 : mv6Var2.k, i11, length);
            if (i13 == i12) {
                i12++;
            }
            i13++;
            i4 = i4;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        mv6Var2.m = i12;
        int iA = lv6.a(mv6Var.d, i, mv6Var.p());
        int iA2 = lv6.a(mv6Var.d, i2, mv6Var.p());
        if (iA < iA2) {
            ArrayList arrayList = mv6Var.d;
            ArrayList arrayList2 = new ArrayList(iA2 - iA);
            for (int i15 = iA; i15 < iA2; i15++) {
                ma3 ma3Var = (ma3) arrayList.get(i15);
                ma3Var.a += i8;
                arrayList2.add(ma3Var);
            }
            mv6Var2.d.addAll(lv6.a(mv6Var2.d, mv6Var2.t, mv6Var2.p()), arrayList2);
            arrayList.subList(iA, iA2).clear();
            list = arrayList2;
        } else {
            list = kr2.U;
        }
        if (!list.isEmpty()) {
            HashMap map = mv6Var.e;
            HashMap map2 = mv6Var2.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i16 = 0; i16 < size; i16++) {
                }
            }
        }
        int i17 = mv6Var2.v;
        mv6Var2.O(i7);
        int iE = mv6Var.E(mv6Var.b, i);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iE >= 0;
            if (z7) {
                mv6Var.P();
                mv6Var.a(iE - mv6Var.t);
                mv6Var.P();
            }
            mv6Var.a(i - mv6Var.t);
            boolean zH = mv6Var.H();
            if (z7) {
                mv6Var.M();
                mv6Var.j();
                mv6Var.M();
                mv6Var.j();
            }
            z4 = zH;
        } else {
            boolean zI = mv6Var.I(i, iU);
            mv6Var.J(iF, i3, i - 1);
            z4 = zI;
        }
        if (z4) {
            al1.a("Unexpectedly removed anchors");
        }
        int i18 = mv6Var2.o;
        int i19 = iArr3[i5 + 1];
        mv6Var2.o = i18 + ((1073741824 & i19) != 0 ? 1 : i19 & 67108863);
        if (z2) {
            mv6Var2.t = i9;
            mv6Var2.i = i6 + i3;
        }
        if (z6) {
            mv6Var2.T(i7);
        }
        return list;
    }
}
