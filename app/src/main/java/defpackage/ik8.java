package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik8 extends oa8 {
    public final /* synthetic */ nk8 a;

    public ik8(nk8 nk8Var) {
        this.a = nk8Var;
    }

    @Override // defpackage.oa8
    public final sa8 f(ng5 ng5Var, ia8 ia8Var) {
        rk8 rk8Var = this.a.d;
        rk8Var.getClass();
        Executor executor = ia8Var.b;
        if (executor == null) {
            executor = rk8Var.j;
        }
        mh8 mh8Var = new mh8(ng5Var, executor, ia8Var, rk8Var.X, rk8Var.G ? null : rk8Var.h.U.U.b0, rk8Var.J);
        mh8Var.m = rk8Var.p;
        return mh8Var;
    }
}
