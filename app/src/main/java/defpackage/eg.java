package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eg implements gr1 {
    public final View U;
    public final fc7 V;
    public final gr1 W;
    public final AtomicReference X = new AtomicReference(null);

    public eg(View view, fc7 fc7Var, gr1 gr1Var) {
        this.U = view;
        this.V = fc7Var;
        this.W = gr1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(jb4 jb4Var, sp1 sp1Var) {
        dg dgVar;
        if (sp1Var instanceof dg) {
            dgVar = (dg) sp1Var;
            int i = dgVar.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgVar.Z = i - Integer.MIN_VALUE;
            } else {
                dgVar = new dg(this, sp1Var);
            }
        } else {
            dgVar = new dg(this, sp1Var);
        }
        Object obj = dgVar.X;
        int i2 = dgVar.Z;
        if (i2 == 0) {
            fy9.e(obj);
            n nVar = new n(5, jb4Var, this);
            rp1 rp1Var = null;
            o oVar = new o(this, rp1Var, 10);
            dgVar.Z = 1;
            if (l69.d(new hf(nVar, this.X, oVar, rp1Var, 23), dgVar) == hr1.U) {
                return;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            fy9.e(obj);
        }
        ev2.q();
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        return this.W.g();
    }
}
