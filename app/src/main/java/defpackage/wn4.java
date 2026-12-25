package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wn4 {
    public final int a;
    public final List b;
    public final long c;
    public final Object d;
    public final z20 e;
    public final a30 f;
    public final d64 g;
    public final boolean h;
    public final int i;
    public final int[] j;
    public int k;
    public int l;

    public wn4(int i, int i2, List list, long j, Object obj, vd5 vd5Var, z20 z20Var, a30 a30Var, d64 d64Var) {
        this.a = i;
        this.b = list;
        this.c = j;
        this.d = obj;
        this.e = z20Var;
        this.f = a30Var;
        this.g = d64Var;
        this.h = vd5Var == vd5.U;
        int size = list.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            tl5 tl5Var = (tl5) list.get(i3);
            iMax = Math.max(iMax, !this.h ? tl5Var.V : tl5Var.U);
        }
        this.i = iMax;
        this.j = new int[this.b.size() * 2];
        this.l = Integer.MIN_VALUE;
    }

    public final void a(int i) {
        this.k += i;
        int[] iArr = this.j;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            boolean z = this.h;
            if ((z && i2 % 2 == 1) || (!z && i2 % 2 == 0)) {
                iArr[i2] = iArr[i2] + i;
            }
        }
    }

    public final void b(int i, int i2, int i3) {
        int i4;
        this.k = i;
        boolean z = this.h;
        this.l = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            tl5 tl5Var = (tl5) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.j;
            if (z) {
                z20 z20Var = this.e;
                if (z20Var == null) {
                    throw j33.d("null horizontalAlignment");
                }
                iArr[i6] = z20Var.a(tl5Var.U, i2, this.g);
                iArr[i6 + 1] = i;
                i4 = tl5Var.V;
            } else {
                iArr[i6] = i;
                iArr[i6 + 1] = this.f.a(tl5Var.V, i3);
                i4 = tl5Var.U;
            }
            i += i4;
        }
    }
}
