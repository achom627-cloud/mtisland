package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface b00 extends Closeable, ec4, od5 {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    @mb5(rb4.ON_DESTROY)
    void close();
}
