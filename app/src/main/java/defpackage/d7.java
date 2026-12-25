package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d7 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j7 V;

    public /* synthetic */ d7(j7 j7Var, int i) {
        this.U = i;
        this.V = j7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        Object value;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j7 j7Var = this.V;
        long jLongValue = ((Long) obj).longValue();
        switch (i) {
            case 0:
                nr6 nr6Var = (nr6) obj2;
                nr6Var.getClass();
                j7Var.v = jLongValue;
                j7Var.u = nr6Var;
                tz6 tz6Var = j7Var.k;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, n31.a((n31) value, false, false, true, 0, 0, null, 32703)));
                break;
            default:
                j7Var.f(rg1.U, jLongValue, ((Boolean) obj2).booleanValue());
                break;
        }
        return mm7Var;
    }
}
