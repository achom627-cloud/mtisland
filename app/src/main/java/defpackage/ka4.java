package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ka4 {
    public final va4 a;
    public final kx4 b;
    public final fa4 c;
    public final ds1 d;
    public final long e;
    public final boolean f;
    public final n84 g;
    public final int h;
    public final long i;
    public final int j;
    public final int k;
    public final int l;
    public final gr1 m;
    public final boolean n;
    public final List o;
    public final rg3 p;
    public final ja4 q;
    public final cf r;
    public final int s;

    public ka4(va4 va4Var, kx4 kx4Var, fa4 fa4Var, ds1 ds1Var, long j, boolean z, n84 n84Var, int i, long j2, int i2, int i3, int i4, gr1 gr1Var, boolean z2, List list, rg3 rg3Var) {
        this.a = va4Var;
        this.b = kx4Var;
        this.c = fa4Var;
        this.d = ds1Var;
        this.e = j;
        this.f = z;
        this.g = n84Var;
        this.h = i;
        this.i = j2;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = gr1Var;
        this.n = z2;
        this.o = list;
        this.p = rg3Var;
        this.q = new ja4(this, z, fa4Var, n84Var, ds1Var);
        this.r = va4Var.e;
        this.s = ((int[]) ds1Var.W).length;
    }

    public final long a(fa4 fa4Var, int i, int i2) {
        boolean zP = fa4Var.b.b.P(i);
        int i3 = zP ? this.s : 1;
        if (zP) {
            i2 = 0;
        }
        return (((long) i2) << 32) | (((long) (i3 + i2)) & 4294967295L);
    }
}
