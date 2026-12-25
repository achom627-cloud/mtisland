package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mf1 extends zg5 {
    public final long Z;
    public o40 b0;
    public float a0 = 1.0f;
    public final long c0 = 9205357640488583168L;

    public mf1(long j) {
        this.Z = j;
    }

    @Override // defpackage.zg5
    public final boolean d(float f) {
        this.a0 = f;
        return true;
    }

    @Override // defpackage.zg5
    public final boolean e(o40 o40Var) {
        this.b0 = o40Var;
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mf1) {
            return ef1.d(this.Z, ((mf1) obj).Z);
        }
        return false;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.Z);
    }

    @Override // defpackage.zg5
    public final long i() {
        return this.c0;
    }

    @Override // defpackage.zg5
    public final void j(lj2 lj2Var) {
        lj2.x0(lj2Var, this.Z, 0L, 0L, this.a0, this.b0, 0, 86);
    }

    public final String toString() {
        return kq5.o("ColorPainter(color=", ef1.j(this.Z), ")");
    }
}
