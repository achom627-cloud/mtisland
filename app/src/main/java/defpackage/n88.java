package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n88 extends o88 {
    @Override // defpackage.o88
    public final boolean b(long j, Object obj) {
        return p88.e ? p88.j(j, obj) : p88.k(j, obj);
    }

    @Override // defpackage.o88
    public final void d(Object obj, long j, boolean z) {
        if (p88.e) {
            p88.l(obj, j, z);
        } else {
            p88.m(obj, j, z);
        }
    }

    @Override // defpackage.o88
    public final float e(long j, Object obj) {
        return Float.intBitsToFloat(this.a.getInt(obj, j));
    }

    @Override // defpackage.o88
    public final void h(Object obj, long j, float f) {
        this.a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.o88
    public final double i(long j, Object obj) {
        return Double.longBitsToDouble(this.a.getLong(obj, j));
    }

    @Override // defpackage.o88
    public final void k(Object obj, long j, double d) {
        this.a.putLong(obj, j, Double.doubleToLongBits(d));
    }
}
