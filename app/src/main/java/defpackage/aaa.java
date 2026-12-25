package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aaa {
    public static final void a(rb4 rb4Var, fc4 fc4Var, x83 x83Var, ra3 ra3Var, int i) {
        ra3Var.c0(-709389590);
        int i2 = i | 16 | (ra3Var.h(x83Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                fc4Var = (fc4) ra3Var.j(df4.a);
            } else {
                ra3Var.U();
            }
            ra3Var.q();
            if (rb4Var == rb4.ON_DESTROY) {
                ev2.o("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
                return;
            }
            oy4 oy4VarN = a5a.n(x83Var, ra3Var);
            boolean zF = ra3Var.f(oy4VarN) | ra3Var.h(fc4Var);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new ni(25, fc4Var, rb4Var, oy4VarN);
                ra3Var.k0(objO);
            }
            f79.a(fc4Var, (z83) objO, ra3Var);
        } else {
            ra3Var.U();
        }
        fc4 fc4Var2 = fc4Var;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 25, rb4Var, fc4Var2, x83Var);
        }
    }

    public static final void b(Boolean bool, Object obj, fc4 fc4Var, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(696924721);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(bool) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(obj) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(z83Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                fc4Var = (fc4) ra3Var.j(df4.a);
            } else {
                ra3Var.U();
            }
            int i3 = i2 & (-897);
            ra3Var.q();
            boolean zF = ra3Var.f(bool) | ra3Var.f(obj) | ra3Var.f(fc4Var);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new nc4(fc4Var.i());
                ra3Var.k0(objO);
            }
            c(fc4Var, (nc4) objO, z83Var, ra3Var, (i3 >> 3) & 896);
        } else {
            ra3Var.U();
        }
        fc4 fc4Var2 = fc4Var;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(bool, obj, fc4Var2, z83Var, i, 6);
        }
    }

    public static final void c(fc4 fc4Var, nc4 nc4Var, z83 z83Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(228371534);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(fc4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(nc4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(z83Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean zH = ra3Var.h(nc4Var) | ((i2 & 896) == 256) | ra3Var.h(fc4Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new ni(24, fc4Var, nc4Var, z83Var);
                ra3Var.k0(objO);
            }
            f79.b(fc4Var, nc4Var, (z83) objO, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 13, fc4Var, nc4Var, z83Var);
        }
    }

    public static final void d(int i, ra3 ra3Var) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-2065932345);
        int i2 = i | (ra3Var2.d(R.string.notification_materialpods_guide) ? 4 : 2);
        if (ra3Var2.R(i2 & 1, (i2 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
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
            lu4 lu4VarP2 = nt6.p(ze9.m(nt6.p(iu4Var, 3), 24.0f, 22.0f, 0.0f, 0.0f, 12), 2);
            String strC = p6a.c(R.string.dialog_guide_title, ra3Var2);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarP2, ((hn4) ra3Var2.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var2.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
            lu4 lu4VarD2 = r48.d(ln8.e(ze9.m(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f, 8), t86.b(20.0f)), ((hn4) ra3Var.j(i07Var)).a.D, ej9.a);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarD2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            nc7.b(p6a.c(R.string.notification_materialpods_guide, ra3Var), ze9.i(j33.e(ra3Var, lu4VarD3, xj1Var4, 1.0f, true), 16.0f), ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, new z87(5), 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.k, ra3Var, 0, 0, 130040);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new db7(i);
        }
    }

    public static Object e(mi0 mi0Var, pb1 pb1Var) {
        if (mi0Var instanceof vn7) {
            return ((vn7) mi0Var).r(pb1Var);
        }
        if (!(mi0Var instanceof mi0)) {
            return null;
        }
        mi0 mi0Var2 = mi0Var;
        if (mi0Var2.p() == mi0Var) {
            return null;
        }
        mi0 mi0VarP = mi0Var2.p();
        mi0VarP.getClass();
        return e(mi0VarP, pb1Var);
    }
}
