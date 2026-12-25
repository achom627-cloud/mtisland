package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mp3 {
    public static final eg4 a = m54.a("io.ktor.client.plugins.HttpTimeout");

    static {
        f79.i("HttpTimeout", lp3.b0, new an3(6));
    }

    public static final SocketTimeoutException a(uw uwVar, IOException iOException) {
        Object obj;
        uwVar.getClass();
        StringBuilder sb = new StringBuilder("Socket timeout has expired [url=");
        sb.append((no7) uwVar.c);
        sb.append(", socket_timeout=");
        kp3 kp3Var = (kp3) uwVar.b();
        if (kp3Var == null || (obj = kp3Var.c) == null) {
            obj = "unknown";
        }
        sb.append(obj);
        sb.append("] ms");
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException(sb.toString());
        socketTimeoutException.initCause(iOException);
        return socketTimeoutException;
    }
}
