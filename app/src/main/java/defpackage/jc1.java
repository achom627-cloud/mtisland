package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jc1 implements Closeable {
    public final pu U;
    public final Object V;
    public final z83 W;
    public x83 X;

    public jc1(pu puVar, Object obj, z83 z83Var) {
        puVar.getClass();
        obj.getClass();
        this.U = puVar;
        this.V = obj;
        this.W = z83Var;
        this.X = new gg1(2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.X.c();
    }
}
