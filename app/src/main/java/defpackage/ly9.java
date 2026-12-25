package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ly9 implements v82, bl1 {
    public static kt3 a;

    public static final Object D(c86 c86Var, z83 z83Var, rp1 rp1Var) {
        if (c86Var.h() && c86Var.j() && c86Var.i()) {
            return z83Var.n(rp1Var);
        }
        if (rp1Var.i().Q(zl0.W) == null) {
            return z83Var.n(rp1Var);
        }
        xi5 xi5Var = new xi5(z83Var, (rp1) null, 8);
        kh7 kh7Var = (kh7) rp1Var.i().Q(kh7.V);
        zq1 zq1Var = kh7Var != null ? kh7Var.U : null;
        if (zq1Var != null) {
            return t7a.g(zq1Var, xi5Var, rp1Var);
        }
        int i = 1;
        wl0 wl0Var = new wl0(1, o6a.c(rp1Var));
        wl0Var.x();
        try {
            ho hoVar = c86Var.d;
            if (hoVar != null) {
                hoVar.execute(new x46(i, wl0Var, c86Var, xi5Var));
                return wl0Var.v();
            }
            oz3.i("internalTransactionExecutor");
            throw null;
        } catch (RejectedExecutionException e) {
            wl0Var.a(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
    }

    public static final kt3 F() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.FileCopy", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(16.0f, 1.0f, 4.0f, 1.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.g(2.0f);
        bj5VarK.h(4.0f, 3.0f);
        bj5VarK.g(12.0f);
        bj5VarK.h(16.0f, 1.0f);
        bj5VarK.c();
        bj5VarK.j(15.0f, 5.0f);
        bj5VarK.h(8.0f, 5.0f);
        bj5VarK.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        bj5VarK.h(6.0f, 21.0f);
        bj5VarK.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        bj5VarK.h(19.0f, 23.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 11.0f);
        bj5VarK.i(-6.0f, -6.0f);
        bj5VarK.c();
        bj5VarK.j(8.0f, 21.0f);
        uq1.B(bj5VarK, 8.0f, 7.0f, 6.0f, 5.0f);
        bj5VarK.g(5.0f);
        bj5VarK.o(9.0f);
        bj5VarK.h(8.0f, 21.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void G(c86 c86Var) {
        if (((AtomicBoolean) c86Var.g.X).get()) {
            ev2.r("Database is closed");
        }
    }

    @Override // defpackage.v82
    public bl1 A(rl6 rl6Var) {
        rl6Var.getClass();
        return this;
    }

    @Override // defpackage.v82
    public int B(rl6 rl6Var) {
        rl6Var.getClass();
        E();
        throw null;
    }

    @Override // defpackage.v82
    public double C() {
        E();
        throw null;
    }

    public void E() {
        throw new xl6(m26.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // defpackage.v82
    public abstract long b();

    @Override // defpackage.bl1
    public v82 c(fu5 fu5Var, int i) {
        fu5Var.getClass();
        return t(fu5Var.j(i));
    }

    @Override // defpackage.v82
    public boolean d() {
        E();
        throw null;
    }

    @Override // defpackage.v82
    public boolean e() {
        return true;
    }

    @Override // defpackage.v82
    public char f() {
        E();
        throw null;
    }

    @Override // defpackage.bl1
    public float g(rl6 rl6Var, int i) {
        rl6Var.getClass();
        return y();
    }

    @Override // defpackage.bl1
    public Object h(rl6 rl6Var, int i, p34 p34Var, Object obj) {
        rl6Var.getClass();
        if (p34Var.c().h() || e()) {
            return a(p34Var);
        }
        return null;
    }

    @Override // defpackage.bl1
    public double j(fu5 fu5Var, int i) {
        fu5Var.getClass();
        return C();
    }

    @Override // defpackage.bl1
    public char k(fu5 fu5Var, int i) {
        fu5Var.getClass();
        return f();
    }

    @Override // defpackage.bl1
    public byte l(fu5 fu5Var, int i) {
        fu5Var.getClass();
        return s();
    }

    @Override // defpackage.bl1
    public String m(rl6 rl6Var, int i) {
        rl6Var.getClass();
        return x();
    }

    @Override // defpackage.v82
    public abstract int n();

    @Override // defpackage.bl1
    public short o(fu5 fu5Var, int i) {
        fu5Var.getClass();
        return w();
    }

    public void p(rl6 rl6Var) {
        rl6Var.getClass();
    }

    @Override // defpackage.bl1
    public boolean r(rl6 rl6Var, int i) {
        rl6Var.getClass();
        return d();
    }

    @Override // defpackage.v82
    public abstract byte s();

    @Override // defpackage.v82
    public v82 t(rl6 rl6Var) {
        rl6Var.getClass();
        return this;
    }

    public Object u(rl6 rl6Var, int i, p34 p34Var, Object obj) {
        rl6Var.getClass();
        p34Var.getClass();
        return a(p34Var);
    }

    @Override // defpackage.bl1
    public int v(rl6 rl6Var, int i) {
        rl6Var.getClass();
        return n();
    }

    @Override // defpackage.v82
    public abstract short w();

    @Override // defpackage.v82
    public String x() {
        E();
        throw null;
    }

    @Override // defpackage.v82
    public float y() {
        E();
        throw null;
    }

    @Override // defpackage.bl1
    public long z(rl6 rl6Var, int i) {
        rl6Var.getClass();
        return b();
    }
}
