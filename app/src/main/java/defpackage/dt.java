package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dt {
    public final long a;
    public final long b;

    public dt(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean a(int i) {
        if ((i >>> 7) != 0) {
            return false;
        }
        return (((i < 64 ? this.a : this.b) >>> i) & 1) == 1;
    }

    public dt b(dt dtVar) {
        return new dt(this.a | dtVar.a, dtVar.b | this.b);
    }

    public dt(int i, long j, long j2) {
        this.a = j;
        this.b = j2;
    }
}
