package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t1a {
    public static kt3 a;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(x83 x83Var, n93 n93Var, sp1 sp1Var) {
        ja jaVar;
        if (sp1Var instanceof ja) {
            jaVar = (ja) sp1Var;
            int i = jaVar.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jaVar.Y = i - Integer.MIN_VALUE;
            } else {
                jaVar = new ja(sp1Var);
            }
        } else {
            jaVar = new ja(sp1Var);
        }
        Object obj = jaVar.X;
        int i2 = jaVar.Y;
        rp1 rp1Var = null;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                pa paVar = new pa(x83Var, n93Var, rp1Var, 0);
                jaVar.Y = 1;
                Object objD = l69.d(paVar, jaVar);
                hr1 hr1Var = hr1.U;
                if (objD == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
            }
        } catch (aa unused) {
        }
        return mm7.a;
    }

    public static final Object b(fb fbVar, Object obj, float f, sp1 sp1Var) {
        Object objB = fbVar.b(obj, vy4.U, new ha(fbVar, f, null), sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Gesture", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(4.59f, 6.89f);
        bj5VarI.e(0.7f, -0.71f, 1.4f, -1.35f, 1.71f, -1.22f);
        bj5VarI.e(0.5f, 0.2f, 0.0f, 1.03f, -0.3f, 1.52f);
        bj5VarI.e(-0.25f, 0.42f, -2.86f, 3.89f, -2.86f, 6.31f);
        bj5VarI.e(0.0f, 1.28f, 0.48f, 2.34f, 1.34f, 2.98f);
        bj5VarI.e(0.75f, 0.56f, 1.74f, 0.73f, 2.64f, 0.46f);
        bj5VarI.e(1.07f, -0.31f, 1.95f, -1.4f, 3.06f, -2.77f);
        bj5VarI.e(1.21f, -1.49f, 2.83f, -3.44f, 4.08f, -3.44f);
        bj5VarI.e(1.63f, 0.0f, 1.65f, 1.01f, 1.76f, 1.79f);
        bj5VarI.e(-3.78f, 0.64f, -5.38f, 3.67f, -5.38f, 5.37f);
        bj5VarI.e(0.0f, 1.7f, 1.44f, 3.09f, 3.21f, 3.09f);
        bj5VarI.e(1.63f, 0.0f, 4.29f, -1.33f, 4.69f, -6.1f);
        kq5.B(bj5VarI, 21.0f, 14.88f, -2.5f, -2.47f);
        bj5VarI.e(-0.15f, -1.65f, -1.09f, -4.2f, -4.03f, -4.2f);
        bj5VarI.e(-2.25f, 0.0f, -4.18f, 1.91f, -4.94f, 2.84f);
        bj5VarI.e(-0.58f, 0.73f, -2.06f, 2.48f, -2.29f, 2.72f);
        bj5VarI.e(-0.25f, 0.3f, -0.68f, 0.84f, -1.11f, 0.84f);
        bj5VarI.e(-0.45f, 0.0f, -0.72f, -0.83f, -0.36f, -1.92f);
        bj5VarI.e(0.35f, -1.09f, 1.4f, -2.86f, 1.85f, -3.52f);
        bj5VarI.e(0.78f, -1.14f, 1.3f, -1.92f, 1.3f, -3.28f);
        bj5VarI.d(8.95f, 3.69f, 7.31f, 3.0f, 6.44f, 3.0f);
        bj5VarI.d(5.12f, 3.0f, 3.97f, 4.0f, 3.72f, 4.25f);
        bj5VarI.e(-0.36f, 0.36f, -0.66f, 0.66f, -0.88f, 0.93f);
        bj5VarI.i(1.75f, 1.71f);
        bj5VarI.c();
        bj5VarI.j(13.88f, 18.55f);
        bj5VarI.e(-0.31f, 0.0f, -0.74f, -0.26f, -0.74f, -0.72f);
        bj5VarI.e(0.0f, -0.6f, 0.73f, -2.2f, 2.87f, -2.76f);
        bj5VarI.e(-0.3f, 2.69f, -1.43f, 3.48f, -2.13f, 3.48f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final kt3 d() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("AutoMirrored.Outlined.Send", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(4.01f, 6.03f, 7.51f, 3.22f);
        bj5VarW.i(-7.52f, -1.0f);
        bj5VarW.i(0.01f, -2.22f);
        bj5VarW.k(7.5f, 8.72f);
        bj5VarW.h(4.0f, 17.97f);
        bj5VarW.o(-2.22f);
        bj5VarW.i(7.51f, -1.0f);
        bj5VarW.j(2.01f, 3.0f);
        bj5VarW.h(2.0f, 10.0f);
        bj5VarW.i(15.0f, 2.0f);
        bj5VarW.i(-15.0f, 2.0f);
        bj5VarW.i(0.01f, 7.0f);
        hi0.A(bj5VarW, 23.0f, 12.0f, 2.01f, 3.0f);
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
