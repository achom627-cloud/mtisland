package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zh7 implements qz6 {
    public final di7 U;
    public z83 V;
    public z83 W;
    public final /* synthetic */ ai7 X;

    public zh7(ai7 ai7Var, di7 di7Var, z83 z83Var, z83 z83Var2) {
        this.X = ai7Var;
        this.U = di7Var;
        this.V = z83Var;
        this.W = z83Var2;
    }

    public final void b(bi7 bi7Var, Object obj, hm hmVar) {
        Object objN = this.W.n(bi7Var.d());
        boolean zH = this.X.c.h();
        di7 di7Var = this.U;
        if (zH) {
            di7Var.h(this.W.n(bi7Var.c()), objN, (d03) this.V.n(bi7Var));
        } else {
            di7Var.i(objN, (d03) this.V.n(bi7Var), obj, hmVar);
        }
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        b(this.X.c.f(), null, null);
        return this.U.d0.getValue();
    }
}
