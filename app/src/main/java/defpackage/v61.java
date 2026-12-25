package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v61 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ z83 V;

    public /* synthetic */ v61(int i, z83 z83Var) {
        this.U = i;
        this.V = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    s8a.a(null, null, null, null, null, null, false, null, this.V, ra3Var, 0, 511);
                }
                break;
            default:
                lq5 lq5Var = (lq5) obj;
                ((Float) obj2).floatValue();
                lq5Var.getClass();
                this.V.n(Float.valueOf(Float.intBitsToFloat((int) (lq5Var.c >> 32))));
                lq5Var.a();
                break;
        }
        return mm7Var;
    }
}
