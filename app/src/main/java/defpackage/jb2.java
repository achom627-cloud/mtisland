package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jb2 implements zw6 {
    public final ib2 a;
    public zw6 b;

    public jb2(ib2 ib2Var) {
        this.a = ib2Var;
    }

    @Override // defpackage.zw6
    public final String a(SSLSocket sSLSocket) {
        zw6 zw6VarE = e(sSLSocket);
        if (zw6VarE != null) {
            return zw6VarE.a(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.zw6
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.b(sSLSocket);
    }

    @Override // defpackage.zw6
    public final void c(SSLSocket sSLSocket, String str, List list, ic0 ic0Var) {
        list.getClass();
        zw6 zw6VarE = e(sSLSocket);
        if (zw6VarE != null) {
            zw6VarE.c(sSLSocket, str, list, ic0Var);
        }
    }

    @Override // defpackage.zw6
    public final boolean d() {
        return true;
    }

    public final synchronized zw6 e(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.b(sSLSocket)) {
                this.b = this.a.d(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }
}
