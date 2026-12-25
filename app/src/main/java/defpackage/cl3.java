package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cl3 extends ku4 implements ki5 {
    public z20 i0;

    @Override // defpackage.ki5
    public final Object v0(Object obj) {
        d96 d96Var = obj instanceof d96 ? (d96) obj : null;
        if (d96Var == null) {
            d96Var = new d96();
        }
        d96Var.c = new fs1(this.i0);
        return d96Var;
    }
}
