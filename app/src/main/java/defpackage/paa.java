package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class paa {
    public static final void a(cm cmVar, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1398329784);
        int i2 = (ra3Var2.d(cmVar.ordinal()) ? 4 : 2) | i | (ra3Var2.h(z83Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var2.R(i2 & 1, (i2 & 19) != 18)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarC);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            cm cmVar2 = cm.U;
            boolean z = cmVar != cmVar2;
            int i4 = i2 & 112;
            boolean zD = (i4 == 32) | ra3Var2.d(cmVar2.ordinal());
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                objO = new p3(28, z83Var, cmVar2);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM, R.string.settings_capsule_expand_animation_style_title, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_anim_style_fruit);
                Integer numValueOf2 = Integer.valueOf(R.string.settings_capsule_expand_animation_style_fruid);
                r67 r67Var = r67.U;
                objO2 = qz8.l(new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500), new p67(Integer.valueOf(R.drawable.ic_anim_style_robot), Integer.valueOf(R.string.settings_capsule_expand_animation_style_robot), null, r67Var, null, null, null, 500));
                ra3Var2.k0(objO2);
            }
            List list = (List) objO2;
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i5 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
            int iOrdinal = cmVar.ordinal();
            ra4 ra4VarC = s7a.c(1, ra3Var2, false);
            boolean z2 = i4 == 32;
            Object objO3 = ra3Var2.O();
            if (z2 || objO3 == lo8Var) {
                objO3 = new u4(3, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, cmVar, z83Var, i3);
        }
    }

    public static final void b(g70 g70Var, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        int i2;
        int i3;
        ra3 ra3Var3 = ra3Var;
        ra3Var3.c0(1940791738);
        int i4 = (ra3Var3.d(g70Var.ordinal()) ? 4 : 2) | i | (ra3Var3.h(z83Var) ? 32 : 16);
        if (ra3Var3.R(i4 & 1, (i4 & 19) != 18)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarC);
            qk1.h.getClass();
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(u64.M0);
            } else {
                ra3Var3.n0();
            }
            t58.e(m7a.a0, ra3Var3, hh1VarA);
            t58.e(m7a.Z, ra3Var3, qk5VarL);
            t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
            t58.d(ra3Var3);
            t58.e(m7a.Y, ra3Var3, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            g70 g70Var2 = g70.V;
            boolean z = g70Var != g70Var2;
            int i5 = i4 & 112;
            boolean zD = (i5 == 32) | ra3Var3.d(g70Var2.ordinal());
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (zD || objO == lo8Var) {
                objO = new p3(27, z83Var, g70Var2);
                ra3Var3.k0(objO);
            }
            wf7.a(lu4VarM, R.string.settings_capsule_bounce_intensity, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var3, 0, 24);
            Object objO2 = ra3Var3.O();
            Object obj = objO2;
            if (objO2 == lo8Var) {
                ft2 ft2Var = g70.Z;
                ArrayList arrayList = new ArrayList(ye1.r(ft2Var, 10));
                i0 i0Var = new i0(0, ft2Var);
                while (i0Var.hasNext()) {
                    g70 g70Var3 = (g70) i0Var.next();
                    int iOrdinal = g70Var3.ordinal();
                    if (iOrdinal == 0) {
                        i2 = R.drawable.ic_bounce_none;
                    } else if (iOrdinal == 1) {
                        i2 = R.drawable.ic_bounce_normal;
                    } else if (iOrdinal == 2) {
                        i2 = R.drawable.ic_bounce_hight;
                    } else {
                        if (iOrdinal != 3) {
                            ev2.m();
                            return;
                        }
                        i2 = R.drawable.ic_bounce_highest;
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    int iOrdinal2 = g70Var3.ordinal();
                    if (iOrdinal2 == 0) {
                        i3 = R.string.settings_capsule_bounce_short_none;
                    } else if (iOrdinal2 == 1) {
                        i3 = R.string.settings_capsule_bounce_short_normal;
                    } else if (iOrdinal2 == 2) {
                        i3 = R.string.settings_capsule_bounce_short_high;
                    } else {
                        if (iOrdinal2 != 3) {
                            ev2.m();
                            return;
                        }
                        i3 = R.string.settings_capsule_bounce_short_max;
                    }
                    arrayList.add(new p67(numValueOf, Integer.valueOf(i3), null, r67.U, null, null, null, 500));
                }
                ra3Var3.k0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i6 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 72.0f);
            int iOrdinal3 = g70Var.ordinal();
            ra4 ra4VarC = s7a.c(0, ra3Var3, true);
            boolean z2 = i5 == 32;
            Object objO3 = ra3Var3.O();
            if (z2 || objO3 == lo8Var) {
                objO3 = new u4(2, z83Var);
                ra3Var3.k0(objO3);
            }
            gt9.b(lu4VarE, list, iOrdinal3, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3 ra3Var4 = ra3Var;
            ra3Var4.p(true);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ud0(i, g70Var, z83Var, 29);
        }
    }

    public static final void c(q05 q05Var, bp0 bp0Var, ra3 ra3Var, int i) {
        bp0 bp0Var2;
        int i2;
        q05Var.getClass();
        ra3Var.c0(-215719592);
        int i3 = (ra3Var.h(q05Var) ? 4 : 2) | i | 16;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-113);
                    bp0Var2 = (bp0) fz8.c(m26.a(bp0.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-113);
                bp0Var2 = bp0Var;
            }
            ra3Var.q();
            oy4 oy4VarC = a5a.c(bp0Var2.f, ra3Var);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            oy4 oy4VarC2 = a5a.c(bp0Var2.g, ra3Var);
            oy4 oy4VarC3 = a5a.c(bp0Var2.h, ra3Var);
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            Object[] objArr = new Object[0];
            boolean zG = ra3Var.g(zBooleanValue);
            Object objO2 = ra3Var.O();
            if (zG || objO2 == lo8Var) {
                objO2 = new so0(0, zBooleanValue);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) iw9.c(objArr, (x83) objO2, ra3Var, 0);
            Object[] objArr2 = new Object[0];
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new e4(21);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var3 = (oy4) iw9.c(objArr2, (x83) objO3, ra3Var, 48);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(new rt5(0, false, false, false));
                ra3Var.k0(objO4);
            }
            xl4.b(bp0Var2.d, q05Var, ra3Var, (i2 << 3) & 112);
            g69.b(i29.c(-1483285088, new wo0(q05Var, oy4Var2, oy4Var3, oy4VarC, bp0Var2, dt7Var, oy4VarC2, oy4VarC3, (oy4) objO4, oy4Var), ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            bp0Var2 = bp0Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, q05Var, bp0Var2, 1);
        }
    }

    public static void d(oy4 oy4Var, int i) {
        oy4Var.setValue(new rt5(((rt5) oy4Var.getValue()).a + 1, (i & 2) == 0, (i & 4) == 0, (i & 8) == 0));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static final void e(lu4 lu4Var, int i, x83 x83Var, String str, Integer num, String str2, ra3 ra3Var, int i2) {
        int i3;
        ra3 ra3Var2;
        Object obj;
        int i4;
        int i5;
        b30 b30Var;
        x83 x83Var2;
        int i6;
        xj1 xj1Var;
        xj1 xj1Var2;
        il3 il3Var;
        xj1 xj1Var3;
        xj1 xj1Var4;
        boolean z;
        int i7;
        ra3 ra3Var3;
        ?? r15;
        ra3 ra3Var4;
        ?? r2;
        ra3 ra3Var5;
        ra3 ra3Var6 = ra3Var;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var6.c0(1291772961);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var6.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var6.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var6.h(x83Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var6.f(str) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var6.f(num) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var6.f(str2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var6.R(i3 & 1, (74899 & i3) != 74898)) {
            lu4 lu4VarF = nt6.f(nt6.c(lu4Var, 1.0f), st6.c, Float.NaN);
            long j = p58.f(ra3Var6).D;
            il3 il3Var2 = ej9.a;
            lu4 lu4VarD = r48.d(lu4VarF, j, il3Var2);
            boolean z2 = (i3 & 896) == 256;
            Object objO = ra3Var6.O();
            if (z2) {
                Object xs1Var = new xs1(23, x83Var);
                ra3Var6.k0(xs1Var);
                obj = xs1Var;
            } else {
                obj = objO;
                if (objO == wk1.a) {
                    Object xs1Var2 = new xs1(23, x83Var);
                    ra3Var6.k0(xs1Var2);
                    obj = xs1Var2;
                }
            }
            lu4 lu4VarB = u58.b(lu4VarD, false, null, null, (x83) obj, 15);
            b30 b30Var2 = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var2, false);
            int iHashCode = Long.hashCode(ra3Var6.T);
            qk5 qk5VarL = ra3Var6.l();
            lu4 lu4VarD2 = x29.d(ra3Var6, lu4VarB);
            qk1.h.getClass();
            ra3Var6.e0();
            boolean z3 = ra3Var6.S;
            x83 x83Var3 = u64.M0;
            if (z3) {
                ra3Var6.k(x83Var3);
            } else {
                ra3Var6.n0();
            }
            xj1 xj1Var5 = m7a.a0;
            t58.e(xj1Var5, ra3Var6, sn4VarD);
            xj1 xj1Var6 = m7a.Z;
            t58.e(xj1Var6, ra3Var6, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var7 = m7a.b0;
            t58.e(xj1Var7, ra3Var6, numValueOf);
            t58.d(ra3Var6);
            xj1 xj1Var8 = m7a.Y;
            t58.e(xj1Var8, ra3Var6, lu4VarD2);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarJ = ze9.j(iu4Var, 16.0f, 4.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var6, 48);
            int iHashCode2 = Long.hashCode(ra3Var6.T);
            qk5 qk5VarL2 = ra3Var6.l();
            lu4 lu4VarD3 = x29.d(ra3Var6, lu4VarJ);
            ra3Var6.e0();
            if (ra3Var6.S) {
                ra3Var6.k(x83Var3);
            } else {
                ra3Var6.n0();
            }
            t58.e(xj1Var5, ra3Var6, f96VarA);
            t58.e(xj1Var6, ra3Var6, qk5VarL2);
            hi0.r(iHashCode2, ra3Var6, xj1Var7, ra3Var6);
            t58.e(xj1Var8, ra3Var6, lu4VarD3);
            if (str2 == null && num == null) {
                ra3Var6.a0(-1016736073);
                ra3Var6.p(false);
                r2 = 0;
                x83Var2 = x83Var3;
                i6 = i3;
                xj1Var = xj1Var8;
                xj1Var2 = xj1Var7;
                il3Var = il3Var2;
                xj1Var3 = xj1Var5;
                xj1Var4 = xj1Var6;
                b30Var = b30Var2;
                r15 = 1;
                i4 = 1572864;
                i5 = 14;
                i7 = 6;
                ra3Var4 = ra3Var6;
            } else {
                ra3Var6.a0(937005766);
                i4 = 1572864;
                i5 = 14;
                lu4 lu4VarD4 = r48.d(nt6.i(ze9.m(iu4Var, 0.0f, 0.0f, 16.0f, 0.0f, 11), st6.x), p58.f(ra3Var6).h, sq1.Z.U);
                sn4 sn4VarD2 = o70.d(b30Var2, false);
                int iHashCode3 = Long.hashCode(ra3Var6.T);
                qk5 qk5VarL3 = ra3Var6.l();
                lu4 lu4VarD5 = x29.d(ra3Var6, lu4VarD4);
                ra3Var6.e0();
                if (ra3Var6.S) {
                    ra3Var6.k(x83Var3);
                } else {
                    ra3Var6.n0();
                }
                t58.e(xj1Var5, ra3Var6, sn4VarD2);
                t58.e(xj1Var6, ra3Var6, qk5VarL3);
                hi0.r(iHashCode3, ra3Var6, xj1Var7, ra3Var6);
                t58.e(xj1Var8, ra3Var6, lu4VarD5);
                if (str2 != null) {
                    ra3Var6.a0(341066850);
                    i7 = 6;
                    xj1Var2 = xj1Var7;
                    il3Var = il3Var2;
                    z = false;
                    b30Var = b30Var2;
                    x83Var2 = x83Var3;
                    i6 = i3;
                    xj1Var3 = xj1Var5;
                    xj1Var4 = xj1Var6;
                    xj1Var = xj1Var8;
                    nc7.b(str2, null, p58.f(ra3Var6).a, null, 0L, n63.d0, null, 0L, null, 0L, 0, false, 1, 0, p58.g(ra3Var6).h, ra3Var, ((i3 >> 15) & 14) | 1572864, 24576, 114618);
                    ra3 ra3Var7 = ra3Var;
                    ra3Var7.p(false);
                    ra3Var3 = ra3Var7;
                } else {
                    b30Var = b30Var2;
                    x83Var2 = x83Var3;
                    i6 = i3;
                    xj1Var = xj1Var8;
                    xj1Var2 = xj1Var7;
                    il3Var = il3Var2;
                    xj1Var3 = xj1Var5;
                    xj1Var4 = xj1Var6;
                    z = false;
                    z = false;
                    i7 = 6;
                    if (num != null) {
                        ra3Var6.a0(-404630048);
                        uq3.a(no8.e(num.intValue(), ra3Var6, ((i6 >> 9) & 112) | 6), null, null, p58.f(ra3Var6).a, ra3Var, 48, 4);
                        ra3 ra3Var8 = ra3Var;
                        ra3Var8.p(false);
                        ra3Var3 = ra3Var8;
                    } else {
                        ra3Var6.a0(341574134);
                        ra3Var6.p(false);
                        ra3Var3 = ra3Var6;
                    }
                }
                r15 = 1;
                ra3Var3.p(true);
                ra3Var3.p(z);
                r2 = z;
                ra3Var4 = ra3Var3;
            }
            lu4 lu4VarP = nt6.p(ze9.k(new k74(1.0f, r15), 0.0f, str != null ? 12.0f : 0.0f, r15), 2);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var4, r2);
            int iHashCode4 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL4 = ra3Var4.l();
            lu4 lu4VarD6 = x29.d(ra3Var4, lu4VarP);
            ra3Var4.e0();
            if (ra3Var4.S) {
                ra3Var4.k(x83Var2);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var3, ra3Var4, hh1VarA);
            t58.e(xj1Var4, ra3Var4, qk5VarL4);
            hi0.r(iHashCode4, ra3Var4, xj1Var2, ra3Var4);
            xj1 xj1Var9 = xj1Var;
            t58.e(xj1Var9, ra3Var4, lu4VarD6);
            nc7.b(p6a.c(i, ra3Var4), null, p58.f(ra3Var4).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var4).k, ra3Var, 0, 0, 131066);
            ra3 ra3Var9 = ra3Var;
            if (str != null) {
                ra3Var9.a0(1120071041);
                nc7.b(str, ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), p58.f(ra3Var9).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var9).k, 0L, jaa.f(i5), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, ((i6 >> 9) & 14) | i4, 0, 131000);
                ra3 ra3Var10 = ra3Var;
                ra3Var10.p(r2);
                ra3Var5 = ra3Var10;
            } else {
                ra3Var9.a0(1120409313);
                ra3Var9.p(r2);
                ra3Var5 = ra3Var9;
            }
            ra3Var5.p(true);
            lu4 lu4VarD7 = r48.d(ln8.e(nt6.i(ze9.m(r21, 16.0f, 0.0f, 0.0f, 0.0f, 14), 28.0f), t86.a), p58.f(ra3Var5).H, il3Var);
            sn4 sn4VarD3 = o70.d(b30Var, r2);
            int iHashCode5 = Long.hashCode(ra3Var5.T);
            qk5 qk5VarL5 = ra3Var5.l();
            lu4 lu4VarD8 = x29.d(ra3Var5, lu4VarD7);
            ra3Var5.e0();
            if (ra3Var5.S) {
                ra3Var5.k(x83Var2);
            } else {
                ra3Var5.n0();
            }
            t58.e(xj1Var3, ra3Var5, sn4VarD3);
            t58.e(xj1Var4, ra3Var5, qk5VarL5);
            hi0.r(iHashCode5, ra3Var5, xj1Var2, ra3Var5);
            t58.e(xj1Var9, ra3Var5, lu4VarD8);
            uq3.a(no8.e(R.drawable.ic_chevron_right_centered, ra3Var5, i7), null, nt6.i(r21, 20.0f), p58.f(ra3Var5).s, ra3Var5, 432, 0);
            uq1.s(ra3Var5, true, true, true);
            ra3Var2 = ra3Var5;
        } else {
            ra3Var6.U();
            ra3Var2 = ra3Var6;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new rt(lu4Var, i, x83Var, str, num, str2, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(boolean z, z83 z83Var, ra3 ra3Var, int i) {
        ra3Var.c0(65479683);
        int i2 = (ra3Var.g(z) ? 4 : 2) | i | (ra3Var.h(z83Var) ? 32 : 16);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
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
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.capsule_animations_preview_state, null, null, null, ra3Var, 0, 28);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                Integer numValueOf = Integer.valueOf(R.string.status_bar_hiding_collapsed);
                r67 r67Var = r67.U;
                objO = qz8.l(new p67(null, numValueOf, null, r67Var, null, null, 71, 437), new p67(null, Integer.valueOf(R.string.status_bar_hiding_mini), null, r67Var, null, null, 73, 437));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC2, 56.0f);
            ra4 ra4VarC = s7a.c(1, ra3Var, false);
            Object[] objArr = (i2 & 112) == 32;
            Object objO2 = ra3Var.O();
            if (objArr != false || objO2 == lo8Var) {
                objO2 = new u4(4, z83Var);
                ra3Var.k0(objO2);
            }
            gt9.b(lu4VarE, list, z ? 1 : 0, ra4VarC, false, false, false, (z83) objO2, ra3Var, 0, 112);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xo0(i, i3, z83Var, z);
        }
    }

    public static final long g() {
        return Thread.currentThread().getId();
    }
}
