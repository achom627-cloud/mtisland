package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gt7 extends ku4 implements kj2 {
    public float i0;
    public ed4 k0;
    public final sf j0 = j2a.b();
    public long l0 = 9205357640488583168L;

    public gt7(float f) {
        this.i0 = f;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        cm0 cm0Var = w64Var.U;
        ed4 ed4VarX = this.k0;
        if (ed4VarX == null) {
            ed4VarX = k6a.x(qz8.l(new ef1(ef1.b(this.i0, hw4.c(4285743270L))), new ef1(ef1.b(this.i0, hw4.c(4293743769L))), new ef1(ef1.b(this.i0, hw4.c(4294937707L))), new ef1(ef1.b(this.i0, hw4.c(4294956180L)))), 0.0f, Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)), 8);
            this.k0 = ed4VarX;
            this.l0 = cm0Var.d();
        } else {
            if (!ht6.a(this.l0, cm0Var.d())) {
                ed4VarX = null;
            }
            if (ed4VarX == null) {
                ed4VarX = k6a.x(qz8.l(new ef1(ef1.b(this.i0, hw4.c(4285743270L))), new ef1(ef1.b(this.i0, hw4.c(4293743769L))), new ef1(ef1.b(this.i0, hw4.c(4294937707L))), new ef1(ef1.b(this.i0, hw4.c(4294956180L)))), 0.0f, Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)), 8);
                this.k0 = ed4VarX;
                this.l0 = cm0Var.d();
            }
        }
        ed4 ed4Var = ed4VarX;
        am0 am0VarQ = cm0Var.V.q();
        am0VarQ.p(nv9.c(0L, cm0Var.d()), this.j0);
        w64Var.a();
        lj2.h0(w64Var, ed4Var, 0L, 0L, 0.0f, null, 9, 62);
        am0VarQ.j();
    }
}
