package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ib9 {
    public static kt3 a;

    public static final void a(od2 od2Var, ra3 ra3Var, int i) {
        tw6 tw6Var;
        ra3Var.c0(294589392);
        if ((((ra3Var.h(od2Var) ? 4 : 2) | i) & 3) == 2 && ra3Var.D()) {
            ra3Var.U();
        } else {
            ia6 ia6VarB = rz9.b(ra3Var);
            oy4 oy4VarC = a5a.c(od2Var.b().e, ra3Var);
            List list = (List) oy4VarC.getValue();
            boolean zBooleanValue = ((Boolean) ra3Var.j(ww3.a)).booleanValue();
            boolean zF = ra3Var.f(list);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            Object obj2 = objO;
            if (zF || objO == obj) {
                tw6 tw6Var2 = new tw6();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    uz4 uz4Var = (uz4) obj3;
                    if (zBooleanValue || uz4Var.b0.j.h.compareTo(sb4.X) >= 0) {
                        arrayList.add(obj3);
                    }
                }
                tw6Var2.addAll(arrayList);
                ra3Var.k0(tw6Var2);
                obj2 = tw6Var2;
            }
            tw6 tw6Var3 = (tw6) obj2;
            c(tw6Var3, (List) oy4VarC.getValue(), ra3Var, 0);
            oy4 oy4VarC2 = a5a.c(od2Var.b().f, ra3Var);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = new tw6();
                ra3Var.k0(objO2);
            }
            tw6 tw6Var4 = (tw6) objO2;
            ra3Var.a0(-367418626);
            ListIterator listIterator = tw6Var3.listIterator();
            while (true) {
                hk3 hk3Var = (hk3) listIterator;
                if (!hk3Var.hasNext()) {
                    break;
                }
                uz4 uz4Var2 = (uz4) hk3Var.next();
                j05 j05Var = uz4Var2.V;
                j05Var.getClass();
                nd2 nd2Var = (nd2) j05Var;
                boolean zH = ra3Var.h(od2Var) | ra3Var.h(uz4Var2);
                Object objO3 = ra3Var.O();
                if (zH || objO3 == obj) {
                    objO3 = new up0(19, od2Var, uz4Var2);
                    ra3Var.k0(objO3);
                }
                f2a.a((x83) objO3, nd2Var.Z, i29.c(1129586364, new ld2(uz4Var2, od2Var, ia6VarB, tw6Var4, nd2Var), ra3Var), ra3Var, 384);
            }
            ra3Var.p(false);
            Set set = (Set) oy4VarC2.getValue();
            boolean zF2 = ra3Var.f(oy4VarC2) | ra3Var.h(od2Var);
            Object objO4 = ra3Var.O();
            if (zF2 || objO4 == obj) {
                tw6Var = tw6Var4;
                Object csVar = new cs(oy4VarC2, od2Var, tw6Var, null, 28);
                ra3Var.k0(csVar);
                objO4 = csVar;
            } else {
                tw6Var = tw6Var4;
            }
            f79.d(set, tw6Var, (n93) objO4, ra3Var);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(od2Var, i, 16);
        }
    }

    public static final void b(x6 x6Var, ra3 ra3Var, int i) {
        x6Var.getClass();
        ra3Var.c0(1550919014);
        int i2 = (ra3Var.h(x6Var) ? 4 : 2) | i;
        int i3 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(x6Var.p, ra3Var);
            oy4 oy4VarC2 = a5a.c(x6Var.o, ra3Var);
            boolean zBooleanValue = ((Boolean) a5a.c(x6Var.l, ra3Var).getValue()).booleanValue();
            xz2 xz2Var = nt6.c;
            ij1 ij1VarC = i29.c(-685589279, new c31(x6Var, oy4VarC2, i3), ra3Var);
            ij1 ij1VarC2 = i29.c(-1112859008, new r6(x6Var, 10), ra3Var);
            int i4 = i2 & 14;
            boolean z = i4 == 4 || ra3Var.h(x6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new b31(x6Var, 24);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC.getValue()).a.w0;
            boolean z3 = i4 == 4 || ra3Var.h(x6Var);
            Object objO2 = ra3Var.O();
            int i5 = 11;
            if (z3 || objO2 == lo8Var) {
                objO2 = new w21(x6Var, i5);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(1473029372, new r6(x6Var, i5), ra3Var), i29.c(1045759643, new j8(zBooleanValue, x6Var, oy4VarC, 8), ra3Var), ra3Var, 113249718, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r6(x6Var, i, 12);
        }
    }

    public static final void c(List list, Collection collection, ra3 ra3Var, int i) {
        ra3Var.c0(1537894851);
        if ((((ra3Var.h(list) ? 4 : 2) | i | (ra3Var.h(collection) ? 32 : 16)) & 19) == 18 && ra3Var.D()) {
            ra3Var.U();
        } else {
            boolean zBooleanValue = ((Boolean) ra3Var.j(ww3.a)).booleanValue();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                uz4 uz4Var = (uz4) it.next();
                ic4 ic4Var = uz4Var.b0.j;
                boolean zG = ra3Var.g(zBooleanValue) | ra3Var.h(list) | ra3Var.h(uz4Var);
                Object objO = ra3Var.O();
                if (zG || objO == wk1.a) {
                    objO = new y41(uz4Var, list, zBooleanValue);
                    ra3Var.k0(objO);
                }
                f79.a(ic4Var, (z83) objO, ra3Var);
            }
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, list, collection, 24);
        }
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.PersonSearch", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarI = j33.i(10.0f, 12.0f);
        bj5VarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        bj5VarI.e(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI.l(6.0f, 5.79f, 6.0f, 8.0f);
        bj5VarI.d(6.0f, 10.21f, 7.79f, 12.0f, 10.0f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(10.0f, 6.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarI.l(8.0f, 9.1f, 8.0f, 8.0f);
        bj5VarI.d(8.0f, 6.9f, 8.9f, 6.0f, 10.0f, 6.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarI2 = j33.i(4.0f, 18.0f);
        bj5VarI2.e(0.22f, -0.72f, 3.31f, -2.0f, 6.0f, -2.0f);
        bj5VarI2.e(0.0f, -0.7f, 0.13f, -1.37f, 0.35f, -1.99f);
        bj5VarI2.d(7.62f, 13.91f, 2.0f, 15.27f, 2.0f, 18.0f);
        bj5VarI2.o(2.0f);
        bj5VarI2.g(9.54f);
        bj5VarI2.e(-0.52f, -0.58f, -0.93f, -1.25f, -1.19f, -2.0f);
        bj5VarI2.f(4.0f);
        bj5VarI2.c();
        jt3.a(jt3Var, bj5VarI2.a, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarI3 = j33.i(19.43f, 18.02f);
        bj5VarI3.d(19.79f, 17.43f, 20.0f, 16.74f, 20.0f, 16.0f);
        bj5VarI3.e(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
        bj5VarI3.m(-4.0f, 1.79f, -4.0f, 4.0f);
        bj5VarI3.e(0.0f, 2.21f, 1.79f, 4.0f, 4.0f, 4.0f);
        bj5VarI3.e(0.74f, 0.0f, 1.43f, -0.22f, 2.02f, -0.57f);
        bj5VarI3.e(0.93f, 0.93f, 1.62f, 1.62f, 2.57f, 2.57f);
        bj5VarI3.h(22.0f, 20.59f);
        bj5VarI3.d(20.5f, 19.09f, 21.21f, 19.79f, 19.43f, 18.02f);
        bj5VarI3.c();
        bj5VarI3.j(16.0f, 18.0f);
        bj5VarI3.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI3.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI3.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI3.d(18.0f, 17.1f, 17.1f, 18.0f, 16.0f, 18.0f);
        bj5VarI3.c();
        jt3.a(jt3Var, bj5VarI3.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
