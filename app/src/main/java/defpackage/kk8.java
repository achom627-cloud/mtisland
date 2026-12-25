package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kk8 {
    public static final ij1 a = new ij1(251121243, false, new sj1(14));
    public static kt3 b;

    public static final void a(lu4 lu4Var, int i, x83 x83Var, ra3 ra3Var, int i2) {
        int i3;
        ra3Var.c0(512042476);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (ra3Var.d(i) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.h(x83Var) ? 256 : 128;
        }
        if (ra3Var.R(i4 & 1, (i4 & 147) != 146)) {
            String strC = p6a.c(R.string.accessibility_open_go_to_previous_screen, ra3Var);
            dx5 dx5Var = jn4.a;
            lq3 lq3Var = new lq3(((hn4) ra3Var.j(dx5Var)).a.H, ((hn4) ra3Var.j(dx5Var)).a.s, ((hn4) ra3Var.j(dx5Var)).a.F, ((hn4) ra3Var.j(dx5Var)).a.s);
            s86 s86Var = t86.a;
            int i5 = st6.a;
            lu4 lu4VarE = ln8.e(nt6.i(lu4Var, 40.0f), s86Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = new m5(strC, 9);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = pk6.b(lu4VarE, false, (z83) objO);
            boolean z = (i4 & 896) == 256;
            Object objO2 = ra3Var.O();
            if (z || objO2 == obj) {
                objO2 = new s1(14, x83Var);
                ra3Var.k0(objO2);
            }
            r4a.b((x83) objO2, lu4VarB, false, lq3Var, null, s86Var, i29.c(1485198986, new z61(i, 1), ra3Var), ra3Var, 1572864, 20);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xk(i, i2, x83Var, lu4Var);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Microwave", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(6.15f, 9.97f, 6.15f, 9.97f);
        bj5VarK.d(5.69f, 9.51f, 5.77f, 8.73f, 6.33f, 8.4f);
        bj5VarK.d(6.73f, 8.18f, 7.21f, 8.0f, 7.75f, 8.0f);
        bj5VarK.e(0.8f, 0.0f, 1.39f, 0.39f, 1.81f, 0.67f);
        bj5VarK.d(9.87f, 8.88f, 10.07f, 9.0f, 10.25f, 9.0f);
        bj5VarK.e(0.13f, 0.0f, 0.26f, -0.05f, 0.39f, -0.12f);
        bj5VarK.e(0.39f, -0.22f, 0.88f, -0.16f, 1.2f, 0.16f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.46f, 0.46f, 0.38f, 1.24f, -0.18f, 1.56f);
        bj5VarK.e(-0.39f, 0.23f, -0.87f, 0.4f, -1.41f, 0.4f);
        bj5VarK.e(-0.79f, 0.0f, -1.37f, -0.38f, -1.79f, -0.66f);
        bj5VarK.d(8.13f, 10.12f, 7.94f, 10.0f, 7.75f, 10.0f);
        bj5VarK.e(-0.13f, 0.0f, -0.26f, 0.05f, -0.39f, 0.12f);
        bj5VarK.d(6.96f, 10.35f, 6.47f, 10.28f, 6.15f, 9.97f);
        bj5VarK.c();
        bj5VarK.j(7.75f, 15.0f);
        bj5VarK.e(0.19f, 0.0f, 0.38f, 0.12f, 0.71f, 0.34f);
        bj5VarK.e(0.42f, 0.28f, 1.0f, 0.66f, 1.79f, 0.66f);
        bj5VarK.e(0.54f, 0.0f, 1.02f, -0.17f, 1.41f, -0.4f);
        bj5VarK.e(0.56f, -0.32f, 0.64f, -1.1f, 0.18f, -1.56f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(-0.32f, -0.32f, -0.81f, -0.38f, -1.2f, -0.16f);
        bj5VarK.d(10.51f, 13.95f, 10.38f, 14.0f, 10.25f, 14.0f);
        bj5VarK.e(-0.18f, 0.0f, -0.38f, -0.12f, -0.69f, -0.33f);
        bj5VarK.d(9.14f, 13.39f, 8.55f, 13.0f, 7.75f, 13.0f);
        bj5VarK.e(-0.54f, 0.0f, -1.02f, 0.18f, -1.42f, 0.4f);
        bj5VarK.e(-0.56f, 0.33f, -0.64f, 1.11f, -0.18f, 1.56f);
        bj5VarK.i(0.0f, 0.0f);
        bj5VarK.e(0.32f, 0.32f, 0.81f, 0.38f, 1.2f, 0.16f);
        bj5VarK.d(7.49f, 15.05f, 7.62f, 15.0f, 7.75f, 15.0f);
        kq5.u(bj5VarK, 22.0f, 6.0f, 12.0f);
        bj5VarK.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        bj5VarK.f(4.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        bj5VarK.n(6.0f);
        bj5VarK.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        bj5VarK.g(16.0f);
        bj5VarK.d(21.1f, 4.0f, 22.0f, 4.9f, 22.0f, 6.0f);
        bj5VarK.c();
        bj5VarK.j(14.0f, 6.0f);
        bj5VarK.f(4.0f);
        bj5VarK.o(12.0f);
        kq5.v(bj5VarK, 10.0f, 6.0f, 19.0f, 16.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.d(18.55f, 17.0f, 19.0f, 16.55f, 19.0f, 16.0f);
        bj5VarK.c();
        bj5VarK.j(19.0f, 12.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.d(18.55f, 13.0f, 19.0f, 12.55f, 19.0f, 12.0f);
        uq1.t(bj5VarK, 19.0f, 7.0f, -2.0f, 2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.n(7.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(ox6 ox6Var, sp1 sp1Var) {
        rq7 rq7Var;
        ox6 ox6Var2;
        Throwable th;
        c90 c90Var;
        if (sp1Var instanceof rq7) {
            rq7Var = (rq7) sp1Var;
            int i = rq7Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                rq7Var.a0 = i - Integer.MIN_VALUE;
            } else {
                rq7Var = new rq7(sp1Var);
            }
        } else {
            rq7Var = new rq7(sp1Var);
        }
        Object obj = rq7Var.Z;
        int i2 = rq7Var.a0;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c90Var = rq7Var.Y;
            ox6Var2 = rq7Var.X;
            try {
                fy9.e(obj);
                q4a.c(ox6Var2, null);
                return c90Var;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    q4a.c(ox6Var2, th);
                    throw th3;
                }
            }
        }
        fy9.e(obj);
        try {
            c90 c90Var2 = new c90();
            rq7Var.X = ox6Var;
            rq7Var.Y = c90Var2;
            rq7Var.a0 = 1;
            ox6Var.U.c0(c90Var2);
            mm7 mm7Var = mm7.a;
            hr1 hr1Var = hr1.U;
            if (mm7Var == hr1Var) {
                return hr1Var;
            }
            ox6Var2 = ox6Var;
            c90Var = c90Var2;
            q4a.c(ox6Var2, null);
            return c90Var;
        } catch (Throwable th4) {
            ox6Var2 = ox6Var;
            th = th4;
            throw th;
        }
    }
}
