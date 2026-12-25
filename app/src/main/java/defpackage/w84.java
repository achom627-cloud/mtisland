package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w84 {
    public final z83 a;
    public j30 c;
    public int f;
    public final uu4 b = new uu4(5);
    public int d = -1;
    public int e = -1;

    public w84(z83 z83Var) {
        this.a = z83Var;
    }

    public final v84 a(int i, long j, boolean z, z83 z83Var) {
        j30 j30Var = this.c;
        if (j30Var == null) {
            return qk2.a;
        }
        os5 os5Var = (os5) j30Var.e;
        boolean z2 = os5Var instanceof sg;
        ns5 ns5Var = new ns5(j30Var, i, this.b, z83Var);
        ns5Var.d = new in1(j);
        if (!z2) {
            os5Var.a(ns5Var);
        } else if (z) {
            sg sgVar = (sg) os5Var;
            sgVar.V.add(new ou5(1, ns5Var));
            if (!sgVar.W) {
                sgVar.W = true;
                sgVar.U.post(sgVar);
            }
        } else {
            sg sgVar2 = (sg) os5Var;
            sgVar2.V.add(new ou5(0, ns5Var));
            if (!sgVar2.W) {
                sgVar2.W = true;
                sgVar2.U.post(sgVar2);
            }
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i);
        return ns5Var;
    }
}
