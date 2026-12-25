package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jn7 extends z56 implements ix6 {
    public final qp4 V;
    public final long W;

    public jn7(qp4 qp4Var, long j) {
        this.V = qp4Var;
        this.W = j;
    }

    @Override // defpackage.ix6
    public final long K(long j, c90 c90Var) {
        c90Var.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // defpackage.z56
    public final long g() {
        return this.W;
    }

    @Override // defpackage.z56
    public final qp4 h() {
        return this.V;
    }

    @Override // defpackage.ix6, defpackage.ft6
    public final cf7 j() {
        return cf7.d;
    }

    @Override // defpackage.z56
    public final s90 k0() {
        return new k06(this);
    }

    @Override // defpackage.z56, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
