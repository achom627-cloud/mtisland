package defpackage;

import defpackage.rc2;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
abstract class b10<N extends rc2> extends qu4 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b10)) {
            return false;
        }
        qc2 qc2Var = (qc2) this;
        qc2 qc2Var2 = (qc2) ((b10) obj);
        return ef1.d(qc2Var.d, qc2Var2.d) && ef1.d(qc2Var.e, qc2Var2.e) && oz3.d(qc2Var.f, qc2Var2.f) && oz3.d(qc2Var.g, qc2Var2.g) && ch2.b(qc2Var.h, qc2Var2.h) && ch2.b(qc2Var.j, qc2Var2.j) && ch2.b(qc2Var.k, qc2Var2.k);
    }

    public int hashCode() {
        qc2 qc2Var = (qc2) this;
        int i = ef1.k;
        return Float.hashCode(qc2Var.k) + kq5.d(qc2Var.j, kq5.d(qc2Var.h, (qc2Var.g.hashCode() + ((qc2Var.f.hashCode() + uq1.c(Long.hashCode(qc2Var.d) * 31, 31, qc2Var.e)) * 31)) * 31, 31), 31);
    }
}
