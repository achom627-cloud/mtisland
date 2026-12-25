package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p94 implements o84 {
    public final int a;
    public final List b;
    public final boolean c;
    public final z20 d;
    public final a30 e;
    public final d64 f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final Object k;
    public final Object l;
    public final g84 m;
    public final long n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public boolean v;
    public int w = Integer.MIN_VALUE;
    public int x;
    public int y;
    public final int[] z;

    public p94(int i, List list, boolean z, z20 z20Var, a30 a30Var, d64 d64Var, int i2, int i3, int i4, long j, Object obj, Object obj2, g84 g84Var, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = z20Var;
        this.e = a30Var;
        this.f = d64Var;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = j;
        this.k = obj;
        this.l = obj2;
        this.m = g84Var;
        this.n = j2;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            tl5 tl5Var = (tl5) list.get(i6);
            boolean z2 = this.c;
            i5 += z2 ? tl5Var.V : tl5Var.U;
            iMax = Math.max(iMax, !z2 ? tl5Var.V : tl5Var.U);
        }
        this.p = i5;
        this.u = iMax;
        this.z = new int[this.b.size() * 2];
        if (this.c) {
            this.t = this.i;
            this.r = i5;
            this.q = iMax;
            this.s = 0;
            return;
        }
        this.t = 0;
        this.r = iMax;
        this.q = i5;
        this.s = this.i;
    }

    @Override // defpackage.o84
    public final int a() {
        return this.s;
    }

    @Override // defpackage.o84
    public final long b(int i) {
        if (i == 0 && this.b.size() == 0) {
            int i2 = this.o;
            return this.c ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        }
        int i3 = i * 2;
        int[] iArr = this.z;
        return (((long) iArr[i3 + 1]) & 4294967295L) | (((long) iArr[i3]) << 32);
    }

    @Override // defpackage.o84
    public final int c() {
        return 1;
    }

    @Override // defpackage.o84
    public final int d() {
        return 0;
    }

    @Override // defpackage.o84
    public final int e() {
        return this.r;
    }

    @Override // defpackage.o84
    public final int f() {
        return this.q;
    }

    @Override // defpackage.o84
    public final void g() {
        this.v = true;
    }

    @Override // defpackage.o84
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.o84
    public final Object getKey() {
        return this.k;
    }

    @Override // defpackage.o84
    public final long h() {
        return this.n;
    }

    @Override // defpackage.o84
    public final List i() {
        return this.b;
    }

    @Override // defpackage.o84
    public final void j(int i, int i2, int i3, int i4) {
        o(i, i3, i4);
    }

    @Override // defpackage.o84
    public final int k() {
        return this.t;
    }

    public final int l(long j) {
        return (int) (this.c ? j & 4294967295L : j >> 32);
    }

    public final int m() {
        int i;
        int i2;
        if (this.c) {
            i = this.r;
            i2 = this.t;
        } else {
            i = this.q;
            i2 = this.s;
        }
        int i3 = i + i2;
        if (i3 < 0) {
            return 0;
        }
        return i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(sl5 sl5Var, boolean z) {
        if (this.w == Integer.MIN_VALUE) {
            yv3.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            tl5 tl5Var = (tl5) list.get(i);
            int i2 = this.x;
            boolean z2 = this.c;
            int i3 = i2 - (z2 ? tl5Var.V : tl5Var.U);
            int i4 = this.y;
            long jB = b(i);
            c84 c84VarA = this.m.a(i, this.k);
            tg3 tg3Var = null;
            Object[] objArr = 0;
            if (c84VarA != null) {
                if (z) {
                    c84VarA.n = jB;
                } else {
                    if (!lx3.b(c84VarA.n, 9223372034707292159L)) {
                        jB = c84VarA.n;
                    }
                    long jD = lx3.d(jB, ((lx3) c84VarA.r.getValue()).a);
                    if (((l(jB) <= i3 && l(jD) <= i3) || (l(jB) >= i4 && l(jD) >= i4)) && ((Boolean) c84VarA.h.getValue()).booleanValue()) {
                        t7a.e(c84VarA.a, null, null, new a84(c84VarA, objArr == true ? 1 : 0, 1), 3);
                    }
                    jB = jD;
                }
                tg3Var = c84VarA.o;
            } else {
                list = list;
                size = size;
            }
            long jD2 = lx3.d(jB, this.j);
            if (!z && c84VarA != null) {
                c84VarA.m = jD2;
            }
            if (z2) {
                if (tg3Var != null) {
                    sl5Var.getClass();
                    sl5.a(sl5Var, tl5Var);
                    tl5Var.o0(lx3.d(jD2, tl5Var.Y), 0.0f, tg3Var);
                } else {
                    sl5.t(sl5Var, tl5Var, jD2);
                }
            } else if (tg3Var != null) {
                sl5.r(sl5Var, tl5Var, jD2, tg3Var);
            } else {
                sl5.p(sl5Var, tl5Var, jD2);
            }
            i++;
            list = list;
            size = size;
        }
    }

    public final void o(int i, int i2, int i3) {
        int i4;
        this.o = i;
        boolean z = this.c;
        this.w = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            tl5 tl5Var = (tl5) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.z;
            if (z) {
                z20 z20Var = this.d;
                if (z20Var == null) {
                    throw j33.d("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = z20Var.a(tl5Var.U, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = tl5Var.V;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                a30 a30Var = this.e;
                if (a30Var == null) {
                    throw j33.d("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = a30Var.a(tl5Var.V, i3);
                i4 = tl5Var.U;
            }
            i += i4;
        }
        this.x = -this.g;
        this.y = this.w + this.h;
    }
}
