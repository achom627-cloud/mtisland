package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wn8 {
    public static final dd8 b;
    public static final dd8 c;
    public static final dd8 d;
    public static final dd8 e;
    public final sd8 a;

    static {
        dd8 dd8Var;
        rd8 rd8VarA = rd8.a();
        b = rd8VarA.b("grpc.subchannel.disconnections", l89.e("grpc.target"), l89.e("grpc.lb.backend_service", "grpc.lb.locality", "grpc.disconnect_error"));
        c = rd8VarA.b("grpc.subchannel.connection_attempts_succeeded", l89.e("grpc.target"), l89.e("grpc.lb.backend_service", "grpc.lb.locality"));
        d = rd8VarA.b("grpc.subchannel.connection_attempts_failed", l89.e("grpc.target"), l89.e("grpc.lb.backend_service", "grpc.lb.locality"));
        ArrayList arrayListE = l89.e("grpc.target");
        ArrayList arrayListE2 = l89.e("grpc.security_level", "grpc.lb.backend_service", "grpc.lb.locality");
        c89.e("missing metric name", !a89.f("grpc.subchannel.open_connections"));
        synchronized (rd8VarA.a) {
            HashSet hashSet = rd8VarA.b;
            if (hashSet.contains("grpc.subchannel.open_connections")) {
                StringBuilder sb = new StringBuilder(64);
                sb.append("Metric with name grpc.subchannel.open_connections already exists");
                throw new IllegalStateException(sb.toString());
            }
            int i = rd8VarA.d;
            int i2 = i + 1;
            dd8[] dd8VarArr = rd8VarA.c;
            if (i2 == dd8VarArr.length) {
                rd8VarA.c = (dd8[]) Arrays.copyOf(dd8VarArr, dd8VarArr.length + 5);
            }
            dd8Var = new dd8(i, "grpc.subchannel.open_connections", arrayListE, arrayListE2);
            rd8VarA.c[i] = dd8Var;
            hashSet.add("grpc.subchannel.open_connections");
            rd8VarA.d++;
        }
        e = dd8Var;
    }

    public wn8(sd8 sd8Var) {
        this.a = sd8Var;
    }
}
