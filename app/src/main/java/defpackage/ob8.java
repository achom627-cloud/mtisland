package defpackage;

import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ob8 implements Comparable {
    public static final mb8 X = new mb8();
    public static final long Y = 3153600000000000000L;
    public static final long Z = -3153600000000000000L;
    public static final long a0 = 1000000000;
    public final nb8 U;
    public final long V;
    public volatile boolean W;

    public ob8(nb8 nb8Var, long j, long j2) {
        this.U = nb8Var;
        long jMin = Math.min(Y, Math.max(Z, j2));
        this.V = j + jMin;
        this.W = jMin <= 0;
    }

    public final long a() {
        long jNanoTime = System.nanoTime();
        if (!this.W && this.V - jNanoTime <= 0) {
            this.W = true;
        }
        return this.V - jNanoTime;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(ob8 ob8Var) {
        nb8 nb8Var = ob8Var.U;
        nb8 nb8Var2 = this.U;
        if (nb8Var2 == nb8Var) {
            return Long.compare(this.V, ob8Var.V);
        }
        String string = nb8Var2.toString();
        String string2 = nb8Var.toString();
        StringBuilder sb = new StringBuilder(string2.length() + string.length() + 14 + 58);
        hi0.w(sb, "Tickers (", string, " and ", string2);
        sb.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ob8)) {
            return false;
        }
        ob8 ob8Var = (ob8) obj;
        return this.U == ob8Var.U && this.V == ob8Var.V;
    }

    public final int hashCode() {
        return Objects.hash(this.U, Long.valueOf(this.V));
    }

    public final String toString() {
        long jA = a();
        long jAbs = Math.abs(jA);
        long j = a0;
        long j2 = jAbs / j;
        long jAbs2 = Math.abs(jA) % j;
        StringBuilder sb = new StringBuilder();
        if (jA < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (jAbs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb.append("s from now");
        mb8 mb8Var = X;
        nb8 nb8Var = this.U;
        if (nb8Var != mb8Var) {
            String string = nb8Var.toString();
            StringBuilder sb2 = new StringBuilder(string.length() + 10);
            sb2.append(" (ticker=");
            sb2.append(string);
            sb2.append(')');
            sb.append(sb2.toString());
        }
        return sb.toString();
    }
}
