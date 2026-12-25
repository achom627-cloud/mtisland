package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kx6 implements ob0 {
    public final jx6 b;
    private volatile xd1 closed;

    public kx6(jx6 jx6Var) {
        jx6Var.getClass();
        this.b = jx6Var;
    }

    @Override // defpackage.ob0, defpackage.jc0
    public final void a(Throwable th) throws Exception {
        String message;
        if (this.closed != null) {
            return;
        }
        this.b.close();
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new xd1(new IOException(message, th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ob0, defpackage.jc0
    public final Throwable b() {
        Throwable th;
        xd1 xd1Var = this.closed;
        if (xd1Var == null || (th = xd1Var.a) == 0) {
            return null;
        }
        if (th instanceof wp1) {
            return ((wp1) th).a();
        }
        return th instanceof CancellationException ? dv9.b(((CancellationException) th).getMessage(), xd1Var.a) : new ae1(th);
    }

    @Override // defpackage.ob0
    public final d90 e() throws Throwable {
        Throwable thB = b();
        if (thB == null) {
            return this.b.d();
        }
        throw thB;
    }

    @Override // defpackage.ob0
    public final boolean g() {
        return this.b.J();
    }

    @Override // defpackage.ob0
    public final Object h(int i, sp1 sp1Var) throws Throwable {
        Throwable thB = b();
        if (thB == null) {
            return Boolean.valueOf(this.b.e(i));
        }
        throw thB;
    }
}
