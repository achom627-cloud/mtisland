package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pg9 {
    public static final /* synthetic */ int a = 0;

    public static final void a(final lu4 lu4Var, k21 k21Var, final tm5 tm5Var, final yp5 yp5Var, final ao5 ao5Var, final zn5 zn5Var, final float f, final boolean z, final float f2, float f3, final float f4, final int i, final int i2, final z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i3, final int i4) {
        int i5;
        int i6;
        float f5;
        final float f6;
        tm5 tm5Var2;
        yp5 yp5Var2;
        x83 x83Var2;
        qz6 qz6Var;
        dt7 dt7Var;
        qz6 qz6Var2;
        qz6 qz6Var3;
        int i7;
        ra3 ra3Var2;
        k21 k21Var2;
        boolean z2;
        boolean z3;
        final k21 k21Var3 = k21Var;
        yp5 yp5Var3 = yp5Var;
        ra3 ra3Var3 = ra3Var;
        lu4Var.getClass();
        k21Var3.getClass();
        zn5Var.getClass();
        z83Var.getClass();
        x83Var.getClass();
        ra3Var3.c0(742572854);
        if ((i3 & 6) == 0) {
            i5 = (ra3Var3.f(lu4Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i8 = i5;
        if ((i3 & 48) == 0) {
            i6 = i8 | ((i3 & 64) == 0 ? ra3Var3.f(k21Var3) : ra3Var3.h(k21Var3) ? 32 : 16);
        } else {
            i6 = i8;
        }
        if ((i3 & 384) == 0) {
            i6 |= (i3 & 512) == 0 ? ra3Var3.f(tm5Var) : ra3Var3.h(tm5Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= (i3 & 4096) == 0 ? ra3Var3.f(yp5Var3) : ra3Var3.h(yp5Var3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= (32768 & i3) == 0 ? ra3Var3.f(ao5Var) : ra3Var3.h(ao5Var) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i6 |= (262144 & i3) == 0 ? ra3Var3.f(zn5Var) : ra3Var3.h(zn5Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i3) == 0) {
            f5 = f;
            i6 |= ra3Var3.c(f5) ? 1048576 : 524288;
        } else {
            f5 = f;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= ra3Var3.g(z) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= ra3Var3.c(f2) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= ra3Var3.c(f3) ? 536870912 : 268435456;
        }
        int i9 = i6;
        int i10 = i4 | (ra3Var3.c(f4) ? 4 : 2);
        if ((i4 & 384) == 0) {
            i10 |= ra3Var3.d(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= ra3Var3.h(z83Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= ra3Var3.h(x83Var) ? 16384 : 8192;
        }
        int i11 = i10;
        if (ra3Var3.R(i9 & 1, ((i9 & 306783379) == 306783378 && (i11 & 9363) == 9362) ? false : true)) {
            final dt7 dt7Var2 = (dt7) ra3Var3.j(xq7.f);
            final qz6 qz6VarB = at6.b(zn5Var.a, u2a.f(i2, 0, null, 6), null, ra3Var3, 0, 12);
            final qz6 qz6VarB2 = at6.b(zn5Var.b, u2a.f(i2, 0, null, 6), null, ra3Var, 0, 12);
            final qz6 qz6VarB3 = at6.b(zn5Var.c, u2a.f(i2, 0, null, 6), null, ra3Var, 0, 12);
            xz2 xz2Var = nt6.c;
            lu4 lu4VarE = ln8.e(lu4Var.c(xz2Var), t86.b(f5));
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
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
            pq3 pq3Var = k21Var3.l0;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarC = qq3.a(pq3Var, iu4Var, 0).c(xz2Var);
            b30 b30Var = ro3.c0;
            t70 t70Var = t70.a;
            lu4 lu4VarA = t70Var.a(lu4VarC, b30Var);
            boolean z5 = yp5Var3 != null ? yp5Var3.d : false;
            long j = ((ef1) qz6VarB.getValue()).a;
            Bitmap bitmap = ao5Var != null ? ao5Var.c : null;
            g77 g77Var = k21.h1;
            hd9.a(lu4VarA, z, f2, k21Var, z5, j, bitmap, i2, ra3Var, ((i9 >> 18) & 1008) | 4096 | ((i9 << 6) & 7168) | ((i11 << 15) & 29360128));
            lu4 lu4VarA2 = t70Var.a(ze9.k(iu4Var, f4, 0.0f, 2), ro3.Y);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarA2);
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
            boolean zC = m69.c(k21Var);
            lo8 lo8Var = wk1.a;
            if (zC) {
                ra3Var.a0(1271763261);
                Object objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = new p75(25);
                    ra3Var.k0(objO);
                }
                o93 o93Var = new o93() { // from class: ln5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        k21 k21Var4 = (k21) obj;
                        ra3 ra3Var4 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        k21Var4.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= (iIntValue & 8) == 0 ? ra3Var4.f(k21Var4) : ra3Var4.h(k21Var4) ? 4 : 2;
                        }
                        boolean z6 = false;
                        if (ra3Var4.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            Object objO2 = ra3Var4.O();
                            lo8 lo8Var2 = wk1.a;
                            if (objO2 == lo8Var2) {
                                objO2 = hi0.e(ra3Var4);
                            }
                            nx4 nx4Var = (nx4) objO2;
                            int i12 = iIntValue & 14;
                            boolean z7 = i12 == 4 || ((iIntValue & 8) != 0 && ra3Var4.h(k21Var4));
                            dt7 dt7Var3 = dt7Var2;
                            boolean zH = z7 | ra3Var4.h(dt7Var3);
                            x83 x83Var3 = x83Var;
                            boolean zF = zH | ra3Var4.f(x83Var3);
                            Object objO3 = ra3Var4.O();
                            if (zF || objO3 == lo8Var2) {
                                objO3 = new mn5(k21Var4, dt7Var3, x83Var3, 1);
                                ra3Var4.k0(objO3);
                            }
                            x83 x83Var4 = (x83) objO3;
                            if (i12 == 4 || ((iIntValue & 8) != 0 && ra3Var4.h(k21Var4))) {
                                z6 = true;
                            }
                            boolean zH2 = ra3Var4.h(dt7Var3) | z6;
                            tm5 tm5Var3 = tm5Var;
                            boolean zH3 = zH2 | ra3Var4.h(tm5Var3);
                            Object objO4 = ra3Var4.O();
                            if (zH3 || objO4 == lo8Var2) {
                                objO4 = new nn5(k21Var4, dt7Var3, tm5Var3, 1);
                                ra3Var4.k0(objO4);
                            }
                            lu4 lu4VarM = ze9.m(u58.c(iu4.b, nx4Var, null, x83Var4, (x83) objO4, 444), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                            long j2 = ((ef1) qz6VarB.getValue()).a;
                            long j3 = ((ef1) qz6VarB2.getValue()).a;
                            long j4 = ((ef1) qz6VarB3.getValue()).a;
                            g77 g77Var2 = k21.h1;
                            sg9.c(lu4VarM, i2, z, k21Var4, yp5Var, ao5Var, j2, j3, j4, ra3Var4, ((iIntValue << 9) & 7168) | 266240);
                        } else {
                            ra3Var4.U();
                        }
                        return mm7.a;
                    }
                };
                tm5Var2 = tm5Var;
                qz6Var2 = qz6VarB;
                qz6Var3 = qz6VarB2;
                qz6Var = qz6VarB3;
                dt7Var = dt7Var2;
                x83Var2 = x83Var;
                yp5Var2 = yp5Var;
                k21Var2 = k21Var;
                ra3Var2 = ra3Var;
                lp5.a(k21Var2, (z83) objO, null, i29.c(770513684, o93Var, ra3Var), ra3Var2, 3128 | ((i9 >> 3) & 14), 4);
                i7 = 0;
                ra3Var2.p(false);
            } else {
                tm5Var2 = tm5Var;
                yp5Var2 = yp5Var;
                x83Var2 = x83Var;
                qz6Var = qz6VarB3;
                dt7Var = dt7Var2;
                qz6Var2 = qz6VarB;
                qz6Var3 = qz6VarB2;
                i7 = 0;
                ra3Var2 = ra3Var;
                k21Var2 = k21Var;
                ra3Var2.a0(770998114);
                ra3Var2.p(false);
            }
            int i12 = !m69.c(k21Var2) ? 3 : 5;
            lu4 lu4VarA3 = qq3.a(k21Var2.i0, iu4Var, i7);
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = hi0.e(ra3Var2);
            }
            nx4 nx4Var = (nx4) objO2;
            int i13 = i9 & 112;
            boolean zH = ((i11 & 57344) == 16384) | (i13 == 32 || ((i9 & 64) != 0 && ra3Var2.h(k21Var2))) | ra3Var2.h(dt7Var);
            Object objO3 = ra3Var2.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new mn5(k21Var2, dt7Var, x83Var2, 0);
                ra3Var2.k0(objO3);
            }
            x83 x83Var3 = (x83) objO3;
            boolean zH2 = (i13 == 32 || ((i9 & 64) != 0 && ra3Var2.h(k21Var2))) | ra3Var2.h(dt7Var) | ((i9 & 896) == 256 || ((i9 & 512) != 0 && ra3Var2.h(tm5Var2)));
            Object objO4 = ra3Var2.O();
            if (zH2 || objO4 == lo8Var) {
                objO4 = new nn5(k21Var2, dt7Var, tm5Var2, 0);
                ra3Var2.k0(objO4);
            }
            ze9.e(hi0.c(1.0f, u58.c(lu4VarA3, nx4Var, null, x83Var3, (x83) objO4, 444), true), i12, k21Var2.j0, 2, yp5Var2 != null ? yp5Var2.g : null, yp5Var2 != null ? yp5Var2.h : null, i, ((ef1) qz6Var2.getValue()).a, ((ef1) qz6Var3.getValue()).a, ra3Var, 1575936);
            ra3Var3 = ra3Var;
            Object objO5 = ra3Var3.O();
            if (objO5 == lo8Var) {
                objO5 = new p75(26);
                ra3Var3.k0(objO5);
            }
            yp5Var3 = yp5Var;
            k21Var3 = k21Var;
            lp5.a(k21Var3, (z83) objO5, null, i29.c(335287353, new on5(i2, yp5Var, tm5Var, qz6Var3, qz6Var, z83Var, 0), ra3Var3), ra3Var3, 3128 | ((i9 >> 3) & 14), 4);
            ra3Var3.p(true);
            f6 = f3;
            float f7 = ch2.a(f6, 40.0f) >= 0 ? f6 : 40.0f;
            if (k21Var3.q0) {
                ra3Var3.a0(-1534893024);
                lu4 lu4VarA4 = t70Var.a(nt6.e(nt6.c(iu4Var, 1.0f), f7), ro3.b0);
                sn4 sn4VarD2 = o70.d(ro3.Z, false);
                int iHashCode3 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL3 = ra3Var3.l();
                lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarA4);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var, ra3Var3, sn4VarD2);
                t58.e(xj1Var2, ra3Var3, qk5VarL3);
                hi0.r(iHashCode3, ra3Var3, xj1Var3, ra3Var3);
                t58.e(xj1Var4, ra3Var3, lu4VarD3);
                String str = yp5Var3 != null ? yp5Var3.e : null;
                if (str == null) {
                    ra3Var3.a0(905171596);
                    z3 = false;
                    ra3Var3.p(false);
                } else {
                    ra3Var3.a0(905171597);
                    Object objO6 = ra3Var3.O();
                    if (objO6 == lo8Var) {
                        objO6 = t86.a(100);
                        ra3Var3.k0(objO6);
                    }
                    nc7.b(str, ze9.j(r48.d(s1a.a(nt6.q(iu4Var, 3), 0.6f), ((ef1) qz6Var3.getValue()).a, (s86) objO6), st6.A / 2.0f, 4.0f), ((ef1) qz6Var.getValue()).a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(jn4.a)).b.n, ra3Var3, 0, 0, 131064);
                    z3 = false;
                    ra3Var3.p(false);
                }
                z2 = true;
                ra3Var3.p(true);
                ra3Var3.p(z3);
            } else {
                z2 = true;
                ra3Var3.a0(-336178586);
                ra3Var3.p(false);
            }
            ra3Var3.p(z2);
        } else {
            f6 = f3;
            ra3Var3.U();
        }
        m16 m16VarT = ra3Var3.t();
        if (m16VarT != null) {
            final yp5 yp5Var4 = yp5Var3;
            m16VarT.d = new n93() { // from class: pn5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i3 | 1);
                    int iJ2 = hv9.j(i4);
                    pg9.a(lu4Var, k21Var3, tm5Var, yp5Var4, ao5Var, zn5Var, f, z, f2, f6, f4, i, i2, z83Var, x83Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final String b(i14 i14Var, rl6 rl6Var) {
        rl6Var.getClass();
        i14Var.getClass();
        for (Annotation annotation : rl6Var.getAnnotations()) {
            if (annotation instanceof p14) {
                return ((p14) annotation).discriminator();
            }
        }
        return i14Var.a.g;
    }
}
