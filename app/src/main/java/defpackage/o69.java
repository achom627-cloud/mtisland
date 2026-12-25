package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o69 {
    public static final ex5 a = new ex5();
    public static final /* synthetic */ int b = 0;

    public static final void a(xr1 xr1Var, final q05 q05Var, ra3 ra3Var, int i) {
        final xr1 xr1Var2;
        int i2;
        ra3Var.c0(1790363034);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    xr1Var2 = (xr1) fz8.c(m26.a(xr1.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                xr1Var2 = xr1Var;
            }
            ra3Var.q();
            final oy4 oy4VarC = a5a.c(xr1Var2.i, ra3Var);
            final oy4 oy4VarC2 = a5a.c(xr1Var2.j, ra3Var);
            final oy4 oy4VarC3 = a5a.c(xr1Var2.k, ra3Var);
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            xl4.b(xr1Var2.e, q05Var, ra3Var, i2 & 112);
            final boolean zC = c(ra3Var);
            boolean zH = ra3Var.h(q05Var) | ra3Var.h(xr1Var2);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new up0(14, q05Var, xr1Var2);
                ra3Var.k0(objO);
            }
            xq7.c((x83) objO, ra3Var, 0);
            final Context context = (Context) ra3Var.j(id.b);
            y6a.a(i29.c(-532874588, new o93() { // from class: tr1
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ih1) obj).getClass();
                    int i4 = 1;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Context context2 = context;
                        boolean zH2 = ra3Var2.h(context2);
                        qz6 qz6Var = oy4VarC3;
                        boolean zF = zH2 | ra3Var2.f(qz6Var);
                        dt7 dt7Var2 = dt7Var;
                        boolean zH3 = zF | ra3Var2.h(dt7Var2);
                        Object objO2 = ra3Var2.O();
                        if (zH3 || objO2 == wk1.a) {
                            objO2 = new e5(15, context2, qz6Var, dt7Var2);
                            ra3Var2.k0(objO2);
                        }
                        s69.a((x83) objO2, ra3Var2, 0);
                        ij1 ij1VarC = i29.c(1266984116, new u61(qz6Var, oy4VarC2, oy4VarC, i4), ra3Var2);
                        boolean zE = y6a.e(ra3Var2);
                        xr1 xr1Var3 = xr1Var2;
                        ij1 ij1VarC2 = i29.c(339893121, new j8(zE, qz6Var, xr1Var3, 2), ra3Var2);
                        ij1 ij1VarC3 = i29.c(-715062355, new e8(19, wj.a(zC ? 0.0f : et1.e, null, null, ra3Var2, 0, 14), q05Var, xr1Var3), ra3Var2);
                        if (zE) {
                            ra3Var2.a0(-664063432);
                            y6a.b(ij1VarC2, ij1VarC, ij1VarC3, ra3Var2, 438);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(-663987792);
                            ij1VarC.k(ra3Var2, 6);
                            ij1VarC2.k(ra3Var2, 6);
                            ij1VarC3.k(ra3Var2, 6);
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            xr1Var2 = xr1Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, xr1Var2, q05Var, 20);
        }
    }

    public static final void b(int i, int i2, x83 x83Var, ra3 ra3Var, String str) {
        zg5 zg5VarB;
        String lowerCase;
        ra3 ra3Var2 = ra3Var;
        str.getClass();
        x83Var.getClass();
        ra3Var2.c0(-1941256747);
        int i3 = i2 | (ra3Var.f(str) ? 4 : 2) | (ra3Var2.d(i) ? 32 : 16) | (ra3Var2.h(x83Var) ? 2048 : 1024);
        if (ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 14) == 4;
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = xm4.a(str);
                ra3Var2.k0(objO);
            }
            wm4 wm4Var = (wm4) objO;
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var2, iu4Var);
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
            wf7.a(ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13), R.string.select_icon_title, kr2.U, null, null, ra3Var2, 384, 24);
            lu4 lu4VarD2 = r48.d(ln8.e(nt6.e(ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8), 80.0f), sq1.Y.U), p58.f(ra3Var2).D, sq1.V.U);
            boolean z3 = (i3 & 7168) == 2048;
            Object objO2 = ra3Var2.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new s1(21, x83Var);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarB = u58.b(lu4VarD2, false, null, null, (x83) objO2, 15);
            a30 a30Var = ro3.f0;
            is isVar = i18.a;
            f96 f96VarA = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD3 = x29.d(ra3Var2, lu4VarB);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD3);
            lu4 lu4VarK = nt6.k(iu4Var, 80.0f, 80.0f);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL3 = ra3Var2.l();
            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarK);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD);
            t58.e(xj1Var2, ra3Var2, qk5VarL3);
            hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD4);
            bu1 bu1VarB = wd5.b(er3.W, ra3Var2, 6);
            long j = p58.f(ra3Var2).a;
            long j2 = p58.f(ra3Var2).b;
            lu4 lu4VarA = t70.a.a(r48.d(ln8.e(nt6.i(iu4Var, st6.m), bu1VarB), j, ej9.a), b30Var);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarA);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD2);
            t58.e(xj1Var2, ra3Var2, qk5VarL4);
            hi0.r(iHashCode4, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD5);
            if (wm4Var instanceof vm4) {
                ra3Var2.a0(-154041980);
                vm4 vm4Var = (vm4) wm4Var;
                zg5VarB = do8.d(i == 0 ? vm4Var.a : vm4Var.b, ra3Var2);
                ra3Var2.p(false);
            } else {
                if (!(wm4Var instanceof um4)) {
                    throw j33.c(-154044373, ra3Var2, false);
                }
                ra3Var2.a0(-480175424);
                zg5VarB = r89.b(i == 0 ? ((um4) wm4Var).a : ((um4) wm4Var).b, ra3Var2, 0);
                ra3Var2.p(false);
            }
            uq3.b(zg5VarB, null, nt6.i(iu4Var, 24.0f), j2, ra3Var2, 440, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
            f96 f96VarA2 = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode5 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL5 = ra3Var2.l();
            lu4 lu4VarD6 = x29.d(ra3Var2, iu4Var);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL5);
            hi0.r(iHashCode5, ra3Var2, xj1Var3, ra3Var2);
            lu4 lu4VarM = ze9.m(nt6.p(j33.e(ra3Var2, lu4VarD6, xj1Var4, 1.0f, true), 3), 0.0f, 0.0f, 16.0f, 0.0f, 11);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode6 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL6 = ra3Var2.l();
            lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL6);
            hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD7);
            nc7.b(p6a.c(R.string.intent_change_icon, ra3Var2), nt6.p(iu4Var, 3), p58.f(ra3Var2).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var2).k, ra3Var, 48, 0, 131064);
            lu4 lu4VarM2 = ze9.m(nt6.p(iu4Var, 3), 0.0f, 4.0f, 0.0f, 0.0f, 13);
            if (str.length() == 0) {
                ra3Var.a0(763651309);
                lowerCase = p6a.c(R.string.intent_default_icon, ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(763653164);
                ra3Var.p(false);
                lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            nc7.b(lowerCase, lu4VarM2, p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 1572864, 0, 131000);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            lu4 lu4VarR = nt6.r(nt6.p(iu4Var, 3));
            f96 f96VarA3 = e96.a(isVar, a30Var, ra3Var2, 48);
            int iHashCode7 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL7 = ra3Var2.l();
            lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarR);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, f96VarA3);
            t58.e(xj1Var2, ra3Var2, qk5VarL7);
            hi0.r(iHashCode7, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD8);
            m7a.h0.n(ln8.e(nt6.n(nt6.e(iu4Var, 40.0f), 2.0f), t86.a(100)), 0.0f, p58.f(ra3Var2).B, ra3Var2, 3072);
            uq3.a(no8.e(R.drawable.ic_move_right, ra3Var2, 6), null, ze9.k(iu4Var, 16.0f, 0.0f, 2), p58.f(ra3Var2).B, ra3Var2, 432, 0);
            ra3Var2.p(true);
            ra3Var2.p(true);
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(str, i, x83Var, i2, 6);
        }
    }

    public static final boolean c(ra3 ra3Var) {
        WeakHashMap weakHashMap = cz7.w;
        xi xiVar = g68.f(ra3Var).c;
        return xiVar.e().d > 0;
    }

    public static List d(Class cls, Iterator it, nv8 nv8Var, le8 le8Var) {
        if (!(it instanceof ListIterator)) {
            try {
                Class.forName("android.app.Application", false, cls.getClassLoader());
                Iterable<Class> iterable = (Iterable) nv8Var.zza();
                ArrayList arrayList = new ArrayList();
                for (Class cls2 : iterable) {
                    Object objNewInstance = null;
                    try {
                        objNewInstance = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                    } catch (ClassCastException unused) {
                    } catch (Throwable th) {
                        throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                    }
                    if (objNewInstance != null) {
                        arrayList.add(objNewInstance);
                    }
                }
                it = arrayList.iterator();
            } catch (Exception unused2) {
                if (!it.hasNext()) {
                    it = ServiceLoader.load(cls).iterator();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        while (it.hasNext()) {
            Object next = it.next();
            le8Var.b(next);
            arrayList2.add(next);
        }
        Collections.sort(arrayList2, Collections.reverseOrder(new g56(5, le8Var)));
        return Collections.unmodifiableList(arrayList2);
    }
}
