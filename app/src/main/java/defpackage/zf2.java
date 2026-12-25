package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zf2 implements cg2 {
    @Override // defpackage.cg2
    public final List a(String str) throws UnknownHostException {
        str.getClass();
        kb kbVar = xl5.a;
        xl5.a.getClass();
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            allByName.getClass();
            return bt.I(allByName);
        } catch (NullPointerException e) {
            UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
            unknownHostException.initCause(e);
            throw unknownHostException;
        }
    }

    @Override // defpackage.cg2
    public final kh4 b(bg2 bg2Var) {
        kb kbVar = xl5.a;
        xl5.a.getClass();
        return new kh4(t87.l, hv3.b, bg2Var);
    }

    public final String toString() {
        return "Dns.SYSTEM";
    }
}
