package defpackage;

import android.content.res.Configuration;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gb9 {
    public static kt3 a;

    public static final void a(x83 x83Var, float f, boolean z, ij1 ij1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ij1 ij1Var2;
        float f2;
        boolean z2;
        x83Var.getClass();
        ra3Var.c0(-865562425);
        if ((i & 6) == 0) {
            i3 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 432;
        } else if ((i & 384) == 0) {
            i4 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ij1Var2 = ij1Var;
            i4 |= ra3Var.h(ij1Var2) ? 2048 : 1024;
        } else {
            ij1Var2 = ij1Var;
        }
        if (ra3Var.R(i4 & 1, (i4 & 1171) != 1170)) {
            boolean z3 = i5 != 0 ? false : z;
            int i6 = i4;
            boolean zE = ie6.e(ra3Var);
            boolean z4 = ((Configuration) ra3Var.j(id.a)).orientation == 2;
            boolean z5 = (i6 & 14) == 4;
            Object objO = ra3Var.O();
            if (z5 || objO == wk1.a) {
                objO = new xs1(6, x83Var);
                ra3Var.k0(objO);
            }
            boolean z6 = z3;
            f2a.a((x83) objO, z3 ? new qd2(231, false, false) : new qd2(3, zE), i29.c(-1411231842, new dd2(z6, x83Var, z4, zE, 560.0f, ij1Var2, 1), ra3Var), ra3Var, 384);
            z2 = z6;
            f2 = 560.0f;
        } else {
            ra3Var.U();
            f2 = f;
            z2 = z;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd2(x83Var, f2, z2, ij1Var, i, i2);
        }
    }

    public static final void b(q6 q6Var, ra3 ra3Var, int i) {
        q6Var.getClass();
        ra3Var.c0(1507178872);
        int i2 = 4;
        int i3 = (ra3Var.h(q6Var) ? 4 : 2) | i;
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(q6Var.p, ra3Var);
            oy4 oy4VarC2 = a5a.c(q6Var.o, ra3Var);
            boolean zBooleanValue = ((Boolean) a5a.c(q6Var.l, ra3Var).getValue()).booleanValue();
            xz2 xz2Var = nt6.c;
            ij1 ij1VarC = i29.c(769762803, new yn2(26, q6Var, oy4VarC2), ra3Var);
            ij1 ij1VarC2 = i29.c(284817554, new o6(q6Var, 6), ra3Var);
            int i5 = i3 & 14;
            boolean z = i5 == 4 || ra3Var.h(q6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new o21(q6Var, i4);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC.getValue()).a.w0;
            boolean z3 = i5 == 4 || ra3Var.h(q6Var);
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == lo8Var) {
                objO2 = new n21(q6Var, i2);
                ra3Var.k0(objO2);
            }
            int i6 = 7;
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(-1654963442, new o6(q6Var, i6), ra3Var), i29.c(-2139908691, new j8(zBooleanValue, q6Var, oy4VarC, i6), ra3Var), ra3Var, 113249718, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new o6(q6Var, i, 8);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PersonSearch", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(10.0f, 8.0f));
        arrayList.add(new tj5(-4.0f, 0.0f));
        arrayList.add(new pj5(4.0f, 4.0f, 0.0f, true, true, 8.0f, 0.0f));
        arrayList.add(new pj5(4.0f, 4.0f, 0.0f, true, true, -8.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new lj5(10.35f, 14.01f));
        arrayList2.add(new ij5(7.62f, 13.91f, 2.0f, 15.27f, 2.0f, 18.0f));
        arrayList2.add(new xj5(1.0f));
        arrayList2.add(new qj5(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f));
        arrayList2.add(new rj5(8.54f));
        arrayList2.add(new ij5(9.07f, 17.24f, 10.31f, 14.11f, 10.35f, 14.01f));
        arrayList2.add(hj5.c);
        jt3.a(jt3Var, arrayList2, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarI = j33.i(19.43f, 18.02f);
        bj5VarI.e(0.47f, -0.8f, 0.7f, -1.77f, 0.48f, -2.82f);
        bj5VarI.e(-0.34f, -1.64f, -1.72f, -2.95f, -3.38f, -3.16f);
        bj5VarI.e(-2.63f, -0.34f, -4.85f, 1.87f, -4.5f, 4.5f);
        bj5VarI.e(0.22f, 1.66f, 1.52f, 3.04f, 3.16f, 3.38f);
        bj5VarI.e(1.05f, 0.22f, 2.02f, -0.01f, 2.82f, -0.48f);
        bj5VarI.i(1.86f, 1.86f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.i(0.0f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        hi0.z(bj5VarI, 19.43f, 18.02f, 16.0f, 18.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        bj5VarI.d(18.0f, 17.1f, 17.1f, 18.0f, 16.0f, 18.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
