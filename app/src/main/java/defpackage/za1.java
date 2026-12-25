package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class za1 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cb1 V;

    public /* synthetic */ za1(cb1 cb1Var, int i) {
        this.U = i;
        this.V = cb1Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        cb1 cb1Var = this.V;
        switch (i) {
            case 0:
                xq7.I(cb1Var, new bb1(cb1Var, "", null, 0));
                xq7.I(cb1Var, new o5(cb1Var, false, null, 8));
                break;
            case 1:
                xq7.I(cb1Var, new o5(cb1Var, true, null, 8));
                break;
            case 2:
                tz6 tz6Var = cb1Var.c.g;
                Boolean bool = Boolean.TRUE;
                tz6Var.getClass();
                tz6Var.l(null, bool);
                break;
            default:
                tz6 tz6Var2 = cb1Var.c.g;
                Boolean bool2 = Boolean.FALSE;
                tz6Var2.getClass();
                tz6Var2.l(null, bool2);
                break;
        }
        return mm7Var;
    }
}
