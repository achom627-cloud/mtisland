package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a73 extends cf7 {
    public cf7 e;

    public a73(cf7 cf7Var) {
        cf7Var.getClass();
        this.e = cf7Var;
    }

    @Override // defpackage.cf7
    public final cf7 a() {
        return this.e.a();
    }

    @Override // defpackage.cf7
    public final cf7 b() {
        return this.e.b();
    }

    @Override // defpackage.cf7
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.cf7
    public final cf7 d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.cf7
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.cf7
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.cf7
    public final cf7 g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.e.g(j, timeUnit);
    }
}
