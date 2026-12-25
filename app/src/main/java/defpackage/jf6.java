package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jf6 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ kf6 V;

    public /* synthetic */ jf6(kf6 kf6Var, int i) {
        this.U = i;
        this.V = kf6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        kf6 kf6Var = this.V;
        switch (i) {
            case 0:
                return Boolean.valueOf(kf6Var.h0);
            default:
                b53 b53Var = kf6Var.N0;
                if (!b53Var.U.h0) {
                    return null;
                }
                x43 x43VarC1 = b53Var.c1();
                if (!x43VarC1.a()) {
                    return null;
                }
                if (x43VarC1.b()) {
                    return b53Var.a1(null);
                }
                b53 b53VarF = ((n43) ((uc) x99.i(b53Var)).getFocusOwner()).f();
                if (b53VarF != null) {
                    return b53VarF.a1(x99.g(b53Var));
                }
                return null;
        }
    }
}
