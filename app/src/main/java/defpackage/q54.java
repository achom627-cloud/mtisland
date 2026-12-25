package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q54 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ z83 W;

    public /* synthetic */ q54(z83 z83Var, oy4 oy4Var) {
        this.U = 2;
        this.W = z83Var;
        this.V = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        z83 z83Var = this.W;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                oy4Var.setValue(bool);
                z83Var.n(bool);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                oy4Var.setValue(bool2);
                z83Var.n(bool2);
                break;
            case 2:
                ac7 ac7Var = (ac7) obj;
                ac7Var.getClass();
                oy4Var.setValue(ac7Var);
                z83Var.n(ac7Var.a.V);
                break;
            default:
                x43 x43Var = (x43) obj;
                x43Var.getClass();
                boolean zB = x43Var.b();
                if (((Boolean) oy4Var.getValue()).booleanValue() && !zB) {
                    z83Var.n(null);
                }
                oy4Var.setValue(Boolean.valueOf(zB));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ q54(oy4 oy4Var, z83 z83Var, int i) {
        this.U = i;
        this.V = oy4Var;
        this.W = z83Var;
    }
}
