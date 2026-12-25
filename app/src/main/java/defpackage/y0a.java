package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(final int i, final int i2, final int i3, final int i4, final int i5, z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i6) {
        z83 z83Var2;
        int i7;
        boolean z;
        final z83 z83Var3 = z83Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-577004840);
        int i8 = (ra3Var2.d(i) ? 32 : 16) | i6;
        if ((i6 & 384) == 0) {
            i8 |= ra3Var2.d(i2) ? 256 : 128;
        }
        int i9 = i8 | (ra3Var2.d(i3) ? 2048 : 1024);
        if ((i6 & 24576) == 0) {
            i9 |= ra3Var2.d(i4) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i9 |= ra3Var2.d(i5) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i10 = i9 | (ra3Var2.h(z83Var3) ? 1048576 : 524288) | (ra3Var2.h(x83Var) ? 8388608 : 4194304);
        if (ra3Var2.R(i10 & 1, (4793491 & i10) != 4793490)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var2.k(e04Var);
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
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14);
            String strC = p6a.c(i, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM2, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            nc7.b(String.valueOf(i3), ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var.j(i07Var)).a.B, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            h5a.b(ra3Var, g96.b(iu4Var, 1.0f));
            do4.e(i3 != i2, null, mn1.s, mn1.t, null, i29.c(-1265896474, new kq0(7, x83Var), ra3Var), ra3Var, 1572870, 18);
            ra3Var.p(true);
            lu4 lu4VarM3 = ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8);
            f96 f96VarA2 = e96.a(isVar, ro3.f0, ra3Var, 48);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarM3);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            int iMin = Math.min(i4, i5);
            int iMax = Math.max(i4, i5);
            int i11 = i10 & 7168;
            int i12 = i10 & 3670016;
            boolean zD = ra3Var.d(iMin) | (i11 == 2048) | (i12 == 1048576);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                z83Var2 = z83Var;
                i7 = 0;
                objO = new kg6(i3, iMin, 0, z83Var2);
                ra3Var.k0(objO);
            } else {
                z83Var2 = z83Var;
                i7 = 0;
            }
            s79.a(R.drawable.ic_minus, R.string.accessibility_decrease, (x83) objO, ra3Var, i7);
            be1 be1Var = new be1(iMin, iMax);
            lu4 lu4VarB = g96.b(ze9.k(iu4Var, 14.0f, 0.0f, 2), 1.0f);
            float fFloatValue = ((Number) xu9.f(Float.valueOf(i3), be1Var)).floatValue();
            int i13 = (iMax - iMin) - 1;
            if (i13 < 0) {
                i13 = 0;
            }
            boolean z3 = i12 == 1048576;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new xd4(10, z83Var2);
                ra3Var.k0(objO2);
            }
            z83Var3 = z83Var;
            ru6.a(fFloatValue, (z83) objO2, lu4VarB, false, be1Var, i13, null, null, ra3Var, 0, 456);
            ra3Var2 = ra3Var;
            boolean zD2 = ra3Var2.d(iMax) | (i11 == 2048) | (i12 == 1048576);
            Object objO3 = ra3Var2.O();
            if (zD2 || objO3 == lo8Var) {
                z = true;
                objO3 = new kg6(i3, iMax, 1, z83Var3);
                ra3Var2.k0(objO3);
            } else {
                z = true;
            }
            s79.a(R.drawable.ic_plus, R.string.accessibility_increase, (x83) objO3, ra3Var2, 0);
            ra3Var2.p(z);
            ra3Var2.p(z);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: lg6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y0a.a(i, i2, i3, i4, i5, z83Var3, x83Var, (ra3) obj, hv9.j(i6 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FormatBold", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(15.6f, 10.79f);
        bj5VarI.e(0.97f, -0.67f, 1.65f, -1.77f, 1.65f, -2.79f);
        bj5VarI.e(0.0f, -2.26f, -1.75f, -4.0f, -4.0f, -4.0f);
        kq5.B(bj5VarI, 7.0f, 4.0f, 14.0f, 7.04f);
        bj5VarI.e(2.09f, 0.0f, 3.71f, -1.7f, 3.71f, -3.79f);
        bj5VarI.e(0.0f, -1.52f, -0.86f, -2.82f, -2.15f, -3.42f);
        hi0.t(bj5VarI, 10.0f, 6.5f, 3.0f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
        uq1.y(bj5VarI, -3.0f, -3.0f, 13.5f, 15.5f);
        kq5.B(bj5VarI, 10.0f, 15.5f, -3.0f, 3.5f);
        bj5VarI.e(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.m(-0.67f, 1.5f, -1.5f, 1.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
