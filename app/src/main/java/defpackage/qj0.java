package defpackage;

import android.os.SystemClock;
import java.io.Serializable;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qj0 {
    public final int a;
    public final long b;
    public final Serializable c;

    public qj0(long j, Exception exc) {
        this.b = SystemClock.elapsedRealtime() - j;
        if (exc instanceof il0) {
            this.a = 2;
            this.c = exc;
            return;
        }
        if (!(exc instanceof nv3)) {
            this.a = 0;
            this.c = exc;
            return;
        }
        Throwable cause = exc.getCause();
        exc = cause != null ? cause : exc;
        this.c = exc;
        if (exc instanceof xk0) {
            this.a = 2;
        } else if (exc instanceof IllegalArgumentException) {
            this.a = 1;
        } else {
            this.a = 0;
        }
    }

    public qj0(int i, URL url, long j) {
        this.a = i;
        this.c = url;
        this.b = j;
    }
}
