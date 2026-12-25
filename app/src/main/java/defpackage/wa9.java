package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wa9 {
    public static kt3 a;
    public static kt3 b;

    public static final void a(lu4 lu4Var, long j, List list, ra3 ra3Var, int i) {
        long j2;
        ra3 ra3Var2;
        lu4 lu4Var2;
        List list2;
        ra3Var.c0(387862047);
        int i2 = (ra3Var.e(j) ? 32 : 16) | i | 128;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                list = ve4.a;
            } else {
                ra3Var.U();
            }
            int i3 = i2 & (-897);
            List list3 = list;
            ra3Var.q();
            long j3 = ef1.j;
            List list4 = ve4.a;
            j2 = j;
            ra3Var2 = ra3Var;
            b(lu4Var, j3, j2, vp6.b(6, ra3Var), list3, ra3Var2, 54 | ((i3 << 3) & 896));
            lu4Var2 = lu4Var;
            list2 = list3;
        } else {
            j2 = j;
            ra3Var2 = ra3Var;
            lu4Var2 = lu4Var;
            ra3Var2.U();
            list2 = list;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new qd(lu4Var2, j2, list2, i);
        }
    }

    public static final void b(lu4 lu4Var, long j, long j2, mo6 mo6Var, List list, ra3 ra3Var, int i) {
        int i2;
        float f;
        ra3Var.c0(-1776169461);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.h(list) ? 16384 : 8192;
        }
        if (!ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            ra3Var.U();
        } else {
            if (list.size() <= 1) {
                ev2.o("indicatorPolygons should have, at least, two RoundedPolygons");
                return;
            }
            boolean zF = ra3Var.f(list);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                pd4 pd4VarG = qz8.g();
                int size = list.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    if (i4 < list.size()) {
                        pd4VarG.add(new xu4(((y86) list.get(i3)).b(), ((y86) list.get(i4)).b()));
                    } else {
                        pd4VarG.add(new xu4(((y86) list.get(i3)).b(), ((y86) list.get(0)).b()));
                    }
                    i3 = i4;
                }
                objO = qz8.f(pd4VarG);
                ra3Var.k0(objO);
            }
            List list2 = (List) objO;
            boolean zF2 = ra3Var.f(list);
            Object objO2 = ra3Var.O();
            if (zF2 || objO2 == obj) {
                float[] fArr = new float[4];
                int size2 = list.size();
                float fMin = 1.0f;
                int i5 = 0;
                f = 0.0f;
                while (i5 < size2) {
                    int i6 = size2;
                    y86 y86Var = (y86) list.get(i5);
                    y86.a(y86Var, fArr, 2);
                    pd4 pd4Var = y86Var.c;
                    long j3 = y86Var.b;
                    int iB = pd4Var.b();
                    float[] fArr2 = fArr;
                    float fMax = 0.0f;
                    int i7 = 0;
                    while (i7 < iB) {
                        ms1 ms1Var = (ms1) pd4Var.get(i7);
                        int i8 = iB;
                        float fE = ms1Var.a[0] - xf9.e(j3);
                        float f2 = ms1Var.a[1] - xf9.f(j3);
                        float f3 = qq7.b;
                        pd4 pd4Var2 = pd4Var;
                        long jC = ms1Var.c(0.5f);
                        float fE2 = xf9.e(jC) - xf9.e(j3);
                        float f4 = xf9.f(jC) - xf9.f(j3);
                        fMax = Math.max(fMax, Math.max((f2 * f2) + (fE * fE), (f4 * f4) + (fE2 * fE2)));
                        i7++;
                        iB = i8;
                        pd4Var = pd4Var2;
                    }
                    float fSqrt = (float) Math.sqrt(fMax);
                    float[] fArr3 = {xf9.e(j3) - fSqrt, xf9.f(j3) - fSqrt, xf9.e(j3) + fSqrt, xf9.f(j3) + fSqrt};
                    fMin = Math.min(fMin, Math.max((fArr2[2] - fArr2[0]) / (fArr3[2] - fArr3[0]), (fArr2[3] - fArr2[1]) / (fArr3[3] - fArr3[1])));
                    i5++;
                    fArr = fArr2;
                    size2 = i6;
                }
                objO2 = Float.valueOf(fMin * ve4.b);
                ra3Var.k0(objO2);
            } else {
                f = 0.0f;
            }
            float fFloatValue = ((Number) objO2).floatValue();
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = pk4.a(f);
                ra3Var.k0(objO3);
            }
            lj ljVar = (lj) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = j33.g(90.0f, ra3Var);
            }
            fi5 fi5Var = (fi5) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = pk4.a(f);
                ra3Var.k0(objO5);
            }
            lj ljVar2 = (lj) objO5;
            boolean zF3 = ra3Var.f(list);
            Object objO6 = ra3Var.O();
            if (zF3 || objO6 == obj) {
                objO6 = j33.h(0, ra3Var);
            }
            gi5 gi5Var = (gi5) objO6;
            boolean zH = ra3Var.h(ljVar) | ra3Var.f(gi5Var) | ra3Var.h(list2) | ra3Var.h(ljVar2);
            Object objO7 = ra3Var.O();
            if (zH || objO7 == obj) {
                objO7 = new tz(ljVar, list2, gi5Var, fi5Var, ljVar2, (rp1) null);
                ra3Var.k0(objO7);
            }
            f79.c((n93) objO7, ra3Var, list);
            Object objO8 = ra3Var.O();
            if (objO8 == obj) {
                objO8 = bg.a();
                ra3Var.k0(objO8);
            }
            zf zfVar = (zf) objO8;
            Object objO9 = ra3Var.O();
            if (objO9 == obj) {
                Object mn4Var = new mn4(mn4.a());
                ra3Var.k0(mn4Var);
                objO9 = mn4Var;
            }
            float[] fArr4 = ((mn4) objO9).a;
            lu4 lu4VarB = pk6.b(lu4Var, true, new sn5(18));
            List list3 = ve4.a;
            lu4 lu4VarD = r48.d(ln8.e(nt6.k(lu4VarB, 48.0f, 48.0f).c(nt6.c), mo6Var), j, ej9.a);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            lu4 lu4VarB2 = t18.b(1.0f, iu4.b, true);
            boolean zH2 = ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.h(list2) | ra3Var.f(gi5Var) | ra3Var.h(zfVar) | ra3Var.c(fFloatValue) | ra3Var.h(fArr4) | ((i2 & 896) == 256);
            Object objO10 = ra3Var.O();
            if (zH2 || objO10 == obj) {
                Object we4Var = new we4(ljVar, ljVar2, fi5Var, list2, zfVar, fFloatValue, fArr4, j2, gi5Var);
                ra3Var.k0(we4Var);
                objO10 = we4Var;
            }
            h5a.b(ra3Var, d79.d(lu4VarB2, (z83) objO10));
            ra3Var.p(true);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xe4(lu4Var, j, j2, mo6Var, list, i);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.DeveloperMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(7.0f, 5.0f);
        bj5Var.g(10.0f);
        bj5Var.o(2.0f);
        bj5Var.g(2.0f);
        bj5Var.h(19.0f, 3.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -1.99f, -2.0f, -1.99f);
        bj5Var.h(7.0f, 1.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(4.0f);
        bj5Var.g(2.0f);
        bj5Var.h(7.0f, 5.0f);
        bj5Var.c();
        bj5Var.j(15.41f, 16.59f);
        bj5Var.h(20.0f, 12.0f);
        bj5Var.i(-4.59f, -4.59f);
        bj5Var.h(14.0f, 8.83f);
        bj5Var.h(17.17f, 12.0f);
        bj5Var.h(14.0f, 15.17f);
        bj5Var.i(1.41f, 1.42f);
        bj5Var.c();
        bj5Var.j(10.0f, 15.17f);
        bj5Var.h(6.83f, 12.0f);
        bj5Var.h(10.0f, 8.83f);
        bj5Var.h(8.59f, 7.41f);
        bj5Var.h(4.0f, 12.0f);
        j33.x(bj5Var, 4.59f, 4.59f, 10.0f, 15.17f);
        bj5Var.j(17.0f, 19.0f);
        bj5Var.h(7.0f, 19.0f);
        bj5Var.o(-2.0f);
        bj5Var.h(5.0f, 17.0f);
        bj5Var.o(4.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(10.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.o(-4.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(2.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PersonOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 5.9f);
        bj5VarI.e(1.16f, 0.0f, 2.1f, 0.94f, 2.1f, 2.1f);
        bj5VarI.m(-0.94f, 2.1f, -2.1f, 2.1f);
        bj5VarI.l(9.9f, 9.16f, 9.9f, 8.0f);
        bj5VarI.m(0.94f, -2.1f, 2.1f, -2.1f);
        bj5VarI.k(0.0f, 9.0f);
        bj5VarI.e(2.97f, 0.0f, 6.1f, 1.46f, 6.1f, 2.1f);
        bj5VarI.o(1.1f);
        bj5VarI.h(5.9f, 18.1f);
        bj5VarI.h(5.9f, 17.0f);
        bj5VarI.e(0.0f, -0.64f, 3.13f, -2.1f, 6.1f, -2.1f);
        bj5VarI.j(12.0f, 4.0f);
        bj5VarI.d(9.79f, 4.0f, 8.0f, 5.79f, 8.0f, 8.0f);
        bj5VarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI.m(4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 13.0f);
        bj5VarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        bj5VarI.o(3.0f);
        bj5VarI.g(16.0f);
        bj5VarI.o(-3.0f);
        bj5VarI.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
