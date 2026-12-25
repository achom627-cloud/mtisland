package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hh1 implements sn4, c96 {
    public final ms a;
    public final z20 b;

    public hh1(ms msVar, z20 z20Var) {
        this.a = msVar;
        this.b = z20Var;
    }

    @Override // defpackage.sn4
    public final int a(fz3 fz3Var, List list, int i) {
        int iW = fz3Var.W(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            nn4 nn4Var = (nn4) list.get(i3);
            float fE = ty9.e(ty9.d(nn4Var));
            int iG = nn4Var.g(i);
            if (fE == 0.0f) {
                i2 += iG;
            } else if (fE > 0.0f) {
                f += fE;
                iMax = Math.max(iMax, Math.round(iG / fE));
            }
        }
        return ((list.size() - 1) * iW) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        int iW = fz3Var.W(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iW, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            nn4 nn4Var = (nn4) list.get(i2);
            float fE = ty9.e(ty9.d(nn4Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(nn4Var.g(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, nn4Var.c0(iMin2));
            } else if (fE > 0.0f) {
                f += fE;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            nn4 nn4Var2 = (nn4) list.get(i3);
            float fE2 = ty9.e(ty9.d(nn4Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, nn4Var2.c0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.c96
    public final void c(int i, int[] iArr, int[] iArr2, vn4 vn4Var) {
        this.a.m(vn4Var, i, iArr, iArr2);
    }

    @Override // defpackage.c96
    public final long d(int i, int i2, int i3, boolean z) {
        return !z ? jn1.a(0, i3, i, i2) : x39.d(0, i3, i, i2);
    }

    @Override // defpackage.c96
    public final int e(tl5 tl5Var) {
        return tl5Var.U;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh1)) {
            return false;
        }
        hh1 hh1Var = (hh1) obj;
        return this.a.equals(hh1Var.a) && this.b.equals(hh1Var.b);
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        return vy9.c(this, in1.i(j), in1.j(j), in1.g(j), in1.h(j), vn4Var.W(this.a.b()), vn4Var, list, new tl5[list.size()], 0, list.size(), null, 0);
    }

    @Override // defpackage.sn4
    public final int g(fz3 fz3Var, List list, int i) {
        int iW = fz3Var.W(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i2 = 0;
        float f = 0.0f;
        for (int i3 = 0; i3 < size; i3++) {
            nn4 nn4Var = (nn4) list.get(i3);
            float fE = ty9.e(ty9.d(nn4Var));
            int iE0 = nn4Var.e0(i);
            if (fE == 0.0f) {
                i2 += iE0;
            } else if (fE > 0.0f) {
                f += fE;
                iMax = Math.max(iMax, Math.round(iE0 / fE));
            }
        }
        return ((list.size() - 1) * iW) + Math.round(iMax * f) + i2;
    }

    @Override // defpackage.c96
    public final int h(tl5 tl5Var) {
        return tl5Var.V;
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.sn4
    public final int i(fz3 fz3Var, List list, int i) {
        int iW = fz3Var.W(this.a.b());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iW, i);
        int size = list.size();
        int iMax = 0;
        float f = 0.0f;
        for (int i2 = 0; i2 < size; i2++) {
            nn4 nn4Var = (nn4) list.get(i2);
            float fE = ty9.e(ty9.d(nn4Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(nn4Var.g(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, nn4Var.X(iMin2));
            } else if (fE > 0.0f) {
                f += fE;
            }
        }
        int iRound = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - iMin, 0) / f);
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            nn4 nn4Var2 = (nn4) list.get(i3);
            float fE2 = ty9.e(ty9.d(nn4Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, nn4Var2.X(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // defpackage.c96
    public final un4 j(tl5[] tl5VarArr, vn4 vn4Var, int[] iArr, int i, int i2, int[] iArr2, int i3, int i4, int i5) {
        return vn4Var.p0(i2, i, lr2.U, new d5(tl5VarArr, this, i2, vn4Var, iArr));
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.a + ", horizontalAlignment=" + this.b + ")";
    }
}
