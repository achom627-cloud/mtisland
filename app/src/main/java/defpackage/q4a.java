package defpackage;

import android.os.SystemClock;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q4a {
    public static final void a(int i, int i2, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i3) {
        int i4;
        int i5;
        int i6;
        ra3Var.c0(-268185193);
        if ((i3 & 6) == 0) {
            i4 = i;
            i5 = (ra3Var.d(i4) ? 4 : 2) | i3;
        } else {
            i4 = i;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 = i2;
            i5 |= ra3Var.d(i6) ? 32 : 16;
        } else {
            i6 = i2;
        }
        if ((i3 & 384) == 0) {
            i5 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= ra3Var.h(x83Var2) ? 2048 : 1024;
        }
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = hi0.e(ra3Var);
            }
            nx4 nx4Var = (nx4) objO;
            oy4 oy4VarB = lj9.b(nx4Var, ra3Var);
            oy4 oy4VarN = a5a.n(x83Var, ra3Var);
            oy4 oy4VarN2 = a5a.n(x83Var2, ra3Var);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            Boolean bool = (Boolean) oy4VarB.getValue();
            bool.getClass();
            boolean zF = ra3Var.f(oy4VarB) | ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                Object ho1Var = new ho1(oy4VarB, oy4Var, oy4VarN, oy4VarN2, null);
                ra3Var.k0(ho1Var);
                objO3 = ho1Var;
            }
            f79.c((n93) objO3, ra3Var, bool);
            boolean zF2 = ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2);
            Object objO4 = ra3Var.O();
            if (zF2 || objO4 == obj) {
                objO4 = new zp0(oy4Var, oy4VarN, oy4VarN2, 2);
                ra3Var.k0(objO4);
            }
            s79.b(i4, i6, nx4Var, (x83) objO4, ra3Var, (i5 & 14) | 384 | (i5 & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new bt1(i, i2, x83Var, x83Var2, i3);
        }
    }

    public static final void b(final lu4 lu4Var, final int i, final int i2, final int i3, final float f, final float f2, final float f3, final int i4, final boolean z, z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i5, final int i6) {
        int i7;
        int i8;
        final z83 z83Var2 = z83Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1059159143);
        if ((i5 & 6) == 0) {
            i7 = i5 | (ra3Var2.f(lu4Var) ? 4 : 2);
        } else {
            i7 = i5;
        }
        int i9 = i7 | (ra3Var2.d(i) ? 32 : 16) | (ra3Var2.d(i2) ? 256 : 128) | (ra3Var2.d(i3) ? 2048 : 1024) | (ra3Var2.c(f) ? 16384 : 8192);
        if ((i5 & 196608) == 0) {
            i9 |= ra3Var2.c(f2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i10 = i9 | (ra3Var2.c(f3) ? 1048576 : 524288) | (ra3Var2.d(i4) ? 8388608 : 4194304);
        if ((i5 & 100663296) == 0) {
            i10 |= ra3Var2.g(z) ? 67108864 : 33554432;
        }
        int i11 = i10 | (ra3Var2.h(z83Var2) ? 536870912 : 268435456);
        if ((i6 & 6) == 0) {
            i8 = i6 | (ra3Var2.h(x83Var) ? 4 : 2);
        } else {
            i8 = i6;
        }
        if (ra3Var2.R(i11 & 1, ((i11 & 306783379) == 306783378 && (i8 & 3) == 2) ? false : true)) {
            ra3Var2.W();
            if ((i5 & 1) != 0 && !ra3Var2.A()) {
                ra3Var2.U();
            }
            ra3Var2.q();
            lu4 lu4VarL = ze9.l(nt6.p(lu4Var, 3), 16.0f, 22.0f, 16.0f, 0.0f);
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
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(iu4Var, 3);
            a30 a30Var = ro3.e0;
            is isVar = i18.a;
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
            int i12 = i11 >> 3;
            String strC = p6a.c(i, ra3Var2);
            lu4 lu4VarM = ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var2, 0, 24576, 114680);
            nc7.b(String.valueOf(ln4.i(f)), ze9.m(iu4Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), ((hn4) ra3Var2.j(i07Var)).a.B, null, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var2, 0, 24576, 114680);
            h5a.b(ra3Var2, g96.b(iu4Var, 1.0f));
            do4.e(z, null, mn1.s, mn1.t, null, i29.c(-530149735, new t71(x83Var, i4, 4), ra3Var2), ra3Var2, 1572870 | ((i11 >> 21) & 112), 18);
            ra3Var2.p(true);
            lu4 lu4VarM2 = ze9.m(nt6.c(iu4Var, 1.0f), 0.0f, 14.0f, 0.0f, 0.0f, 13);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 0);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarM2);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            final dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            int i13 = i11 >> 12;
            oy4 oy4VarN = a5a.n(Float.valueOf(f), ra3Var2);
            z83Var2 = z83Var;
            final oy4 oy4VarN2 = a5a.n(z83Var2, ra3Var2);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = j33.g(f, ra3Var2);
            }
            final fi5 fi5Var = (fi5) objO;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = new hi5(0L);
                ra3Var2.k0(objO2);
            }
            final hi5 hi5Var = (hi5) objO2;
            boolean zF = ra3Var2.f(oy4VarN);
            Object objO3 = ra3Var2.O();
            if (zF || objO3 == lo8Var) {
                objO3 = new sm5(7, hi5Var, oy4VarN, fi5Var);
                ra3Var2.k0(objO3);
            }
            x83 x83Var2 = (x83) objO3;
            boolean zH = ((i11 & 3670016) == 1048576) | ((i11 & 458752) == 131072) | ra3Var2.h(dt7Var) | ra3Var2.f(oy4VarN2);
            Object objO4 = ra3Var2.O();
            if (zH || objO4 == lo8Var) {
                z83 z83Var3 = new z83() { // from class: fv6
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        boolean z3;
                        float fFloatValue = ((Float) obj).floatValue();
                        fi5 fi5Var2 = fi5Var;
                        float fI = fi5Var2.i() + fFloatValue;
                        if (fI < f2 || fI > f3) {
                            z3 = false;
                        } else {
                            fi5Var2.k(fI);
                            hi5Var.j(SystemClock.uptimeMillis());
                            dt7Var.d();
                            z83 z83Var4 = (z83) oy4VarN2.getValue();
                            if (z83Var4 != null) {
                                z83Var4.n(Float.valueOf(fI));
                            }
                            z3 = true;
                        }
                        return Boolean.valueOf(z3);
                    }
                };
                ra3Var2.k0(z83Var3);
                objO4 = z83Var3;
            }
            z83 z83Var4 = (z83) objO4;
            boolean zF2 = ra3Var2.f(z83Var4);
            Object objO5 = ra3Var2.O();
            if (zF2 || objO5 == lo8Var) {
                objO5 = new dt5(4, z83Var4);
                ra3Var2.k0(objO5);
            }
            a(i2, R.string.accessibility_decrease, x83Var2, (x83) objO5, ra3Var2, (i11 >> 6) & 14);
            lu4 lu4VarB = g96.b(iu4Var, 1.0f);
            boolean z3 = (i11 & 1879048192) == 536870912;
            Object objO6 = ra3Var2.O();
            if (z3 || objO6 == lo8Var) {
                objO6 = new xd4(17, z83Var2);
                ra3Var2.k0(objO6);
            }
            v79.a(lu4VarB, f2, f3, f, (z83) objO6, ra3Var2, (i13 & 1008) | (i12 & 7168));
            ra3Var2 = ra3Var2;
            boolean zF3 = ra3Var2.f(z83Var4);
            Object objO7 = ra3Var2.O();
            if (zF3 || objO7 == lo8Var) {
                objO7 = new dt5(5, z83Var4);
                ra3Var2.k0(objO7);
            }
            a(i3, R.string.accessibility_increase, x83Var2, (x83) objO7, ra3Var2, (i11 >> 9) & 14);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: gv6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i5 | 1);
                    int iJ2 = hv9.j(i6);
                    q4a.b(lu4Var, i, i2, i3, f, f2, f3, i4, z, z83Var2, x83Var, (ra3) obj, iJ, iJ2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(AutoCloseable autoCloseable, Throwable th) {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    kq5.x(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    fv9.a(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                b66.j();
                return;
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static lq3 d(long j, long j2, ra3 ra3Var) {
        long j3 = j2;
        long j4 = ef1.j;
        long jB = ef1.b(0.38f, j3);
        fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
        long j5 = ((ef1) ra3Var.j(ao1.a)).a;
        lq3 lq3Var = fg1Var.c0;
        if (lq3Var == null) {
            long j6 = ef1.i;
            lq3 lq3Var2 = new lq3(j6, j5, j6, ef1.b(0.38f, j5));
            fg1Var.c0 = lq3Var2;
            lq3Var = lq3Var2;
        }
        long j7 = j != 16 ? j : lq3Var.a;
        if (j3 == 16) {
            j3 = lq3Var.b;
        }
        long j8 = j3;
        if (j4 == 16) {
            j4 = lq3Var.c;
        }
        long j9 = j4;
        if (jB == 16) {
            jB = lq3Var.d;
        }
        return new lq3(j7, j8, j9, jB);
    }
}
