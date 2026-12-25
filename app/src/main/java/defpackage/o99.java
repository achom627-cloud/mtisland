package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o99 extends o88 {
    @Override // defpackage.o88
    public final double a(long j, Object obj) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.o88
    public final float c(long j, Object obj) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.o88
    public final void f(Object obj, long j, boolean z) {
        if (t99.e) {
            t99.f(obj, j, z);
        } else {
            t99.g(obj, j, z);
        }
    }

    @Override // defpackage.o88
    public final void g(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.o88
    public final void j(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.o88
    public final boolean l(long j, Object obj) {
        return t99.e ? t99.k(j, obj) : t99.l(j, obj);
    }
}
