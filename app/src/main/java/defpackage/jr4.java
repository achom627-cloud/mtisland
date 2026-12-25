package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jr4 {
    public final SparseArray a;
    public vj7 b;

    public jr4(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(vj7 vj7Var, int i, int i2) {
        int iA = vj7Var.a(i);
        SparseArray sparseArray = this.a;
        jr4 jr4Var = sparseArray == null ? null : (jr4) sparseArray.get(iA);
        if (jr4Var == null) {
            jr4Var = new jr4(1);
            sparseArray.put(vj7Var.a(i), jr4Var);
        }
        if (i2 > i) {
            jr4Var.a(vj7Var, i + 1, i2);
        } else {
            jr4Var.b = vj7Var;
        }
    }
}
