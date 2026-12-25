package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r70 implements sn4 {
    public final o9 a;
    public final boolean b;

    public r70(o9 o9Var, boolean z) {
        this.a = o9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r70)) {
            return false;
        }
        r70 r70Var = (r70) obj;
        return oz3.d(this.a, r70Var.a) && this.b == r70Var.b;
    }

    @Override // defpackage.sn4
    public final un4 f(vn4 vn4Var, List list, long j) {
        int iJ;
        int i;
        tl5 tl5VarE;
        boolean zIsEmpty = list.isEmpty();
        lr2 lr2Var = lr2.U;
        if (zIsEmpty) {
            return vn4Var.p0(in1.j(j), in1.i(j), lr2Var, new an3(14));
        }
        long j2 = this.b ? j : j & (-8589934589L);
        if (list.size() == 1) {
            nn4 nn4Var = (nn4) list.get(0);
            Object objL = nn4Var.l();
            n70 n70Var = objL instanceof n70 ? (n70) objL : null;
            if (n70Var != null ? n70Var.j0 : false) {
                iJ = in1.j(j);
                i = in1.i(j);
                int iJ2 = in1.j(j);
                int i2 = in1.i(j);
                if (!((i2 >= 0) & (iJ2 >= 0))) {
                    xv3.a("width and height must be >= 0");
                }
                tl5VarE = nn4Var.e(jn1.h(iJ2, iJ2, i2, i2));
            } else {
                tl5VarE = nn4Var.e(j2);
                iJ = Math.max(in1.j(j), tl5VarE.U);
                i = Math.max(in1.i(j), tl5VarE.V);
            }
            int i3 = i;
            int i4 = iJ;
            return vn4Var.p0(i4, i3, lr2Var, new p70(tl5VarE, nn4Var, vn4Var, i4, i3, this));
        }
        tl5[] tl5VarArr = new tl5[list.size()];
        h26 h26Var = new h26();
        h26Var.U = in1.j(j);
        h26 h26Var2 = new h26();
        h26Var2.U = in1.i(j);
        int size = list.size();
        boolean z = false;
        for (int i5 = 0; i5 < size; i5++) {
            nn4 nn4Var2 = (nn4) list.get(i5);
            Object objL2 = nn4Var2.l();
            n70 n70Var2 = objL2 instanceof n70 ? (n70) objL2 : null;
            if (n70Var2 != null ? n70Var2.j0 : false) {
                z = true;
            } else {
                tl5 tl5VarE2 = nn4Var2.e(j2);
                tl5VarArr[i5] = tl5VarE2;
                h26Var.U = Math.max(h26Var.U, tl5VarE2.U);
                h26Var2.U = Math.max(h26Var2.U, tl5VarE2.V);
            }
        }
        if (z) {
            int i6 = h26Var.U;
            int i7 = i6 != Integer.MAX_VALUE ? i6 : 0;
            int i8 = h26Var2.U;
            long jA = jn1.a(i7, i6, i8 != Integer.MAX_VALUE ? i8 : 0, i8);
            int size2 = list.size();
            for (int i9 = 0; i9 < size2; i9++) {
                nn4 nn4Var3 = (nn4) list.get(i9);
                Object objL3 = nn4Var3.l();
                n70 n70Var3 = objL3 instanceof n70 ? (n70) objL3 : null;
                if (n70Var3 != null ? n70Var3.j0 : false) {
                    tl5VarArr[i9] = nn4Var3.e(jA);
                }
            }
        }
        return vn4Var.p0(h26Var.U, h26Var2.U, lr2Var, new q70(tl5VarArr, list, vn4Var, h26Var, h26Var2, this, 0));
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.a + ", propagateMinConstraints=" + this.b + ")";
    }
}
