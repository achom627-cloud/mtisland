package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rs4 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ u10 W;

    public /* synthetic */ rs4(u10 u10Var, boolean z, int i) {
        this.U = i;
        this.W = u10Var;
        this.V = z;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        u10 u10Var = this.W;
        boolean z = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                u10Var.getClass();
                xq7.I(u10Var, new q10(z, u10Var, fFloatValue, null));
                break;
            case 1:
                gr3 gr3Var = (gr3) obj;
                gr3Var.getClass();
                u10Var.getClass();
                if (!z) {
                    xq7.I(u10Var, new t10(u10Var, gr3Var, null, 1));
                } else {
                    xq7.I(u10Var, new t10(u10Var, gr3Var, null, 0));
                }
                break;
            case 2:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                u10Var.getClass();
                if (!z) {
                    xq7.I(u10Var, new p10(u10Var, er3Var, null, 3));
                } else {
                    xq7.I(u10Var, new p10(u10Var, er3Var, null, 2));
                }
                break;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                ft2 ft2Var = pq3.f0;
                if (!z) {
                    pq3 pq3Var = (pq3) ft2Var.get(iIntValue);
                    u10Var.getClass();
                    pq3Var.getClass();
                    xq7.I(u10Var, new s10(u10Var, pq3Var, null, 1));
                } else {
                    pq3 pq3Var2 = (pq3) ft2Var.get(iIntValue);
                    u10Var.getClass();
                    pq3Var2.getClass();
                    xq7.I(u10Var, new s10(u10Var, pq3Var2, null, 0));
                }
                break;
            case 4:
                u10Var.s(z, ((Boolean) obj).booleanValue());
                break;
            case 5:
                int iIntValue2 = ((Integer) obj).intValue();
                if (!z) {
                    u10Var.getClass();
                    xq7.I(u10Var, new j10(u10Var, iIntValue2, null, 9));
                } else {
                    u10Var.getClass();
                    xq7.I(u10Var, new j10(u10Var, iIntValue2, null, 8));
                }
                break;
            default:
                jq3 jq3Var = (jq3) obj;
                jq3Var.getClass();
                u10 u10Var2 = this.W;
                u10Var2.getClass();
                xq7.I(u10Var2, new r10(this.V, u10Var2, jq3Var, null, 0));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ rs4(boolean z, u10 u10Var, int i) {
        this.U = i;
        this.V = z;
        this.W = u10Var;
    }
}
