package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ut6 implements x83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ y31 V;
    public final /* synthetic */ dt7 W;
    public final /* synthetic */ qx0 X;

    public /* synthetic */ ut6(y31 y31Var, qx0 qx0Var, dt7 dt7Var) {
        this.V = y31Var;
        this.X = qx0Var;
        this.W = dt7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        ob6 ob6Var = ob6.W;
        et7 et7Var = et7.V;
        qx0 qx0Var = this.X;
        dt7 dt7Var = this.W;
        y31 y31Var = this.V;
        switch (i) {
            case 0:
                k21 k21Var = y31Var.a;
                switch (k21Var.f.ordinal()) {
                    case 0:
                        break;
                    case 1:
                        qx0Var.b(fm0.b);
                        break;
                    case 2:
                        qx0Var.b(fm0.d);
                        break;
                    case 3:
                        qx0Var.b(fm0.c);
                        break;
                    case 4:
                        qx0Var.b(fm0.m);
                        break;
                    case 5:
                        qx0Var.b(pm0.a);
                        break;
                    case 6:
                        qx0Var.b(lm0.a);
                        break;
                    case 7:
                        qx0Var.b(om0.a);
                        break;
                    case 8:
                        qx0Var.b(fm0.g);
                        break;
                    case 9:
                        qx0Var.b(mm0.a);
                        break;
                    default:
                        ev2.m();
                        return null;
                }
                if (k21Var.d0) {
                    dt7Var.i(et7Var);
                }
                qx0Var.c(ob6Var);
                return mm7Var;
            default:
                if (y31Var.a.d0) {
                    dt7Var.i(et7Var);
                }
                qx0Var.c(ob6Var);
                return mm7Var;
        }
    }

    public /* synthetic */ ut6(y31 y31Var, dt7 dt7Var, qx0 qx0Var) {
        this.V = y31Var;
        this.W = dt7Var;
        this.X = qx0Var;
    }
}
