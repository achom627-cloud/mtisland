package defpackage;

import android.os.Build;
import android.window.BackEvent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d39 {
    public static final ij1 a = new ij1(44268846, false, new uj1(11));
    public static final ij1 b = new ij1(1456057108, false, new uj1(12));
    public static final ij1 c = new ij1(-1237537364, false, new uj1(13));
    public static kt3 d;

    public static final g15 a(BackEvent backEvent) {
        float touchX = backEvent.getTouchX();
        float touchY = backEvent.getTouchY();
        return new g15(backEvent.getSwipeEdge(), backEvent.getProgress(), touchX, touchY, Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(kl1 kl1Var, dx5 dx5Var) {
        if (!((ku4) kl1Var).U.h0) {
            vv3.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        qk5 qk5Var = (qk5) x99.h(kl1Var).v0;
        qk5Var.getClass();
        return h39.c(qk5Var, dx5Var);
    }

    public static final kt3 c() {
        kt3 kt3Var = d;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Watch", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(14.31f, 2.0f, 0.41f, 2.48f);
        bj5VarW.d(13.87f, 4.17f, 12.96f, 4.0f, 12.0f, 4.0f);
        bj5VarW.e(-0.95f, 0.0f, -1.87f, 0.17f, -2.71f, 0.47f);
        bj5VarW.h(9.7f, 2.0f);
        bj5VarW.g(4.61f);
        bj5VarW.k(0.41f, 17.52f);
        bj5VarW.h(14.31f, 22.0f);
        bj5VarW.h(9.7f, 22.0f);
        bj5VarW.i(-0.41f, -2.47f);
        bj5VarW.e(0.84f, 0.3f, 1.76f, 0.47f, 2.71f, 0.47f);
        bj5VarW.e(0.96f, 0.0f, 1.87f, -0.17f, 2.72f, -0.48f);
        bj5VarW.j(16.0f, 0.0f);
        bj5VarW.h(8.0f, 0.0f);
        bj5VarW.i(-0.95f, 5.73f);
        bj5VarW.d(5.19f, 7.19f, 4.0f, 9.45f, 4.0f, 12.0f);
        bj5VarW.m(1.19f, 4.81f, 3.05f, 6.27f);
        bj5VarW.h(8.0f, 24.0f);
        bj5VarW.g(8.0f);
        bj5VarW.i(0.96f, -5.73f);
        bj5VarW.d(18.81f, 16.81f, 20.0f, 14.54f, 20.0f, 12.0f);
        bj5VarW.m(-1.19f, -4.81f, -3.04f, -6.27f);
        hi0.z(bj5VarW, 16.0f, 0.0f, 12.0f, 18.0f);
        bj5VarW.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        bj5VarW.m(2.69f, -6.0f, 6.0f, -6.0f);
        bj5VarW.m(6.0f, 2.69f, 6.0f, 6.0f);
        bj5VarW.m(-2.69f, 6.0f, -6.0f, 6.0f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        d = kt3VarB;
        return kt3VarB;
    }
}
