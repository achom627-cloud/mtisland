package defpackage;

import android.content.Context;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ok4 {
    public static volatile Handler a;
    public static final g1 b = new g1(23);
    public static kt3 c;
    public static kt3 d;
    public static kt3 e;

    public static final void a(final z83 z83Var, lu4 lu4Var, z83 z83Var2, ra3 ra3Var, int i) {
        int i2;
        Object obj;
        ra3Var.c0(-180024211);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(z83Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        int i4 = i & 3072;
        Object obj2 = b;
        if (i4 == 0) {
            i3 |= ra3Var.h(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.h(z83Var2) ? 16384 : 8192;
        }
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            int iHashCode = Long.hashCode(ra3Var.T);
            lu4 lu4VarD = x29.d(ra3Var, lu4Var.c(z33.b).c(a53.b).c(c53.b).c(y43.b));
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            d64 d64Var = (d64) ra3Var.j(ol1.n);
            qk5 qk5VarL = ra3Var.l();
            fc4 fc4Var = (fc4) ra3Var.j(df4.a);
            ab6 ab6Var = (ab6) ra3Var.j(hf4.a);
            ra3Var.a0(1314774735);
            int i5 = i3 & 14;
            final int iHashCode2 = Long.hashCode(ra3Var.T);
            final Context context = (Context) ra3Var.j(id.b);
            final pa3 pa3VarE = l29.e(ra3Var);
            final ka6 ka6Var = (ka6) ra3Var.j(ma6.a);
            final View view = (View) ra3Var.j(id.f);
            int i6 = 6;
            boolean zH = ra3Var.h(context) | ((((i5 & 14) ^ 6) > 4 && ra3Var.f(z83Var)) || (i5 & 6) == 4) | ra3Var.h(pa3VarE) | ra3Var.h(ka6Var) | ra3Var.d(iHashCode2) | ra3Var.h(view);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                obj = new x83() { // from class: vi
                    @Override // defpackage.x83
                    public final Object c() {
                        KeyEvent.Callback callback = view;
                        callback.getClass();
                        return new zt7(context, z83Var, pa3VarE, ka6Var, iHashCode2, (of5) callback).getLayoutNode();
                    }
                };
                ra3Var.k0(obj);
            } else {
                obj = objO;
            }
            x83 x83Var = (x83) obj;
            ra3Var.V(125, null, null, 1);
            ra3Var.r = true;
            if (ra3Var.S) {
                ra3Var.k(x83Var);
            } else {
                ra3Var.n0();
            }
            qk1.h.getClass();
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(new z4(5), ra3Var, lu4VarD);
            t58.e(new z4(i6), ra3Var, dc2Var);
            t58.e(new z4(7), ra3Var, fc4Var);
            t58.e(new z4(8), ra3Var, ab6Var);
            t58.e(new z4(2), ra3Var, d64Var);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.e(new z4(3), ra3Var, z83Var2);
            t58.e(new z4(4), ra3Var, obj2);
            ra3Var.p(true);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 2, z83Var, lu4Var, z83Var2);
        }
    }

    public static final void b(z83 z83Var, lu4 lu4Var, z83 z83Var2, ra3 ra3Var, int i, int i2) {
        ra3Var.c0(-1783766393);
        int i3 = (ra3Var.h(z83Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= ra3Var.h(z83Var2) ? 256 : 128;
        }
        if (ra3Var.R(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                z83Var2 = b;
            }
            a(z83Var, lu4Var, z83Var2, ra3Var, ((i3 << 6) & 57344) | (i3 & 14) | 3072 | (i3 & 112));
        } else {
            ra3Var.U();
        }
        z83 z83Var3 = z83Var2;
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(z83Var, lu4Var, z83Var3, i, i2);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.CastConnected", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 16.0f, 19.0f, 8.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.h(6.0f, 7.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(0.63f);
        bj5VarK.e(3.96f, 1.28f, 7.09f, 4.41f, 8.37f, 8.37f);
        bj5VarK.h(18.0f, 17.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        hi0.y(bj5VarK, 21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.h(3.0f, 6.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.g(-5.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarK.c();
        bj5VarK.j(1.0f, 18.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(3.0f);
        bj5VarK.e(0.0f, -0.62f, -0.19f, -1.2f, -0.51f, -1.68f);
        bj5VarK.d(2.95f, 18.52f, 2.04f, 18.0f, 1.0f, 18.0f);
        bj5VarK.c();
        bj5VarK.j(2.14f, 14.09f);
        bj5VarK.e(-0.6f, -0.1f, -1.14f, 0.39f, -1.14f, 1.0f);
        bj5VarK.e(0.0f, 0.49f, 0.36f, 0.9f, 0.85f, 0.98f);
        bj5VarK.e(2.08f, 0.36f, 3.72f, 2.0f, 4.08f, 4.08f);
        bj5VarK.e(0.08f, 0.49f, 0.49f, 0.85f, 0.98f, 0.85f);
        bj5VarK.e(0.61f, 0.0f, 1.09f, -0.54f, 1.0f, -1.14f);
        bj5VarK.e(-0.48f, -2.96f, -2.82f, -5.29f, -5.77f, -5.77f);
        bj5VarK.c();
        bj5VarK.j(2.1f, 10.05f);
        bj5VarK.e(-0.59f, -0.05f, -1.1f, 0.41f, -1.1f, 1.0f);
        bj5VarK.e(0.0f, 0.51f, 0.38f, 0.94f, 0.88f, 0.99f);
        bj5VarK.e(4.27f, 0.41f, 7.67f, 3.81f, 8.08f, 8.08f);
        bj5VarK.e(0.05f, 0.5f, 0.48f, 0.87f, 0.99f, 0.87f);
        bj5VarK.e(0.6f, 0.0f, 1.06f, -0.52f, 1.0f, -1.11f);
        bj5VarK.e(-0.53f, -5.19f, -4.66f, -9.31f, -9.85f, -9.83f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Looks5", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 19.0f, 19.0f, 5.0f, 19.0f);
        uq1.A(bj5VarK, 5.0f, 5.0f, 14.0f, 14.0f);
        bj5VarK.j(15.0f, 15.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.e(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        uq1.C(bj5VarK, -2.0f, 11.0f, 9.0f, 4.0f);
        bj5VarK.h(15.0f, 7.0f);
        kq5.B(bj5VarK, 9.0f, 7.0f, 6.0f, 4.0f);
        bj5VarK.o(2.0f);
        bj5VarK.h(9.0f, 15.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(4.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 e() {
        kt3 kt3Var = e;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.TouchApp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(8.79f, 9.24f);
        bj5Var.n(5.5f);
        bj5Var.e(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        bj5Var.m(2.5f, 1.12f, 2.5f, 2.5f);
        bj5Var.o(3.74f);
        bj5Var.e(1.21f, -0.81f, 2.0f, -2.18f, 2.0f, -3.74f);
        bj5Var.e(0.0f, -2.49f, -2.01f, -4.5f, -4.5f, -4.5f);
        bj5Var.m(-4.5f, 2.01f, -4.5f, 4.5f);
        bj5Var.d(6.79f, 7.06f, 7.58f, 8.43f, 8.79f, 9.24f);
        bj5Var.c();
        bj5Var.j(14.29f, 11.71f);
        bj5Var.e(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f);
        bj5Var.g(-0.61f);
        bj5Var.o(-6.0f);
        bj5Var.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        bj5Var.m(-1.5f, 0.67f, -1.5f, 1.5f);
        bj5Var.o(10.74f);
        bj5Var.i(-3.44f, -0.72f);
        bj5Var.e(-0.37f, -0.08f, -0.76f, 0.04f, -1.03f, 0.31f);
        bj5Var.e(-0.43f, 0.44f, -0.43f, 1.14f, 0.0f, 1.58f);
        bj5Var.i(4.01f, 4.01f);
        bj5Var.d(9.71f, 21.79f, 10.22f, 22.0f, 10.75f, 22.0f);
        bj5Var.g(6.1f);
        bj5Var.e(1.0f, 0.0f, 1.84f, -0.73f, 1.98f, -1.72f);
        bj5Var.i(0.63f, -4.47f);
        bj5Var.e(0.12f, -0.85f, -0.32f, -1.69f, -1.09f, -2.07f);
        bj5Var.h(14.29f, 11.71f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        e = kt3VarB;
        return kt3VarB;
    }

    public static final zt7 f(u64 u64Var) {
        zt7 zt7Var = u64Var.i0;
        if (zt7Var != null) {
            return zt7Var;
        }
        throw uq1.f("Required value was null.");
    }
}
