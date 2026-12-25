package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o94 implements un4 {
    public final p94 a;
    public final int b;
    public final boolean c;
    public final float d;
    public final un4 e;
    public final float f;
    public final boolean g;
    public final gr1 h;
    public final dc2 i;
    public final long j;
    public final int k;
    public final List l;
    public final int m;
    public final int n;
    public final int o;
    public final vd5 p;
    public final int q;
    public final int r;

    public o94(p94 p94Var, int i, boolean z, float f, un4 un4Var, float f2, boolean z2, gr1 gr1Var, dc2 dc2Var, long j, int i2, List list, int i3, int i4, int i5, vd5 vd5Var, int i6, int i7) {
        this.a = p94Var;
        this.b = i;
        this.c = z;
        this.d = f;
        this.e = un4Var;
        this.f = f2;
        this.g = z2;
        this.h = gr1Var;
        this.i = dc2Var;
        this.j = j;
        this.k = i2;
        this.l = list;
        this.m = i3;
        this.n = i4;
        this.o = i5;
        this.p = vd5Var;
        this.q = i6;
        this.r = i7;
    }

    @Override // defpackage.un4
    public final Map a() {
        return this.e.a();
    }

    @Override // defpackage.un4
    public final int b() {
        return this.e.b();
    }

    @Override // defpackage.un4
    public final int c() {
        return this.e.c();
    }

    @Override // defpackage.un4
    public final void d() {
        this.e.d();
    }

    @Override // defpackage.un4
    public final n93 e() {
        return this.e.e();
    }

    @Override // defpackage.un4
    public final z83 f() {
        return this.e.f();
    }

    @Override // defpackage.un4
    public final z83 g() {
        return this.e.g();
    }

    public final o94 h(int i, boolean z) {
        p94 p94Var;
        int i2;
        int i3;
        if (this.g) {
            return null;
        }
        List list = this.l;
        if (list.isEmpty() || (p94Var = this.a) == null) {
            return null;
        }
        int iM = p94Var.m();
        int i4 = this.b - i;
        if (i4 < 0 || i4 >= iM) {
            return null;
        }
        p94 p94Var2 = (p94) df1.F(list);
        p94 p94Var3 = (p94) df1.P(list);
        if (p94Var2.v || p94Var3.v) {
            return null;
        }
        int i5 = p94Var2.o;
        int i6 = this.n;
        int i7 = this.m;
        if (i < 0) {
            if (Math.min((p94Var2.m() + i5) - i7, (p94Var3.m() + p94Var3.o) - i6) <= (-i)) {
                return null;
            }
        } else if (Math.min(i7 - i5, i6 - p94Var3.o) <= i) {
            return null;
        }
        int size = list.size();
        int i8 = 0;
        while (i8 < size) {
            p94 p94Var4 = (p94) list.get(i8);
            boolean z2 = p94Var4.c;
            int[] iArr = p94Var4.z;
            if (!p94Var4.v) {
                p94Var4.o += i;
                int length = iArr.length;
                for (int i9 = 0; i9 < length; i9++) {
                    int i10 = i9 & 1;
                    if ((z2 && i10 != 0) || (!z2 && i10 == 0)) {
                        iArr[i9] = iArr[i9] + i;
                    }
                }
                if (z) {
                    int size2 = p94Var4.b.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        c84 c84VarA = p94Var4.m.a(i11, p94Var4.k);
                        if (c84VarA != null) {
                            long j = c84VarA.l;
                            if (z2) {
                                i2 = (int) (j >> 32);
                                i3 = ((int) (j & 4294967295L)) + i;
                            } else {
                                i2 = ((int) (j >> 32)) + i;
                                i3 = (int) (j & 4294967295L);
                            }
                            c84VarA.l = (((long) i3) & 4294967295L) | (((long) i2) << 32);
                        } else {
                            i4 = i4;
                        }
                        i11++;
                        i4 = i4;
                    }
                }
            }
            i8++;
            i4 = i4;
        }
        return new o94(this.a, i4, this.c || i > 0, i, this.e, this.f, this.g, this.h, this.i, this.j, this.k, list, this.m, this.n, this.o, this.p, this.q, this.r);
    }

    public final long i() {
        un4 un4Var = this.e;
        return (((long) un4Var.c()) << 32) | (((long) un4Var.b()) & 4294967295L);
    }
}
