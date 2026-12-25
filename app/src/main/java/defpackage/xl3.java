package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xl3 {
    public static final bj3[] a;
    public static final Map b;

    static {
        bj3 bj3Var = new bj3(bj3.i, "");
        ic0 ic0Var = bj3.f;
        bj3 bj3Var2 = new bj3(ic0Var, "GET");
        bj3 bj3Var3 = new bj3(ic0Var, "POST");
        ic0 ic0Var2 = bj3.g;
        bj3 bj3Var4 = new bj3(ic0Var2, "/");
        bj3 bj3Var5 = new bj3(ic0Var2, "/index.html");
        ic0 ic0Var3 = bj3.h;
        bj3 bj3Var6 = new bj3(ic0Var3, "http");
        bj3 bj3Var7 = new bj3(ic0Var3, "https");
        ic0 ic0Var4 = bj3.e;
        bj3[] bj3VarArr = {bj3Var, bj3Var2, bj3Var3, bj3Var4, bj3Var5, bj3Var6, bj3Var7, new bj3(ic0Var4, "200"), new bj3(ic0Var4, "204"), new bj3(ic0Var4, "206"), new bj3(ic0Var4, "304"), new bj3(ic0Var4, "400"), new bj3(ic0Var4, "404"), new bj3(ic0Var4, "500"), new bj3("accept-charset", ""), new bj3("accept-encoding", "gzip, deflate"), new bj3("accept-language", ""), new bj3("accept-ranges", ""), new bj3("accept", ""), new bj3("access-control-allow-origin", ""), new bj3("age", ""), new bj3("allow", ""), new bj3("authorization", ""), new bj3("cache-control", ""), new bj3("content-disposition", ""), new bj3("content-encoding", ""), new bj3("content-language", ""), new bj3("content-length", ""), new bj3("content-location", ""), new bj3("content-range", ""), new bj3("content-type", ""), new bj3("cookie", ""), new bj3("date", ""), new bj3("etag", ""), new bj3("expect", ""), new bj3("expires", ""), new bj3("from", ""), new bj3("host", ""), new bj3("if-match", ""), new bj3("if-modified-since", ""), new bj3("if-none-match", ""), new bj3("if-range", ""), new bj3("if-unmodified-since", ""), new bj3("last-modified", ""), new bj3("link", ""), new bj3("location", ""), new bj3("max-forwards", ""), new bj3("proxy-authenticate", ""), new bj3("proxy-authorization", ""), new bj3("range", ""), new bj3("referer", ""), new bj3("refresh", ""), new bj3("retry-after", ""), new bj3("server", ""), new bj3("set-cookie", ""), new bj3("strict-transport-security", ""), new bj3("transfer-encoding", ""), new bj3("user-agent", ""), new bj3("vary", ""), new bj3("via", ""), new bj3("www-authenticate", "")};
        a = bj3VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61, 1.0f);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(bj3VarArr[i].a)) {
                linkedHashMap.put(bj3VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        b = mapUnmodifiableMap;
    }

    public static void a(ic0 ic0Var) throws IOException {
        ic0Var.getClass();
        int iD = ic0Var.d();
        for (int i = 0; i < iD; i++) {
            byte bI = ic0Var.i(i);
            if (65 <= bI && bI < 91) {
                e83.i("PROTOCOL_ERROR response malformed: mixed case name: ".concat(ic0Var.s()));
                return;
            }
        }
    }
}
