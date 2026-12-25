package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ip3 implements Comparable {
    public static final ip3 W;
    public static final ip3 X;
    public static final ip3 Y;
    public static final ip3 Z;
    public static final ip3 a0;
    public final int U;
    public final String V;

    static {
        ip3 ip3Var = new ip3("Continue", 100);
        ip3 ip3Var2 = new ip3("Switching Protocols", 101);
        ip3 ip3Var3 = new ip3("Processing", 102);
        ip3 ip3Var4 = new ip3("OK", 200);
        ip3 ip3Var5 = new ip3("Created", 201);
        ip3 ip3Var6 = new ip3("Accepted", 202);
        ip3 ip3Var7 = new ip3("Non-Authoritative Information", 203);
        ip3 ip3Var8 = new ip3("No Content", 204);
        ip3 ip3Var9 = new ip3("Reset Content", 205);
        ip3 ip3Var10 = new ip3("Partial Content", 206);
        ip3 ip3Var11 = new ip3("Multi-Status", 207);
        ip3 ip3Var12 = new ip3("Multiple Choices", 300);
        ip3 ip3Var13 = new ip3("Moved Permanently", 301);
        W = ip3Var13;
        ip3 ip3Var14 = new ip3("Found", 302);
        X = ip3Var14;
        ip3 ip3Var15 = new ip3("See Other", 303);
        Y = ip3Var15;
        ip3 ip3Var16 = new ip3("Not Modified", 304);
        ip3 ip3Var17 = new ip3("Use Proxy", 305);
        ip3 ip3Var18 = new ip3("Switch Proxy", 306);
        ip3 ip3Var19 = new ip3("Temporary Redirect", 307);
        Z = ip3Var19;
        ip3 ip3Var20 = new ip3("Permanent Redirect", 308);
        a0 = ip3Var20;
        List listL = qz8.l(ip3Var, ip3Var2, ip3Var3, ip3Var4, ip3Var5, ip3Var6, ip3Var7, ip3Var8, ip3Var9, ip3Var10, ip3Var11, ip3Var12, ip3Var13, ip3Var14, ip3Var15, ip3Var16, ip3Var17, ip3Var18, ip3Var19, ip3Var20, new ip3("Bad Request", 400), new ip3("Unauthorized", 401), new ip3("Payment Required", 402), new ip3("Forbidden", 403), new ip3("Not Found", 404), new ip3("Method Not Allowed", 405), new ip3("Not Acceptable", 406), new ip3("Proxy Authentication Required", 407), new ip3("Request Timeout", 408), new ip3("Conflict", 409), new ip3("Gone", 410), new ip3("Length Required", 411), new ip3("Precondition Failed", 412), new ip3("Precondition Required", 428), new ip3("Payload Too Large", 413), new ip3("Request-URI Too Long", 414), new ip3("Unsupported Media Type", 415), new ip3("Requested Range Not Satisfiable", 416), new ip3("Expectation Failed", 417), new ip3("Unprocessable Entity", 422), new ip3("Locked", 423), new ip3("Failed Dependency", 424), new ip3("Too Early", 425), new ip3("Upgrade Required", 426), new ip3("Too Many Requests", 429), new ip3("Request Header Fields Too Large", 431), new ip3("Internal Server Error", 500), new ip3("Not Implemented", 501), new ip3("Bad Gateway", 502), new ip3("Service Unavailable", 503), new ip3("Gateway Timeout", 504), new ip3("HTTP Version Not Supported", 505), new ip3("Variant Also Negotiates", 506), new ip3("Insufficient Storage", 507));
        int iD = xl4.d(ye1.r(listL, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        for (Object obj : listL) {
            linkedHashMap.put(Integer.valueOf(((ip3) obj).U), obj);
        }
    }

    public ip3(String str, int i) {
        str.getClass();
        this.U = i;
        this.V = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ip3 ip3Var = (ip3) obj;
        ip3Var.getClass();
        return this.U - ip3Var.U;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ip3) && ((ip3) obj).U == this.U;
    }

    public final int hashCode() {
        return Integer.hashCode(this.U);
    }

    public final String toString() {
        return this.U + ' ' + this.V;
    }
}
