package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hv1 implements Closeable {
    public ix5 U;
    public zr1 V;
    public ix5 W;
    public qv2 X;
    public ix5 Y;
    public ix5 Z;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((r96) this.Y.get()).close();
    }
}
