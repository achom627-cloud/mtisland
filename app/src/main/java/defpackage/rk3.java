package defpackage;

import android.graphics.PointF;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rk3 {
    public static final i07 a = new i07(new tj2(14));
    public static final i07 b = new i07(new tj2(15));
    public static final float c = 56.0f;
    public static final float d = 32.0f;
    public static final xy6 e = u2a.e(0.5f, 400.0f, null, 4);
    public static final float f = 8.0f;
    public static final xy6 g = u2a.e(0.5f, 200.0f, null, 4);
    public static final float h = 12.0f;
    public static final float i = 8.0f;
    public static final xy6 j = u2a.e(0.78f, 1200.0f, null, 4);
    public static final xy6 k = u2a.e(0.42f, 1500.0f, null, 4);
    public static final float l = 4.0f;
    public static final xy6 m = u2a.e(0.5f, 1500.0f, null, 4);
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final float s;
    public static final float t;
    public static final float u;
    public static final float v;
    public static final float w;
    public static final float x;
    public static final float y;
    public static final float z;

    static {
        t86.b(24.0f);
        n = 16.0f;
        o = 10.0f;
        p = 24.0f;
        q = 168.0f;
        r = 312.0f;
        s = 8.0f;
        t = 6.0f;
        u = 18.0f;
        v = 14.0f;
        w = 12.0f;
        x = 22.0f;
        y = 14.0f;
        z = 8.0f;
    }

    public static final void a(uk3 uk3Var, List list, boolean z2, x83 x83Var, lu4 lu4Var, ra3 ra3Var, int i2) {
        lj ljVar;
        lj ljVar2;
        lj ljVar3;
        float[] fArr;
        boolean z3;
        long j2;
        uk3 uk3Var2;
        boolean z4;
        e04 e04Var;
        long j3;
        ra3 ra3Var2 = ra3Var;
        xj1 xj1Var = m7a.Y;
        xj1 xj1Var2 = m7a.b0;
        xj1 xj1Var3 = m7a.Z;
        xj1 xj1Var4 = m7a.a0;
        gi5 gi5Var = uk3Var.b;
        ra3Var2.c0(1647147085);
        int i3 = (ra3Var2.f(list) ? 32 : 16) | i2 | (ra3Var2.g(z2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var2.h(x83Var) ? 2048 : 1024;
        }
        int i4 = i3 | (ra3Var2.f(lu4Var) ? 16384 : 8192);
        gi5 gi5Var2 = gi5Var;
        if (ra3Var2.R(i4 & 1, (i4 & 9363) != 9362)) {
            s86 s86VarB = t86.b(p);
            i07 i07Var = jn4.a;
            long j4 = ((hn4) ra3Var2.j(i07Var)).a.J;
            long j5 = ((hn4) ra3Var2.j(i07Var)).a.h;
            int i5 = i4 & 112;
            boolean z5 = i5 == 32;
            Object objO = ra3Var2.O();
            int i6 = i4;
            lo8 lo8Var = wk1.a;
            if (z5 || objO == lo8Var) {
                objO = new float[list.size()];
                ra3Var2.k0(objO);
            }
            float[] fArr2 = (float[]) objO;
            boolean z6 = i5 == 32;
            Object objO2 = ra3Var2.O();
            if (z6 || objO2 == lo8Var) {
                objO2 = new float[list.size()];
                ra3Var2.k0(objO2);
            }
            float[] fArr3 = (float[]) objO2;
            Object objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = pk4.a(0.0f);
                ra3Var2.k0(objO3);
            }
            lj ljVar4 = (lj) objO3;
            Object objO4 = ra3Var2.O();
            if (objO4 == lo8Var) {
                objO4 = pk4.a(0.0f);
                ra3Var2.k0(objO4);
            }
            lj ljVar5 = (lj) objO4;
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = pk4.a(0.0f);
                ra3Var2.k0(objO5);
            }
            lj ljVar6 = (lj) objO5;
            Object objO6 = ra3Var2.O();
            if (objO6 == lo8Var) {
                objO6 = pk4.a(1.0f);
                ra3Var2.k0(objO6);
            }
            lj ljVar7 = (lj) objO6;
            float f2 = 1.0f;
            int iA = gi5Var2.a();
            Integer numValueOf = Integer.valueOf(iA);
            boolean zD = (i5 == 32) | ra3Var2.d(iA) | ra3Var2.h(ljVar7) | ra3Var2.h(fArr3) | ra3Var2.h(ljVar6) | ra3Var2.h(ljVar4) | ra3Var2.h(fArr2) | ra3Var2.h(ljVar5);
            Object objO7 = ra3Var2.O();
            if (zD || objO7 == lo8Var) {
                objO7 = new nk3(iA, list, ljVar7, ljVar6, ljVar4, fArr2, ljVar5, fArr3, null);
                ljVar = ljVar7;
                ljVar2 = ljVar6;
                ljVar3 = ljVar5;
                fArr = fArr3;
                ra3Var2.k0(objO7);
            } else {
                ljVar = ljVar7;
                ljVar2 = ljVar6;
                ljVar3 = ljVar5;
                fArr = fArr3;
            }
            f79.c((n93) objO7, ra3Var2, numValueOf);
            lu4 lu4VarI = ze9.i(r48.d(ln8.e(nt6.o(j99.d(lu4Var), q, 0.0f, 2), s86VarB), j4, s86VarB), t);
            boolean zH = ra3Var2.h(ljVar2) | ra3Var2.h(ljVar) | ra3Var2.h(ljVar3) | ra3Var2.e(j5) | ra3Var2.h(ljVar4);
            Object objO8 = ra3Var2.O();
            if (zH || objO8 == lo8Var) {
                objO8 = new tf2(ljVar2, ljVar, ljVar3, j5, ljVar4);
                ra3Var2.k0(objO8);
            }
            lu4 lu4VarB = d79.b(lu4VarI, (z83) objO8);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z7 = ra3Var2.S;
            e04 e04Var2 = u64.M0;
            if (z7) {
                ra3Var2.k(e04Var2);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var5 = xj1Var4;
            t58.e(xj1Var5, ra3Var2, hh1VarA);
            xj1 xj1Var6 = xj1Var3;
            t58.e(xj1Var6, ra3Var2, qk5VarL);
            xj1 xj1Var7 = xj1Var2;
            t58.e(xj1Var7, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            xj1 xj1Var8 = xj1Var;
            t58.e(xj1Var8, ra3Var2, lu4VarD);
            ra3Var2.a0(957841686);
            Iterator it = list.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i8 = i7 + 1;
                if (i7 < 0) {
                    qz8.q();
                    throw null;
                }
                lk3 lk3Var = (lk3) next;
                boolean z8 = gi5Var2.a() == i7;
                boolean z9 = lk3Var.c;
                Integer num = lk3Var.d;
                if (z9) {
                    ra3Var2.a0(-1679206898);
                    j2 = ((hn4) ra3Var2.j(jn4.a)).a.w;
                    z3 = false;
                } else {
                    z3 = false;
                    ra3Var2.a0(-1679205710);
                    j2 = ((hn4) ra3Var2.j(jn4.a)).a.q;
                }
                ra3Var2.p(z3);
                s86 s86VarB2 = t86.b(u);
                xj1 xj1Var9 = xj1Var7;
                boolean z10 = z8;
                int i9 = i7;
                xj1 xj1Var10 = xj1Var6;
                xj1 xj1Var11 = xj1Var8;
                long j6 = j2;
                int i10 = i6;
                Iterator it2 = it;
                qz6 qz6VarB = wj.b(z8 ? f2 : 0.0f, m, "itemEmphasis", ra3Var, 3120, 20);
                Object objO9 = ra3Var.O();
                if (objO9 == lo8Var) {
                    objO9 = pk4.a(f2);
                    ra3Var.k0(objO9);
                }
                lj ljVar8 = (lj) objO9;
                Boolean boolValueOf = Boolean.valueOf(z10);
                boolean zG = ra3Var.g(z10) | ra3Var.h(ljVar8);
                Object objO10 = ra3Var.O();
                if (zG || objO10 == lo8Var) {
                    objO10 = new ot2(z10, ljVar8, (rp1) null, 2);
                    ra3Var.k0(objO10);
                }
                f79.c((n93) objO10, ra3Var, boolValueOf);
                iu4 iu4Var = iu4.b;
                lu4 lu4VarC = nt6.c(iu4Var, f2);
                boolean zD2 = ra3Var.d(i9);
                Object objO11 = ra3Var.O();
                if (zD2 || objO11 == lo8Var) {
                    uk3Var2 = uk3Var;
                    objO11 = new lt1(uk3Var2, i9, 2);
                    ra3Var.k0(objO11);
                } else {
                    uk3Var2 = uk3Var;
                }
                lu4 lu4VarC2 = hd9.c(lu4VarC, (z83) objO11);
                boolean zD3 = ra3Var.d(i9) | ((i10 & 7168) == 2048) | ra3Var.h(ljVar8);
                Object objO12 = ra3Var.O();
                if (zD3 || objO12 == lo8Var) {
                    objO12 = new i00(i9, x83Var, ljVar8, 2);
                    ra3Var.k0(objO12);
                }
                lu4 lu4VarB2 = j89.b(lu4VarC2, (z83) objO12);
                boolean zD4 = ra3Var.d(i9) | ra3Var.h(fArr2) | ra3Var.h(fArr);
                Object objO13 = ra3Var.O();
                if (zD4 || objO13 == lo8Var) {
                    objO13 = new i00(i9, fArr2, fArr, 3);
                    ra3Var.k0(objO13);
                }
                lu4 lu4VarE = ln8.e(hd9.c(lu4VarB2, (z83) objO13), s86VarB2);
                boolean zF = ra3Var.f(lk3Var);
                Object objO14 = ra3Var.O();
                int i11 = 7;
                if (zF || objO14 == lo8Var) {
                    objO14 = new zy2(i11, uk3Var2, lk3Var);
                    ra3Var.k0(objO14);
                }
                lu4 lu4VarJ = ze9.j(u58.b(lu4VarE, z2, null, null, (x83) objO14, 14), v, w);
                f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                int iHashCode2 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL2 = ra3Var.l();
                lu4 lu4VarD2 = x29.d(ra3Var, lu4VarJ);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var2);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var5, ra3Var, f96VarA);
                t58.e(xj1Var10, ra3Var, qk5VarL2);
                t58.e(xj1Var9, ra3Var, Integer.valueOf(iHashCode2));
                t58.d(ra3Var);
                t58.e(xj1Var11, ra3Var, lu4VarD2);
                lu4 lu4VarI2 = nt6.i(iu4Var, x);
                boolean zF2 = ra3Var.f(qz6VarB);
                Object objO15 = ra3Var.O();
                if (zF2 || objO15 == lo8Var) {
                    objO15 = new yq(qz6VarB, 7);
                    ra3Var.k0(objO15);
                }
                lu4 lu4VarB3 = j89.b(lu4VarI2, (z83) objO15);
                if (num != 0) {
                    ra3Var.a0(-924827512);
                    f2 = 1.0f;
                    j3 = j6;
                    c(num.intValue(), z10, j3, lu4VarB3, ra3Var, 0);
                    z4 = false;
                    ra3Var.p(false);
                    e04Var = e04Var2;
                } else {
                    z4 = false;
                    f2 = 1.0f;
                    ra3Var.a0(-924687423);
                    e04Var = e04Var2;
                    uq3.a(no8.e(lk3Var.a, ra3Var, 6), null, lu4VarB3, j6, ra3Var, 48, 0);
                    j3 = j6;
                    ra3Var.p(false);
                }
                lu4 lu4VarM = ze9.m(iu4Var, y, 0.0f, z, 0.0f, 10);
                boolean zF3 = ra3Var.f(r7);
                Object objO16 = ra3Var.O();
                if (zF3 || objO16 == lo8Var) {
                    objO16 = new yq(qz6VarB, 8);
                    ra3Var.k0(objO16);
                }
                nc7.b(p6a.c(lk3Var.b, ra3Var), j89.b(lu4VarM, (z83) objO16), j3, null, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, hd7.a(((hn4) ra3Var.j(jn4.a)).b.j, 0L, 0L, null, null, 0L, 0L, null, null, 0, 12582911), ra3Var, 0, 24960, 110584);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
                gi5Var2 = gi5Var2;
                lo8Var = lo8Var;
                e04Var2 = e04Var;
                it = it2;
                i7 = i8;
                xj1Var8 = xj1Var11;
                xj1Var7 = xj1Var9;
                xj1Var5 = xj1Var5;
                xj1Var6 = xj1Var10;
                i6 = i10;
                fArr2 = fArr2;
            }
            ra3Var2.p(false);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new mk3(uk3Var, list, z2, x83Var, lu4Var, i2);
        }
    }

    public static final void b(lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i2) {
        ra3Var.c0(1903128699);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = new uk3();
                ra3Var.k0(objO);
            }
            uk3 uk3Var = (uk3) objO;
            Object objO2 = ra3Var.O();
            rp1 rp1Var = null;
            if (objO2 == obj) {
                objO2 = a5a.k(null);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = pk4.a(0.0f);
                ra3Var.k0(objO3);
            }
            lj ljVar = (lj) objO3;
            Object obj2 = (ec5) uk3Var.a.getValue();
            boolean zH = ra3Var.h(obj2) | ra3Var.h(ljVar);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == obj) {
                Object cz1Var = new cz1(obj2, ljVar, oy4Var, rp1Var, 15);
                ra3Var.k0(cz1Var);
                objO4 = cz1Var;
            }
            f79.c((n93) objO4, ra3Var, obj2);
            float f2 = ((ch2) ra3Var.j(b)).U;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = new ip1(19, uk3Var);
                ra3Var.k0(objO5);
            }
            lu4 lu4VarC = hd9.c(lu4Var, (z83) objO5);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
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
            e39.a(a.a(uk3Var), i29.c(-1639679883, new g60(ij1Var, 13), ra3Var), ra3Var, 56);
            ec5 ec5Var = (ec5) oy4Var.getValue();
            if (ec5Var == null) {
                ra3Var.a0(589171092);
            } else {
                ra3Var.a0(589171093);
                boolean z2 = obj2 == ec5Var;
                boolean zH2 = ra3Var.h(ljVar);
                Object objO6 = ra3Var.O();
                if (zH2 || objO6 == obj) {
                    objO6 = new nz0(ljVar, 5);
                    ra3Var.k0(objO6);
                }
                d(uk3Var, ec5Var, z2, f2, (x83) objO6, ra3Var, 6);
            }
            ra3Var.p(false);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new af5(lu4Var, ij1Var, i2, 2);
        }
    }

    public static final void c(int i2, boolean z2, long j2, lu4 lu4Var, ra3 ra3Var, int i3) {
        oy4 oy4Var;
        Object vn1Var;
        Object obj;
        int i4;
        ra3Var.c0(-373110144);
        int i5 = i3 | (ra3Var.d(i2) ? 4 : 2) | (ra3Var.g(z2) ? 32 : 16) | (ra3Var.e(j2) ? 256 : 128) | (ra3Var.f(lu4Var) ? 2048 : 1024);
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            oy4 oy4VarF = kw9.f(i2, ra3Var, i5 & 14);
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = pk4.a(0.0f);
                ra3Var.k0(objO);
            }
            lj ljVar = (lj) objO;
            Boolean boolValueOf = Boolean.valueOf(z2);
            ji4 ji4Var = (ji4) oy4VarF.getValue();
            boolean zF = ra3Var.f(oy4VarF) | ((i5 & 112) == 32) | ra3Var.h(ljVar);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj2) {
                oy4Var = oy4VarF;
                obj = obj2;
                i4 = 1;
                vn1Var = new vn1(z2, ljVar, oy4Var, null, 2);
                ra3Var.k0(vn1Var);
            } else {
                oy4Var = oy4VarF;
                vn1Var = objO2;
                obj = obj2;
                i4 = 1;
            }
            int i6 = i5 >> 3;
            f79.d(boolValueOf, ji4Var, (n93) vn1Var, ra3Var);
            int iJ = hw4.j(j2);
            PointF pointF = bj4.a;
            ui4 ui4VarF = t48.f(new vi4[]{t48.g(Integer.valueOf(i4), Integer.valueOf(iJ), new String[]{"**"}, ra3Var), t48.g(2, Integer.valueOf(iJ), new String[]{"**"}, ra3Var)}, ra3Var);
            ji4 ji4Var2 = (ji4) oy4Var.getValue();
            boolean zH = ra3Var.h(ljVar);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                objO3 = new nz0(ljVar, 4);
                ra3Var.k0(objO3);
            }
            q48.b(ji4Var2, (x83) objO3, lu4Var, ui4VarF, ra3Var, (i6 & 896) | 1073741824);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new it2(i2, z2, j2, lu4Var, i3);
        }
    }

    public static final void d(uk3 uk3Var, ec5 ec5Var, boolean z2, float f2, x83 x83Var, ra3 ra3Var, int i2) {
        ra3 ra3Var2;
        Object jq0Var;
        lu4 lu4Var;
        int i3;
        Object qk3Var;
        ec5 ec5Var2;
        ra3Var.c0(-2050394558);
        int i4 = i2 | (ra3Var.f(ec5Var) ? 32 : 16) | (ra3Var.g(z2) ? 256 : 128) | (ra3Var.c(f2) ? 2048 : 1024) | (ra3Var.h(x83Var) ? 16384 : 8192);
        int i5 = 0;
        int i6 = 1;
        if (ra3Var.R(i4 & 1, (i4 & 9363) != 9362)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            rp1 rp1Var = null;
            if (objO == lo8Var) {
                objO = new ok3(uk3Var, rp1Var, i5);
                ra3Var.k0(objO);
            }
            int i7 = i4 & 112;
            f79.d(uk3Var, ec5Var, (n93) objO, ra3Var);
            Integer numValueOf = Integer.valueOf(uk3Var.j.a());
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new ok3(uk3Var, rp1Var, i6);
                ra3Var.k0(objO2);
            }
            f79.c((n93) objO2, ra3Var, numValueOf);
            Integer numValueOf2 = Integer.valueOf(uk3Var.h.a());
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new ok3(uk3Var, rp1Var, 2);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, numValueOf2);
            boolean z3 = i7 == 32;
            Object objO4 = ra3Var.O();
            if (z3 || objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4 oy4Var = (oy4) objO4;
            boolean z4 = i7 == 32;
            Object objO5 = ra3Var.O();
            if (z4 || objO5 == lo8Var) {
                objO5 = j33.g(0.5f, ra3Var);
            }
            fi5 fi5Var = (fi5) objO5;
            long j2 = ((hn4) ra3Var.j(jn4.a)).a.C;
            xz2 xz2Var = nt6.c;
            lu4 lu4VarC = j89.c(xz2Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, null, 983039);
            int i8 = i4 & 57344;
            boolean zE = ra3Var.e(j2) | (i8 == 16384) | (i7 == 32);
            Object objO6 = ra3Var.O();
            if (zE || objO6 == lo8Var) {
                lu4Var = lu4VarC;
                i3 = i7;
                jq0Var = new jq0(3, j2, x83Var, ec5Var);
                ra3Var.k0(jq0Var);
            } else {
                lu4Var = lu4VarC;
                i3 = i7;
                jq0Var = objO6;
            }
            lu4 lu4VarB = d79.b(lu4Var, (z83) jq0Var);
            Object objO7 = ra3Var.O();
            if (objO7 == lo8Var) {
                objO7 = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == lo8Var) {
                objO8 = new nz2(5, uk3Var);
                ra3Var.k0(objO8);
            }
            oy4 oy4Var2 = oy4Var;
            fi5 fi5Var2 = fi5Var;
            lu4 lu4VarA = u58.a(lu4VarB, nx4Var, null, z2, null, (x83) objO8, 24);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z5 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z5) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf3 = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf3);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            boolean zF = ((i4 & 7168) == 2048) | (i3 == 32) | ra3Var.f(oy4Var2) | ra3Var.f(fi5Var2);
            Object objO9 = ra3Var.O();
            if (zF || objO9 == lo8Var) {
                ec5Var2 = ec5Var;
                qk3Var = new qk3(ec5Var2, f2, uk3Var, oy4Var2, fi5Var2);
                oy4Var2 = oy4Var2;
                fi5Var2 = fi5Var2;
                ra3Var.k0(qk3Var);
            } else {
                qk3Var = objO9;
                ec5Var2 = ec5Var;
            }
            sn4 sn4Var = (sn4) qk3Var;
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, xz2Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4Var);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            List list = ec5Var2.b;
            boolean zF2 = ra3Var.f(oy4Var2) | (i8 == 16384) | ra3Var.f(fi5Var2);
            Object objO10 = ra3Var.O();
            if (zF2 || objO10 == lo8Var) {
                n7 n7Var = new n7(x83Var, uk3Var, oy4Var2, fi5Var2, 11);
                ra3Var.k0(n7Var);
                objO10 = n7Var;
            }
            ra3Var2 = ra3Var;
            a(uk3Var, list, z2, x83Var, j89.b(iu4.b, (z83) objO10), ra3Var2, (i4 & 910) | ((i4 >> 3) & 7168));
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new rn1(uk3Var, ec5Var, z2, f2, x83Var, i2);
        }
    }

    public static lu4 e(lu4 lu4Var, List list, mo6 mo6Var) {
        lu4Var.getClass();
        list.getClass();
        mo6Var.getClass();
        return lu4Var.c(new kk3(list, mo6Var));
    }
}
