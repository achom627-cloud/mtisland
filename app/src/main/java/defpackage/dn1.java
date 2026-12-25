package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dn1 implements ib2 {
    @Override // defpackage.ib2
    public final boolean b(SSLSocket sSLSocket) {
        return fn1.b && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.ib2
    public final zw6 d(SSLSocket sSLSocket) {
        return new fn1();
    }
}
