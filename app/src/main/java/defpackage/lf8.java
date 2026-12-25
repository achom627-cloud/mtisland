package defpackage;

import android.util.Range;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lf8 {
    public static final ij1 a = new ij1(1351416898, false, new z4(28));
    public static kt3 b;
    public static gh5 c;

    public static final void a(ya1 ya1Var, q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ya1 ya1Var2;
        int i2;
        ra3Var.c0(-1358949238);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    ya1Var2 = (ya1) fz8.c(m26.a(ya1.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                ya1Var2 = ya1Var;
            }
            ra3Var.q();
            oy4 oy4VarB = a5a.b(ya1Var2.i, kr2.U, null, ra3Var, 112, 2);
            sd6 sd6Var = ya1Var2.b;
            int i5 = ln4.i(((dc2) ra3Var.j(ol1.h)).C(st6.m));
            ((dk5) ra3Var.j(xq7.e)).getClass();
            zf zfVarA = dk5.a(er3.W, i5);
            xl4.b(ya1Var2.e, q05Var, ra3Var, i2 & 112);
            oy4 oy4VarC = a5a.c(ya1Var2.h, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = new r43();
                ra3Var.k0(objO);
            }
            r43 r43Var = (r43) objO;
            bx6 bx6Var = (bx6) ra3Var.j(ol1.q);
            boolean z = ((xa1) oy4VarC.getValue()).a;
            boolean zH = ra3Var.h(ya1Var2);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new wa1(ya1Var2, i4);
                ra3Var.k0(objO2);
            }
            j79.a(z, null, (x83) objO2, ra3Var, 0, 2);
            ra3Var2 = ra3Var;
            g69.b(i29.c(-985390894, new b5(oy4VarC, ya1Var2, q05Var, bx6Var, r43Var, sd6Var, oy4VarB, i5, zfVarA, 1), ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            ya1Var2 = ya1Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, ya1Var2, q05Var, 14);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Rounded.Message", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(20.0f, 2.0f, 4.0f, 2.0f);
        bj5VarK.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarK.h(2.0f, 22.0f);
        bj5VarK.i(4.0f, -4.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(22.0f, 4.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 17.0f, 14.0f, 7.0f, 14.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        hi0.y(bj5VarK, 17.0f, 11.0f, 7.0f, 11.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        hi0.y(bj5VarK, 17.0f, 8.0f, 7.0f, 8.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.m(0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final void c(mi0 mi0Var, ra4 ra4Var, i86 i86Var) {
        bd0 bd0VarT;
        gh5 gh5Var = c;
        if (gh5Var == null) {
            ev2.r("mCameraUseCaseAdapterProvider must be initialized first!");
            return;
        }
        String strI = mi0Var.i();
        strI.getClass();
        oi0 oi0VarB = ((uj0) gh5Var.V).b(strI);
        s4 s4Var = new s4(oi0VarB.m(), dh0.a);
        fw3 fw3Var = fw3.Y;
        gl0 gl0Var = new gl0(oi0VarB, null, s4Var, null, fw3Var, fw3Var, (lh0) gh5Var.W, (e26) gh5Var.Y, (tp7) gh5Var.X);
        synchronized (gl0Var.e0) {
        }
        List list = (List) ra4Var.c;
        synchronized (gl0Var.e0) {
            gl0Var.b0 = list;
        }
        synchronized (gl0Var.e0) {
        }
        Range range = (Range) ra4Var.d;
        synchronized (gl0Var.e0) {
            gl0Var.c0 = range;
        }
        List list2 = (List) ra4Var.g;
        cba.b("CameraUseCaseAdapter", "simulateAddUseCases: appUseCasesToAdd = " + list2 + ", featureGroup = " + i86Var);
        synchronized (gl0Var.e0) {
            t4 t4Var = gl0Var.U;
            ah0 ah0Var = gl0Var.d0;
            t4Var.s(ah0Var);
            t4 t4Var2 = gl0Var.V;
            if (t4Var2 != null) {
                t4Var2.s(ah0Var);
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet(gl0Var.Y);
            linkedHashSet.addAll(list2);
            HashMap mapP = gl0.p(linkedHashSet, i86Var);
            try {
                try {
                    bd0VarT = gl0Var.t(linkedHashSet, gl0Var.V != null);
                    gl0.D(mapP);
                } catch (IllegalArgumentException e) {
                    throw new al0(e);
                }
            } catch (Throwable th) {
                gl0.D(mapP);
                throw th;
            }
        }
        bd0VarT.getClass();
    }
}
