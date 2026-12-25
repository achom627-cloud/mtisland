package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eu2 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ av2 V;

    public /* synthetic */ eu2(av2 av2Var, int i) {
        this.U = i;
        this.V = av2Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        Object value;
        int i = this.U;
        int i2 = 0;
        int i3 = 3;
        rp1 rp1Var = null;
        mm7 mm7Var = mm7.a;
        av2 av2Var = this.V;
        switch (i) {
            case 0:
                tz6 tz6Var = av2Var.o;
                do {
                    value = tz6Var.getValue();
                } while (!tz6Var.j(value, ru2.a((ru2) value, false, 0, 0, null, 3)));
                xq7.I(av2Var, new hf(av2Var, rp1Var, 10));
                break;
            case 1:
                av2Var.e();
                break;
            case 2:
                xq7.I(av2Var, new uu2(av2Var, rp1Var, 1));
                break;
            case 3:
                xq7.I(av2Var, new uu2(av2Var, rp1Var, i3));
                break;
            case 4:
                xq7.I(av2Var, new uu2(av2Var, rp1Var, i2));
                break;
            case 5:
                xq7.I(av2Var, new vu2(av2Var, false, null));
                break;
            case 6:
                xq7.I(av2Var, new uu2(av2Var, rp1Var, i3));
                break;
            default:
                xq7.I(av2Var, new tu2(av2Var, null));
                break;
        }
        return mm7Var;
    }
}
