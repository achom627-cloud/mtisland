package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oi8 extends gl8 {
    public boolean V;
    public final pe8 W;
    public final oh8 X;
    public final wa8[] Y;

    public oi8(pe8 pe8Var, oh8 oh8Var, wa8[] wa8VarArr) {
        c89.e("error must not be OK", !pe8Var.f());
        this.W = pe8Var;
        this.X = oh8Var;
        this.Y = wa8VarArr;
    }

    @Override // defpackage.gl8, defpackage.nh8
    public final void r(gj8 gj8Var) {
        gj8Var.a(this.W, "error");
        gj8Var.a(this.X, "progress");
    }

    @Override // defpackage.gl8, defpackage.nh8
    public final void s(ph8 ph8Var) {
        c89.k("already started", !this.V);
        this.V = true;
        int i = 0;
        while (true) {
            wa8[] wa8VarArr = this.Y;
            if (i >= wa8VarArr.length) {
                ph8Var.m(this.W, this.X, new od8());
                return;
            } else {
                wa8 wa8Var = wa8VarArr[i];
                i++;
            }
        }
    }
}
