package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s2a {
    public static ye a;
    public static yb b;
    public static cm0 c;
    public static kt3 d;

    public static final void a(lu4 lu4Var, int i, int i2, final x83 x83Var, ra3 ra3Var, int i3) {
        final int i4 = i;
        lu4Var.getClass();
        x83Var.getClass();
        ra3Var.c0(-508864089);
        int i5 = i3 | (ra3Var.f(lu4Var) ? 4 : 2) | (ra3Var.d(i4) ? 32 : 16) | (ra3Var.d(i2) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = f79.j(ra3Var);
                ra3Var.k0(objO);
            }
            final gr1 gr1Var = (gr1) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = Float.valueOf(48.0f);
                ra3Var.k0(objO2);
            }
            final float fFloatValue = ((Number) objO2).floatValue();
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = Float.valueOf(st6.d);
                ra3Var.k0(objO3);
            }
            final float fFloatValue2 = ((Number) objO3).floatValue();
            final long j = p58.f(ra3Var).H;
            final long j2 = p58.f(ra3Var).a;
            final long j3 = p58.f(ra3Var).q;
            final long j4 = p58.f(ra3Var).b;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = pk4.a(fFloatValue);
                ra3Var.k0(objO4);
            }
            final lj ljVar = (lj) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = at6.a(j);
                ra3Var.k0(objO5);
            }
            final lj ljVar2 = (lj) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = at6.a(j3);
                ra3Var.k0(objO6);
            }
            final lj ljVar3 = (lj) objO6;
            float fFloatValue3 = ((Number) ljVar.e()).floatValue();
            long j5 = ((ef1) ljVar2.e()).a;
            final long j6 = ((ef1) ljVar3.e()).a;
            s86 s86VarB = t86.b(fFloatValue3);
            Object objO7 = ra3Var.O();
            if (objO7 == obj) {
                objO7 = a5a.k(null);
                ra3Var.k0(objO7);
            }
            final oy4 oy4Var = (oy4) objO7;
            String strC = p6a.c(i2, ra3Var);
            lq3 lq3Var = new lq3(j5, p58.f(ra3Var).s, j6, p58.f(ra3Var).s);
            lu4 lu4VarE = ln8.e(nt6.i(lu4Var, 48.0f), s86VarB);
            boolean zF = ra3Var.f(strC);
            Object objO8 = ra3Var.O();
            if (zF || objO8 == obj) {
                objO8 = new m5(strC, 2);
                ra3Var.k0(objO8);
            }
            lu4 lu4VarB = pk6.b(lu4VarE, false, (z83) objO8);
            boolean zH = ra3Var.h(gr1Var) | ((i5 & 7168) == 2048) | ra3Var.h(dt7Var) | ra3Var.h(ljVar) | ra3Var.h(ljVar2) | ra3Var.e(j2) | ra3Var.e(j) | ra3Var.h(ljVar3) | ra3Var.e(j4) | ra3Var.e(j3);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == obj) {
                Object obj2 = new x83() { // from class: vk
                    @Override // defpackage.x83
                    public final Object c() {
                        x83Var.c();
                        oy4 oy4Var2 = oy4Var;
                        t04 t04Var = (t04) oy4Var2.getValue();
                        if (t04Var != null) {
                            t04Var.m(null);
                        }
                        oy4Var2.setValue(t7a.e(gr1Var, null, null, new al(dt7Var, ljVar, fFloatValue2, fFloatValue, ljVar2, j2, j, ljVar3, j4, j3, null), 3));
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj2);
                objO9 = obj2;
            }
            i4 = i;
            r4a.b((x83) objO9, lu4VarB, false, lq3Var, null, s86VarB, i29.c(1041029317, new n93() { // from class: wk
                @Override // defpackage.n93
                public final Object k(Object obj3, Object obj4) {
                    ra3 ra3Var2 = (ra3) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        uq3.a(no8.e(i4, ra3Var2, 6), null, nt6.q(iu4.b, 3), j6, ra3Var2, 432, 0);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xk(i4, i2, i3, x83Var, lu4Var);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.SettingsSuggest", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(18.04f, 7.99f, -0.63f, -1.4f);
        bj5VarW.i(-1.4f, -0.63f);
        bj5VarW.e(-0.39f, -0.18f, -0.39f, -0.73f, 0.0f, -0.91f);
        bj5VarW.i(1.4f, -0.63f);
        bj5VarW.i(0.63f, -1.4f);
        bj5VarW.e(0.18f, -0.39f, 0.73f, -0.39f, 0.91f, 0.0f);
        bj5VarW.i(0.63f, 1.4f);
        bj5VarW.i(1.4f, 0.63f);
        bj5VarW.e(0.39f, 0.18f, 0.39f, 0.73f, 0.0f, 0.91f);
        bj5VarW.i(-1.4f, 0.63f);
        bj5VarW.i(-0.63f, 1.4f);
        bj5VarW.d(18.78f, 8.38f, 18.22f, 8.38f, 18.04f, 7.99f);
        hi0.y(bj5VarW, 21.28f, 12.72f, 20.96f, 12.0f);
        bj5VarW.e(-0.18f, -0.39f, -0.73f, -0.39f, -0.91f, 0.0f);
        bj5VarW.i(-0.32f, 0.72f);
        bj5VarW.h(19.0f, 13.04f);
        bj5VarW.e(-0.39f, 0.18f, -0.39f, 0.73f, 0.0f, 0.91f);
        bj5VarW.i(0.72f, 0.32f);
        bj5VarW.h(20.04f, 15.0f);
        bj5VarW.e(0.18f, 0.39f, 0.73f, 0.39f, 0.91f, 0.0f);
        bj5VarW.i(0.32f, -0.72f);
        bj5VarW.h(22.0f, 13.96f);
        bj5VarW.e(0.39f, -0.18f, 0.39f, -0.73f, 0.0f, -0.91f);
        hi0.z(bj5VarW, 21.28f, 12.72f, 16.24f, 14.37f);
        bj5VarW.i(1.23f, 0.93f);
        bj5VarW.e(0.4f, 0.3f, 0.51f, 0.86f, 0.26f, 1.3f);
        bj5VarW.i(-1.62f, 2.8f);
        bj5VarW.e(-0.25f, 0.44f, -0.79f, 0.62f, -1.25f, 0.42f);
        bj5VarW.i(-1.43f, -0.6f);
        bj5VarW.e(-0.2f, 0.13f, -0.42f, 0.26f, -0.64f, 0.37f);
        bj5VarW.i(-0.19f, 1.54f);
        bj5VarW.e(-0.06f, 0.5f, -0.49f, 0.88f, -0.99f, 0.88f);
        bj5VarW.f(8.38f);
        bj5VarW.e(-0.5f, 0.0f, -0.93f, -0.38f, -0.99f, -0.88f);
        bj5VarW.h(7.2f, 19.59f);
        bj5VarW.e(-0.22f, -0.11f, -0.43f, -0.23f, -0.64f, -0.37f);
        bj5VarW.i(-1.43f, 0.6f);
        bj5VarW.e(-0.46f, 0.2f, -1.0f, 0.02f, -1.25f, -0.42f);
        bj5VarW.i(-1.62f, -2.8f);
        bj5VarW.e(-0.25f, -0.44f, -0.14f, -0.99f, 0.26f, -1.3f);
        bj5VarW.i(1.23f, -0.93f);
        bj5VarW.d(3.75f, 14.25f, 3.75f, 14.12f, 3.75f, 14.0f);
        bj5VarW.m(0.0f, -0.25f, 0.01f, -0.37f);
        bj5VarW.h(2.53f, 12.7f);
        bj5VarW.e(-0.4f, -0.3f, -0.51f, -0.86f, -0.26f, -1.3f);
        bj5VarW.i(1.62f, -2.8f);
        bj5VarW.e(0.25f, -0.44f, 0.79f, -0.62f, 1.25f, -0.42f);
        bj5VarW.i(1.43f, 0.6f);
        bj5VarW.e(0.2f, -0.13f, 0.42f, -0.26f, 0.64f, -0.37f);
        bj5VarW.i(0.19f, -1.54f);
        bj5VarW.d(7.45f, 6.38f, 7.88f, 6.0f, 8.38f, 6.0f);
        bj5VarW.g(3.23f);
        bj5VarW.e(0.5f, 0.0f, 0.93f, 0.38f, 0.99f, 0.88f);
        bj5VarW.i(0.19f, 1.54f);
        bj5VarW.e(0.22f, 0.11f, 0.43f, 0.23f, 0.64f, 0.37f);
        bj5VarW.i(1.43f, -0.6f);
        bj5VarW.e(0.46f, -0.2f, 1.0f, -0.02f, 1.25f, 0.42f);
        bj5VarW.i(1.62f, 2.8f);
        bj5VarW.e(0.25f, 0.44f, 0.14f, 0.99f, -0.26f, 1.3f);
        bj5VarW.i(-1.23f, 0.93f);
        bj5VarW.e(0.01f, 0.12f, 0.01f, 0.24f, 0.01f, 0.37f);
        bj5VarW.l(16.25f, 14.25f, 16.24f, 14.37f);
        bj5VarW.c();
        bj5VarW.j(13.0f, 14.0f);
        bj5VarW.e(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        bj5VarW.m(-3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarW.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarW.l(13.0f, 15.66f, 13.0f, 14.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
