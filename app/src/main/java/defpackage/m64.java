package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface m64 extends ob2 {
    default int I(ah4 ah4Var, nn4 nn4Var, int i) {
        return e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, c45.U, d45.V, 2), jn1.b(0, i, 0, 0, 13)).b();
    }

    default int X(ah4 ah4Var, nn4 nn4Var, int i) {
        return e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, c45.U, d45.U, 2), jn1.b(0, 0, 0, i, 7)).c();
    }

    un4 e(vn4 vn4Var, nn4 nn4Var, long j);

    default int g(ah4 ah4Var, nn4 nn4Var, int i) {
        return e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, c45.V, d45.U, 2), jn1.b(0, 0, 0, i, 7)).c();
    }

    default int r(ah4 ah4Var, nn4 nn4Var, int i) {
        return e(new vz3(ah4Var, ah4Var.getLayoutDirection()), new n92(nn4Var, c45.V, d45.V, 2), jn1.b(0, i, 0, 0, 13)).b();
    }
}
