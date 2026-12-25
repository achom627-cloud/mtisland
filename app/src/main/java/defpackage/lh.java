package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lh implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ ph V;
    public final /* synthetic */ q97 W;

    public /* synthetic */ lh(ph phVar, q97 q97Var, int i) {
        this.U = i;
        this.V = phVar;
        this.W = q97Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        int i2 = 6;
        q97 q97Var = this.W;
        ph phVar = this.V;
        switch (i) {
            case 0:
                kh khVar = phVar.f;
                o8 o8Var = new o8(3, q97Var);
                j26 j26Var = new j26();
                phVar.e.d("dataBuilder", khVar, new p3(i2, j26Var, o8Var));
                Object obj = j26Var.U;
                if (obj != null) {
                    return (p97) obj;
                }
                oz3.i("result");
                throw null;
            case 1:
                kh khVar2 = phVar.g;
                lh lhVar = new lh(phVar, q97Var, 2);
                j26 j26Var2 = new j26();
                phVar.e.d("positioner", khVar2, new p3(i2, j26Var2, lhVar));
                Object obj2 = j26Var2.U;
                if (obj2 != null) {
                    return (x16) obj2;
                }
                oz3.i("result");
                throw null;
            default:
                Object objC = phVar.c.c();
                c64 c64Var = (c64) (((c64) objC).F() ? objC : null);
                return c64Var == null ? x16.e : q97Var.p(c64Var).j(c64Var.T(0L));
        }
    }
}
