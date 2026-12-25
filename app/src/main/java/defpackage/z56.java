package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z56 implements Closeable {
    public static final y56 U;

    static {
        ic0 ic0Var = ic0.X;
        ic0Var.getClass();
        c90 c90Var = new c90();
        c90Var.V(ic0Var);
        U = new y56(ic0Var.U.length, c90Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        l18.b(k0());
    }

    public abstract long g();

    public abstract qp4 h();

    public abstract s90 k0();
}
