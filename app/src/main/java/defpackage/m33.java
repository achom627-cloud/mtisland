package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class m33 {
    public final void a(nn4 nn4Var, nn4 nn4Var2, long j) {
        long jB = a89.b(j, j74.U);
        if (nn4Var != null) {
            int iX = nn4Var.X(in1.g(jB));
            new hx3(hx3.a(iX, nn4Var.e0(iX)));
        }
        if (nn4Var2 != null) {
            int iX2 = nn4Var2.X(in1.g(jB));
            new hx3(hx3.a(iX2, nn4Var2.e0(iX2)));
        }
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof m33);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + hi0.x(0, k33.U.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + k33.U + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
