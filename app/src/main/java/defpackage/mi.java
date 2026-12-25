package defpackage;

import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mi implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zt7 V;

    public /* synthetic */ mi(zt7 zt7Var, int i) {
        this.U = i;
        this.V = zt7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        zt7 zt7Var = this.V;
        switch (i) {
            case 0:
                ri.j(zt7Var);
                return mm7Var;
            case 1:
                zt7Var.w0.C();
                return mm7Var;
            case 2:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                zt7Var.y0.saveHierarchyState(sparseArray);
                return sparseArray;
            case 3:
                zt7.n(zt7Var);
                return mm7Var;
            case 4:
                zt7Var.C0.n(zt7Var.y0);
                return mm7Var;
            default:
                zt7Var.B0.n(zt7Var.y0);
                return mm7Var;
        }
    }
}
