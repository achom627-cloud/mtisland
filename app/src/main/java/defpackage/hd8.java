package defpackage;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hd8 extends jd8 {
    public final id8 e;

    public /* synthetic */ hd8(String str, id8 id8Var) {
        super(id8Var, str, false);
        c89.i(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        c89.n(id8Var, "marshaller");
        this.e = id8Var;
    }

    @Override // defpackage.jd8
    public final byte[] a(Object obj) {
        String strB = this.e.b(obj);
        c89.n(strB, "null marshaller.toAsciiString()");
        return strB.getBytes(StandardCharsets.US_ASCII);
    }
}
