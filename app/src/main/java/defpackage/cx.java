package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cx {
    public final sc1 a;
    public final HashMap b;

    public cx(sc1 sc1Var, HashMap map) {
        this.a = sc1Var;
        this.b = map;
    }

    public final long a(mu5 mu5Var, long j, int i) {
        long jB = j - this.a.b();
        dx dxVar = (dx) this.b.get(mu5Var);
        long j2 = dxVar.a;
        int i2 = i - 1;
        return Math.min(Math.max((long) (Math.pow(3.0d, i2) * j2 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j2 > 1 ? j2 : 2L) * ((long) i2)))), jB), dxVar.b);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cx)) {
            return false;
        }
        cx cxVar = (cx) obj;
        return this.a.equals(cxVar.a) && this.b.equals(cxVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "SchedulerConfig{clock=" + this.a + ", values=" + this.b + "}";
    }
}
