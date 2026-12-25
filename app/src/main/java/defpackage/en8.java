package defpackage;

import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class en8 {
    public final int a;
    public final long b;
    public final long c;
    public final double d;
    public final Long e;
    public final xw8 f;

    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    public en8(int i, long j, long j2, double d, Long l, Set set) {
        xw8 xw8VarQ;
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = l;
        Set set2 = set;
        int i2 = xw8.a0;
        if (!(set2 instanceof xw8) || (set2 instanceof SortedSet)) {
            Object[] array = set2.toArray();
            xw8VarQ = xw8.q(array.length, array);
        } else {
            xw8VarQ = (xw8) set2;
            if (xw8VarQ.m()) {
                Object[] array2 = set2.toArray();
                xw8VarQ = xw8.q(array2.length, array2);
            }
        }
        this.f = xw8VarQ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof en8)) {
            return false;
        }
        en8 en8Var = (en8) obj;
        return this.a == en8Var.a && this.b == en8Var.b && this.c == en8Var.c && Double.compare(this.d, en8Var.d) == 0 && Objects.equals(this.e, en8Var.e) && Objects.equals(this.f, en8Var.f);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Double.valueOf(this.d), this.e, this.f);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.n("maxAttempts", String.valueOf(this.a));
        j30VarC.m(this.b, "initialBackoffNanos");
        j30VarC.m(this.c, "maxBackoffNanos");
        j30VarC.n("backoffMultiplier", String.valueOf(this.d));
        j30VarC.i(this.e, "perAttemptRecvTimeoutNanos");
        j30VarC.i(this.f, "retryableStatusCodes");
        return j30VarC.toString();
    }
}
