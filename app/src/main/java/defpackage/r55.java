package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r55 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q65 V;
    public final /* synthetic */ oy4 W;

    public /* synthetic */ r55(q65 q65Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = q65Var;
        this.W = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.W;
        q65 q65Var = this.V;
        switch (i) {
            case 0:
                dz6 dz6Var = q65Var.z;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                tz6 tz6Var = q65Var.x;
                Boolean bool = Boolean.FALSE;
                tz6Var.getClass();
                tz6Var.l(null, bool);
                oy4Var.setValue(Boolean.TRUE);
                break;
            default:
                Boolean bool2 = Boolean.FALSE;
                oy4Var.setValue(bool2);
                dz6 dz6Var2 = q65Var.z;
                if (dz6Var2 != null) {
                    dz6Var2.m(null);
                }
                tz6 tz6Var2 = q65Var.x;
                tz6Var2.getClass();
                tz6Var2.l(null, bool2);
                break;
        }
        return mm7Var;
    }
}
