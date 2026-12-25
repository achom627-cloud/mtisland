package defpackage;

import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ej8 {
    public final int a;
    public final long b;
    public final xw8 c;

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    public ej8(int i, long j, Set set) {
        xw8 xw8VarQ;
        this.a = i;
        this.b = j;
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
        this.c = xw8VarQ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ej8.class != obj.getClass()) {
            return false;
        }
        ej8 ej8Var = (ej8) obj;
        return this.a == ej8Var.a && this.b == ej8Var.b && Objects.equals(this.c, ej8Var.c);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Long.valueOf(this.b), this.c);
    }

    public final String toString() {
        j30 j30VarC = wd5.c(this);
        j30VarC.n("maxAttempts", String.valueOf(this.a));
        j30VarC.m(this.b, "hedgingDelayNanos");
        j30VarC.i(this.c, "nonFatalStatusCodes");
        return j30VarC.toString();
    }
}
