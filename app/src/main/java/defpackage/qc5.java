package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qc5 extends ld5 {
    public static final qc5 c = new qc5(0, 1, 1);

    @Override // defpackage.ld5
    public final void a(vz vzVar, yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        ty4 ty4Var;
        m16 m16Var = (m16) vzVar.f(0);
        hy4 hy4Var = (hy4) ev1Var.i;
        if (hy4Var == null || ((gk5) hy4Var.g(m16Var)) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) ev1Var.j;
        if (arrayList != null && (ty4Var = (ty4) arrayList.remove(arrayList.size() - 1)) != null) {
            ev1Var.e = ty4Var;
        }
        hy4Var.k(m16Var);
    }
}
