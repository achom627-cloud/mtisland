package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd8 {
    public static final BitSet d;
    public final String a;
    public final byte[] b;
    public final Object c;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c = '0'; c <= '9'; c = (char) (c + 1)) {
            bitSet.set(c);
        }
        for (char c2 = 'a'; c2 <= 'z'; c2 = (char) (c2 + 1)) {
            bitSet.set(c2);
        }
        d = bitSet;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0056 A[SYNTHETIC] */
    public /* synthetic */ jd8(Object obj, String str, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        c89.n(lowerCase, "name");
        c89.e("token must have at least 1 tchar", !lowerCase.isEmpty());
        if (lowerCase.equals("connection")) {
            Logger logger = od8.c;
            od8.c.logp(Level.WARNING, "io.grpc.Metadata$Key", "validateName", "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        int i = 0;
        while (i < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i);
            if (z && cCharAt == ':') {
                if (i == 0) {
                    i = 0;
                } else {
                    cCharAt = ':';
                    if (d.get(cCharAt)) {
                        ev2.o(d89.j("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                        throw null;
                    }
                }
            } else if (d.get(cCharAt)) {
                ev2.o(d89.j("Invalid character '%s' in key name '%s'", Character.valueOf(cCharAt), lowerCase));
                throw null;
            }
            i++;
        }
        this.a = lowerCase;
        this.b = lowerCase.getBytes(StandardCharsets.US_ASCII);
        this.c = obj;
    }

    public static hd8 b(String str, id8 id8Var) {
        return new hd8(str, id8Var);
    }

    public abstract byte[] a(Object obj);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jd8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        String str = this.a;
        return kq5.r(new StringBuilder(String.valueOf(str).length() + 12), "Key{name='", str, "'}");
    }
}
