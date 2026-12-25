package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qs {
    public int a;
    public long b;
    public Object c;
    public int d;

    public qs(m33 m33Var, long j, int i, int i2) {
        this.c = m33Var;
        this.b = j;
        this.a = i;
        this.d = i2;
    }

    public d0a a(h33 h33Var, boolean z, int i, int i2, int i3, int i4) {
        if (!h33Var.V) {
            return null;
        }
        ((m33) this.c).getClass();
        return null;
    }

    public h33 b(boolean z, int i, long j, hx3 hx3Var, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = this.a;
        int i6 = this.d;
        long j2 = this.b;
        m33 m33Var = (m33) this.c;
        int i7 = i3 + i4;
        if (hx3Var == null) {
            return new h33(true, true);
        }
        long j3 = hx3Var.a;
        m33Var.getClass();
        if (i2 >= Integer.MAX_VALUE || ((int) (j & 4294967295L)) - ((int) (j3 & 4294967295L)) < 0) {
            return new h33(true, true);
        }
        if (i != 0 && (i >= Integer.MAX_VALUE || ((int) (j >> 32)) - ((int) (j3 >> 32)) < 0)) {
            return z2 ? new h33(true, true) : new h33(true, b(z, 0, hx3.a(in1.h(j2), (((int) (j & 4294967295L)) - i6) - i4), new hx3(hx3.a(((int) (j3 >> 32)) - i5, (int) (j3 & 4294967295L))), i2 + 1, i7, 0, true, false).V);
        }
        Math.max(i4, (int) (j3 & 4294967295L));
        return new h33(false, false);
    }
}
