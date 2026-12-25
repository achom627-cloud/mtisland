package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oa4 implements un4 {
    public final int[] a;
    public final int[] b;
    public final float c;
    public final un4 d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final ds1 i;
    public final i36 j;
    public final dc2 k;
    public final int l;
    public final List m;
    public final long n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final gr1 t;
    public final boolean u;
    public final vd5 v;

    public oa4(int[] iArr, int[] iArr2, float f, un4 un4Var, float f2, boolean z, boolean z2, boolean z3, ds1 ds1Var, i36 i36Var, dc2 dc2Var, int i, List list, long j, int i2, int i3, int i4, int i5, int i6, gr1 gr1Var, boolean z4) {
        this.a = iArr;
        this.b = iArr2;
        this.c = f;
        this.d = un4Var;
        this.e = f2;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = ds1Var;
        this.j = i36Var;
        this.k = dc2Var;
        this.l = i;
        this.m = list;
        this.n = j;
        this.o = i2;
        this.p = i3;
        this.q = i4;
        this.r = i5;
        this.s = i6;
        this.t = gr1Var;
        this.u = z4;
        this.v = z2 ? vd5.U : vd5.V;
    }

    @Override // defpackage.un4
    public final Map a() {
        return this.d.a();
    }

    @Override // defpackage.un4
    public final int b() {
        return this.d.b();
    }

    @Override // defpackage.un4
    public final int c() {
        return this.d.c();
    }

    @Override // defpackage.un4
    public final void d() {
        this.d.d();
    }

    @Override // defpackage.un4
    public final n93 e() {
        return this.d.e();
    }

    @Override // defpackage.un4
    public final z83 f() {
        return this.d.f();
    }

    @Override // defpackage.un4
    public final z83 g() {
        return this.d.g();
    }

    public final oa4 h(int i, boolean z) {
        char c;
        long j;
        long j2;
        int i2;
        if (this.h) {
            return null;
        }
        List list = this.m;
        if (list.isEmpty()) {
            return null;
        }
        int[] iArr = this.a;
        if (iArr.length == 0) {
            return null;
        }
        int[] iArr2 = this.b;
        if (iArr2.length == 0) {
            return null;
        }
        int i3 = this.r;
        int i4 = this.p;
        int i5 = i4 - i3;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            qa4 qa4Var = (qa4) list.get(i6);
            if (qa4Var.u) {
                return null;
            }
            if ((qa4Var.m() <= 0) != (qa4Var.m() + i <= 0)) {
                return null;
            }
            int iM = qa4Var.m();
            int i7 = this.o;
            if (iM <= i7) {
                if (i < 0) {
                    if ((qa4Var.n() + qa4Var.m()) - i7 <= (-i)) {
                        return null;
                    }
                } else if (i7 - qa4Var.m() <= i) {
                    return null;
                }
            }
            if (qa4Var.n() + qa4Var.m() >= i5) {
                if (i < 0) {
                    if ((qa4Var.n() + qa4Var.m()) - i4 <= (-i)) {
                        return null;
                    }
                } else if (i4 - qa4Var.m() <= i) {
                    return null;
                }
            }
        }
        int size2 = list.size();
        for (int i8 = 0; i8 < size2; i8++) {
            qa4 qa4Var2 = (qa4) list.get(i8);
            boolean z2 = qa4Var2.d;
            if (!qa4Var2.u) {
                long j3 = qa4Var2.w;
                char c2 = ' ';
                long j4 = 4294967295L;
                qa4Var2.w = (((long) (z2 ? (int) (j3 >> 32) : ((int) (j3 >> 32)) + i)) << 32) | (((long) (z2 ? ((int) (j3 & 4294967295L)) + i : (int) (j3 & 4294967295L))) & 4294967295L);
                if (z) {
                    int size3 = qa4Var2.c.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        c84 c84VarA = qa4Var2.j.a(i9, qa4Var2.b);
                        if (c84VarA != null) {
                            char c3 = c2;
                            long j5 = c84VarA.l;
                            if (z2) {
                                c = c3;
                                j2 = j5;
                                i2 = (int) (j2 >> c);
                            } else {
                                c = c3;
                                j2 = j5;
                                i2 = ((int) (j2 >> c)) + i;
                            }
                            int i10 = z2 ? ((int) (j2 & j4)) + i : (int) (j2 & j4);
                            j = j4;
                            c84VarA.l = (((long) i10) & j) | (((long) i2) << c);
                        } else {
                            c = c2;
                            j = j4;
                        }
                        i9++;
                        c2 = c;
                        j4 = j;
                    }
                }
            }
        }
        int length = iArr2.length;
        int[] iArr3 = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr3[i11] = iArr2[i11] - i;
        }
        return new oa4(iArr, iArr3, i, this.d, this.e, this.f || i > 0, this.g, this.h, this.i, this.j, this.k, this.l, list, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u);
    }
}
