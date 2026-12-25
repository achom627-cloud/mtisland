package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gh7 {
    public final long a;
    public final long b;
    public final boolean c;

    public gh7(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final gh7 a(gh7 gh7Var) {
        return new gh7(p95.h(this.a, gh7Var.a), Math.max(this.b, gh7Var.b), this.c || gh7Var.c);
    }
}
