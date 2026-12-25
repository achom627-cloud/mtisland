package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t00 extends cu7 {
    public final lz6 b;
    public final g06 c;
    public final g06 d;
    public final dq6 e;
    public final e06 f;

    public t00(g32 g32Var) {
        g32Var.getClass();
        lz6 lz6Var = new lz6(5000L, Long.MAX_VALUE);
        this.b = lz6Var;
        t13 t13VarD = g32Var.d();
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        this.c = pz9.s(pz9.n(t13VarD, o92Var), lv9.b(this), lz6Var, Boolean.TRUE);
        this.d = pz9.s(pz9.n(pz9.i(new xv0(g32Var.a.v(), 8)), o92Var), lv9.b(this), lz6Var, oy3.U);
        dq6 dq6VarB = es9.b(0, 7, null);
        this.e = dq6VarB;
        this.f = pz9.a(dq6VarB);
    }
}
