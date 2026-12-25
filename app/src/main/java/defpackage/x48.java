package defpackage;

import com.pryshedko.mtisland.R;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x48 {
    public static final ex5 a = new ex5();
    public static final /* synthetic */ int b = 0;
    public static kt3 c;

    public static final void a(float f, final int i, final float f2, final z83 z83Var, ra3 ra3Var, final int i2) {
        int i3;
        float f3;
        int i4;
        float f4;
        float f5;
        float fB;
        boolean z;
        ra3 ra3Var2 = ra3Var;
        z83Var.getClass();
        ra3Var2.c0(-2131857795);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var2.c(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var2.c(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var2.h(z83Var) ? 2048 : 1024;
        }
        if (ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
            ra3Var2.W();
            if ((i2 & 1) != 0 && !ra3Var2.A()) {
                ra3Var2.U();
            }
            ra3Var2.q();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarL = ze9.l(nt6.p(iu4Var, 3), 16.0f, 22.0f, 16.0f, 0.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarL);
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
            lu4 lu4VarP = nt6.p(iu4Var, 3);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
            int i5 = i3;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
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
            String strC = p6a.c(i, ra3Var2);
            lu4 lu4VarM = ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14);
            i07 i07Var = jn4.a;
            int i6 = 1;
            nc7.b(strC, lu4VarM, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            nc7.b(String.valueOf(f), ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var.j(i07Var)).a.B, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            h5a.b(ra3Var, g96.b(iu4Var, 1.0f));
            do4.e(!(f == f2), null, mn1.s, mn1.t, null, i29.c(-1322796113, new zi(z83Var, f2, i6), ra3Var), ra3Var, 1572870, 18);
            ra3Var.p(true);
            lu4 lu4VarM2 = ze9.m(nt6.c(iu4Var, 1.0f), 0.0f, 14.0f, 0.0f, 0.0f, 13);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var, 0);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarM2);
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
            int i7 = i5 & 14;
            int i8 = i5 & 7168;
            boolean z3 = (i8 == 2048) | (i7 == 4);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z3 || objO == lo8Var) {
                i4 = 0;
                f4 = f;
                objO = new g81(f4, z83Var, 0);
                ra3Var.k0(objO);
            } else {
                i4 = 0;
                f4 = f;
            }
            s79.a(R.drawable.ic_minus, R.string.accessibility_decrease, (x83) objO, ra3Var, i4);
            float fFloatValue = new BigDecimal(f4).setScale(1, RoundingMode.HALF_UP).floatValue();
            Float fValueOf = Float.valueOf(fFloatValue);
            if (Math.abs(fFloatValue) > Float.MAX_VALUE) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                float fFloatValue2 = fValueOf.floatValue();
                f5 = 0.0f;
                fB = xu9.b(fFloatValue2, 0.0f, 1.0f);
            } else {
                f5 = 0.0f;
                fB = 0.0f;
            }
            lu4 lu4VarB = g96.b(ze9.k(iu4Var, 14.0f, f5, 2), 1.0f);
            float f6 = fB;
            be1 be1Var = new be1(f5, 1.0f);
            boolean z4 = i8 == 2048;
            Object objO2 = ra3Var.O();
            if (z4 || objO2 == lo8Var) {
                objO2 = new u4(16, z83Var);
                ra3Var.k0(objO2);
            }
            ru6.a(f6, (z83) objO2, lu4VarB, false, be1Var, 9, null, null, ra3Var, 196608, 456);
            ra3Var2 = ra3Var;
            boolean z5 = (i8 == 2048) | (i7 == 4);
            Object objO3 = ra3Var2.O();
            if (z5 || objO3 == lo8Var) {
                z = true;
                f3 = f;
                objO3 = new g81(f3, z83Var, 1);
                ra3Var2.k0(objO3);
            } else {
                z = true;
                f3 = f;
            }
            s79.a(R.drawable.ic_plus, R.string.accessibility_increase, (x83) objO3, ra3Var2, 0);
            ra3Var2.p(z);
            ra3Var2.p(z);
        } else {
            f3 = f;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final float f7 = f3;
            m16VarT.d = new n93() { // from class: h81
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    x48.a(f7, i, f2, z83Var, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Tv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(5.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(8.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.g(5.0f);
        bj5VarK.e(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 21.0f, 17.0f, 3.0f, 17.0f);
        uq1.A(bj5VarK, 3.0f, 5.0f, 18.0f, 12.0f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
