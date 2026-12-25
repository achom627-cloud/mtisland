package defpackage;

import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u8a {
    public static kt3 a;

    public static Object a(w5a w5aVar) throws InterruptedException {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ev2.r("Must not be called on the main application thread");
            return null;
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            ev2.r("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        if (w5aVar.e()) {
            return e(w5aVar);
        }
        zw7 zw7Var = new zw7(7);
        Executor executor = q87.b;
        w5aVar.b(executor, zw7Var);
        w5aVar.a(executor, zw7Var);
        w5aVar.b.w(new v39(executor, (gb5) zw7Var));
        w5aVar.l();
        ((CountDownLatch) zw7Var.V).await();
        return e(w5aVar);
    }

    public static w5a b(Exception exc) {
        w5a w5aVar = new w5a();
        w5aVar.g(exc);
        return w5aVar;
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.CalendarToday", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 3.0f);
        bj5Var.g(-1.0f);
        bj5Var.h(19.0f, 1.0f);
        hi0.u(bj5Var, -2.0f, 2.0f, 7.0f, 3.0f);
        bj5Var.h(7.0f, 1.0f);
        bj5Var.h(5.0f, 1.0f);
        bj5Var.o(2.0f);
        bj5Var.h(4.0f, 3.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(16.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 5.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 20.0f, 21.0f, 4.0f, 21.0f);
        uq1.A(bj5Var, 4.0f, 10.0f, 16.0f, 11.0f);
        bj5Var.j(20.0f, 8.0f);
        bj5Var.h(4.0f, 8.0f);
        uq1.A(bj5Var, 4.0f, 5.0f, 16.0f, 3.0f);
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static m74 d(ya4 ya4Var, x83 x83Var) {
        g68 g68Var = g68.d0;
        int iOrdinal = ya4Var.ordinal();
        if (iOrdinal == 0) {
            return new g77(x83Var);
        }
        if (iOrdinal == 1) {
            ea6 ea6Var = new ea6();
            ea6Var.U = x83Var;
            ea6Var.V = g68Var;
            return ea6Var;
        }
        if (iOrdinal != 2) {
            ev2.m();
            return null;
        }
        kn7 kn7Var = new kn7();
        kn7Var.U = x83Var;
        kn7Var.V = g68Var;
        return kn7Var;
    }

    public static Object e(w5a w5aVar) throws ExecutionException {
        if (w5aVar.f()) {
            return w5aVar.d();
        }
        if (w5aVar.d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(w5aVar.c());
    }
}
