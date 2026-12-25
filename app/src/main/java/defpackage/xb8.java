package defpackage;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xb8 extends je8 {
    public static final /* synthetic */ int Z = 0;
    public final SocketAddress U;
    public final InetSocketAddress V;
    public final Map W;
    public final String X;
    public final String Y;

    public /* synthetic */ xb8(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, Map map, String str, String str2) {
        c89.n(inetSocketAddress, "proxyAddress");
        c89.n(inetSocketAddress2, "targetAddress");
        c89.l(inetSocketAddress, "The proxy address %s is not resolved", !inetSocketAddress.isUnresolved());
        this.U = inetSocketAddress;
        this.V = inetSocketAddress2;
        this.W = map;
        this.X = str;
        this.Y = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xb8)) {
            return false;
        }
        xb8 xb8Var = (xb8) obj;
        return Objects.equals(this.U, xb8Var.U) && Objects.equals(this.V, xb8Var.V) && Objects.equals(this.W, xb8Var.W) && Objects.equals(this.X, xb8Var.X) && Objects.equals(this.Y, xb8Var.Y);
    }

    public final int hashCode() {
        return Objects.hash(this.U, this.V, this.X, this.Y, this.W);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.i(this.U, "proxyAddr");
        j30VarC.i(this.V, "targetAddr");
        j30VarC.i(this.W, "headers");
        j30VarC.i(this.X, "username");
        j30VarC.k("hasPassword", this.Y != null);
        return j30VarC.toString();
    }
}
