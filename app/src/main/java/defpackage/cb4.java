package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cb4 extends ku4 implements kl1, ke3 {
    public jf i0;
    public hb4 j0;
    public rb7 k0;
    public final ji5 l0 = a5a.k(null);

    public cb4(jf jfVar, hb4 hb4Var, rb7 rb7Var) {
        this.i0 = jfVar;
        this.j0 = hb4Var;
        this.k0 = rb7Var;
    }

    @Override // defpackage.ku4
    public final void P0() {
        jf jfVar = this.i0;
        if (jfVar.a != null) {
            yv3.c("Expected textInputModifierNode to be null");
        }
        jfVar.a = this;
    }

    @Override // defpackage.ku4
    public final void Q0() {
        this.i0.k(this);
    }

    @Override // defpackage.ke3
    public final void z(z35 z35Var) {
        this.l0.setValue(z35Var);
    }
}
