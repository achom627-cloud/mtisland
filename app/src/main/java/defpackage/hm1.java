package defpackage;

import java.io.IOException;
import java.net.ConnectException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hm1 extends ConnectException {
    public final IOException U;

    public hm1(String str, IOException iOException) {
        super(str);
        this.U = iOException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.U;
    }
}
