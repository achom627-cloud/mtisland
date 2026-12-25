package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class se7 {
    public final lx4 a;
    public re7 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public float[] g;

    public se7() {
        lx4 lx4Var = kx3.a;
        this.a = new lx4();
        this.c = -1L;
        this.d = 0L;
        this.e = 0L;
    }

    public final void a(re7 re7Var, long j, long j2, float[] fArr, long j3) {
        long j4 = re7Var.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            re7Var.g = j3;
            re7Var.a(re7Var.e, re7Var.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (lx3.b(j2, this.d)) {
            z = false;
        } else {
            this.d = j2;
            z = true;
        }
        if (!lx3.b(j, this.e)) {
            this.e = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.f) {
            return z;
        }
        this.f = j3;
        return true;
    }
}
