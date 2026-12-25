package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jv3 implements qz6 {
    public Float U;
    public Float V;
    public final ji5 W;
    public l87 X;
    public boolean Y;
    public boolean Z;
    public long a0;
    public final /* synthetic */ lv3 b0;

    public jv3(lv3 lv3Var, Float f, Float f2, iv3 iv3Var) {
        this.b0 = lv3Var;
        this.U = f;
        this.V = f2;
        this.W = a5a.k(f);
        this.X = new l87(iv3Var, hv9.a, this.U, this.V, null);
    }

    @Override // defpackage.qz6
    public final Object getValue() {
        return this.W.getValue();
    }
}
