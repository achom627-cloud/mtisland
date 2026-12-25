package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sg9 {
    public static final /* synthetic */ int a = 0;

    public static final void a(final Bitmap bitmap, final boolean z, final long j, final float f, final float f2, ra3 ra3Var, final int i) {
        int i2;
        zg5 zg5VarQ;
        ra3Var.c0(1829321078);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(bitmap) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.c(f2) ? 16384 : 8192;
        }
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            if (bitmap == null) {
                ra3Var.a0(-1535653270);
                ra3Var.p(false);
                zg5VarQ = null;
            } else {
                ra3Var.a0(-1535653269);
                zg5VarQ = xq7.Q(bitmap, ra3Var);
                ra3Var.p(false);
            }
            if (zg5VarQ == null) {
                ra3Var.a0(1335937570);
                zg5VarQ = r89.b(R.drawable.ic_cover_preview, ra3Var, 0);
            } else {
                ra3Var.a0(1335936020);
            }
            ra3Var.p(false);
            o40 o40Var = bitmap == null ? new o40(5, j) : null;
            xz2 xz2Var = nt6.c;
            lu4 lu4VarB = iu4.b;
            if (z) {
                lu4VarB = g0a.b(lu4VarB, 1.3f, 1.3f);
            }
            lu4 lu4VarC = xz2Var.c(lu4VarB);
            boolean z2 = ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new tj1(f, f2, 2);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB2 = j89.b(lu4VarC, (z83) objO);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new sn5(5);
                ra3Var.k0(objO2);
            }
            e5a.b(zg5VarQ, null, d79.d(lu4VarB2, (z83) objO2), null, yo1.a, 0.0f, o40Var, ra3Var, 24632, 40);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: jo5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sg9.a(bitmap, z, j, f, f2, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final Object obj, final lu4 lu4Var, final mo6 mo6Var, boolean z, final boolean z2, final z83 z83Var, final mo6 mo6Var2, ij1 ij1Var, ra3 ra3Var, final int i) {
        int i2;
        boolean z3;
        z83 z83Var2;
        final ij1 ij1Var2;
        oy4 oy4Var;
        oy4 oy4Var2;
        Object obj2 = obj;
        final boolean z4 = z;
        mo6Var.getClass();
        ra3Var.c0(-653754335);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(obj2) : ra3Var.h(obj2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(mo6Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(z4) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            z3 = z2;
            i3 |= ra3Var.g(z3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            z3 = z2;
        }
        if ((1572864 & i) == 0) {
            z83Var2 = z83Var;
            i3 |= ra3Var.h(z83Var2) ? 1048576 : 524288;
        } else {
            z83Var2 = z83Var;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.f(mo6Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.h(ij1Var) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i3 & 1, (i3 & 38347923) != 38347922)) {
            Object objO = ra3Var.O();
            Object obj3 = wk1.a;
            if (objO == obj3) {
                objO = a5a.k(obj2);
                ra3Var.k0(objO);
            }
            oy4 oy4Var3 = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj3) {
                objO2 = a5a.k(obj2);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var4 = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj3) {
                objO3 = pk4.a(0.0f);
                ra3Var.k0(objO3);
            }
            lj ljVar = (lj) objO3;
            Boolean boolValueOf = Boolean.valueOf(z3);
            int i4 = i3 & 7168;
            int i5 = i3;
            boolean zH = ra3Var.h(ljVar) | ((i3 & 458752) == 131072) | ((3670016 & i3) == 1048576) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && ra3Var.h(obj2))) | (i4 == 2048);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == obj3) {
                z83 z83Var3 = z83Var2;
                oy4Var = oy4Var4;
                oy4Var2 = oy4Var3;
                objO4 = new ko5(ljVar, z2, z83Var3, obj, z4, oy4Var2, oy4Var, null);
                ljVar = ljVar;
                obj2 = obj;
                z4 = z4;
                ra3Var.k0(objO4);
            } else {
                oy4Var = oy4Var4;
                oy4Var2 = oy4Var3;
            }
            int i6 = i5 & 8;
            f79.d(obj2, boolValueOf, (n93) objO4, ra3Var);
            Object objO5 = ra3Var.O();
            if (objO5 == obj3) {
                objO5 = a5a.e(new nz0(ljVar, 6));
                ra3Var.k0(objO5);
            }
            qz6 qz6Var = (qz6) objO5;
            boolean zH2 = ra3Var.h(ljVar) | ((57344 & i5) == 16384) | ((i5 & 896) == 256);
            Object objO6 = ra3Var.O();
            if (zH2 || objO6 == obj3) {
                objO6 = new z94(29, ljVar, mo6Var);
                ra3Var.k0(objO6);
            }
            lu4 lu4VarB = j89.b(lu4Var, (z83) objO6);
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            oy4 oy4Var5 = oy4Var2;
            oy4 oy4Var6 = oy4Var;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarB);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z5 = ra3Var.S;
            x83 x83Var = u64.M0;
            if (z5) {
                ra3Var.k(x83Var);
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
            xz2 xz2Var = nt6.c;
            lu4 lu4VarC = iu4.b;
            if (mo6Var2 != null) {
                lu4VarC = d79.c(lu4VarC, new h84(19, mo6Var2));
            }
            lu4 lu4VarC2 = xz2Var.c(lu4VarC);
            Object objO7 = ra3Var.O();
            if (objO7 == obj3) {
                objO7 = new yq(qz6Var, 15);
                ra3Var.k0(objO7);
            }
            lu4 lu4VarB2 = j89.b(lu4VarC2, (z83) objO7);
            boolean zH3 = ra3Var.h(ljVar) | (i4 == 2048);
            Object objO8 = ra3Var.O();
            if (zH3 || objO8 == obj3) {
                objO8 = new jy(ljVar, z4, 3);
                ra3Var.k0(objO8);
            }
            lu4 lu4VarD2 = d79.d(lu4VarB2, (z83) objO8);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            Object obj4 = (Boolean) qz6Var.getValue();
            obj4.getClass();
            ra3Var.Y(736550377, obj4);
            ij1Var2 = ij1Var;
            ij1Var2.h(((Boolean) qz6Var.getValue()).booleanValue() ? oy4Var6.getValue() : oy4Var5.getValue(), ra3Var, Integer.valueOf(i6 | ((i5 >> 21) & 112)));
            ra3Var.p(false);
            ra3Var.p(true);
            ra3Var.p(true);
        } else {
            ij1Var2 = ij1Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: fo5
                @Override // defpackage.n93
                public final Object k(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    sg9.b(obj, lu4Var, mo6Var, z4, z2, z83Var, mo6Var2, ij1Var2, (ra3) obj5, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    public static final void c(final lu4 lu4Var, final int i, final boolean z, final k21 k21Var, yp5 yp5Var, final ao5 ao5Var, final long j, final long j2, final long j3, ra3 ra3Var, final int i2) {
        int i3;
        yp5 yp5Var2;
        ra3 ra3Var2;
        float f;
        lu4 lu4VarE;
        boolean z2;
        lu4 lu4VarD;
        x83 x83Var;
        ?? r1;
        float f2;
        boolean z3;
        ra3 ra3Var3;
        lu4Var.getClass();
        k21Var.getClass();
        boolean z4 = k21Var.u0;
        er3 er3Var = k21Var.M;
        ra3Var.c0(-469773175);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? ra3Var.f(yp5Var) : ra3Var.h(yp5Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= (262144 & i2) == 0 ? ra3Var.f(ao5Var) : ra3Var.h(ao5Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.e(j) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= ra3Var.e(j2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= ra3Var.e(j3) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if (ra3Var.R(i4 & 1, (i4 & 38347923) != 38347922)) {
            float f3 = st6.m * 1.2f;
            float f4 = yp5Var != null ? yp5Var.d : false ? 1.0f : 0.55f;
            xy6 xy6Var = mn1.o;
            qz6 qz6VarB = wj.b(f4, xy6Var, null, ra3Var, 0, 28);
            qz6 qz6VarB2 = wj.b(yp5Var != null ? yp5Var.d : false ? 1.0f : 0.91f, xy6Var, null, ra3Var, 0, 28);
            ra3 ra3Var4 = ra3Var;
            lu4 lu4VarI = nt6.i(lu4Var, f3);
            float fFloatValue = ((Number) qz6VarB2.getValue()).floatValue();
            lu4 lu4VarA = s1a.a(g0a.b(lu4VarI, fFloatValue, fFloatValue), ((Number) qz6VarB.getValue()).floatValue());
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL = ra3Var4.l();
            lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarA);
            qk1.h.getClass();
            ra3Var4.e0();
            boolean z5 = ra3Var4.S;
            x83 x83Var2 = u64.M0;
            if (z5) {
                ra3Var4.k(x83Var2);
            } else {
                ra3Var4.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var4, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var4, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var4, numValueOf);
            t58.d(ra3Var4);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var4, lu4VarD2);
            pr1 pr1Var = k21Var.v0;
            pr1Var.getClass();
            pr1 pr1Var2 = pr1.X;
            boolean z6 = pr1Var == pr1Var2 || pr1Var == pr1.Y;
            final bu1 bu1VarB = wd5.b(er3Var, ra3Var4, 0);
            boolean zF = ra3Var4.f(bu1VarB) | ra3Var4.g(z6);
            boolean z7 = z6;
            Object objO = ra3Var4.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = z7 ? new zg7(bu1VarB) : bu1VarB;
                ra3Var4.k0(objO);
            }
            mo6 mo6Var = (mo6) objO;
            lu4 lu4VarE2 = iu4.b;
            pr1 pr1Var3 = pr1.V;
            lu4 lu4VarD3 = (pr1Var == pr1Var3 || pr1Var == pr1Var2) ? s27.d(lu4VarE2, 2.0f, j, bu1VarB) : lu4VarE2;
            boolean z8 = z4 && !z;
            boolean z9 = yp5Var != null && yp5Var.d;
            Object objO2 = ra3Var4.O();
            final lu4 lu4Var2 = lu4VarD3;
            if (objO2 == obj) {
                objO2 = pk4.a(0.0f);
                ra3Var4.k0(objO2);
            }
            lj ljVar = (lj) objO2;
            Boolean boolValueOf = Boolean.valueOf(z8);
            Boolean boolValueOf2 = Boolean.valueOf(z9);
            boolean z10 = z8;
            boolean zG = ra3Var4.g(z10) | ra3Var4.h(ljVar) | ra3Var4.g(z9);
            Object objO3 = ra3Var4.O();
            if (zG || objO3 == obj) {
                objO3 = new lo5(ljVar, null, z10, z9);
                ra3Var4.k0(objO3);
            }
            f79.d(boolValueOf, boolValueOf2, (n93) objO3, ra3Var4);
            final bm bmVar = ljVar.c;
            float f5 = (!z4 || er3Var == er3.W) ? 1.0f : 1.42f;
            float f6 = (pr1Var == pr1Var3 || pr1Var == pr1Var2) ? 2.0f : 1.0f;
            xz2 xz2Var = nt6.c;
            if (z7) {
                f = 2.0f;
                lu4VarE = bd9.e(lu4VarE2, 0.0f, (f3 / 2.0f) - (((((f3 - 8.0f) * 0.6f) + 4.0f) + 4.0f) / 2.0f), 1);
            } else {
                f = 2.0f;
                lu4VarE = lu4VarE2;
            }
            lu4 lu4VarC = xz2Var.c(lu4VarE);
            if (z7) {
                ra3Var4.a0(-1266319184);
                boolean zC = ra3Var4.c(f6) | ((i4 & 3670016) == 1048576);
                Object objO4 = ra3Var4.O();
                if (zC || objO4 == obj) {
                    objO4 = new n41(f6, j, 9);
                    ra3Var4.k0(objO4);
                }
                lu4VarD = d79.d(lu4VarE2, (z83) objO4);
                z2 = false;
                ra3Var4.p(false);
            } else {
                z2 = false;
                ra3Var4.a0(-1266301717);
                ra3Var4.p(false);
                lu4VarD = lu4VarE2;
            }
            lu4 lu4VarC2 = lu4VarC.c(lu4VarD).c(z7 ? ze9.i(lu4VarE2, 4.0f) : lu4VarE2);
            sn4 sn4VarD2 = o70.d(b30Var, z2);
            int iHashCode2 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL2 = ra3Var4.l();
            lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarC2);
            ra3Var4.e0();
            if (ra3Var4.S) {
                x83Var = x83Var2;
                ra3Var4.k(x83Var);
            } else {
                x83Var = x83Var2;
                ra3Var4.n0();
            }
            t58.e(xj1Var, ra3Var4, sn4VarD2);
            t58.e(xj1Var2, ra3Var4, qk5VarL2);
            hi0.r(iHashCode2, ra3Var4, xj1Var3, ra3Var4);
            t58.e(xj1Var4, ra3Var4, lu4VarD4);
            if (k21Var.t0) {
                final float f7 = f5;
                r1 = 1;
                ra3Var4.a0(1963292117);
                boolean z11 = !z;
                boolean z12 = ao5Var != null && ao5Var.e;
                mo6 mo6Var2 = z7 ? mo6Var : null;
                Object objO5 = ra3Var4.O();
                if (objO5 == obj) {
                    objO5 = new sn5(4);
                    ra3Var4.k0(objO5);
                }
                f2 = 4.0f;
                z3 = false;
                b(ao5Var, xz2Var, bu1VarB, z12, z11, (z83) objO5, mo6Var2, i29.c(150840093, new o93() { // from class: ho5
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        ao5 ao5Var2 = (ao5) obj2;
                        ra3 ra3Var5 = (ra3) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= (iIntValue & 8) == 0 ? ra3Var5.f(ao5Var2) : ra3Var5.h(ao5Var2) ? 4 : 2;
                        }
                        boolean z13 = false;
                        if (ra3Var5.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            lu4 lu4VarC3 = ln8.e(qq3.a(k21Var.h0, iu4.b, 0).c(nt6.c), bu1VarB).c(lu4Var2);
                            sn4 sn4VarD3 = o70.d(ro3.Z, false);
                            int iHashCode3 = Long.hashCode(ra3Var5.T);
                            qk5 qk5VarL3 = ra3Var5.l();
                            lu4 lu4VarD5 = x29.d(ra3Var5, lu4VarC3);
                            qk1.h.getClass();
                            ra3Var5.e0();
                            if (ra3Var5.S) {
                                ra3Var5.k(u64.M0);
                            } else {
                                ra3Var5.n0();
                            }
                            t58.e(m7a.a0, ra3Var5, sn4VarD3);
                            t58.e(m7a.Z, ra3Var5, qk5VarL3);
                            t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode3));
                            t58.d(ra3Var5);
                            t58.e(m7a.Y, ra3Var5, lu4VarD5);
                            Bitmap bitmap = ao5Var2 != null ? ao5Var2.b : null;
                            if (ao5Var2 != null && ao5Var2.a) {
                                z13 = true;
                            }
                            sg9.a(bitmap, z13, j, ((Number) bmVar.getValue()).floatValue(), f7, ra3Var5, 0);
                            ra3Var5.p(true);
                        } else {
                            ra3Var5.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var4), ra3Var4, ((i4 >> 15) & 14) | 102236216);
                ra3Var4.p(false);
                ra3Var3 = ra3Var4;
            } else {
                ra3Var4.a0(1962729808);
                lu4 lu4VarC3 = ln8.e(qq3.a(k21Var.h0, lu4VarE2, 0).c(xz2Var), mo6Var).c(lu4Var2);
                sn4 sn4VarD3 = o70.d(ro3.Z, false);
                int iHashCode3 = Long.hashCode(ra3Var4.T);
                qk5 qk5VarL3 = ra3Var4.l();
                lu4 lu4VarD5 = x29.d(ra3Var4, lu4VarC3);
                ra3Var4.e0();
                if (ra3Var4.S) {
                    ra3Var4.k(x83Var);
                } else {
                    ra3Var4.n0();
                }
                t58.e(xj1Var, ra3Var4, sn4VarD3);
                t58.e(xj1Var2, ra3Var4, qk5VarL3);
                hi0.r(iHashCode3, ra3Var4, xj1Var3, ra3Var4);
                t58.e(xj1Var4, ra3Var4, lu4VarD5);
                final float f8 = f5;
                r1 = 1;
                x79.a(ao5Var != null ? ao5Var.b : null, null, false, i, i29.c(934634343, new o93() { // from class: go5
                    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                    @Override // defpackage.o93
                    public final Object h(Object obj2, Object obj3, Object obj4) {
                        boolean z13;
                        Bitmap bitmap = (Bitmap) obj2;
                        ra3 ra3Var5 = (ra3) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        ao5 ao5Var2 = ao5Var;
                        if (ao5Var2 != null) {
                            z13 = ao5Var2.a;
                        }
                        sg9.a(bitmap, z13, j, ((Number) bmVar.getValue()).floatValue(), f8, ra3Var5, iIntValue & 14);
                        return mm7.a;
                    }
                }, ra3Var4), ra3Var, ((i4 << 6) & 7168) | 24960, 2);
                ra3 ra3Var5 = ra3Var;
                ra3Var5.p(true);
                ra3Var5.p(false);
                z3 = false;
                f2 = 4.0f;
                ra3Var3 = ra3Var5;
            }
            ra3Var3.p(r1);
            if (k21Var.p0) {
                ra3Var3.a0(-598468168);
                lu4 lu4VarA2 = t70.a.a(lu4VarE2, ro3.d0);
                if (z7) {
                    float fB = uq1.b(f3, 8.0f, 0.6f, f2);
                    lu4VarE2 = bd9.e(lu4VarE2, 0.0f, ((((f3 / f) - ((fB + f2) / f)) + fB) + 12.0f) - f3, r1);
                }
                lu4 lu4VarI2 = nt6.i(r48.d(lu4VarA2.c(lu4VarE2), j2, t86.a), 24.0f);
                yp5Var2 = yp5Var;
                uq3.a(no8.e(yp5Var != null ? yp5Var2.f : R.drawable.ic_small_other, ra3Var3, 6), null, lu4VarI2, j3, ra3Var3, ((i4 >> 15) & 7168) | 48, 0);
                ra3Var3.p(z3);
            } else {
                yp5Var2 = yp5Var;
                ra3Var3.a0(-597743233);
                ra3Var3.p(z3);
            }
            ra3Var3.p(r1);
            ra3Var2 = ra3Var3;
        } else {
            yp5Var2 = yp5Var;
            ra3 ra3Var6 = ra3Var;
            ra3Var6.U();
            ra3Var2 = ra3Var6;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final yp5 yp5Var3 = yp5Var2;
            m16VarT.d = new n93() { // from class: io5
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int iJ = hv9.j(i2 | 1);
                    sg9.c(lu4Var, i, z, k21Var, yp5Var3, ao5Var, j, j2, j3, (ra3) obj2, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(wq5 wq5Var, bl1 bl1Var, String str) {
        wq5Var.getClass();
        sv4 sv4VarQ = bl1Var.q();
        pb1 pb1Var = wq5Var.a;
        sv4VarQ.getClass();
        pb1Var.getClass();
        ry9.g(pb1Var, str);
        throw null;
    }

    public static final void e(wq5 wq5Var, e27 e27Var, Object obj) {
        wq5Var.getClass();
        obj.getClass();
        sv4 sv4Var = e27Var.e;
        pb1 pb1Var = wq5Var.a;
        sv4Var.getClass();
        pb1Var.getClass();
        pb1Var.e(obj);
        pb1 pb1VarA = m26.a(obj.getClass());
        String strD = pb1VarA.d();
        if (strD == null) {
            strD = String.valueOf(pb1VarA);
        }
        ry9.g(pb1Var, strD);
        throw null;
    }
}
