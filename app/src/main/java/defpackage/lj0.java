package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lj0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ pj0 V;
    public final /* synthetic */ List W;
    public final /* synthetic */ int X;

    public /* synthetic */ lj0(pj0 pj0Var, List list, int i, int i2) {
        this.U = i2;
        this.V = pj0Var;
        this.W = list;
        this.X = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                pj0 pj0Var = this.V;
                List list = this.W;
                int i = this.X;
                if (pj0Var.l.get() && pj0Var.k.equals(list)) {
                    cba.b("CameraPresencePrvdr", "Triggering refresh. Attempts left: " + i);
                    jl5 jl5Var = pj0Var.h;
                    if (jl5Var != null) {
                        jl5Var.a();
                    }
                    pj0Var.d(i - 1, list);
                    break;
                }
                break;
            default:
                pj0 pj0Var2 = this.V;
                pj0Var2.a.execute(new lj0(pj0Var2, this.W, this.X, 0));
                break;
        }
    }
}
