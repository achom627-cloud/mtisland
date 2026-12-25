package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pi8 implements rh8 {
    public final pe8 a;
    public final oh8 b;

    public pi8(pe8 pe8Var, oh8 oh8Var) {
        c89.e("error must not be OK", !pe8Var.f());
        this.a = pe8Var;
        this.b = oh8Var;
    }

    @Override // defpackage.hc8
    public final ic8 a() {
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // defpackage.rh8
    public final nh8 e(ng5 ng5Var, od8 od8Var, ia8 ia8Var, wa8[] wa8VarArr) {
        return new oi8(this.a, this.b, wa8VarArr);
    }
}
