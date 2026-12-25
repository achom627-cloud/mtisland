package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fn1 implements zw6 {
    public static final dn1 a = new dn1();
    public static final boolean b;

    static {
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, en1.class.getClassLoader());
            if (Conscrypt.isAvailable() && en1.a()) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        b = z;
    }

    @Override // defpackage.zw6
    public final String a(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.zw6
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.zw6
    public final void c(SSLSocket sSLSocket, String str, List list, ic0 ic0Var) {
        list.getClass();
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            kb kbVar = xl5.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) z09.f(list).toArray(new String[0]));
        }
    }

    @Override // defpackage.zw6
    public final boolean d() {
        return b;
    }
}
