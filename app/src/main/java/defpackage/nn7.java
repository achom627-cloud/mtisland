package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nn7 extends rn7 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nn7(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.rn7
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                if (tn7.g) {
                    if (tn7.h(j, obj) == 0) {
                        return false;
                    }
                } else if (tn7.i(j, obj) == 0) {
                    return false;
                }
                return true;
            default:
                if (tn7.g) {
                    if (tn7.h(j, obj) == 0) {
                        return false;
                    }
                } else if (tn7.i(j, obj) == 0) {
                    return false;
                }
                return true;
        }
    }

    @Override // defpackage.rn7
    public final byte d(long j, Object obj) {
        switch (this.b) {
            case 0:
                return tn7.g ? tn7.h(j, obj) : tn7.i(j, obj);
            default:
                return tn7.g ? tn7.h(j, obj) : tn7.i(j, obj);
        }
    }

    @Override // defpackage.rn7
    public final double e(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(h(j, obj));
    }

    @Override // defpackage.rn7
    public final float f(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(g(j, obj));
    }

    @Override // defpackage.rn7
    public final void k(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!tn7.g) {
                    tn7.m(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    tn7.l(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!tn7.g) {
                    tn7.m(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    tn7.l(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.rn7
    public final void l(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!tn7.g) {
                    tn7.m(obj, j, b);
                } else {
                    tn7.l(obj, j, b);
                }
                break;
            default:
                if (!tn7.g) {
                    tn7.m(obj, j, b);
                } else {
                    tn7.l(obj, j, b);
                }
                break;
        }
    }

    @Override // defpackage.rn7
    public final void m(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                p(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                p(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.rn7
    public final void n(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                o(Float.floatToIntBits(f), j, obj);
                break;
            default:
                o(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // defpackage.rn7
    public final boolean s() {
        switch (this.b) {
        }
        return false;
    }
}
