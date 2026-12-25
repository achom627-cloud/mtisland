package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xg7 {
    public final az4 a;
    public final sy4 b = new sy4(Boolean.FALSE);
    public wl0 c;

    public xg7(az4 az4Var) {
        this.a = az4Var;
    }

    public final void a() {
        this.b.d.setValue(Boolean.FALSE);
    }

    public final boolean b() {
        sy4 sy4Var = this.b;
        return ((Boolean) sy4Var.c.getValue()).booleanValue() || ((Boolean) sy4Var.d.getValue()).booleanValue();
    }

    public final Object c(vy4 vy4Var, e67 e67Var) {
        rp1 rp1Var = null;
        ab abVar = new ab(this, vy4Var, new of0(this, rp1Var, 3), rp1Var, 3);
        az4 az4Var = this.a;
        az4Var.getClass();
        Object objD = l69.d(new dr0(vy4Var, az4Var, abVar, rp1Var, 6), e67Var);
        return objD == hr1.U ? objD : mm7.a;
    }
}
