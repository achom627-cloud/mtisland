package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b75 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final p11 h;
    public final int i;

    public b75(long j, long j2, long j3, long j4, long j5, long j6, long j7, p11 p11Var, int i) {
        p11Var.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = p11Var;
        this.i = i;
    }

    public final o11 a(int i) {
        int i2 = i % 2;
        p11 p11Var = this.h;
        return i2 == 0 ? p11Var.a(this.b, this.a) : p11Var.a(this.d, this.c);
    }
}
