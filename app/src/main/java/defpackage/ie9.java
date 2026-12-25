package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ie9 {
    public static final void a(z6 z6Var, ra3 ra3Var, int i) {
        z6Var.getClass();
        ra3Var.c0(-13531419);
        int i2 = i | (ra3Var.h(z6Var) ? 4 : 2);
        int i3 = 1;
        int i4 = 7;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(z6Var.p, ra3Var);
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            int i5 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            boolean zF = ra3Var.f(oy4VarC) | ((i2 & 14) == 4 || ra3Var.h(z6Var));
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new k31(z6Var, oy4VarC, i3);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 506);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new y6(z6Var, i, i4);
        }
    }

    public static final void b(lu4 lu4Var, final a01 a01Var, int i, final ao5 ao5Var, boolean z, final boolean z2, final long j, boolean z3, ra3 ra3Var, int i2) {
        ra3 ra3Var2;
        lu4Var.getClass();
        ra3Var.c0(-520725178);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(a01Var) ? 32 : 16) | (ra3Var.d(i) ? 256 : 128) | (ra3Var.h(ao5Var) ? 2048 : 1024) | (ra3Var.g(z) ? 16384 : 8192) | (ra3Var.g(z2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.e(j) ? 1048576 : 524288) | (ra3Var.g(z3) ? 8388608 : 4194304);
        if (ra3Var.R(i3 & 1, (4793491 & i3) != 4793490)) {
            int i4 = i3 >> 15;
            final lj ljVarE = e(z2, z, ra3Var, (i4 & 14) | ((i3 >> 9) & 112));
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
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
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ra3Var2 = ra3Var;
            x79.a(ao5Var != null ? ao5Var.b : null, null, z3, i, i29.c(310441025, new o93() { // from class: do5
                /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    Bitmap bitmap = (Bitmap) obj;
                    ra3 ra3Var3 = (ra3) obj2;
                    ((Integer) obj3).getClass();
                    er3 er3Var = a01Var.c;
                    bu1 bu1VarB = wd5.b(er3Var, ra3Var3, 0);
                    boolean zF = ra3Var3.f(bitmap);
                    Object objO = ra3Var3.O();
                    lo8 lo8Var = wk1.a;
                    if (zF || objO == lo8Var) {
                        objO = bitmap != null ? new m40(new ye(bitmap)) : null;
                        ra3Var3.k0(objO);
                    }
                    zg5 zg5VarB = (m40) objO;
                    if (zg5VarB == null) {
                        ra3Var3.a0(1981087277);
                        zg5VarB = r89.b(R.drawable.ic_cover_preview, ra3Var3, 0);
                    } else {
                        ra3Var3.a0(1981085200);
                    }
                    ra3Var3.p(false);
                    lu4 lu4VarE = ln8.e(nt6.c, bu1VarB);
                    lj ljVar = ljVarE;
                    boolean zH = ra3Var3.h(ljVar);
                    Object objO2 = ra3Var3.O();
                    if (zH || objO2 == lo8Var) {
                        objO2 = new wq(ljVar, 3);
                        ra3Var3.k0(objO2);
                    }
                    lu4 lu4VarB = j89.b(lu4VarE, (z83) objO2);
                    ao5 ao5Var2 = ao5Var;
                    boolean z4 = ao5Var2 != null ? ao5Var2.a : false;
                    lu4 lu4VarB2 = iu4.b;
                    if (z4) {
                        lu4VarB2 = g0a.b(lu4VarB2, 1.3f, 1.3f);
                    } else {
                        List list = fr3.a;
                        er3Var.getClass();
                        if (!qz8.l(er3.U, er3.V, er3.W, er3.X, er3.a0, er3.c0, er3.h0, er3.i0, er3.j0, er3.k0, er3.o0, er3.p0, er3.q0, er3.r0, er3.t0, er3.u0, er3.x0).contains(er3Var) && z2) {
                            lu4VarB2 = g0a.b(lu4VarB2, 1.3f, 1.3f);
                        }
                    }
                    lu4 lu4VarC = lu4VarB.c(lu4VarB2);
                    long jB = ef1.b(0.2f, ef1.b);
                    lu4VarC.getClass();
                    e5a.b(zg5VarB, null, d79.d(lu4VarC, new v5(26, jB)), null, null, 0.0f, bitmap == null ? new o40(5, j) : null, ra3Var3, 56, 56);
                    return mm7.a;
                }
            }, ra3Var), ra3Var2, (i4 & 896) | 24576 | ((i3 << 3) & 7168), 2);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new eo5(lu4Var, a01Var, i, ao5Var, z, z2, j, z3, i2);
        }
    }

    public static final void c(final lu4 lu4Var, final a01 a01Var, final o9 o9Var, final float f, final int i, final ao5 ao5Var, final boolean z, final boolean z2, final long j, final boolean z3, ra3 ra3Var, final int i2) {
        ra3 ra3Var2;
        lu4Var.getClass();
        o9Var.getClass();
        ra3Var.c0(-990963918);
        int i3 = i2 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.f(a01Var) ? 32 : 16) | (ra3Var.f(o9Var) ? 256 : 128) | (ra3Var.c(f) ? 2048 : 1024) | (ra3Var.d(i) ? 16384 : 8192) | (ra3Var.h(ao5Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.g(z) ? 1048576 : 524288) | (ra3Var.g(z2) ? 8388608 : 4194304) | (ra3Var.e(j) ? 67108864 : 33554432) | (ra3Var.g(z3) ? 536870912 : 268435456);
        if (ra3Var.R(i3 & 1, (306783379 & i3) != 306783378)) {
            int i4 = i3 >> 21;
            lj ljVarE = e(z2, z, ra3Var, (i4 & 14) | ((i3 >> 15) & 112));
            mo6 mo6VarA = ns4.a(a01Var.c);
            int i5 = i3 >> 3;
            sn4 sn4VarD = o70.d(o9Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z4) {
                ra3Var.k(e04Var);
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
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarE = ln8.e(t18.b(2.0f, ze9.i(nt6.b(iu4.b, 1.0f), f), true), mo6VarA);
            long jB = ef1.b(0.2f, ef1.b);
            lu4VarE.getClass();
            lu4 lu4VarD2 = d79.d(lu4VarE, new v5(25, jB));
            sn4 sn4VarD2 = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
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
            ra3Var2 = ra3Var;
            x79.a(ao5Var != null ? ao5Var.b : null, null, z3, i, i29.c(-1155156207, new uh6(j, z2, ljVarE, ao5Var), ra3Var), ra3Var2, (i5 & 7168) | (i4 & 896) | 24576, 2);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(a01Var, o9Var, f, i, ao5Var, z, z2, j, z3, i2) { // from class: co5
                public final /* synthetic */ a01 V;
                public final /* synthetic */ o9 W;
                public final /* synthetic */ float X;
                public final /* synthetic */ int Y;
                public final /* synthetic */ ao5 Z;
                public final /* synthetic */ boolean a0;
                public final /* synthetic */ boolean b0;
                public final /* synthetic */ long c0;
                public final /* synthetic */ boolean d0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(262145);
                    ie9.c(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final boolean d(jh2 jh2Var, long j) {
        if (!jh2Var.U.h0) {
            return false;
        }
        bw3 bw3Var = (bw3) x99.h(jh2Var).z0.d;
        if (!bw3Var.W0.h0) {
            return false;
        }
        long jT = bw3Var.T(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jT >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jT & 4294967295L));
        long j2 = jh2Var.k0;
        float f = ((int) (j2 >> 32)) + fIntBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f2;
    }

    public static final lj e(boolean z, boolean z2, ra3 ra3Var, int i) {
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (objO == obj) {
            objO = pk4.a(0.0f);
            ra3Var.k0(objO);
        }
        lj ljVar = (lj) objO;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        boolean zH = ((((i & 14) ^ 6) > 4 && ra3Var.g(z)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && ra3Var.g(z2)) || (i & 48) == 32) | ra3Var.h(ljVar);
        Object objO2 = ra3Var.O();
        if (zH || objO2 == obj) {
            objO2 = new l85(ljVar, (rp1) null, z, z2);
            ra3Var.k0(objO2);
        }
        f79.d(boolValueOf, boolValueOf2, (n93) objO2, ra3Var);
        return ljVar;
    }
}
