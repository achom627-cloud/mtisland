package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lg5 implements un4 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final vd5 e;
    public final int f;
    public final int g;
    public final int h;
    public final wn4 i;
    public final wn4 j;
    public final float k;
    public final int l;
    public final boolean m;
    public final g68 n;
    public final un4 o;
    public final boolean p;
    public final List q;
    public final List r;
    public final gr1 s;
    public final dc2 t;
    public final long u;

    public lg5(List list, int i, int i2, int i3, vd5 vd5Var, int i4, int i5, int i6, wn4 wn4Var, wn4 wn4Var2, float f, int i7, boolean z, g68 g68Var, un4 un4Var, boolean z2, List list2, List list3, gr1 gr1Var, dc2 dc2Var, long j) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = vd5Var;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = wn4Var;
        this.j = wn4Var2;
        this.k = f;
        this.l = i7;
        this.m = z;
        this.n = g68Var;
        this.o = un4Var;
        this.p = z2;
        this.q = list2;
        this.r = list3;
        this.s = gr1Var;
        this.t = dc2Var;
        this.u = j;
    }

    @Override // defpackage.un4
    public final Map a() {
        return this.o.a();
    }

    @Override // defpackage.un4
    public final int b() {
        return this.o.b();
    }

    @Override // defpackage.un4
    public final int c() {
        return this.o.c();
    }

    @Override // defpackage.un4
    public final void d() {
        this.o.d();
    }

    @Override // defpackage.un4
    public final n93 e() {
        return this.o.e();
    }

    @Override // defpackage.un4
    public final z83 f() {
        return this.o.f();
    }

    @Override // defpackage.un4
    public final z83 g() {
        return this.o.g();
    }

    public final lg5 h(int i) {
        int i2;
        int i3 = this.b + this.c;
        if (this.p) {
            return null;
        }
        List list = this.a;
        if (list.isEmpty() || this.i == null || (i2 = this.l - i) < 0 || i2 >= i3) {
            return null;
        }
        float f = this.k - (i3 != 0 ? i / i3 : 0.0f);
        if (this.j == null || f >= 0.5f || f <= -0.5f) {
            return null;
        }
        wn4 wn4Var = (wn4) df1.F(list);
        wn4 wn4Var2 = (wn4) df1.P(list);
        int i4 = this.g;
        int i5 = this.f;
        if (i < 0) {
            if (Math.min((wn4Var.k + i3) - i5, (wn4Var2.k + i3) - i4) <= (-i)) {
                return null;
            }
        } else if (Math.min(i5 - wn4Var.k, i4 - wn4Var2.k) <= i) {
            return null;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((wn4) list.get(i6)).a(i);
        }
        List list2 = this.q;
        int size2 = list2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            ((wn4) list2.get(i7)).a(i);
        }
        List list3 = this.r;
        int size3 = list3.size();
        for (int i8 = 0; i8 < size3; i8++) {
            ((wn4) list3.get(i8)).a(i);
        }
        return new lg5(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, f, i2, this.m || i > 0, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }

    public final long i() {
        un4 un4Var = this.o;
        return (((long) un4Var.c()) << 32) | (((long) un4Var.b()) & 4294967295L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ lg5(int i, int i2, int i3, vd5 vd5Var, int i4, int i5, int i6, g68 g68Var, un4 un4Var, gr1 gr1Var, dc2 dc2Var, long j) {
        kr2 kr2Var = kr2.U;
        this(kr2Var, i, i2, i3, vd5Var, i4, i5, i6, null, null, 0.0f, 0, false, g68Var, un4Var, false, kr2Var, kr2Var, gr1Var, dc2Var, j);
    }
}
