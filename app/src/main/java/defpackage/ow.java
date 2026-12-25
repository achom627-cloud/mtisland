package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ow {
    public final String a;
    public final Integer b;
    public final sr2 c;
    public final long d;
    public final long e;
    public final Map f;

    public ow(String str, Integer num, sr2 sr2Var, long j, long j2, HashMap map) {
        this.a = str;
        this.b = num;
        this.c = sr2Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final xo c() {
        xo xoVar = new xo();
        String str = this.a;
        if (str == null) {
            b66.d("Null transportName");
            return null;
        }
        xoVar.a = str;
        xoVar.b = this.b;
        sr2 sr2Var = this.c;
        if (sr2Var == null) {
            b66.d("Null encodedPayload");
            return null;
        }
        xoVar.c = sr2Var;
        xoVar.d = Long.valueOf(this.d);
        xoVar.e = Long.valueOf(this.e);
        xoVar.f = new HashMap(this.f);
        return xoVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ow) {
            ow owVar = (ow) obj;
            if (this.a.equals(owVar.a)) {
                Integer num = owVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.c.equals(owVar.c) && this.d == owVar.d && this.e == owVar.e && this.f.equals(owVar.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
