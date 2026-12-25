package defpackage;

import android.view.View;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ep8 {
    public static final ij1 a = new ij1(-370419037, false, new lj1(12));
    public static kt3 b;
    public static kt3 c;

    public static final void a(final x83 x83Var, long j, final au4 au4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        au4 au4Var2;
        final d64 d64Var;
        boolean z;
        boolean z2;
        long j2 = j;
        ra3Var.c0(-85756322);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(x83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.e(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            au4Var2 = au4Var;
            i2 |= ra3Var.f(au4Var2) ? 256 : 128;
        } else {
            au4Var2 = au4Var;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        int i3 = i2;
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            View view = (View) ra3Var.j(id.f);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            d64 d64Var2 = (d64) ra3Var.j(ol1.n);
            pa3 pa3VarE = l29.e(ra3Var);
            oy4 oy4VarN = a5a.n(ij1Var, ra3Var);
            Object[] objArr = new Object[0];
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = new e04(23);
                ra3Var.k0(objO);
            }
            UUID uuid = (UUID) iw9.c(objArr, (x83) objO, ra3Var, 48);
            boolean zF = ra3Var.f(view) | ra3Var.f(dc2Var);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj) {
                d64Var = d64Var2;
                z = true;
                z2 = false;
                ot4 ot4Var = new ot4(x83Var, au4Var2, j2, view, d64Var, dc2Var, uuid);
                j2 = j2;
                ij1 ij1Var2 = new ij1(1379699857, true, new vd(oy4VarN, 3));
                nt4 nt4Var = ot4Var.c0;
                nt4Var.setParentCompositionContext(pa3VarE);
                nt4Var.h0.setValue(ij1Var2);
                nt4Var.i0 = true;
                nt4Var.d();
                ra3Var.k0(ot4Var);
                objO2 = ot4Var;
            } else {
                d64Var = d64Var2;
                z = true;
                z2 = false;
            }
            final ot4 ot4Var2 = (ot4) objO2;
            boolean zH = ra3Var.h(ot4Var2);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                objO3 = new h84(12, ot4Var2);
                ra3Var.k0(objO3);
            }
            f79.a(ot4Var2, (z83) objO3, ra3Var);
            boolean zH2 = ra3Var.h(ot4Var2) | ((i3 & 14) == 4 ? z : z2) | ((i3 & 896) == 256 ? z : z2);
            if ((((i3 & 112) ^ 48) <= 32 || !ra3Var.e(j2)) && (i3 & 48) != 32) {
                z = z2;
            }
            boolean zD = zH2 | z | ra3Var.d(d64Var.ordinal());
            Object objO4 = ra3Var.O();
            if (zD || objO4 == obj) {
                final long j3 = j2;
                Object obj2 = new x83() { // from class: eu4
                    @Override // defpackage.x83
                    public final Object c() {
                        ot4Var2.g(x83Var, au4Var, j3, d64Var);
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj2);
                objO4 = obj2;
            }
            f79.g((x83) objO4, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fu4(x83Var, j, au4Var, ij1Var, i, 0);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(18.3f, 5.71f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.h(12.0f, 10.59f);
        bj5VarI.h(7.11f, 5.7f);
        bj5VarI.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.h(10.59f, 12.0f);
        bj5VarI.h(5.7f, 16.89f);
        bj5VarI.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.h(12.0f, 13.41f);
        bj5VarI.i(4.89f, 4.89f);
        bj5VarI.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        bj5VarI.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        bj5VarI.h(13.41f, 12.0f);
        bj5VarI.i(4.89f, -4.89f);
        bj5VarI.e(0.38f, -0.38f, 0.38f, -1.02f, 0.0f, -1.4f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.ViewAgenda", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarJ = j33.j(19.0f, 13.0f, 5.0f);
        bj5VarJ.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarJ.o(4.0f);
        bj5VarJ.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ.g(14.0f);
        bj5VarJ.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ.o(-4.0f);
        bj5VarJ.d(21.0f, 13.9f, 20.1f, 13.0f, 19.0f, 13.0f);
        bj5VarJ.c();
        jt3.a(jt3Var, bj5VarJ.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5VarJ2 = j33.j(19.0f, 3.0f, 5.0f);
        bj5VarJ2.d(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        bj5VarJ2.o(4.0f);
        bj5VarJ2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarJ2.g(14.0f);
        bj5VarJ2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarJ2.n(5.0f);
        bj5VarJ2.d(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        bj5VarJ2.c();
        jt3.a(jt3Var, bj5VarJ2.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }
}
