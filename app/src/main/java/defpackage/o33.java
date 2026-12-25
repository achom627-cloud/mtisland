package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o33 implements c96 {
    public final ks a;
    public final ms b;
    public final float c;
    public final gs1 d;
    public final float e;
    public final m33 f;

    public o33(ks ksVar, ms msVar, float f, gs1 gs1Var, float f2, m33 m33Var) {
        this.a = ksVar;
        this.b = msVar;
        this.c = f;
        this.d = gs1Var;
        this.e = f2;
        this.f = m33Var;
    }

    public static int a(List list, int i, int i2, int i3, m33 m33Var) {
        long jA = hx3.a(0, 0);
        if (!list.isEmpty()) {
            int i4 = Integer.MAX_VALUE;
            qs qsVar = new qs(m33Var, jn1.a(0, i, 0, Integer.MAX_VALUE), i2, i3);
            nn4 nn4Var = (nn4) df1.I(0, list);
            int iE0 = nn4Var != null ? nn4Var.e0(i) : 0;
            int iX = nn4Var != null ? nn4Var.X(iE0) : 0;
            boolean z = true;
            if (list.size() <= 1) {
                z = false;
            }
            int i5 = 0;
            if (qsVar.b(z, 0, hx3.a(i, Integer.MAX_VALUE), nn4Var == null ? null : new hx3(hx3.a(iX, iE0)), 0, 0, 0, false, false).V) {
                m33Var.getClass();
                jA = jA;
            } else {
                int size = list.size();
                int i6 = i;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i9 < size) {
                    int i12 = i6 - iX;
                    i9++;
                    int iMax = Math.max(i8, iE0);
                    nn4 nn4Var2 = (nn4) df1.I(i9, list);
                    iE0 = nn4Var2 != null ? nn4Var2.e0(i) : 0;
                    int iX2 = nn4Var2 != null ? nn4Var2.X(iE0) + i2 : 0;
                    int i13 = i9 - i11;
                    int i14 = i7;
                    int i15 = iX2;
                    h33 h33VarB = qsVar.b(i9 + 2 < list.size() ? z : false, i13, hx3.a(i12, i4), nn4Var2 == null ? null : new hx3(hx3.a(iX2, iE0)), i14, i5, iMax, false, false);
                    if (h33VarB.U) {
                        int i16 = iMax + i3 + i5;
                        qsVar.a(h33VarB, nn4Var2 != null, i14, i16, i12, i13);
                        int i17 = i15 - i2;
                        i7 = i14 + 1;
                        if (h33VarB.V) {
                            i10 = i9;
                            i5 = i16;
                            break;
                        }
                        i6 = i;
                        i11 = i9;
                        iX = i17;
                        i5 = i16;
                        i8 = 0;
                    } else {
                        iX = i15;
                        i6 = i12;
                        i7 = i14;
                        i8 = iMax;
                    }
                    i10 = i9;
                    i4 = Integer.MAX_VALUE;
                    z = true;
                }
                jA = hx3.a(i5 - i3, i10);
            }
        }
        return (int) (jA >> 32);
    }

    @Override // defpackage.c96
    public void c(int i, int[] iArr, int[] iArr2, vn4 vn4Var) {
        this.a.k(vn4Var, i, iArr, vn4Var.getLayoutDirection(), iArr2);
    }

    @Override // defpackage.c96
    public long d(int i, int i2, int i3, boolean z) {
        f96 f96Var = e96.a;
        return !z ? jn1.a(i, i2, 0, i3) : x39.e(i, i2, 0, i3);
    }

    @Override // defpackage.c96
    public int e(tl5 tl5Var) {
        return tl5Var.j0();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o33)) {
            return false;
        }
        o33 o33Var = (o33) obj;
        return this.a.equals(o33Var.a) && this.b.equals(o33Var.b) && ch2.b(this.c, o33Var.c) && this.d.equals(o33Var.d) && ch2.b(this.e, o33Var.e) && oz3.d(this.f, o33Var.f);
    }

    @Override // defpackage.c96
    public int h(tl5 tl5Var) {
        return tl5Var.l0();
    }

    public final int hashCode() {
        return this.f.hashCode() + hi0.x(Integer.MAX_VALUE, hi0.x(Integer.MAX_VALUE, kq5.d(this.e, (this.d.hashCode() + kq5.d(this.c, (this.b.hashCode() + ((this.a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // defpackage.c96
    public un4 j(final tl5[] tl5VarArr, vn4 vn4Var, final int[] iArr, int i, final int i2, final int[] iArr2, final int i3, final int i4, final int i5) {
        final d64 d64Var = d64.U;
        return vn4Var.p0(i, i2, lr2.U, new z83() { // from class: n33
            @Override // defpackage.z83
            public final Object n(Object obj) {
                j79 j79Var;
                sl5 sl5Var = (sl5) obj;
                int[] iArr3 = iArr2;
                int i6 = iArr3 != null ? iArr3[i3] : 0;
                int i7 = i4;
                for (int i8 = i7; i8 < i5; i8++) {
                    tl5 tl5Var = tl5VarArr[i8];
                    tl5Var.getClass();
                    Object objL = tl5Var.l();
                    d96 d96Var = objL instanceof d96 ? (d96) objL : null;
                    if (d96Var == null || (j79Var = d96Var.c) == null) {
                        j79Var = this.d;
                    }
                    sl5Var.i(tl5Var, iArr[i8 - i7], j79Var.c(i2, tl5Var.j0(), d64Var) + i6, 0.0f);
                }
                return mm7.a;
            }
        });
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.a + ", verticalArrangement=" + this.b + ", mainAxisSpacing=" + ch2.c(this.c) + ", crossAxisAlignment=" + this.d + ", crossAxisArrangementSpacing=" + ch2.c(this.e) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f + ")";
    }
}
