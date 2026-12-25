package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b7 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j7 V;

    public /* synthetic */ b7(j7 j7Var, int i) {
        this.U = i;
        this.V = j7Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        Object value;
        Object value2;
        Object value3;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j7 j7Var = this.V;
        switch (i) {
            case 0:
                j7Var.x();
                break;
            case 1:
                j7Var.e();
                break;
            case 2:
                t04 t04Var = j7Var.f;
                if (t04Var != null) {
                    t04Var.m(null);
                }
                xq7.I(j7Var, new j10(j7Var, null, 1));
                break;
            case 3:
                j7Var.x();
                break;
            case 4:
                tz6 tz6Var = j7Var.k;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, n31.a((n31) value, false, false, false, 0, 0, null, 32735)));
                break;
            case 5:
                j7Var.e();
                break;
            case 6:
                j7Var.v = 0L;
                tz6 tz6Var2 = j7Var.k;
                do {
                    value2 = tz6Var2.getValue();
                } while (!tz6Var2.j(value2, n31.a((n31) value2, false, true, false, 0, 0, null, 32735)));
                break;
            case 7:
                j7Var.r();
                break;
            case 8:
                j7Var.n(true, rg1.U);
                break;
            case 9:
                xq7.I(j7Var, new r3(j7Var, null, 3));
                break;
            case 10:
                xq7.I(j7Var, new w6(j7Var, 0.0f, null, 2));
                break;
            case 11:
                xq7.I(j7Var, new i7(j7Var, (rp1) null, 0));
                break;
            case 12:
                xq7.I(j7Var, new h7(j7Var, true, null, 2));
                xq7.I(j7Var, new h7(j7Var, true, null, 1));
                break;
            case 13:
                tz6 tz6Var3 = j7Var.k;
                do {
                    value3 = tz6Var3.getValue();
                } while (!tz6Var3.j(value3, n31.a((n31) value3, false, false, false, 0, 0, null, 32703)));
                break;
            case 14:
                j7Var.h();
                break;
            case 15:
                j7Var.n(false, null);
                break;
            default:
                j7Var.m();
                break;
        }
        return mm7Var;
    }
}
