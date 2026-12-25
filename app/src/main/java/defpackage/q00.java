package defpackage;

import defpackage.pc2;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
abstract class q00<N extends pc2> extends qu4 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q00)) {
            return false;
        }
        nc2 nc2Var = (nc2) this;
        nc2 nc2Var2 = (nc2) ((q00) obj);
        return ef1.d(nc2Var.c, nc2Var2.c) && ef1.d(nc2Var.d, nc2Var2.d) && nc2Var.e.equals(nc2Var2.e) && nc2Var.f.equals(nc2Var2.f) && ch2.b(nc2Var.g, nc2Var2.g) && ch2.b(nc2Var.i, nc2Var2.i) && ch2.b(nc2Var.j, nc2Var2.j);
    }

    public int hashCode() {
        nc2 nc2Var = (nc2) this;
        int i = ef1.k;
        return Float.hashCode(nc2Var.j) + kq5.d(nc2Var.i, kq5.d(nc2Var.g, (nc2Var.f.hashCode() + ((nc2Var.e.hashCode() + uq1.c(Long.hashCode(nc2Var.c) * 31, 31, nc2Var.d)) * 31)) * 31, 31), 31);
    }
}
