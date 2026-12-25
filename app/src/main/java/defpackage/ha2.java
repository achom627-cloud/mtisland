package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ha2 implements lf6 {
    public final z83 a;
    public final ga2 b = new ga2(this);
    public final az4 c = new az4();
    public final ji5 d;
    public final ji5 e;
    public final ji5 f;

    public ha2(z83 z83Var) {
        this.a = z83Var;
        Boolean bool = Boolean.FALSE;
        this.d = a5a.k(bool);
        this.e = a5a.k(bool);
        this.f = a5a.k(bool);
    }

    @Override // defpackage.lf6
    public final boolean b() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.lf6
    public final Object d(vy4 vy4Var, n93 n93Var, sp1 sp1Var) {
        Object objD = l69.d(new cz1(this, vy4Var, n93Var, (rp1) null, 4), sp1Var);
        return objD == hr1.U ? objD : mm7.a;
    }

    @Override // defpackage.lf6
    public final float e(float f) {
        return ((Number) this.a.n(Float.valueOf(f))).floatValue();
    }
}
