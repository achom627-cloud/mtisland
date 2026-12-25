package defpackage;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface ft6 extends Closeable, Flushable {
    void a0(long j, c90 c90Var);

    void close();

    @Override // java.io.Flushable
    void flush();

    cf7 j();
}
