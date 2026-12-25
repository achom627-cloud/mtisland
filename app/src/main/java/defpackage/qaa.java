package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qaa {
    public static final /* synthetic */ int a = 0;
    public static Thread b;

    public static final void a(lu4 lu4Var, int i, int i2, boolean z, z83 z83Var, ra3 ra3Var, int i3) {
        int i4;
        int i5;
        int i6 = i;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(-1220911638);
        if ((i3 & 6) == 0) {
            i4 = (ra3Var2.f(lu4Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ra3Var2.d(i6) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ra3Var2.d(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ra3Var2.g(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= ra3Var2.h(z83Var) ? 16384 : 8192;
        }
        if (ra3Var2.R(i4 & 1, (i4 & 9363) != 9362)) {
            int i7 = 57344 & i4;
            boolean z2 = ((i4 & 7168) == 2048) | (i7 == 16384);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new ia1(4, z83Var, z);
                ra3Var2.k0(objO);
            }
            lu4 lu4VarF = nt6.f(nt6.p(nt6.c(u58.b(lu4Var, false, null, null, (x83) objO, 15), 1.0f), 3), st6.f, Float.NaN);
            i07 i07Var = jn4.a;
            lu4 lu4VarK = ze9.k(r48.d(lu4VarF, ((hn4) ra3Var2.j(i07Var)).a.D, ej9.a), 16.0f, 0.0f, 2);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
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
            lu4 lu4VarP = nt6.p(ze9.m(new k74(1.0f, true), 0.0f, 16.0f, 16.0f, 16.0f, 1), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP);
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
            iu4 iu4Var = iu4.b;
            i6 = i;
            int i8 = i4;
            nc7.b(p6a.c(i6, ra3Var2), nt6.p(iu4Var, 3), ((hn4) ra3Var2.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.k, ra3Var2, 48, 0, 131064);
            if (i2 != -1) {
                ra3Var2.a0(-1406104741);
                lu4 lu4VarP2 = nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 3);
                nc7.b(p6a.c(i2, ra3Var2), lu4VarP2, ((hn4) ra3Var2.j(i07Var)).a.s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(((hn4) ra3Var2.j(i07Var)).b.k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var2, 1572864, 0, 131000);
                ra3Var2 = ra3Var2;
                i5 = 0;
                ra3Var2.p(false);
            } else {
                ra3Var2 = ra3Var2;
                i5 = 0;
                ra3Var2.a0(-1405671330);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            int i9 = i7 == 16384 ? 1 : i5;
            Object objO2 = ra3Var2.O();
            if (i9 != 0 || objO2 == lo8Var) {
                objO2 = new xd4(i5, z83Var);
                ra3Var2.k0(objO2);
            }
            y2a.a(z, (z83) objO2, ra3Var2, (i8 >> 9) & 14);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new a71(lu4Var, i6, i2, z, z83Var, i3);
        }
    }
}
