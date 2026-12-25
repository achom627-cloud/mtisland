package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class f08 implements cl1, cc4 {
    public final uc U;
    public final il1 V;
    public boolean W;
    public ic4 X;
    public ij1 Y = w59.a;

    public f08(uc ucVar, il1 il1Var) {
        this.U = ucVar;
        this.V = il1Var;
    }

    public final void a() {
        if (!this.W) {
            this.W = true;
            uc ucVar = this.U;
            ucVar.getView().setTag(R.id.wrapped_composition_tag, null);
            ic4 ic4Var = this.X;
            if (ic4Var != null) {
                ic4Var.f(this);
            }
            this.X = null;
            nf2 nf2Var = ucVar.d0;
            if (nf2Var != null) {
                nf2Var.V.c();
            }
            ucVar.d0 = null;
        }
        this.V.m();
    }

    public final void b(n93 n93Var) {
        this.U.setOnReadyForComposition(new yj7(12, this, (ij1) n93Var));
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        if (rb4Var == rb4.ON_DESTROY) {
            a();
        } else {
            if (rb4Var != rb4.ON_CREATE || this.W) {
                return;
            }
            b(this.Y);
        }
    }
}
