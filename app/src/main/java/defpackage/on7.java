package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class on7 extends sn7 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ on7(Unsafe unsafe, int i) {
        super(unsafe);
        this.b = i;
    }

    @Override // defpackage.sn7
    public final boolean c(long j, Object obj) {
        switch (this.b) {
            case 0:
                return un7.g ? un7.b(j, obj) : un7.c(j, obj);
            default:
                return un7.g ? un7.b(j, obj) : un7.c(j, obj);
        }
    }

    @Override // defpackage.sn7
    public final double d(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Double.longBitsToDouble(g(j, obj));
    }

    @Override // defpackage.sn7
    public final float e(long j, Object obj) {
        switch (this.b) {
            case 0:
                break;
        }
        return Float.intBitsToFloat(f(j, obj));
    }

    @Override // defpackage.sn7
    public final void j(Object obj, long j, boolean z) {
        switch (this.b) {
            case 0:
                if (!un7.g) {
                    un7.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    un7.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
            default:
                if (!un7.g) {
                    un7.l(obj, j, z ? (byte) 1 : (byte) 0);
                } else {
                    un7.k(obj, j, z ? (byte) 1 : (byte) 0);
                }
                break;
        }
    }

    @Override // defpackage.sn7
    public final void k(Object obj, long j, byte b) {
        switch (this.b) {
            case 0:
                if (!un7.g) {
                    un7.l(obj, j, b);
                } else {
                    un7.k(obj, j, b);
                }
                break;
            default:
                if (!un7.g) {
                    un7.l(obj, j, b);
                } else {
                    un7.k(obj, j, b);
                }
                break;
        }
    }

    @Override // defpackage.sn7
    public final void l(Object obj, long j, double d) {
        switch (this.b) {
            case 0:
                o(obj, j, Double.doubleToLongBits(d));
                break;
            default:
                o(obj, j, Double.doubleToLongBits(d));
                break;
        }
    }

    @Override // defpackage.sn7
    public final void m(Object obj, long j, float f) {
        switch (this.b) {
            case 0:
                n(Float.floatToIntBits(f), j, obj);
                break;
            default:
                n(Float.floatToIntBits(f), j, obj);
                break;
        }
    }

    @Override // defpackage.sn7
    public final boolean r() {
        switch (this.b) {
        }
        return false;
    }
}
