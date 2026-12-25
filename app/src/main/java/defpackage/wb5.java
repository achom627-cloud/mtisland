package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wb5 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ zb5 V;
    public final /* synthetic */ q05 W;

    public /* synthetic */ wb5(q05 q05Var, zb5 zb5Var) {
        this.U = 0;
        this.W = q05Var;
        this.V = zb5Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i;
        gf1 gf1VarA;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        q05 q05Var = this.W;
        zb5 zb5Var = this.V;
        switch (i2) {
            case 0:
                Integer numA = xq7.A(q05Var);
                xq7.v(q05Var);
                if (numA != null) {
                    int iIntValue = numA.intValue();
                    tz6 tz6Var = zb5Var.h;
                    while (true) {
                        Object value = tz6Var.getValue();
                        yb5 yb5Var = (yb5) value;
                        boolean z = yb5Var.b;
                        gf1 gf1Var = yb5Var.a;
                        if (!z || gf1Var.c == null) {
                            i = iIntValue;
                            gf1VarA = gf1.a(gf1Var, 0L, i, null, 5);
                        } else {
                            gf1VarA = gf1.a(gf1Var, 0L, 0, numA, 3);
                            i = iIntValue;
                        }
                        if (tz6Var.j(value, yb5.a(yb5Var, gf1VarA, false, false, 14))) {
                            zb5Var.e();
                        } else {
                            iIntValue = i;
                        }
                    }
                }
                break;
            case 1:
                xq7.I(zb5Var, new bb1(((yb5) zb5Var.h.getValue()).a, zb5Var, null, 22));
                xq7.U(q05Var);
                break;
            default:
                if (zb5Var.f >= 1000000) {
                    xq7.I(zb5Var, new i7(zb5Var, (rp1) null, 13));
                }
                xq7.U(q05Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ wb5(zb5 zb5Var, q05 q05Var, int i) {
        this.U = i;
        this.V = zb5Var;
        this.W = q05Var;
    }
}
