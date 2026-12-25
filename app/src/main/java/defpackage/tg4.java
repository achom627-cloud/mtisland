package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tg4 implements Iterable, h34 {
    public final long U;
    public final long V;

    public tg4(long j) {
        if (1 < j) {
            long j2 = j % 1;
            long j3 = (j2 < 0 ? j2 + 1 : j2) % 1;
            j -= j3 < 0 ? j3 + 1 : j3;
        }
        this.U = j;
        this.V = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tg4)) {
            return false;
        }
        long j = this.U;
        return (1 > j && 1 > ((tg4) obj).U) || j == ((tg4) obj).U;
    }

    public final int hashCode() {
        long j = this.U;
        if (1 > j) {
            return -1;
        }
        return Long.hashCode(j) + (Long.hashCode(1L) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new sg4(this.U, this.V);
    }

    public final String toString() {
        return "1.." + this.U;
    }
}
