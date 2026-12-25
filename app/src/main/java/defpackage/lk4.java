package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.service.GlobalActionBarService;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lk4 {
    public static final s86 a = t86.b(20.0f);

    public static final void a(final int i, final List list, final long j, final long j2, final x83 x83Var, final x83 x83Var2, final x83 x83Var3, ra3 ra3Var, final int i2) {
        int i3;
        int i4;
        e04 e04Var;
        float f;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        a30 a30Var = ro3.f0;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(1791623363);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var2.d(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ra3Var2.f(list) : ra3Var2.h(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 = i3 | (ra3Var2.e(j) ? 256 : 128);
        } else {
            i4 = i3;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var2.e(j2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var2.h(x83Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ra3Var2.h(x83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i4 |= ra3Var2.h(x83Var3) ? 1048576 : 524288;
        }
        int i5 = i4;
        if (ra3Var2.R(i5 & 1, (i5 & 599187) != 599186)) {
            String strC = p6a.c(i, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 22.0f, 16.0f, 0.0f, 8);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, hh1VarA);
            t58.e(xj1Var3, ra3Var2, qk5VarL);
            hi0.r(iHashCode, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD);
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            a30 a30Var2 = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var2, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA);
            t58.e(xj1Var3, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 8.0f, 0.0f, 0.0f, 0.0f, 14);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM2, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            lu4 lu4VarP2 = nt6.p(ln8.e(nt6.r(ze9.m(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 11)), t86.a(100)), 2);
            boolean z2 = (i5 & 458752) == 131072;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new xs1(25, x83Var2);
                ra3Var.k0(objO);
            }
            lo8 lo8Var2 = lo8Var;
            nc7.b(p6a.c(R.string.dialog_guide_title, ra3Var), ze9.k(w2a.c(lu4VarP2, (x83) objO, ra3Var), 8.0f, 0.0f, 2), ((hn4) ra3Var.j(i07Var)).a.f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            iu4 iu4Var2 = iu4Var;
            lu4 lu4VarE = nt6.e(nt6.c(ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13), 1.0f), 88.0f);
            lu4VarE.getClass();
            x83Var3.getClass();
            lu4 lu4VarD3 = r48.d(ln8.e(j89.b(lu4VarE, new cq0(3, x83Var3)), t86.b(20.0f)), ((hn4) ra3Var2.j(i07Var)).a.D, ej9.a);
            boolean z3 = (i5 & 57344) == 16384;
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var2) {
                objO2 = new xs1(26, x83Var);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarB = u58.b(lu4VarD3, false, null, null, (x83) objO2, 15);
            boolean zF = ra3Var2.f(strC);
            Object objO3 = ra3Var2.O();
            if (zF || objO3 == lo8Var2) {
                objO3 = new m5(strC, 21);
                ra3Var2.k0(objO3);
            }
            lu4 lu4VarB2 = pk6.b(lu4VarB, false, (z83) objO3);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarB2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                e04Var = e04Var2;
                ra3Var2.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA2);
            t58.e(xj1Var3, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var2, ra3Var2);
            xj1 xj1Var5 = xj1Var;
            t58.e(xj1Var5, ra3Var2, lu4VarD4);
            lu4 lu4VarJ = ze9.j(nt6.c(g96.b(iu4Var2, 1.0f), 1.0f), 32.0f, 16.0f);
            f96 f96VarA3 = e96.a(i18.f, a30Var2, ra3Var2, 6);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarJ);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA3);
            t58.e(xj1Var3, ra3Var2, qk5VarL4);
            hi0.r(iHashCode4, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var5, ra3Var2, lu4VarD5);
            mo6 mo6Var = sq1.Z.U;
            ra3Var2.a0(93205216);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ch5 ch5Var = (ch5) it.next();
                lu4 lu4VarI = nt6.i(iu4Var2, st6.x);
                Iterator it2 = it;
                if (((Boolean) ch5Var.V).booleanValue()) {
                    float f2 = gn1.a;
                    f = 1.0f;
                } else {
                    float f3 = gn1.a;
                    f = 0.5f;
                }
                iu4 iu4Var3 = iu4Var2;
                lu4 lu4VarD6 = r48.d(s1a.a(lu4VarI, f), j2, mo6Var);
                mo6 mo6Var2 = mo6Var;
                Object objO4 = ra3Var2.O();
                if (objO4 == lo8Var2) {
                    objO4 = new ib4(7);
                    ra3Var2.k0(objO4);
                }
                lu4 lu4VarA = pk6.a(lu4VarD6, (z83) objO4);
                sn4 sn4VarD = o70.d(ro3.Z, false);
                lo8 lo8Var3 = lo8Var2;
                int iHashCode5 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL5 = ra3Var2.l();
                lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarA);
                qk1.h.getClass();
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var4, ra3Var2, sn4VarD);
                t58.e(xj1Var3, ra3Var2, qk5VarL5);
                hi0.r(iHashCode5, ra3Var2, xj1Var2, ra3Var2);
                t58.e(xj1Var5, ra3Var2, lu4VarD7);
                uq3.a(no8.e(((Number) ch5Var.U).intValue(), ra3Var2, 6), null, null, j, ra3Var2, ((i5 << 3) & 7168) | 48, 4);
                ra3Var2.p(true);
                xj1Var5 = xj1Var5;
                iu4Var2 = iu4Var3;
                e04Var = e04Var;
                it = it2;
                mo6Var = mo6Var2;
                lo8Var2 = lo8Var3;
            }
            xj1 xj1Var6 = xj1Var5;
            iu4 iu4Var4 = iu4Var2;
            e04 e04Var3 = e04Var;
            ra3Var2.p(false);
            ra3Var2.p(true);
            lu4 lu4VarR = nt6.r(nt6.b(iu4Var4, 1.0f));
            f96 f96VarA4 = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarR);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var3);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var4, ra3Var2, f96VarA4);
            t58.e(xj1Var3, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var2, ra3Var2);
            t58.e(xj1Var6, ra3Var2, lu4VarD8);
            m7a m7aVar = m7a.h0;
            i07 i07Var2 = jn4.a;
            long j3 = ((hn4) ra3Var2.j(i07Var2)).a.B;
            int i6 = st6.a;
            m7aVar.n(ln8.e(nt6.n(nt6.e(iu4Var4, 40.0f), 2.0f), t86.a(100)), 0.0f, j3, ra3Var2, 3072);
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, ze9.k(iu4Var4, 16.0f, 0.0f, 2), ((hn4) ra3Var2.j(i07Var2)).a.B, ra3Var2, 432, 0);
            uq1.s(ra3Var2, true, true, true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: dk4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    lk4.a(i, list, j, j2, x83Var, x83Var2, x83Var3, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final long j, final long j2, final x83 x83Var, ra3 ra3Var, final int i) {
        e04 e04Var;
        e04 e04Var2;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        ra3Var2.c0(-2117363364);
        int i2 = i | (ra3Var2.e(j) ? 4 : 2) | (ra3Var2.e(j2) ? 32 : 16) | (ra3Var2.h(x83Var) ? 256 : 128);
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            String strC = p6a.c(R.string.helpful_tips_small_title, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 22.0f, 16.0f, 0.0f, 8);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var3 = u64.M0;
            if (z) {
                ra3Var2.k(e04Var3);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
            ra3Var2.e0();
            if (ra3Var2.S) {
                e04Var = e04Var3;
                ra3Var2.k(e04Var);
            } else {
                e04Var = e04Var3;
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            e04 e04Var4 = e04Var;
            nc7.b(strC, ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 8.0f, 0.0f, 0.0f, 0.0f, 14), p58.f(ra3Var2).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var, 0, 0, 131064);
            ra3Var.p(true);
            lu4 lu4VarD3 = r48.d(ln8.e(nt6.f(nt6.c(ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13), 1.0f), 88.0f, Float.NaN), t86.b(20.0f)), p58.f(ra3Var).D, ej9.a);
            boolean z2 = (i2 & 896) == 256;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new xs1(24, x83Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarK = ze9.k(u58.b(lu4VarD3, false, null, null, (x83) objO, 15), 0.0f, 16.0f, 1);
            boolean zF = ra3Var.f(strC);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                objO2 = new m5(strC, 20);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = pk6.b(lu4VarK, false, (z83) objO2);
            a30 a30Var2 = ro3.f0;
            f96 f96VarA2 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var2 = e04Var4;
                ra3Var.k(e04Var2);
            } else {
                e04Var2 = e04Var4;
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            lu4 lu4VarD5 = r48.d(nt6.i(ze9.l(iu4Var, 32.0f, 16.0f, 24.0f, 16.0f), st6.x), j2, sq1.Z.U);
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new ib4(6);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarA = pk6.a(lu4VarD5, (z83) objO3);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD6 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var2);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD6);
            uq3.a(no8.e(R.drawable.ic_hint_sparkle, ra3Var, 6), null, null, j, ra3Var, ((i2 << 9) & 7168) | 48, 4);
            ra3Var.p(true);
            lu4 lu4VarB2 = g96.b(nt6.p(ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11), 3), 1.0f);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode5 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL5 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarB2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var2);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL5);
            hi0.r(iHashCode5, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD7);
            nc7.b(p6a.c(R.string.helpful_tips_title, ra3Var), nt6.p(iu4Var, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 48, 0, 131064);
            lu4 lu4VarP2 = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2);
            nc7.b(p6a.c(R.string.helpful_tips_description, ra3Var), lu4VarP2, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            lu4 lu4VarR = nt6.r(nt6.b(iu4Var, 1.0f));
            f96 f96VarA3 = e96.a(isVar, a30Var2, ra3Var2, 48);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarR);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA3);
            t58.e(xj1Var2, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD8);
            m7a.h0.n(ln8.e(nt6.n(nt6.e(iu4Var, 40.0f), 2.0f), t86.a(100)), 0.0f, p58.f(ra3Var2).B, ra3Var2, 3072);
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, ze9.k(iu4Var, 16.0f, 0.0f, 2), p58.f(ra3Var2).B, ra3Var2, 432, 0);
            uq1.s(ra3Var2, true, true, true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(j, j2, x83Var, i) { // from class: ck4
                public final /* synthetic */ long U;
                public final /* synthetic */ long V;
                public final /* synthetic */ x83 W;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    lk4.b(this.U, this.V, this.W, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(final al4 al4Var, final q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        q05 q05Var2 = q05Var;
        ra3Var.c0(-717946486);
        int i2 = i | (ra3Var.h(al4Var) ? 4 : 2) | (ra3Var.h(q05Var2) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            i07 i07Var = id.b;
            final Context context = (Context) ra3Var.j(i07Var);
            final boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            final oy4 oy4VarC = a5a.c(al4Var.c, ra3Var);
            final oy4 oy4VarC2 = a5a.c(al4Var.h, ra3Var);
            final oy4 oy4VarC3 = a5a.c(al4Var.d, ra3Var);
            xl4.b(al4Var.f, q05Var2, ra3Var, i2 & 112);
            Context context2 = (Context) ra3Var.j(i07Var);
            boolean zF = ra3Var.f(GlobalActionBarService.class);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = a5a.k(Boolean.valueOf(xq7.F(context2)));
                ra3Var.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            float f = gn1.a;
            boolean zF2 = ra3Var.f(oy4Var);
            Object objO2 = ra3Var.O();
            if (zF2 || objO2 == lo8Var) {
                objO2 = new l84(oy4Var, 22);
                ra3Var.k0(objO2);
            }
            xq7.a((x83) objO2, ra3Var, 0);
            boolean zH = ra3Var.h(GlobalActionBarService.class) | ra3Var.f(oy4Var) | ra3Var.h(context2);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new td0(oy4Var, context2, 6);
                ra3Var.k0(objO3);
            }
            xq7.c((x83) objO3, ra3Var, 0);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                String str = Build.MANUFACTURER;
                objO4 = Boolean.valueOf(y27.n(str, "Xiaomi", true) || y27.n(str, "poco", true));
                ra3Var.k0(objO4);
            }
            final boolean zBooleanValue2 = ((Boolean) objO4).booleanValue();
            Context context3 = (Context) ra3Var.j(i07Var);
            Object objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                String str2 = Build.MANUFACTURER;
                objO5 = Boolean.valueOf(y27.n(str2, "Xiaomi", true) || y27.n(str2, "poco", true));
                ra3Var.k0(objO5);
            }
            boolean zBooleanValue3 = ((Boolean) objO5).booleanValue();
            Object objO6 = ra3Var.O();
            if (objO6 == lo8Var) {
                objO6 = a5a.k(Boolean.valueOf(zBooleanValue3 && !xq7.G(context3)));
                ra3Var.k0(objO6);
            }
            final oy4 oy4Var2 = (oy4) objO6;
            boolean zH2 = ra3Var.h(context3);
            Object objO7 = ra3Var.O();
            if (zH2 || objO7 == lo8Var) {
                objO7 = new lq0(oy4Var2, zBooleanValue3, context3, 5);
                ra3Var.k0(objO7);
            }
            xq7.c((x83) objO7, ra3Var, 0);
            final oy4 oy4VarC4 = a5a.c(al4Var.k, ra3Var);
            final oy4 oy4VarC5 = a5a.c(al4Var.j, ra3Var);
            final oy4 oy4VarC6 = a5a.c(al4Var.l, ra3Var);
            final oy4 oy4VarC7 = a5a.c(al4Var.m, ra3Var);
            final oy4 oy4VarC8 = a5a.c(al4Var.n, ra3Var);
            oy4 oy4VarC9 = a5a.c(al4Var.s, ra3Var);
            final oy4 oy4VarC10 = a5a.c(al4Var.o, ra3Var);
            final oy4 oy4VarC11 = a5a.c(al4Var.p, ra3Var);
            final oy4 oy4VarC12 = a5a.c(al4Var.q, ra3Var);
            final oy4 oy4VarC13 = a5a.c(al4Var.r, ra3Var);
            Object objO8 = ra3Var.O();
            if (objO8 == lo8Var) {
                objO8 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO8);
            }
            final oy4 oy4Var3 = (oy4) objO8;
            Object objO9 = ra3Var.O();
            if (objO9 == lo8Var) {
                objO9 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO9);
            }
            final oy4 oy4Var4 = (oy4) objO9;
            Object objO10 = ra3Var.O();
            if (objO10 == lo8Var) {
                objO10 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO10);
            }
            final oy4 oy4Var5 = (oy4) objO10;
            Object objO11 = ra3Var.O();
            if (objO11 == lo8Var) {
                objO11 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO11);
            }
            final oy4 oy4Var6 = (oy4) objO11;
            Object value = oy4VarC9.getValue();
            boolean zF3 = ra3Var.f(oy4VarC9);
            Object objO12 = ra3Var.O();
            if (zF3 || objO12 == lo8Var) {
                objO12 = new i80(oy4VarC9, oy4Var3, oy4Var4, oy4Var5, oy4Var6, null, 1);
                ra3Var.k0(objO12);
            }
            f79.c((n93) objO12, ra3Var, value);
            o93 o93Var = new o93() { // from class: zj4
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    Integer num;
                    Object objL;
                    boolean z;
                    ik ikVar;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    Integer numValueOf = Integer.valueOf(R.drawable.ic_charging_2);
                    ((ih1) obj).getClass();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
                        int i3 = st6.a;
                        lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                        f96 f96VarA = e96.a(i18.d, ro3.e0, ra3Var3, 6);
                        int iHashCode = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL = ra3Var3.l();
                        lu4 lu4VarD = x29.d(ra3Var3, lu4VarE);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(u64.M0);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(m7a.a0, ra3Var3, f96VarA);
                        t58.e(m7a.Z, ra3Var3, qk5VarL);
                        t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                        t58.d(ra3Var3);
                        t58.e(m7a.Y, ra3Var3, lu4VarD);
                        lu4 lu4VarP = nt6.p(ze9.m(nt6.b(g96.b(nt6.c(iu4Var, 1.0f), 1.0f), 1.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2);
                        String strC = p6a.c(R.string.main_screen_title, ra3Var3);
                        i07 i07Var2 = jn4.a;
                        nc7.b(strC, lu4VarP, ((hn4) ra3Var3.j(i07Var2)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(i07Var2)).b.g, ra3Var3, 1572864, 0, 131000);
                        s86 s86VarA = t86.a(100);
                        boolean z2 = !((Boolean) oy4VarC.getValue()).booleanValue();
                        lu4 lu4VarF = j33.f(nt6.p(iu4Var, 3));
                        final al4 al4Var2 = al4Var;
                        do4.e(z2, lu4VarF, null, null, null, i29.c(716033150, new d71(24, s86VarA, al4Var2), ra3Var3), ra3Var3, 1572870, 28);
                        ra3Var3.p(true);
                        qz6 qz6Var = oy4VarC10;
                        boolean zBooleanValue4 = ((Boolean) qz6Var.getValue()).booleanValue();
                        qz6 qz6Var2 = oy4VarC11;
                        boolean zBooleanValue5 = ((Boolean) qz6Var2.getValue()).booleanValue();
                        qz6 qz6Var3 = oy4VarC12;
                        boolean zBooleanValue6 = ((Boolean) qz6Var3.getValue()).booleanValue();
                        qz6 qz6Var4 = oy4VarC13;
                        boolean zBooleanValue7 = ((Boolean) qz6Var4.getValue()).booleanValue();
                        final boolean z3 = zBooleanValue;
                        boolean zG = ra3Var3.g(zBooleanValue4) | ra3Var3.g(z3) | ra3Var3.g(zBooleanValue5) | ra3Var3.g(zBooleanValue6) | ra3Var3.g(zBooleanValue7);
                        Object objO13 = ra3Var3.O();
                        lo8 lo8Var2 = wk1.a;
                        if (zG || objO13 == lo8Var2) {
                            num = numValueOf;
                            objL = qz8.l(new ch5(num, qz6Var.getValue()), new ch5(Integer.valueOf(R.drawable.ic_bluetooth), qz6Var2.getValue()), new ch5(Integer.valueOf(R.drawable.ic_wifi_simple), qz6Var3.getValue()), new ch5(Integer.valueOf(R.drawable.ic_vibration), qz6Var4.getValue()));
                            ra3Var3.k0(objL);
                        } else {
                            objL = objO13;
                            num = numValueOf;
                        }
                        final List list = (List) objL;
                        oy4 oy4Var7 = oy4Var3;
                        boolean zBooleanValue8 = ((Boolean) oy4Var7.getValue()).booleanValue();
                        oy4 oy4Var8 = oy4Var4;
                        boolean zBooleanValue9 = ((Boolean) oy4Var8.getValue()).booleanValue();
                        oy4 oy4Var9 = oy4Var5;
                        boolean zBooleanValue10 = ((Boolean) oy4Var9.getValue()).booleanValue();
                        oy4 oy4Var10 = oy4Var6;
                        boolean zG2 = ra3Var3.g(((Boolean) oy4Var10.getValue()).booleanValue()) | ra3Var3.g(z3) | ra3Var3.g(zBooleanValue8) | ra3Var3.g(zBooleanValue9) | ra3Var3.g(zBooleanValue10);
                        Object objO14 = ra3Var3.O();
                        if (zG2 || objO14 == lo8Var2) {
                            pd4 pd4VarG = qz8.g();
                            pd4VarG.add(new ch5(Integer.valueOf(R.drawable.ic_player), oy4Var7.getValue()));
                            pd4VarG.add(new ch5(Integer.valueOf(R.drawable.ic_volume_outline), oy4Var9.getValue()));
                            pd4VarG.add(new ch5(Integer.valueOf(R.drawable.ic_download), oy4Var10.getValue()));
                            pd4VarG.add(new ch5(num, oy4Var8.getValue()));
                            objO14 = qz8.f(pd4VarG);
                            ra3Var3.k0(objO14);
                        }
                        final List list2 = (List) objO14;
                        final List listL = qz8.l(new ch5(Integer.valueOf(R.drawable.ic_tap_gesture), oy4VarC4.getValue()), new ch5(Integer.valueOf(R.drawable.ic_gesture_test_4), oy4VarC5.getValue()), new ch5(Integer.valueOf(R.drawable.ic_swipe_left_2), oy4VarC6.getValue()), new ch5(Integer.valueOf(R.drawable.ic_swipe_right_2), oy4VarC7.getValue()));
                        final oy4 oy4VarC14 = a5a.c(al4Var2.i, ra3Var3);
                        Object objO15 = ra3Var3.O();
                        rp1 rp1Var = null;
                        if (objO15 == lo8Var2) {
                            objO15 = a5a.k(null);
                            ra3Var3.k0(objO15);
                        }
                        final oy4 oy4Var11 = (oy4) objO15;
                        Object objO16 = ra3Var3.O();
                        if (objO16 == lo8Var2) {
                            objO16 = a5a.k(Boolean.FALSE);
                            ra3Var3.k0(objO16);
                        }
                        final oy4 oy4Var12 = (oy4) objO16;
                        List list3 = (List) oy4VarC14.getValue();
                        Object objO17 = ra3Var3.O();
                        if (objO17 == lo8Var2) {
                            objO17 = new nr(oy4Var12, oy4Var11, rp1Var, 1);
                            ra3Var3.k0(objO17);
                        }
                        f79.c((n93) objO17, ra3Var3, list3);
                        List list4 = (List) oy4Var11.getValue();
                        if (list4 == null && (list4 = (List) oy4VarC14.getValue()) == null) {
                            list4 = kr2.U;
                        }
                        final dt7 dt7Var = (dt7) ra3Var3.j(xq7.f);
                        v94 v94VarA = y94.a(0, 0, 3, ra3Var3);
                        boolean zF4 = ra3Var3.f(oy4VarC14) | ra3Var3.h(dt7Var);
                        Object objO18 = ra3Var3.O();
                        if (zF4 || objO18 == lo8Var2) {
                            objO18 = new jk4(dt7Var, oy4Var11, oy4VarC14, null);
                            ra3Var3.k0(objO18);
                        }
                        p93 p93Var = (p93) objO18;
                        v94VarA.getClass();
                        p93Var.getClass();
                        ra3Var3.a0(-645045624);
                        wf5 wf5Var = new wf5(0.0f, 0.0f, 0.0f, 0.0f);
                        ra3Var3.a0(1347434050);
                        boolean zF5 = ra3Var3.f(v94VarA);
                        Object objO19 = ra3Var3.O();
                        if (zF5 || objO19 == lo8Var2) {
                            z = false;
                            objO19 = new z36(v94VarA, 0);
                            ra3Var3.k0(objO19);
                        } else {
                            z = false;
                        }
                        x83 x83Var = (x83) objO19;
                        ra3Var3.p(z);
                        x83Var.getClass();
                        ra3Var3.a0(996643712);
                        Object objO20 = ra3Var3.O();
                        if (objO20 == lo8Var2) {
                            pl1 pl1Var = new pl1(f79.j(ra3Var3));
                            ra3Var3.k0(pl1Var);
                            objO20 = pl1Var;
                        }
                        gr1 gr1Var = ((pl1) objO20).U;
                        oy4 oy4VarN = a5a.n(x83Var, ra3Var3);
                        oy4 oy4VarN2 = a5a.n(100L, ra3Var3);
                        ra3Var3.a0(1852585201);
                        boolean zE = ra3Var3.e(100L) | ra3Var3.f(v94VarA) | ra3Var3.f(gr1Var);
                        Object objO21 = ra3Var3.O();
                        if (zE || objO21 == lo8Var2) {
                            objO21 = new sf6(v94VarA, gr1Var, new n36(2, oy4VarN, oy4VarN2));
                            ra3Var3.k0(objO21);
                        }
                        sf6 sf6Var = (sf6) objO21;
                        ra3Var3.p(false);
                        ra3Var3.p(false);
                        dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
                        float fC = dc2Var.C(48.0f);
                        Object objO22 = ra3Var3.O();
                        if (objO22 == lo8Var2) {
                            pl1 pl1Var2 = new pl1(f79.j(ra3Var3));
                            ra3Var3.k0(pl1Var2);
                            objO22 = pl1Var2;
                        }
                        gr1 gr1Var2 = ((pl1) objO22).U;
                        oy4 oy4VarN3 = a5a.n(p93Var, ra3Var3);
                        d64 d64Var = (d64) ra3Var3.j(ol1.n);
                        j jVar = new j(dc2Var.C(ze9.g(wf5Var, d64Var)), dc2Var.C(ze9.f(wf5Var, d64Var)), dc2Var.C(0.0f), dc2Var.C(0.0f));
                        ra3Var3.a0(1347465600);
                        boolean zF6 = ra3Var3.f(v94VarA);
                        Object objO23 = ra3Var3.O();
                        if (zF6 || objO23 == lo8Var2) {
                            objO23 = new z36(v94VarA, 1);
                            ra3Var3.k0(objO23);
                        }
                        ra3Var3.p(false);
                        mc2 mc2VarE = a5a.e((x83) objO23);
                        vd5 vd5Var = (vd5) mc2VarE.getValue();
                        ra3Var3.a0(1347468268);
                        boolean zF7 = ra3Var3.f(wf5Var) | ra3Var3.f(gr1Var2) | ra3Var3.f(v94VarA) | ra3Var3.c(48.0f) | ra3Var3.f(sf6Var) | ra3Var3.f(vd5Var);
                        Object objO24 = ra3Var3.O();
                        if (zF7 || objO24 == lo8Var2) {
                            int iOrdinal = ((vd5) mc2VarE.getValue()).ordinal();
                            if (iOrdinal == 0) {
                                ikVar = ik.Y;
                            } else {
                                if (iOrdinal != 1) {
                                    ev2.m();
                                    return null;
                                }
                                ikVar = ik.Z;
                            }
                            ik ikVar2 = ikVar;
                            sf6Var.getClass();
                            d64Var.getClass();
                            objO24 = new b46(new s94(v94VarA), gr1Var2, oy4VarN3, fC, jVar, sf6Var, d64Var, ikVar2);
                            ra3Var3.k0(objO24);
                        }
                        final b46 b46Var = (b46) objO24;
                        ra3Var3.p(false);
                        ra3Var3.p(false);
                        Object objO25 = ra3Var3.O();
                        if (objO25 == lo8Var2) {
                            objO25 = a5a.k(Boolean.TRUE);
                            ra3Var3.k0(objO25);
                        }
                        oy4 oy4Var13 = (oy4) objO25;
                        Boolean bool = (Boolean) oy4Var12.getValue();
                        bool.getClass();
                        Object objO26 = ra3Var3.O();
                        if (objO26 == lo8Var2) {
                            objO26 = new hn3(oy4Var12, oy4Var13, null, 5);
                            ra3Var3.k0(objO26);
                        }
                        f79.c((n93) objO26, ra3Var3, bool);
                        lu4 lu4VarE2 = ((Boolean) oy4Var13.getValue()).booleanValue() ? ln8.e(iu4Var, new ah7(st6.d / 2.0f, true)) : iu4Var;
                        z20 z20Var = ro3.i0;
                        wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var3) + 98.0f, 7);
                        final qz6 qz6Var5 = oy4Var2;
                        boolean zF8 = ra3Var3.f(qz6Var5);
                        final Context context4 = context;
                        boolean zH3 = zF8 | ra3Var3.h(context4);
                        final qz6 qz6Var6 = oy4Var;
                        boolean zF9 = zH3 | ra3Var3.f(qz6Var6) | ra3Var3.h(list4) | ra3Var3.f(b46Var) | ra3Var3.h(dt7Var) | ra3Var3.f(oy4VarC14) | ra3Var3.h(al4Var2) | ra3Var3.h(list) | ra3Var3.g(z3);
                        final q05 q05Var3 = q05Var;
                        boolean zH4 = zF9 | ra3Var3.h(q05Var3) | ra3Var3.h(list2) | ra3Var3.f(listL);
                        final qz6 qz6Var7 = oy4VarC8;
                        boolean zF10 = zH4 | ra3Var3.f(qz6Var7);
                        final qz6 qz6Var8 = oy4VarC3;
                        boolean zF11 = zF10 | ra3Var3.f(qz6Var8);
                        final qz6 qz6Var9 = oy4VarC2;
                        boolean zF12 = zF11 | ra3Var3.f(qz6Var9);
                        Object objO27 = ra3Var3.O();
                        if (zF12 || objO27 == lo8Var2) {
                            final boolean z4 = zBooleanValue2;
                            final List list5 = list4;
                            objO27 = new z83() { // from class: fk4
                                @Override // defpackage.z83
                                public final Object n(Object obj4) {
                                    j94 j94Var = (j94) obj4;
                                    j94Var.getClass();
                                    j94.g(j94Var, "top_anchor", r19.a, 2);
                                    iu4 iu4Var2 = iu4.b;
                                    boolean z5 = z4;
                                    final Context context5 = context4;
                                    final int i4 = 1;
                                    if (z5) {
                                        final int i5 = 0;
                                        q6a.c(j94Var, ((Boolean) qz6Var5.getValue()).booleanValue(), x79.f(iu4Var2, 14.0f, 0.0f, 0.0f, 14), new ij1(116447638, true, new n93() { // from class: gk4
                                            @Override // defpackage.n93
                                            public final Object k(Object obj5, Object obj6) {
                                                int i6 = i5;
                                                mm7 mm7Var = mm7.a;
                                                lo8 lo8Var3 = wk1.a;
                                                Context context6 = context5;
                                                ra3 ra3Var4 = (ra3) obj5;
                                                int iIntValue2 = ((Integer) obj6).intValue();
                                                switch (i6) {
                                                    case 0:
                                                        if (!ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            ra3Var4.U();
                                                        } else {
                                                            Integer numValueOf2 = Integer.valueOf(R.string.app_settings_app_battery_optimization_description);
                                                            boolean zH5 = ra3Var4.h(context6);
                                                            Object objO28 = ra3Var4.O();
                                                            if (zH5 || objO28 == lo8Var3) {
                                                                objO28 = new v1(context6, 4);
                                                                ra3Var4.k0(objO28);
                                                            }
                                                            lk4.e(R.string.app_settings_app_battery_optimization, numValueOf2, (x83) objO28, ra3Var4, 0);
                                                        }
                                                        break;
                                                    default:
                                                        if (!ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                            ra3Var4.U();
                                                        } else {
                                                            Integer numValueOf3 = Integer.valueOf(R.string.main_screen_service_not_running_description_2);
                                                            boolean zH6 = ra3Var4.h(context6);
                                                            Object objO29 = ra3Var4.O();
                                                            if (zH6 || objO29 == lo8Var3) {
                                                                objO29 = new v1(context6, 5);
                                                                ra3Var4.k0(objO29);
                                                            }
                                                            lk4.e(R.string.main_screen_service_not_running, numValueOf3, (x83) objO29, ra3Var4, 0);
                                                        }
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }));
                                    }
                                    q6a.c(j94Var, !((Boolean) qz6Var6.getValue()).booleanValue(), x79.f(iu4Var2, 14.0f, 0.0f, 0.0f, 14), new ij1(202981755, true, new n93() { // from class: gk4
                                        @Override // defpackage.n93
                                        public final Object k(Object obj5, Object obj6) {
                                            int i6 = i4;
                                            mm7 mm7Var = mm7.a;
                                            lo8 lo8Var3 = wk1.a;
                                            Context context6 = context5;
                                            ra3 ra3Var4 = (ra3) obj5;
                                            int iIntValue2 = ((Integer) obj6).intValue();
                                            switch (i6) {
                                                case 0:
                                                    if (!ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        ra3Var4.U();
                                                    } else {
                                                        Integer numValueOf2 = Integer.valueOf(R.string.app_settings_app_battery_optimization_description);
                                                        boolean zH5 = ra3Var4.h(context6);
                                                        Object objO28 = ra3Var4.O();
                                                        if (zH5 || objO28 == lo8Var3) {
                                                            objO28 = new v1(context6, 4);
                                                            ra3Var4.k0(objO28);
                                                        }
                                                        lk4.e(R.string.app_settings_app_battery_optimization, numValueOf2, (x83) objO28, ra3Var4, 0);
                                                    }
                                                    break;
                                                default:
                                                    if (!ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                        ra3Var4.U();
                                                    } else {
                                                        Integer numValueOf3 = Integer.valueOf(R.string.main_screen_service_not_running_description_2);
                                                        boolean zH6 = ra3Var4.h(context6);
                                                        Object objO29 = ra3Var4.O();
                                                        if (zH6 || objO29 == lo8Var3) {
                                                            objO29 = new v1(context6, 5);
                                                            ra3Var4.k0(objO29);
                                                        }
                                                        lk4.e(R.string.main_screen_service_not_running, numValueOf3, (x83) objO29, ra3Var4, 0);
                                                    }
                                                    break;
                                            }
                                            return mm7Var;
                                        }
                                    }));
                                    j94.g(j94Var, "hint", r19.b, 2);
                                    ib4 ib4Var = new ib4(9);
                                    List list6 = list5;
                                    int size = list6.size();
                                    i5 i5Var = new i5(23, ib4Var, list6);
                                    j5 j5Var = new j5(13, list6);
                                    b46 b46Var2 = b46Var;
                                    dt7 dt7Var2 = dt7Var;
                                    oy4 oy4Var14 = oy4VarC14;
                                    al4 al4Var3 = al4Var2;
                                    oy4 oy4Var15 = oy4Var12;
                                    oy4 oy4Var16 = oy4Var11;
                                    List list7 = list;
                                    boolean z6 = z3;
                                    q05 q05Var4 = q05Var3;
                                    j94Var.h(size, i5Var, j5Var, new ij1(802480018, true, new kk4(list6, b46Var2, dt7Var2, oy4Var14, al4Var3, oy4Var15, oy4Var16, list7, z6, q05Var4, list2, listL, qz6Var7)));
                                    if (qz6Var8.getValue() == oy3.V) {
                                        q6a.c(j94Var, !((Boolean) qz6Var9.getValue()).booleanValue(), iu4Var2, new ij1(1133886413, true, new fn(z6, q05Var4, 4)));
                                    }
                                    return mm7.a;
                                }
                            };
                            ra3Var3.k0(objO27);
                        }
                        s8a.a(lu4VarE2, v94VarA, wf5VarD, null, z20Var, null, false, null, (z83) objO27, ra3Var3, 196608, 472);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            };
            q05Var2 = q05Var;
            ra3Var2 = ra3Var;
            g69.b(i29.c(-1088075710, o93Var, ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, al4Var, q05Var2, 24);
        }
    }

    public static final void d(final boolean z, final long j, final long j2, final x83 x83Var, final x83 x83Var2, final x83 x83Var3, ra3 ra3Var, final int i) {
        int i2;
        e04 e04Var;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var2.c0(-1064571698);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.e(j2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.h(x83Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var2.h(x83Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var2.h(x83Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var2.R(i2 & 1, (74899 & i2) != 74898)) {
            String strC = p6a.c(R.string.notifications_category, ra3Var2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(iu4Var, 16.0f, 22.0f, 16.0f, 0.0f, 8);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarM);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z2) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            nc7.b(strC, ze9.m(nt6.p(g96.b(iu4Var, 1.0f), 3), 8.0f, 0.0f, 0.0f, 0.0f, 14), p58.f(ra3Var2).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).h, ra3Var, 0, 0, 131064);
            lu4 lu4VarE = ln8.e(nt6.r(ze9.m(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 11)), t86.a(100));
            a30 a30Var2 = ro3.f0;
            lu4 lu4VarP2 = nt6.p(lu4VarE, 2);
            boolean z3 = (57344 & i2) == 16384;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                objO = new xs1(27, x83Var2);
                ra3Var.k0(objO);
            }
            nc7.b(p6a.c(R.string.dialog_guide_title, ra3Var), ze9.k(w2a.c(lu4VarP2, (x83) objO, ra3Var), 8.0f, 0.0f, 2), p58.f(ra3Var).f, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 0, 0, 131064);
            ra3Var.p(true);
            lu4 lu4VarF = nt6.f(nt6.c(ze9.m(iu4Var, 0.0f, 14.0f, 0.0f, 0.0f, 13), 1.0f), 88.0f, Float.NaN);
            lu4VarF.getClass();
            x83Var3.getClass();
            lu4 lu4VarD3 = r48.d(ln8.e(j89.b(lu4VarF, new cq0(3, x83Var3)), t86.b(20.0f)), p58.f(ra3Var).D, ej9.a);
            boolean z4 = (i2 & 7168) == 2048;
            Object objO2 = ra3Var.O();
            if (z4 || objO2 == lo8Var) {
                objO2 = new xs1(28, x83Var);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarK = ze9.k(u58.b(lu4VarD3, false, null, null, (x83) objO2, 15), 0.0f, 16.0f, 1);
            boolean zF = ra3Var.f(strC);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new m5(strC, 22);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB = pk6.b(lu4VarK, false, (z83) objO3);
            f96 f96VarA2 = e96.a(isVar, a30Var2, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var = e04Var2;
                ra3Var.k(e04Var);
            } else {
                e04Var = e04Var2;
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            lu4 lu4VarI = nt6.i(ze9.l(iu4Var, 32.0f, 16.0f, 24.0f, 16.0f), st6.x);
            float f = gn1.a;
            lu4 lu4VarD5 = r48.d(s1a.a(lu4VarI, z ? 1.0f : 0.5f), j2, sq1.Z.U);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new ib4(8);
                ra3Var.k0(objO4);
            }
            lu4 lu4VarA = pk6.a(lu4VarD5, (z83) objO4);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode4 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL4 = ra3Var.l();
            lu4 lu4VarD6 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD);
            t58.e(xj1Var2, ra3Var, qk5VarL4);
            hi0.r(iHashCode4, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD6);
            e04 e04Var3 = e04Var;
            uq3.a(no8.e(R.drawable.ic_notification, ra3Var, 6), null, null, j, ra3Var, ((i2 << 6) & 7168) | 48, 4);
            ra3Var.p(true);
            lu4 lu4VarB2 = g96.b(nt6.p(s1a.a(ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11), z ? 1.0f : 0.5f), 3), 1.0f);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode5 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL5 = ra3Var.l();
            lu4 lu4VarD7 = x29.d(ra3Var, lu4VarB2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var3);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL5);
            hi0.r(iHashCode5, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD7);
            nc7.b(p6a.c(R.string.notifications_title, ra3Var), nt6.p(iu4Var, 2), p58.f(ra3Var).z, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).h, ra3Var, 48, 0, 131064);
            lu4 lu4VarP3 = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2);
            nc7.b(p6a.c(R.string.notifications_description, ra3Var), lu4VarP3, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            lu4 lu4VarR = nt6.r(nt6.b(iu4Var, 1.0f));
            f96 f96VarA3 = e96.a(isVar, a30Var2, ra3Var2, 48);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarR);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var3);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA3);
            t58.e(xj1Var2, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD8);
            m7a.h0.n(ln8.e(nt6.n(nt6.e(iu4Var, 40.0f), 2.0f), t86.a(100)), 0.0f, p58.f(ra3Var2).B, ra3Var2, 3072);
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, ze9.k(iu4Var, 16.0f, 0.0f, 2), p58.f(ra3Var2).B, ra3Var2, 432, 0);
            uq1.s(ra3Var2, true, true, true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ek4
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    lk4.d(z, j, j2, x83Var, x83Var2, x83Var3, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(int i, Integer num, x83 x83Var, ra3 ra3Var, int i2) {
        x83Var.getClass();
        ra3Var.c0(-524743881);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.f(num) ? 32 : 16) | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            u65 u65Var = new u65(fg1Var.y, fg1Var.z, fg1Var.x, fg1Var.w);
            String strC = p6a.c(i, ra3Var);
            ra3Var.a0(1036241425);
            String strC2 = p6a.c(num.intValue(), ra3Var);
            ra3Var.p(false);
            l59.b(u65Var, R.drawable.ic_warning_1, strC, strC2, null, null, x83Var, null, ra3Var, (i3 << 12) & 3670016, 176);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(i, num, x83Var, i2, 12);
        }
    }
}
