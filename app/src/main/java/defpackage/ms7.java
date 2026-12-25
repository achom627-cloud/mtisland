package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ms7 extends ku4 implements kj2 {
    public ai7 i0;
    public ys2 j0;
    public zw2 k0;
    public fq6 l0;

    @Override // defpackage.kj2
    public final void T(w64 w64Var) {
        w64Var.a();
        ai7 ai7Var = this.i0;
        ls7 ls7Var = new ls7(this, 0);
        fq6 fq6Var = this.l0;
        zh7 zh7VarA = ai7Var.a(ls7Var, fq6Var.a() ? new ef1(fq6Var.e) : null, null, new ls7(this, 1));
        fq6 fq6Var2 = this.l0;
        long j = ((ef1) zh7VarA.getValue()).a;
        kk0 kk0Var = fq6Var2.c;
        if (fq6Var2.b() && ((Boolean) ((ji5) kk0Var.g).getValue()).booleanValue()) {
            j = ((ef1) ((ji5) kk0Var.h).getValue()).a;
        }
        long j2 = j;
        if (fq6Var2.b()) {
            fq6Var2.e = j2;
        }
        if (ef1.e(j2) == 0.0f) {
            return;
        }
        ei7 ei7Var = this.j0.a;
        ei7 ei7Var2 = this.k0.a;
        lj2.x0(w64Var, j2, 0L, 0L, 0.0f, null, 0, 126);
    }
}
