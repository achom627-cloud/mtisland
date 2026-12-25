package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dy5 extends ku4 implements kj2 {
    public float i0;
    public final sf j0 = j2a.b();

    public dy5(float f) {
        this.i0 = f;
    }

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        cm0 cm0Var = w64Var.U;
        am0 am0VarQ = cm0Var.V.q();
        am0VarQ.p(new x16(0.0f, 0.0f, Float.intBitsToFloat((int) (cm0Var.d() >> 32)), Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L))), this.j0);
        w64Var.a();
        lj2.x0(w64Var, ef1.b(this.i0 * 0.2f, ef1.e), 0L, 0L, 0.0f, null, 9, 62);
        am0VarQ.j();
    }
}
