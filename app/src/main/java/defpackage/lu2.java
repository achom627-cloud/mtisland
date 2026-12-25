package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lu2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ av2 V;
    public final /* synthetic */ boolean W;

    public /* synthetic */ lu2(av2 av2Var, boolean z, int i) {
        this.U = i;
        this.V = av2Var;
        this.W = z;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        av2 av2Var = this.V;
        boolean z = this.W;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                if (!z) {
                    xq7.I(av2Var, new tu2(av2Var, iIntValue, null, 3));
                } else {
                    xq7.I(av2Var, new tu2(av2Var, iIntValue, null, 1));
                }
                break;
            case 1:
                jq3 jq3Var = (jq3) obj;
                jq3Var.getClass();
                av2 av2Var2 = this.V;
                xq7.I(av2Var2, new m10(av2Var2, jq3Var, this.W, (rp1) null, 8));
                break;
            case 2:
                xq7.I(av2Var, new wu2(av2Var, ((Float) obj).floatValue(), z, null));
                break;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                ft2 ft2Var = pq3.f0;
                if (!z) {
                    pq3 pq3Var = (pq3) ft2Var.get(iIntValue2);
                    pq3Var.getClass();
                    xq7.I(av2Var, new su2(av2Var, pq3Var, null, 1));
                } else {
                    pq3 pq3Var2 = (pq3) ft2Var.get(iIntValue2);
                    pq3Var2.getClass();
                    xq7.I(av2Var, new su2(av2Var, pq3Var2, null, 0));
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ lu2(boolean z, av2 av2Var, int i) {
        this.U = i;
        this.W = z;
        this.V = av2Var;
    }
}
