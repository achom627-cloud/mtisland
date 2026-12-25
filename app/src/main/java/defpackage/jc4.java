package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jc4 implements u46, r92 {
    public final ic4 U;
    public final t04 V;

    public jc4(ic4 ic4Var, t04 t04Var) {
        this.U = ic4Var;
        this.V = t04Var;
    }

    @Override // defpackage.u46
    public final Object a(v06 v06Var) {
        return baa.a(this.U, v06Var);
    }

    @Override // defpackage.u46
    public final void b() {
        this.U.f(this);
    }

    @Override // defpackage.r92
    public final void onDestroy(fc4 fc4Var) {
        this.V.m(null);
    }

    @Override // defpackage.u46
    public final void start() {
        this.U.a(this);
    }
}
