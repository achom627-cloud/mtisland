package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r79 {
    public static final void a(final boolean z, final boolean z2, final int i, boolean z3, final boolean z4, final boolean z5, x83 x83Var, x83 x83Var2, x83 x83Var3, final x83 x83Var4, final x83 x83Var5, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        final x83 x83Var6;
        ra3 ra3Var2;
        boolean z6;
        float f;
        iu4 iu4Var;
        lo8 lo8Var;
        boolean z7;
        final x83 x83Var7 = x83Var;
        final x83 x83Var8 = x83Var2;
        x83Var7.getClass();
        x83Var5.getClass();
        ra3Var.c0(137030484);
        int i5 = (ra3Var.g(z) ? 4 : 2) | i2 | (ra3Var.g(z2) ? 32 : 16) | (ra3Var.d(i) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i5 |= ra3Var.g(z3) ? 2048 : 1024;
        }
        int i6 = i5 | (ra3Var.h(x83Var7) ? 8388608 : 4194304);
        if ((100663296 & i2) == 0) {
            i6 |= ra3Var.h(x83Var8) ? 67108864 : 33554432;
        }
        if ((i3 & 6) == 0) {
            i4 = i3 | (ra3Var.h(x83Var4) ? 4 : 2);
        } else {
            i4 = i3;
        }
        int i7 = i4 | (ra3Var.h(x83Var5) ? 32 : 16);
        if (ra3Var.R(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 19) == 18) ? false : true)) {
            Object objO = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (objO == lo8Var2) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            int i8 = st6.a;
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarE = nt6.e(iu4Var2, 56.0f);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            int i9 = i6;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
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
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                ra3Var.a0(1983798418);
                Object objO2 = ra3Var.O();
                if (objO2 == lo8Var2) {
                    objO2 = new rh(oy4Var, 15);
                    ra3Var.k0(objO2);
                }
                x83 x83Var9 = (x83) objO2;
                boolean z9 = (i7 & 14) == 4;
                Object objO3 = ra3Var.O();
                if (z9 || objO3 == lo8Var2) {
                    objO3 = new s1(28, x83Var4);
                    ra3Var.k0(objO3);
                }
                aa9.a(x83Var9, (x83) objO3, ra3Var, 6);
                ra3Var.p(false);
            } else {
                i7 = i7;
                ra3Var.a0(1983952178);
                ra3Var.p(false);
            }
            lu4 lu4VarM = ze9.m(iu4Var2, 24.0f, 0.0f, 0.0f, 0.0f, 14);
            boolean z10 = (i7 & 112) == 32;
            Object objO4 = ra3Var.O();
            if (z10 || objO4 == lo8Var2) {
                objO4 = new s1(29, x83Var5);
                ra3Var.k0(objO4);
            }
            kk8.a(lu4VarM, R.drawable.ic_arrow_back, (x83) objO4, ra3Var, 0);
            lu4 lu4VarP = nt6.p(ze9.m(nt6.p(g96.b(iu4Var2, 1.0f), 3), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            int i10 = i9 >> 6;
            String strC = p6a.c(i, ra3Var);
            i07 i07Var = jn4.a;
            int i11 = 2;
            int i12 = 1;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.g, ra3Var, 1572864, 0, 131000);
            lu4 lu4VarR = nt6.r(iu4Var2);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarR);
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
            ys2 ys2Var = mn1.s;
            zw2 zw2Var = mn1.t;
            x83Var7 = x83Var;
            do4.e(z, null, ys2Var, zw2Var, null, i29.c(102438068, new dh(z2, x83Var7, i12), ra3Var), ra3Var, 1572870 | ((i9 << 3) & 112), 18);
            x83Var6 = x83Var3;
            do4.e(false, null, ys2Var, zw2Var, null, i29.c(742810461, new kq0(i11, x83Var6), ra3Var), ra3Var, 1572918, 18);
            ra3Var2 = ra3Var;
            if (z4) {
                ra3Var2.a0(-1434402611);
                iu4Var = iu4Var2;
                lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
                f = 24.0f;
                boolean z11 = (i9 & 234881024) == 67108864;
                Object objO5 = ra3Var2.O();
                lo8Var = lo8Var2;
                if (z11 || objO5 == lo8Var) {
                    x83Var8 = x83Var2;
                    z7 = false;
                    objO5 = new xs1(0, x83Var8);
                    ra3Var2.k0(objO5);
                } else {
                    x83Var8 = x83Var2;
                    z7 = false;
                }
                z6 = z3;
                is9.a(i10 & 112, (x83) objO5, ra3Var2, lu4VarM2, z6);
                ra3Var2.p(z7);
            } else {
                z6 = z3;
                x83Var8 = x83Var2;
                f = 24.0f;
                iu4Var = iu4Var2;
                lo8Var = lo8Var2;
                ra3Var2.a0(-1434178698);
                ra3Var2.p(false);
            }
            if (z5) {
                ra3Var2.a0(-1434136879);
                lu4 lu4VarM3 = ze9.m(iu4Var, 0.0f, 0.0f, f, 0.0f, 11);
                Object objO6 = ra3Var2.O();
                if (objO6 == lo8Var) {
                    objO6 = new rh(oy4Var, 16);
                    ra3Var2.k0(objO6);
                }
                kk8.a(lu4VarM3, R.drawable.ic_delete, (x83) objO6, ra3Var2, 384);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(-1433916810);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            x83Var6 = x83Var3;
            ra3Var2 = ra3Var;
            z6 = z3;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final boolean z12 = z6;
            m16VarT.d = new n93() { // from class: vs1
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i2 | 1);
                    int iJ2 = hv9.j(i3);
                    r79.a(z, z2, i, z12, z4, z5, x83Var7, x83Var8, x83Var6, x83Var4, x83Var5, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final String str, final String str2, final String str3, ye yeVar, final long j, final long j2, final int i, final float f, final x83 x83Var, final o93 o93Var, ra3 ra3Var, final int i2) {
        int i3;
        x83 x83Var2;
        ra3 ra3Var2;
        boolean z;
        boolean z2;
        final ye yeVar2 = yeVar;
        str3.getClass();
        x83Var.getClass();
        ra3Var.c0(889694800);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.f(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.f(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var.f(yeVar2) : ra3Var.h(yeVar2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.e(j) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.e(j2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.d(i) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= ra3Var.c(f) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            x83Var2 = x83Var;
            i3 |= ra3Var.h(x83Var2) ? 67108864 : 33554432;
        } else {
            x83Var2 = x83Var;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= ra3Var.h(o93Var) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (ra3Var.R(i4 & 1, (i4 & 306783379) != 306783378)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(ze9.k(iu4Var, f, 0.0f, 2), 1.0f);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var);
            }
            lu4 lu4VarA = u58.a(lu4VarC, (nx4) objO, null, false, null, x83Var2, 28);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, iu4Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            if (o93Var != null) {
                ra3Var.a0(-7887454);
                o93Var.h(nt6.i(iu4Var, 44.0f), ra3Var, Integer.valueOf(((i4 >> 24) & 112) | 6));
                h5a.b(ra3Var, nt6.n(iu4Var, 12.0f));
                ra3Var.p(false);
            } else {
                ra3Var.a0(-7774056);
                ra3Var.p(false);
            }
            int i5 = i4 >> 3;
            ra3Var2 = ra3Var;
            d(str, str2, 1, j, j2, i, new k74(1.0f, true), ra3Var2, (i4 & 14) | 384 | (i4 & 112) | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
            ra3Var2.p(true);
            if (str3.length() <= 0 && yeVar == null) {
                yeVar2 = yeVar;
                z2 = true;
                ra3Var2.a0(1716029788);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1714592132);
                lu4 lu4VarJ = ze9.j(r48.d(ln8.e(nt6.c(ze9.m(iu4Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), 1.0f), t86.c(6.0f, 22.0f, 22.0f, 22.0f)), ef1.b(0.14f, j), ej9.a), 14.0f, 10.0f);
                hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
                int iHashCode3 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL3 = ra3Var2.l();
                lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarJ);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, hh1VarA2);
                t58.e(xj1Var2, ra3Var2, qk5VarL3);
                hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD3);
                if (str3.length() > 0) {
                    ra3Var2.a0(1441186648);
                    nc7.b(str3, null, j2, null, 0L, null, null, 0L, null, 0L, 2, false, 5, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.j, i), ra3Var, ((i4 >> 6) & 14) | ((i4 >> 9) & 896), 24960, 110586);
                    ra3Var2 = ra3Var;
                    z = false;
                    ra3Var2.p(false);
                } else {
                    z = false;
                    ra3Var2.a0(1441450923);
                    ra3Var2.p(false);
                }
                if (yeVar == null) {
                    ra3Var2.a0(1441491563);
                    ra3Var2.p(z);
                    yeVar2 = yeVar;
                } else {
                    ra3Var2.a0(1441491564);
                    yeVar2 = yeVar;
                    boolean zF = ra3Var2.f(yeVar2);
                    Object objO2 = ra3Var2.O();
                    if (zF || objO2 == lo8Var) {
                        objO2 = new m40(yeVar2);
                        ra3Var2.k0(objO2);
                    }
                    e5a.b((m40) objO2, null, ln8.e(nt6.e(nt6.c(ze9.m(iu4Var, 0.0f, str3.length() > 0 ? 8.0f : 0.0f, 0.0f, 0.0f, 13), 1.0f), 120.0f), t86.b(16.0f)), null, yo1.a, 0.0f, null, ra3Var, 24632, 104);
                    ra3Var2 = ra3Var;
                    z = false;
                    ra3Var2.p(false);
                }
                z2 = true;
                ra3Var2.p(true);
                ra3Var2.p(z);
            }
            ra3Var2.p(z2);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ex2
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i2 | 1);
                    r79.b(str, str2, str3, yeVar2, j, j2, i, f, x83Var, o93Var, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02f4  */
    public static final void c(final String str, final String str2, final String str3, final Bitmap bitmap, final er3 er3Var, final ow5 ow5Var, final x83 x83Var, final boolean z, final long j, final long j2, int i, final float f, final x83 x83Var2, final ij1 ij1Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        ra3 ra3Var2;
        lo8 lo8Var;
        ye yeVar;
        boolean zF;
        Object objO;
        str2.getClass();
        str3.getClass();
        er3Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(1245964347);
        int i5 = i2 | (ra3Var.f(str) ? 4 : 2) | (ra3Var.f(str2) ? 32 : 16) | (ra3Var.f(str3) ? 256 : 128) | (ra3Var.h(bitmap) ? 2048 : 1024) | (ra3Var.d(er3Var.ordinal()) ? 16384 : 8192) | (ra3Var.d(ow5Var.ordinal()) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(x83Var) ? 1048576 : 524288) | (ra3Var.g(z) ? 8388608 : 4194304) | (ra3Var.e(j) ? 67108864 : 33554432) | (ra3Var.e(j2) ? 536870912 : 268435456);
        if ((i3 & 6) == 0) {
            i4 = i3 | (ra3Var.d(i) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ra3Var.c(f) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ra3Var.h(x83Var2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        int i6 = i4;
        if (ra3Var.R(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = ln8.e(nt6.c(ze9.k(iu4Var, f, 0.0f, 2), 1.0f), t86.b(28.0f));
            long jB = ef1.b(0.14f, j);
            il3 il3Var = ej9.a;
            lu4 lu4VarD = r48.d(lu4VarE, jB, il3Var);
            Object objO2 = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (objO2 == lo8Var2) {
                objO2 = hi0.e(ra3Var);
            }
            lu4 lu4VarI = ze9.i(u58.a(lu4VarD, (nx4) objO2, null, false, null, x83Var2, 28), 14.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarI);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z2 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, iu4Var);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            if (er3Var != er3.U) {
                ra3Var.a0(-1182300741);
                lu4 lu4VarD4 = r48.d(ln8.e(nt6.i(iu4Var, 44.0f), wd5.b(er3Var, ra3Var, (i5 >> 12) & 14)), j2, il3Var);
                sn4 sn4VarD = o70.d(ro3.V, false);
                int iHashCode3 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL3 = ra3Var.l();
                lu4 lu4VarD5 = x29.d(ra3Var, lu4VarD4);
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(e04Var);
                } else {
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, sn4VarD);
                t58.e(xj1Var2, ra3Var, qk5VarL3);
                hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD5);
                ij1Var.h(nt6.c, ra3Var, Integer.valueOf(((i6 >> 6) & 112) | 6));
                ra3Var.p(true);
                h5a.b(ra3Var, nt6.n(iu4Var, 12.0f));
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1181956703);
                ra3Var.p(false);
            }
            int i7 = i5 >> 15;
            d(str, str2, 2, j, j2, i, g96.b(iu4Var, 1.0f), ra3Var, (i5 & 14) | 384 | (i5 & 112) | (i7 & 7168) | (57344 & i7) | (458752 & (i6 << 15)));
            if (bitmap == null) {
                ra3Var.a0(-1181808648);
                ra3Var.p(false);
                ra3Var2 = ra3Var;
            } else {
                ra3Var.a0(-1181808647);
                boolean zF2 = ra3Var.f(bitmap);
                Object objO3 = ra3Var.O();
                if (zF2) {
                    lo8Var = lo8Var2;
                } else {
                    lo8Var = lo8Var2;
                    if (objO3 == lo8Var) {
                    }
                    yeVar = (ye) objO3;
                    h5a.b(ra3Var, nt6.n(iu4Var, 12.0f));
                    zF = ra3Var.f(yeVar);
                    objO = ra3Var.O();
                    if (zF || objO == lo8Var) {
                        objO = new m40(yeVar);
                        ra3Var.k0(objO);
                    }
                    e5a.b((m40) objO, null, r48.d(ln8.e(nt6.i(iu4Var, 44.0f), t86.b(16.0f)), j2, il3Var), null, yo1.a, 0.0f, null, ra3Var, 24632, 104);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(false);
                }
                objO3 = new ye(bitmap);
                ra3Var.k0(objO3);
                yeVar = (ye) objO3;
                h5a.b(ra3Var, nt6.n(iu4Var, 12.0f));
                zF = ra3Var.f(yeVar);
                objO = ra3Var.O();
                if (zF) {
                    objO = new m40(yeVar);
                    ra3Var.k0(objO);
                } else {
                    objO = new m40(yeVar);
                    ra3Var.k0(objO);
                }
                e5a.b((m40) objO, null, r48.d(ln8.e(nt6.i(iu4Var, 44.0f), t86.b(16.0f)), j2, il3Var), null, yo1.a, 0.0f, null, ra3Var, 24632, 104);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            if (str3.length() > 0) {
                ra3Var2.a0(1825444932);
                nc7.b(str3, ze9.m(iu4Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), j2, null, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.k, i), ra3Var2, ((i5 >> 6) & 14) | 48 | ((i5 >> 21) & 896), 24960, 110584);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1825714973);
                ra3Var2.p(false);
            }
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 12.0f, 0.0f, 0.0f, 13);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL4);
            hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD6);
            int i8 = i7 & 126;
            int i9 = i5 >> 18;
            int i10 = i9 & 896;
            ss9.a(ow5Var, x83Var, j, j2, nt6.e(g96.b(iu4Var, 1.0f), 12.0f), ra3Var2, i8 | i10 | (i9 & 7168));
            if (z) {
                ra3Var2.a0(1650876615);
                h5a.b(ra3Var2, nt6.n(iu4Var, 12.0f));
                nc7.b(ln4.i(xu9.b(((Number) x83Var.c()).floatValue(), 0.0f, 1.0f) * 100.0f) + "%", null, j, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 1, 0, ze9.n(((hn4) ra3Var2.j(jn4.a)).b.g, i), ra3Var2, i10 | 1572864, 24576, 114618);
                ra3Var2.p(false);
            } else {
                ra3Var2.a0(1651261976);
                ra3Var2.p(false);
            }
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            i = i;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final int i11 = i;
            m16VarT.d = new n93(str, str2, str3, bitmap, er3Var, ow5Var, x83Var, z, j, j2, i11, f, x83Var2, ij1Var, i2, i3) { // from class: fx2
                public final /* synthetic */ String U;
                public final /* synthetic */ String V;
                public final /* synthetic */ String W;
                public final /* synthetic */ Bitmap X;
                public final /* synthetic */ er3 Y;
                public final /* synthetic */ ow5 Z;
                public final /* synthetic */ x83 a0;
                public final /* synthetic */ boolean b0;
                public final /* synthetic */ long c0;
                public final /* synthetic */ long d0;
                public final /* synthetic */ int e0;
                public final /* synthetic */ float f0;
                public final /* synthetic */ x83 g0;
                public final /* synthetic */ ij1 h0;
                public final /* synthetic */ int i0;

                {
                    this.i0 = i3;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    int iJ2 = hv9.j(this.i0);
                    r79.c(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(final String str, final String str2, final int i, final long j, final long j2, final int i2, final lu4 lu4Var, ra3 ra3Var, final int i3) {
        int i4;
        String str3;
        int i5;
        long j3;
        ra3 ra3Var2;
        boolean z;
        boolean z2;
        ra3Var.c0(-646751707);
        if ((i3 & 6) == 0) {
            i4 = (ra3Var.f(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            str3 = str2;
            i4 |= ra3Var.f(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i3 & 384) == 0) {
            i5 = i;
            i4 |= ra3Var.d(i5) ? 256 : 128;
        } else {
            i5 = i;
        }
        if ((i3 & 3072) == 0) {
            j3 = j;
            i4 |= ra3Var.e(j3) ? 2048 : 1024;
        } else {
            j3 = j;
        }
        if ((i3 & 24576) == 0) {
            i4 |= ra3Var.e(j2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= ra3Var.d(i2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= ra3Var.f(lu4Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i4 & 1, (599187 & i4) != 599186)) {
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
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
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            String str4 = (str == null || r27.G(str) || str.equals(str2)) ? null : str;
            if (str4 == null) {
                ra3Var.a0(-1634339426);
                z = false;
                ra3Var.p(false);
                ra3Var2 = ra3Var;
                z2 = true;
            } else {
                z = false;
                ra3Var.a0(-1634339425);
                z2 = true;
                nc7.b(str4, null, j2, null, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, ze9.n(((hn4) ra3Var.j(jn4.a)).b.n, i2), ra3Var, (i4 >> 6) & 896, 24960, 110586);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
            if (str3.length() > 0) {
                ra3Var2.a0(-1634032680);
                hd7 hd7VarN = ze9.n(((hn4) ra3Var2.j(jn4.a)).b.h, i2);
                int i6 = i4 >> 3;
                ra3 ra3Var3 = ra3Var2;
                nc7.b(str3, null, j3, null, 0L, n63.c0, null, 0L, null, 0L, 2, false, i5, 0, hd7VarN, ra3Var3, (i6 & 14) | 1572864 | (i6 & 896), ((i4 << 6) & 57344) | 384, 110522);
                ra3Var2 = ra3Var3;
                ra3Var2.p(z);
            } else {
                ra3Var2.a0(-1633760717);
                ra3Var2.p(z);
            }
            ra3Var2.p(z2);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: gx2
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r79.d(str, str2, i, j, j2, i2, lu4Var, (ra3) obj, hv9.j(i3 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(int i, boolean z, boolean z2, x83 x83Var, x83 x83Var2, final x83 x83Var3, x83 x83Var4, ra3 ra3Var, int i2) {
        boolean z3;
        x83 x83Var5;
        ra3 ra3Var2;
        final boolean z4 = z;
        final x83 x83Var6 = x83Var;
        x83Var6.getClass();
        x83Var4.getClass();
        ra3Var.c0(1365980275);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.g(z4) ? 32 : 16) | (ra3Var.g(z2) ? 256 : 128) | (ra3Var.h(x83Var6) ? 2048 : 1024) | (ra3Var.h(x83Var2) ? 16384 : 8192) | (ra3Var.h(x83Var3) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.h(x83Var4) ? 1048576 : 524288);
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = st6.a;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(iu4Var, 56.0f);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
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
            t58.e(xj1Var, ra3Var, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 24.0f, 0.0f, 0.0f, 0.0f, 14);
            boolean z6 = (i3 & 3670016) == 1048576;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z6 || objO == lo8Var) {
                objO = new xs1(1, x83Var4);
                ra3Var.k0(objO);
            }
            kk8.a(lu4VarM, R.drawable.ic_arrow_back, (x83) objO, ra3Var, 0);
            lu4 lu4VarP = nt6.p(ze9.m(nt6.p(new k74(1.0f, true), 3), 20.0f, 0.0f, 0.0f, 0.0f, 14), 2);
            String strC = p6a.c(R.string.notifications_title, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP, ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.g, ra3Var, 1572864, 0, 131000);
            lu4 lu4VarR = nt6.r(iu4Var);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarR);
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
            z4 = z;
            x83Var6 = x83Var;
            ln4.b(Integer.valueOf(i), null, null, null, null, null, i29.c(-1400616315, new p93() { // from class: ys1
                @Override // defpackage.p93
                public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj2).intValue();
                    ra3 ra3Var3 = (ra3) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((lk) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ra3Var3.d(iIntValue) ? 32 : 16;
                    }
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        iu4 iu4Var2 = iu4.b;
                        lo8 lo8Var2 = wk1.a;
                        if (iIntValue == 0) {
                            ra3Var3.a0(-153276939);
                            Object objO2 = ra3Var3.O();
                            Object obj5 = objO2;
                            if (objO2 == lo8Var2) {
                                Integer numValueOf2 = Integer.valueOf(R.drawable.ic_sun_scaled);
                                r67 r67Var = r67.V;
                                List listL = qz8.l(new p67(numValueOf2, null, null, r67Var, null, null, null, 502), new p67(Integer.valueOf(R.drawable.ic_moon_scaled), null, null, r67Var, null, null, null, 502));
                                ra3Var3.k0(listL);
                                obj5 = listL;
                            }
                            List list = (List) obj5;
                            lu4 lu4VarE2 = nt6.e(nt6.n(ze9.l(iu4Var2, 8.0f, 0.0f, 8.0f, 0.0f), 80.0f), 40.0f);
                            i07 i07Var2 = jn4.a;
                            ra4 ra4Var = new ra4(new ef1(((hn4) ra3Var3.j(i07Var2)).a.b), new ef1(((hn4) ra3Var3.j(i07Var2)).a.q), new ef1(((hn4) ra3Var3.j(i07Var2)).a.a), new ef1(((hn4) ra3Var3.j(i07Var2)).a.H), new ch2(20.0f), new ch2(4.0f), null, false, 416);
                            x83 x83Var7 = x83Var6;
                            boolean zF = ra3Var3.f(x83Var7);
                            Object objO3 = ra3Var3.O();
                            Object obj6 = objO3;
                            if (zF || objO3 == lo8Var2) {
                                cq0 cq0Var = new cq0(2, x83Var7);
                                ra3Var3.k0(cq0Var);
                                obj6 = cq0Var;
                            }
                            gt9.b(lu4VarE2, list, z4 ? 1 : 0, ra4Var, false, false, false, (z83) obj6, ra3Var3, 6, 112);
                            ra3Var3.p(false);
                        } else {
                            ra3Var3.a0(-151966104);
                            lu4 lu4VarM2 = ze9.m(iu4Var2, 0.0f, 0.0f, 8.0f, 0.0f, 11);
                            x83 x83Var8 = x83Var3;
                            boolean zF2 = ra3Var3.f(x83Var8);
                            Object objO4 = ra3Var3.O();
                            Object obj7 = objO4;
                            if (zF2 || objO4 == lo8Var2) {
                                s1 s1Var = new s1(27, x83Var8);
                                ra3Var3.k0(s1Var);
                                obj7 = s1Var;
                            }
                            kk8.a(lu4VarM2, R.drawable.ic_info, (x83) obj7, ra3Var3, 6);
                            ra3Var3.p(false);
                        }
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, (i3 & 14) | 1572864, 62);
            ra3Var2 = ra3Var;
            lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 0.0f, 24.0f, 0.0f, 11);
            boolean z7 = (i3 & 57344) == 16384;
            Object objO2 = ra3Var2.O();
            if (z7 || objO2 == lo8Var) {
                x83Var5 = x83Var2;
                objO2 = new s1(25, x83Var5);
                ra3Var2.k0(objO2);
            } else {
                x83Var5 = x83Var2;
            }
            z3 = z2;
            is9.a((i3 >> 3) & 112, (x83) objO2, ra3Var2, lu4VarM2, z3);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            z3 = z2;
            x83Var5 = x83Var2;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ws1(i, z4, z3, x83Var6, x83Var5, x83Var3, x83Var4, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public static final boolean f(b53 b53Var, ni niVar) {
        int iOrdinal = b53Var.c1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b53 b53VarC = l0a.c(b53Var);
                if (b53VarC == null) {
                    ev2.r("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = b53VarC.c1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (f(b53VarC, niVar) || h(b53Var, b53VarC, 2, niVar) || (b53VarC.Z0().a && ((Boolean) niVar.n(b53VarC)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            ev2.m();
                            return false;
                        }
                        ev2.r("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return h(b53Var, b53VarC, 2, niVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ev2.m();
                    return false;
                }
                if (!i(b53Var, niVar)) {
                    if (!(b53Var.Z0().a ? ((Boolean) niVar.n(b53Var)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return i(b53Var, niVar);
    }

    public static final boolean g(b53 b53Var, ni niVar) {
        int iOrdinal = b53Var.c1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                b53 b53VarC = l0a.c(b53Var);
                if (b53VarC != null) {
                    return g(b53VarC, niVar) || h(b53Var, b53VarC, 1, niVar);
                }
                ev2.r("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return b53Var.Z0().a ? ((Boolean) niVar.n(b53Var)).booleanValue() : j(b53Var, niVar);
                }
                ev2.m();
                return false;
            }
        }
        return j(b53Var, niVar);
    }

    public static final boolean h(b53 b53Var, b53 b53Var2, int i, ni niVar) {
        if (k(b53Var, b53Var2, i, niVar)) {
            return true;
        }
        Boolean bool = (Boolean) x5a.b(b53Var, i, new d5(((n43) ((uc) x99.i(b53Var)).getFocusOwner()).f(), b53Var, b53Var2, i, niVar, 4));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean i(b53 b53Var, ni niVar) {
        Object[] objArr = new b53[16];
        if (!b53Var.U.h0) {
            vv3.b("visitChildren called on an unattached node");
        }
        ty4 ty4Var = new ty4(new ku4[16]);
        ku4 ku4Var = b53Var.U;
        ku4 ku4Var2 = ku4Var.Z;
        if (ku4Var2 == null) {
            x99.a(ty4Var, ku4Var);
        } else {
            ty4Var.c(ku4Var2);
        }
        int i = 0;
        while (true) {
            int i2 = ty4Var.W;
            if (i2 == 0) {
                break;
            }
            ku4 ku4VarB = (ku4) ty4Var.n(i2 - 1);
            if ((ku4VarB.X & 1024) == 0) {
                x99.a(ty4Var, ku4VarB);
            } else {
                while (ku4VarB != null) {
                    if ((ku4VarB.W & 1024) != 0) {
                        ty4 ty4Var2 = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof b53) {
                                b53 b53Var2 = (b53) ku4VarB;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = b53Var2;
                                i = i3;
                            } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                int i4 = 0;
                                for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                    if ((ku4Var3.W & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            ku4VarB = ku4Var3;
                                        } else {
                                            if (ty4Var2 == null) {
                                                ty4Var2 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var2.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var2.c(ku4Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var2);
                        }
                        break;
                    }
                    ku4VarB = ku4VarB.Z;
                }
            }
        }
        Arrays.sort(objArr, 0, i, e53.b);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                b53 b53Var3 = (b53) objArr[i5];
                if (l0a.d(b53Var3) && f(b53Var3, niVar)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static final boolean j(b53 b53Var, ni niVar) {
        Object[] objArr = new b53[16];
        if (!b53Var.U.h0) {
            vv3.b("visitChildren called on an unattached node");
        }
        ty4 ty4Var = new ty4(new ku4[16]);
        ku4 ku4Var = b53Var.U;
        ku4 ku4Var2 = ku4Var.Z;
        if (ku4Var2 == null) {
            x99.a(ty4Var, ku4Var);
        } else {
            ty4Var.c(ku4Var2);
        }
        int i = 0;
        while (true) {
            int i2 = ty4Var.W;
            if (i2 == 0) {
                break;
            }
            ku4 ku4VarB = (ku4) ty4Var.n(i2 - 1);
            if ((ku4VarB.X & 1024) == 0) {
                x99.a(ty4Var, ku4VarB);
            } else {
                while (ku4VarB != null) {
                    if ((ku4VarB.W & 1024) != 0) {
                        ty4 ty4Var2 = null;
                        while (ku4VarB != null) {
                            if (ku4VarB instanceof b53) {
                                b53 b53Var2 = (b53) ku4VarB;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = b53Var2;
                                i = i3;
                            } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                int i4 = 0;
                                for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                    if ((ku4Var3.W & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            ku4VarB = ku4Var3;
                                        } else {
                                            if (ty4Var2 == null) {
                                                ty4Var2 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB != null) {
                                                ty4Var2.c(ku4VarB);
                                                ku4VarB = null;
                                            }
                                            ty4Var2.c(ku4Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            ku4VarB = x99.b(ty4Var2);
                        }
                        break;
                    }
                    ku4VarB = ku4VarB.Z;
                }
            }
        }
        Arrays.sort(objArr, 0, i, e53.b);
        for (int i5 = 0; i5 < i; i5++) {
            b53 b53Var3 = (b53) objArr[i5];
            if (l0a.d(b53Var3) && g(b53Var3, niVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:129:0x019e  */
    /* JADX WARN: Code duplicated, block: B:158:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[ADDED_TO_REGION, LOOP:6: B:92:0x013a->B:120:0x0187, LOOP_START, PHI: r13
      0x013a: PHI (r13v13 ku4) = (r13v7 ku4), (r13v14 ku4) binds: [B:91:0x0138, B:120:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    public static final boolean k(b53 b53Var, b53 b53Var2, int i, ni niVar) {
        ku4 ku4Var;
        ku4 ku4Var2;
        u64 u64VarH;
        gb gbVar;
        ku4 ku4VarB;
        ty4 ty4Var;
        if (b53Var.c1() != x43.V) {
            ev2.r("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new b53[16];
        if (!b53Var.U.h0) {
            vv3.b("visitChildren called on an unattached node");
        }
        ty4 ty4Var2 = new ty4(new ku4[16]);
        ku4 ku4Var3 = b53Var.U;
        ku4 ku4Var4 = ku4Var3.Z;
        if (ku4Var4 == null) {
            x99.a(ty4Var2, ku4Var3);
        } else {
            ty4Var2.c(ku4Var4);
        }
        int i2 = 0;
        while (true) {
            int i3 = ty4Var2.W;
            ku4Var = null;
            if (i3 == 0) {
                break;
            }
            ku4 ku4VarB2 = (ku4) ty4Var2.n(i3 - 1);
            if ((ku4VarB2.X & 1024) == 0) {
                x99.a(ty4Var2, ku4VarB2);
            } else {
                while (ku4VarB2 != null) {
                    if ((ku4VarB2.W & 1024) != 0) {
                        ty4 ty4Var3 = null;
                        while (ku4VarB2 != null) {
                            if (ku4VarB2 instanceof b53) {
                                b53 b53Var3 = (b53) ku4VarB2;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = b53Var3;
                                i2 = i4;
                            } else if ((ku4VarB2.W & 1024) != 0 && (ku4VarB2 instanceof qb2)) {
                                int i5 = 0;
                                for (ku4 ku4Var5 = ((qb2) ku4VarB2).j0; ku4Var5 != null; ku4Var5 = ku4Var5.Z) {
                                    if ((ku4Var5.W & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            ku4VarB2 = ku4Var5;
                                        } else {
                                            if (ty4Var3 == null) {
                                                ty4Var3 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB2 != null) {
                                                ty4Var3.c(ku4VarB2);
                                                ku4VarB2 = null;
                                            }
                                            ty4Var3.c(ku4Var5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            ku4VarB2 = x99.b(ty4Var3);
                        }
                        break;
                    }
                    ku4VarB2 = ku4VarB2.Z;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, e53.b);
        if (i != 1) {
            if (i != 2) {
                ev2.r("This function should only be used for 1-D focus search");
                return false;
            }
            ox3 ox3VarI = xu9.i(0, i2);
            int i6 = ox3VarI.U;
            int i7 = ox3VarI.V;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        b53 b53Var4 = (b53) objArr[i7];
                        if (l0a.d(b53Var4) && f(b53Var4, niVar)) {
                            return true;
                        }
                    }
                    if (oz3.d(objArr[i7], b53Var2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!b53Var.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4Var2 = b53Var.U.Y;
                u64VarH = x99.h(b53Var);
                loop5: while (u64VarH != null) {
                    if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                        while (ku4Var2 != null) {
                            if ((ku4Var2.W & 1024) != 0) {
                                ku4VarB = ku4Var2;
                                ty4Var = null;
                                while (ku4VarB != null) {
                                    if (ku4VarB instanceof b53) {
                                        ku4Var = ku4VarB;
                                        break loop5;
                                    }
                                    if ((ku4VarB.W & 1024) == 0) {
                                    }
                                    ku4VarB = x99.b(ty4Var);
                                }
                            }
                            ku4Var2 = ku4Var2.Y;
                        }
                    }
                    u64VarH = u64VarH.u();
                    if (u64VarH != null) {
                    }
                }
                if (ku4Var != null) {
                    return ((Boolean) niVar.n(b53Var)).booleanValue();
                }
            }
            return false;
        }
        ox3 ox3VarI2 = xu9.i(0, i2);
        int i8 = ox3VarI2.U;
        int i9 = ox3VarI2.V;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    b53 b53Var5 = (b53) objArr[i8];
                    if (l0a.d(b53Var5) && g(b53Var5, niVar)) {
                        return true;
                    }
                }
                if (oz3.d(objArr[i8], b53Var2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && b53Var.Z0().a) {
            if (!b53Var.U.h0) {
                vv3.b("visitAncestors called on an unattached node");
            }
            ku4Var2 = b53Var.U.Y;
            u64VarH = x99.h(b53Var);
            loop5: while (u64VarH != null) {
                if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                    while (ku4Var2 != null) {
                        if ((ku4Var2.W & 1024) != 0) {
                            ku4VarB = ku4Var2;
                            ty4Var = null;
                            while (ku4VarB != null) {
                                if (ku4VarB instanceof b53) {
                                    ku4Var = ku4VarB;
                                    break loop5;
                                }
                                if ((ku4VarB.W & 1024) == 0 && (ku4VarB instanceof qb2)) {
                                    int i10 = 0;
                                    for (ku4 ku4Var6 = ((qb2) ku4VarB).j0; ku4Var6 != null; ku4Var6 = ku4Var6.Z) {
                                        if ((ku4Var6.W & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                ku4VarB = ku4Var6;
                                            } else {
                                                if (ty4Var == null) {
                                                    ty4Var = new ty4(new ku4[16]);
                                                }
                                                if (ku4VarB != null) {
                                                    ty4Var.c(ku4VarB);
                                                    ku4VarB = null;
                                                }
                                                ty4Var.c(ku4Var6);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                ku4VarB = x99.b(ty4Var);
                            }
                        }
                        ku4Var2 = ku4Var2.Y;
                    }
                }
                u64VarH = u64VarH.u();
                ku4Var2 = (u64VarH != null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
            }
            if (ku4Var != null) {
                return ((Boolean) niVar.n(b53Var)).booleanValue();
            }
        }
        return false;
    }

    public static int l(Object obj) {
        return (int) (((long) Integer.rotateLeft((int) (((long) (obj == null ? 0 : obj.hashCode())) * (-862048943)), 15)) * 461845907);
    }
}
