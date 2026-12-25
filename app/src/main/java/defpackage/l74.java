package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l74 extends ku4 implements ki5 {
    public float i0;
    public boolean j0;

    @Override // defpackage.ki5
    public final Object v0(Object obj) {
        d96 d96Var = obj instanceof d96 ? (d96) obj : null;
        if (d96Var == null) {
            d96Var = new d96();
        }
        d96Var.a = this.i0;
        d96Var.b = this.j0;
        return d96Var;
    }
}
