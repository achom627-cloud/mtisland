package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mf9 {
    public static kt3 a;

    public static final void a(final boolean z, final long j, final long j2, final boolean z2, final float f, final float f2, ra3 ra3Var, final int i) {
        int i2;
        mo6 ob3Var;
        ra3Var.c0(-2102628512);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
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
            i2 |= ra3Var.g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.c(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.c(f2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            il3 il3Var = ej9.a;
            lo8 lo8Var = wk1.a;
            if (z) {
                ra3Var.a0(-1991363905);
                Object objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = new wj1(18);
                    ra3Var.k0(objO);
                }
                ob3Var = new ob3((o93) objO);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1991356786);
                ra3Var.p(false);
                ob3Var = il3Var;
            }
            lu4 lu4VarD = r48.d(ln8.e(nt6.c, ob3Var), j, il3Var);
            boolean z3 = (i2 & 896) == 256;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new v5(24, j2);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = d79.b(lu4VarD, (z83) objO2);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB);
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
            if (!z2 || f <= 0.0f) {
                ra3Var.a0(-756011544);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-756350777);
                uq3.a(no8.e(R.drawable.ic_big_check, ra3Var, 6), null, t70.a.a(s1a.a(ny9.d(iu4.b, f2), f), ro3.Z), j, ra3Var, ((i2 << 6) & 7168) | 48, 0);
                ra3Var.p(false);
            }
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: th5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mf9.a(z, j, j2, z2, f, f2, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(lu4 lu4Var, if1 if1Var, boolean z, x83 x83Var, x83 x83Var2, List list, ra3 ra3Var, int i, int i2) {
        int i3;
        List list2;
        int i4;
        ra3 ra3Var2;
        List list3;
        rp1 rp1Var;
        oy4 oy4Var;
        rp1 rp1Var2;
        e04 e04Var;
        lj ljVar;
        lj ljVar2;
        if1 if1Var2 = if1Var;
        lu4Var.getClass();
        if1Var2.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(1727633178);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i3 | (ra3Var.h(if1Var2) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.h(x83Var2) ? 16384 : 8192);
        int i6 = i2 & 32;
        if (i6 != 0) {
            i4 = i5 | 196608;
            list2 = list;
        } else {
            list2 = list;
            i4 = i5 | (ra3Var.f(list2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        }
        int i7 = i4;
        if (ra3Var.R(i7 & 1, (74899 & i7) != 74898)) {
            List list4 = i6 != 0 ? null : list2;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = pk4.a(0.0f);
                ra3Var.k0(objO);
            }
            lj ljVar3 = (lj) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.TRUE);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            String strC = p6a.c(z ? R.string.accessibility_selected : R.string.accessibility_not_selected, ra3Var);
            int i8 = st6.a;
            lu4 lu4VarE = nt6.e(nt6.n(lu4Var, (((Number) ljVar3.e()).floatValue() * 2.0f) + 48.0f), 48.0f);
            boolean zF = ((i7 & 112) == 32 || ra3Var.h(if1Var2)) | ra3Var.f(strC);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new z94(28, if1Var2, strC);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB = pk6.b(lu4VarE, false, (z83) objO3);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new f55(8, x83Var);
                ra3Var.k0(objO4);
            }
            x83 x83Var3 = (x83) objO4;
            boolean z2 = (57344 & i7) == 16384;
            Object objO5 = ra3Var.O();
            if (z2 || objO5 == lo8Var) {
                objO5 = new f55(9, x83Var2);
                ra3Var.k0(objO5);
            }
            lu4 lu4VarD = u58.d(lu4VarB, x83Var3, (x83) objO5, 239);
            s86 s86Var = t86.a;
            lu4VarD.getClass();
            s86Var.getClass();
            if (list4 != null && !list4.isEmpty()) {
                lu4VarD = rk3.e(lu4VarD, list4, s86Var);
            }
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var2 = u64.M0;
            if (z3) {
                ra3Var.k(e04Var2);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                objO6 = pk4.a(z ? 1.0f : 0.0f);
                ra3Var.k0(objO6);
            }
            lj ljVar4 = (lj) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == lo8Var) {
                objO7 = pk4.a(z ? 0.0f : -15.0f);
                ra3Var.k0(objO7);
            }
            lj ljVar5 = (lj) objO7;
            List list5 = list4;
            Object objO8 = ra3Var.O();
            if (objO8 == lo8Var) {
                rp1Var = null;
                objO8 = new lj(new ch2(z ? st6.d : 24.0f), hv9.c, null, 12);
                ra3Var.k0(objO8);
            } else {
                rp1Var = null;
            }
            lj ljVar6 = (lj) objO8;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = ((i7 & 896) == 256) | ra3Var.h(ljVar6) | ra3Var.h(ljVar5) | ra3Var.h(ljVar3) | ra3Var.h(ljVar4);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == lo8Var) {
                oy4Var = oy4Var2;
                rp1Var2 = rp1Var;
                e04Var = e04Var2;
                oh5 oh5Var = new oh5(oy4Var, z, ljVar6, ljVar5, ljVar3, ljVar4, null, 1);
                ljVar = ljVar5;
                ljVar2 = ljVar4;
                ra3Var.k0(oh5Var);
                objO9 = oh5Var;
            } else {
                oy4Var = oy4Var2;
                rp1Var2 = rp1Var;
                e04Var = e04Var2;
                ljVar2 = ljVar4;
                ljVar = ljVar5;
            }
            f79.c((n93) objO9, ra3Var, boolValueOf);
            Object objO10 = ra3Var.O();
            if (objO10 == lo8Var) {
                objO10 = new ar3(oy4Var, rp1Var2, 4);
                ra3Var.k0(objO10);
            }
            f79.c((n93) objO10, ra3Var, mm7.a);
            long j = sh9.a((Context) ra3Var.j(id.b)).B;
            s86 s86VarB = t86.b(((ch2) ljVar6.e()).U);
            lu4 lu4VarC = s27.d(r48.d(ln8.e(iu4.b, s86VarB), ef1.i, ej9.a), st6.t, j, s86VarB).c(nt6.c);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            if1Var2 = if1Var;
            int i9 = ((i7 << 3) & 7168) | 6;
            ra3Var2 = ra3Var;
            a(false, hw4.b(if1Var2.c), hw4.b(if1Var2.b), z, ((Number) ljVar2.e()).floatValue(), ((Number) ljVar.e()).floatValue(), ra3Var2, i9);
            if (if1Var2.d == null || if1Var2.e == null) {
                ra3Var2.a0(-1821629324);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1821957025);
                Integer num = if1Var2.e;
                long jB = hw4.b(num != null ? num.intValue() : hw4.j(ef1.b));
                Integer num2 = if1Var2.d;
                a(true, jB, hw4.b(num2 != null ? num2.intValue() : hw4.j(ef1.e)), z, ((Number) ljVar2.e()).floatValue(), ((Number) ljVar.e()).floatValue(), ra3Var2, i9);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
            list3 = list5;
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            list3 = list2;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new uv2(lu4Var, if1Var2, z, x83Var, x83Var2, list3, i, i2, 2);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.DriveFileMove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 6.0f);
        bj5Var.g(-8.0f);
        bj5Var.i(-1.41f, -1.41f);
        bj5Var.d(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
        bj5Var.f(4.0f);
        bj5Var.d(2.9f, 4.0f, 2.0f, 4.9f, 2.0f, 6.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.n(8.0f);
        bj5Var.d(22.0f, 6.9f, 21.1f, 6.0f, 20.0f, 6.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 15.79f);
        bj5Var.n(14.0f);
        bj5Var.f(9.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5Var.g(3.0f);
        bj5Var.o(-1.79f);
        bj5Var.e(0.0f, -0.45f, 0.54f, -0.67f, 0.85f, -0.35f);
        bj5Var.i(2.79f, 2.79f);
        bj5Var.e(0.2f, 0.2f, 0.2f, 0.51f, 0.0f, 0.71f);
        bj5Var.i(-2.79f, 2.79f);
        bj5Var.d(12.54f, 16.46f, 12.0f, 16.24f, 12.0f, 15.79f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void d(int i, int i2, rl6 rl6Var) {
        rl6Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(rl6Var.e(i4));
            }
            i3 >>>= 1;
        }
        String strB = rl6Var.b();
        strB.getClass();
        throw new ft4(arrayList.size() == 1 ? hi0.m(new StringBuilder("Field '"), (String) arrayList.get(0), "' is required for type with serial name '", strB, "', but it was missing") : "Fields " + arrayList + " are required for type with serial name '" + strB + "', but they were missing", null, arrayList, strB);
    }
}
