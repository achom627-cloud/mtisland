package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o47 implements s96 {
    public final n83 U;
    public final String V;
    public boolean W;

    public o47(n83 n83Var, String str) {
        this.U = n83Var;
        this.V = str;
    }

    public final void g() {
        if (this.W) {
            dz9.d("statement is closed", 21);
            throw null;
        }
    }

    @Override // defpackage.s96
    public void l() {
        g();
    }

    @Override // defpackage.s96
    public void reset() {
        g();
    }
}
