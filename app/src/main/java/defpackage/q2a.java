package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q2a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    public static final void a(boolean z, final float f, final z83 z83Var, ra3 ra3Var, final int i) {
        final boolean z2;
        ra3 ra3Var2;
        z83Var.getClass();
        ra3Var.c0(-2045922742);
        int i2 = (ra3Var.g(z) ? 32 : 16) | i | (ra3Var.c(f) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            z2 = z;
            ra3Var2 = ra3Var;
            o58.a(ih1.a, z2, null, i29.c(190052998, new zi(z83Var, f, i3), ra3Var), ra3Var2, 3078 | (i2 & 112));
        } else {
            z2 = z;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z2, f, z83Var, i) { // from class: aj
                public final /* synthetic */ boolean U;
                public final /* synthetic */ float V;
                public final /* synthetic */ z83 W;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(7);
                    q2a.a(this.U, this.V, this.W, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SettingsRemote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        bj5 bj5VarK = j33.k(15.0f, 9.0f, 9.0f, 9.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.h(16.0f, 10.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        hi0.t(bj5VarK, 14.0f, 21.0f, -4.0f);
        uq1.A(bj5VarK, 10.0f, 11.0f, 4.0f, 10.0f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 13.0f));
        arrayList.add(new tj5(-1.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList.add(new pj5(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        jt3.a(jt3Var, arrayList, 0, ex6Var2);
        ex6 ex6Var3 = new ex6(j);
        bj5 bj5VarW = j33.w(7.05f, 6.05f, 1.41f, 1.41f);
        bj5VarW.d(9.37f, 6.56f, 10.62f, 6.0f, 12.0f, 6.0f);
        bj5VarW.m(2.63f, 0.56f, 3.54f, 1.46f);
        bj5VarW.i(1.41f, -1.41f);
        bj5VarW.d(15.68f, 4.78f, 13.93f, 4.0f, 12.0f, 4.0f);
        bj5VarW.m(-3.68f, 0.78f, -4.95f, 2.05f);
        bj5VarW.c();
        bj5VarW.j(12.0f, 0.0f);
        bj5VarW.d(8.96f, 0.0f, 6.21f, 1.23f, 4.22f, 3.22f);
        bj5VarW.i(1.41f, 1.41f);
        bj5VarW.d(7.26f, 3.01f, 9.51f, 2.0f, 12.0f, 2.0f);
        bj5VarW.m(4.74f, 1.01f, 6.36f, 2.64f);
        bj5VarW.i(1.41f, -1.41f);
        bj5VarW.d(17.79f, 1.23f, 15.04f, 0.0f, 12.0f, 0.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var3);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    public static final float c(float f) {
        return xu9.b(ln4.i(f / 0.1f) * 0.1f, 0.3f, 1.3f);
    }
}
