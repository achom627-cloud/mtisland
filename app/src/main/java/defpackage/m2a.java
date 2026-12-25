package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m2a {
    public static kt3 a;

    public static final void a(int i, int i2, ra3 ra3Var, lu4 lu4Var) {
        int i3;
        lu4 lu4Var2;
        ra3Var.c0(2042796410);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        }
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4Var2 = i4 != 0 ? iu4Var : lu4Var;
            int i5 = st6.a;
            lu4 lu4VarI = nt6.i(lu4Var2, 24.0f);
            i07 i07Var = jn4.a;
            lu4 lu4VarD = r48.d(lu4VarI, ((hn4) ra3Var.j(i07Var)).a.c, t86.a);
            sn4 sn4VarD = o70.d(ro3.V, false);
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
            uq3.b(r89.b(R.drawable.ic_crown_2, ra3Var, 0), "system", g0a.b(t70.a.a(iu4Var, ro3.Z), 0.9f, 0.9f), ((hn4) ra3Var.j(i07Var)).a.d, ra3Var, 56, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new rd(lu4Var2, i, i2, 3);
        }
    }

    public static final void b(lu4 lu4Var, ye yeVar, String str, String str2, sq1 sq1Var, boolean z, z83 z83Var, ra3 ra3Var, int i) {
        String str3 = str2;
        ra3 ra3Var2 = ra3Var;
        yeVar.getClass();
        z83Var.getClass();
        ra3Var2.c0(-329504914);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.f(yeVar) ? 32 : 16) | (ra3Var2.f(str) ? 256 : 128) | (ra3Var2.f(str3) ? 2048 : 1024) | (ra3Var2.d(sq1Var == null ? -1 : sq1Var.ordinal()) ? 16384 : 8192) | (ra3Var2.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var2.h(z83Var) ? 1048576 : 524288);
        if (ra3Var2.R(i2 & 1, (599187 & i2) != 599186)) {
            lu4 lu4VarE = ln8.e(lu4Var, sq1Var.U);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var2);
            }
            nx4 nx4Var = (nx4) objO;
            int i3 = 3670016 & i2;
            int i4 = 458752 & i2;
            boolean z2 = (i3 == 1048576) | (i4 == 131072);
            Object objO2 = ra3Var2.O();
            if (z2 || objO2 == lo8Var) {
                objO2 = new ia1(5, z83Var, z);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarA = u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarJ = ze9.j(r48.d(lu4VarA, ((hn4) ra3Var2.j(i07Var)).a.D, sq1Var.U), 16.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarJ);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z3 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            float f = st6.m;
            iu4 iu4Var = iu4.b;
            e5a.c(yeVar, null, g0a.b(ln8.e(nt6.i(iu4Var, f), t86.a), 1.2f, 1.2f), null, null, ra3Var2, ((i2 >> 3) & 14) | 48, 248);
            lu4 lu4VarK = ze9.k(new k74(1.0f, true), 16.0f, 0.0f, 2);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarK);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            boolean z4 = false;
            nc7.b(str, nt6.p(iu4Var, 2), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var, ((i2 >> 6) & 14) | 48, 0, 131064);
            ra3Var2 = ra3Var;
            str3 = str2;
            e(str3, ra3Var2, (i2 >> 9) & 14);
            ra3Var2.p(true);
            boolean z5 = i3 == 1048576;
            if (i4 == 131072) {
                z4 = true;
            }
            boolean z6 = z5 | z4;
            Object objO3 = ra3Var2.O();
            if (z6 || objO3 == lo8Var) {
                objO3 = new dd3(2, z83Var, z);
                ra3Var2.k0(objO3);
            }
            y2a.a(z, (z83) objO3, ra3Var2, (i2 >> 15) & 14);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new kn(lu4Var, yeVar, str, str3, sq1Var, z, z83Var, i);
        }
    }

    public static final void c(lu4 lu4Var, int i, dx2 dx2Var, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(2145530938);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.d(dx2Var == null ? -1 : dx2Var.ordinal()) ? 256 : 128;
        }
        if (!ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            ra3Var.U();
        } else if (dx2Var == null) {
            ra3Var.a0(-191015589);
            s4a.c(i, i3 & 126, ra3Var, lu4Var);
            ra3Var.p(false);
        } else {
            ra3Var.a0(-190930742);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            s4a.b(lu4Var, dx2Var.c(zBooleanValue), dx2Var.a(zBooleanValue), i, ra3Var, (i3 & 14) | ((i3 << 6) & 7168));
            ra3Var.p(false);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new dn6(lu4Var, i, dx2Var, i2);
        }
    }

    public static final void d(final lu4 lu4Var, final boolean z, final boolean z2, final boolean z3, final int i, final int i2, final int i3, final sq1 sq1Var, final x83 x83Var, final x83 x83Var2, final dx2 dx2Var, ra3 ra3Var, final int i4, final int i5) {
        int i6;
        boolean z4;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(-956975055);
        int i7 = i4 | (ra3Var.f(lu4Var) ? 4 : 2);
        if ((i4 & 48) == 0) {
            i7 |= ra3Var.g(z) ? 32 : 16;
        }
        int i8 = i7 | (ra3Var.d(i) ? 16384 : 8192) | (ra3Var.d(i2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if ((i4 & 1572864) == 0) {
            i8 |= ra3Var.d(i3) ? 1048576 : 524288;
        }
        if ((i4 & 805306368) == 0) {
            i8 |= ra3Var.h(x83Var) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i6 = i5 | (ra3Var.h(x83Var2) ? 4 : 2);
        } else {
            i6 = i5;
        }
        if (ra3Var.R(i8 & 1, ((306783379 & i8) == 306783378 && (i6 & 19) == 18) ? false : true)) {
            boolean z5 = !z2 || z;
            float f = gn1.a;
            float f2 = z5 ? 1.0f : 0.5f;
            lu4 lu4VarE = ln8.e(lu4Var, sq1Var.U);
            float f3 = f2;
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO;
            boolean zG = ((i8 & 1879048192) == 536870912) | ra3Var.g(z5) | ((i6 & 14) == 4);
            Object objO2 = ra3Var.O();
            if (zG || objO2 == lo8Var) {
                objO2 = new en6(z5, x83Var, x83Var2, 0);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarA = u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarJ = ze9.j(r48.d(lu4VarA, ((hn4) ra3Var.j(i07Var)).a.D, sq1Var.U), 16.0f, 16.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarJ);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z6 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z6) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            iu4 iu4Var = iu4.b;
            int i9 = i8;
            boolean z7 = z5;
            c(s1a.a(iu4Var, f3), i, dx2Var, ra3Var, ((i9 >> 9) & 112) | 384);
            lu4 lu4VarC = hi0.c(1.0f, ze9.m(s1a.a(iu4Var, f3), 16.0f, 0.0f, 0.0f, 0.0f, 14), true);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            f(i2, ra3Var, (i9 >> 15) & 14);
            if (i3 != -1) {
                ra3Var.a0(-836723655);
                z4 = false;
                e(p6a.c(i3, ra3Var), ra3Var, 0);
            } else {
                z4 = false;
                ra3Var.a0(-168566101);
            }
            ra3Var.p(z4);
            if ("".length() > 0) {
                ra3Var.a0(-836719867);
                e("", ra3Var, 6);
            } else {
                ra3Var.a0(-168467893);
            }
            ra3Var.p(z4);
            ra3Var.p(true);
            if (!z7) {
                ra3Var.a0(978793058);
                a(0, 0, ra3Var, ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14));
                ra3Var.p(false);
            } else if (z3) {
                ra3Var.a0(277982523);
                uq3.a(no8.e(R.drawable.ic_move_right, ra3Var, 6), null, ze9.m(iu4Var, 16.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var.j(i07Var)).a.A, ra3Var, 432, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(278263445);
                ra3Var.p(false);
            }
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: fn6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i4 | 1);
                    int iJ2 = hv9.j(i5);
                    m2a.d(lu4Var, z, z2, z3, i, i2, i3, sq1Var, x83Var, x83Var2, dx2Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(String str, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(1777545748);
        if ((i & 6) == 0) {
            i2 = i | (ra3Var.f(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            lu4 lu4VarP = nt6.p(ze9.m(iu4.b, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2);
            i07 i07Var = jn4.a;
            nc7.b(str, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, (i2 & 14) | 1572864, 0, 131000);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ge3(str, i, 4);
        }
    }

    public static final void f(int i, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(371851502);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ra3Var.d(i) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            lu4 lu4VarP = nt6.p(iu4.b, 2);
            String strC = p6a.c(i, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 48, 0, 131064);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new hn6(i, i2, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r41v0, types: [ra3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void g(final lu4 lu4Var, int i, int i2, int i3, final sq1 sq1Var, boolean z, z83 z83Var, dx2 dx2Var, boolean z2, ra3 ra3Var, final int i4, final int i5) {
        boolean z3;
        final int i6;
        final int i7;
        final boolean z4;
        dx2 dx2Var2;
        final boolean z5;
        float f;
        int i8;
        ?? r1;
        int i9 = i;
        z83 z83Var2 = z83Var;
        z83Var2.getClass();
        ra3Var.c0(-1642594049);
        int i10 = (ra3Var.f(lu4Var) ? 4 : 2) | i4 | (ra3Var.d(i9) ? 32 : 16) | (ra3Var.d(i2) ? 256 : 128) | (ra3Var.d(i3) ? 2048 : 1024);
        if ((i4 & 24576) == 0) {
            i10 |= ra3Var.d(sq1Var == null ? -1 : sq1Var.ordinal()) ? 16384 : 8192;
        }
        int i11 = i10 | (ra3Var.g(z) ? 1048576 : 524288) | (ra3Var.h(z83Var2) ? 8388608 : 4194304);
        int i12 = i5 & 256;
        if (i12 != 0) {
            i11 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            i11 |= ra3Var.d(dx2Var == null ? -1 : dx2Var.ordinal()) ? 67108864 : 33554432;
        }
        int i13 = i5 & 512;
        if (i13 != 0) {
            i11 |= 805306368;
            z3 = z2;
        } else {
            z3 = z2;
            if ((i4 & 805306368) == 0) {
                i11 |= ra3Var.g(z3) ? 536870912 : 268435456;
            }
        }
        int i14 = i11;
        if (ra3Var.R(i14 & 1, (i14 & 306783379) != 306783378)) {
            dx2 dx2Var3 = i12 != 0 ? null : dx2Var;
            boolean z6 = i13 != 0 ? false : z3;
            lu4 lu4VarE = ln8.e(lu4Var, sq1Var.U);
            v76 v76VarA = k76.a(0L, null, 255);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO;
            int i15 = i14 & 29360128;
            int i16 = i14 & 3670016;
            boolean z7 = (i15 == 8388608) | (i16 == 1048576);
            Object objO2 = ra3Var.O();
            if (z7 || objO2 == obj) {
                objO2 = new ia1(6, z83Var2, z);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarA = u58.a(lu4VarE, nx4Var, v76VarA, false, null, (x83) objO2, 28);
            i07 i07Var = jn4.a;
            lu4 lu4VarJ = ze9.j(r48.d(lu4VarA, ((hn4) ra3Var.j(i07Var)).a.D, sq1Var.U), 16.0f, 16.0f);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarJ);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z8 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z8) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            dx2 dx2Var4 = dx2Var3;
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            k74 k74Var = new k74(1.0f, true);
            float f2 = gn1.a;
            lu4 lu4VarA2 = s1a.a(k74Var, 1.0f);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            iu4 iu4Var = iu4.b;
            if (z6) {
                ra3Var.a0(-465985345);
                i9 = i;
                f = 16.0f;
                i8 = 2;
                r1 = 0;
                dx2Var2 = dx2Var4;
                s4a.b(iu4Var, ((hn4) ra3Var.j(i07Var)).a.a, ((hn4) ra3Var.j(i07Var)).a.h, i9, ra3Var, ((i14 << 6) & 7168) | 6);
                ra3Var.p(false);
            } else {
                i9 = i;
                dx2Var2 = dx2Var4;
                f = 16.0f;
                i8 = 2;
                r1 = 0;
                ra3Var.a0(-465734834);
                c(iu4Var, i9, dx2Var2, ra3Var, (i14 & 112) | 6 | ((i14 >> 18) & 896));
                ra3Var.p(false);
            }
            lu4 lu4VarK = ze9.k(iu4Var, f, 0.0f, i8);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, r1);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarK);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            i6 = i2;
            f(i6, ra3Var, (i14 >> 6) & 14);
            i7 = i3;
            if (i7 != -1) {
                ra3Var.a0(414307679);
                e(p6a.c(i7, ra3Var), ra3Var, r1);
            } else {
                ra3Var.a0(-41300411);
            }
            ra3Var.p(r1);
            ra3Var.p(true);
            ra3Var.p(true);
            ra3Var.a0(793852635);
            int i17 = (i16 == 1048576 ? 1 : r1) | (i15 == 8388608 ? 1 : r1);
            Object objO3 = ra3Var.O();
            if (i17 != 0 || objO3 == obj) {
                z4 = z;
                z83Var2 = z83Var;
                objO3 = new dd3(3, z83Var2, z4);
                ra3Var.k0(objO3);
            } else {
                z4 = z;
                z83Var2 = z83Var;
            }
            y2a.a(z4, (z83) objO3, ra3Var, (i14 >> 18) & 14);
            ra3Var.p(r1);
            ra3Var.p(true);
            z5 = z6;
        } else {
            i6 = i2;
            i7 = i3;
            z4 = z;
            ra3Var.U();
            dx2Var2 = dx2Var;
            z5 = z3;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final int i18 = i9;
            final dx2 dx2Var5 = dx2Var2;
            final z83 z83Var3 = z83Var2;
            m16VarT.d = new n93() { // from class: gn6
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    m2a.g(lu4Var, i18, i6, i7, sq1Var, z4, z83Var3, dx2Var5, z5, (ra3) obj2, hv9.j(i4 | 1), i5);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 h() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(9.0f, 13.75f);
        bj5VarI.e(-2.34f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        uq1.B(bj5VarI, 2.0f, 19.0f, 14.0f, -1.75f);
        bj5VarI.e(0.0f, -2.33f, -4.66f, -3.5f, -7.0f, -3.5f);
        bj5VarI.c();
        bj5VarI.j(4.34f, 17.0f);
        bj5VarI.e(0.84f, -0.58f, 2.87f, -1.25f, 4.66f, -1.25f);
        bj5VarI.m(3.82f, 0.67f, 4.66f, 1.25f);
        hi0.z(bj5VarI, 4.34f, 17.0f, 9.0f, 12.0f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI.l(10.93f, 5.0f, 9.0f, 5.0f);
        bj5VarI.l(5.5f, 6.57f, 5.5f, 8.5f);
        bj5VarI.l(7.07f, 12.0f, 9.0f, 12.0f);
        bj5VarI.c();
        bj5VarI.j(9.0f, 7.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.l(9.83f, 10.0f, 9.0f, 10.0f);
        bj5VarI.m(-1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.l(8.17f, 7.0f, 9.0f, 7.0f);
        bj5VarI.c();
        bj5VarI.j(16.04f, 13.81f);
        bj5VarI.e(1.16f, 0.84f, 1.96f, 1.96f, 1.96f, 3.44f);
        uq1.B(bj5VarI, 18.0f, 19.0f, 4.0f, -1.75f);
        bj5VarI.e(0.0f, -2.02f, -3.5f, -3.17f, -5.96f, -3.44f);
        bj5VarI.c();
        bj5VarI.j(15.0f, 12.0f);
        bj5VarI.e(1.93f, 0.0f, 3.5f, -1.57f, 3.5f, -3.5f);
        bj5VarI.l(16.93f, 5.0f, 15.0f, 5.0f);
        bj5VarI.e(-0.54f, 0.0f, -1.04f, 0.13f, -1.5f, 0.35f);
        bj5VarI.e(0.63f, 0.89f, 1.0f, 1.98f, 1.0f, 3.15f);
        bj5VarI.m(-0.37f, 2.26f, -1.0f, 3.15f);
        bj5VarI.e(0.46f, 0.22f, 0.96f, 0.35f, 1.5f, 0.35f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final long[] i(List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = x1a.i(((ef1) list.get(i)).a);
        }
        return jArr;
    }

    public static final void j(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            ev2.o("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            ev2.o("colors and colorStops arguments must have equal length.");
        }
    }
}
