package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lp2 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ ln2 W;

    public /* synthetic */ lp2(ln2 ln2Var, boolean z) {
        this.U = 3;
        this.W = ln2Var;
        this.V = z;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Object value;
        nv2 nv2VarA;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        ln2 ln2Var = this.W;
        switch (i) {
            case 0:
                gr3 gr3Var = (gr3) obj;
                gr3Var.getClass();
                if (!z) {
                    xq7.I(ln2Var, new hn2(ln2Var, gr3Var, null, 1));
                } else {
                    xq7.I(ln2Var, new hn2(ln2Var, gr3Var, null, 0));
                }
                break;
            case 1:
                er3 er3Var = (er3) obj;
                er3Var.getClass();
                if (!z) {
                    xq7.I(ln2Var, new in2(ln2Var, er3Var, null, 1));
                } else {
                    xq7.I(ln2Var, new in2(ln2Var, er3Var, null, 0));
                }
                break;
            case 2:
                int iIntValue = ((Integer) obj).intValue();
                ft2 ft2Var = pq3.f0;
                if (!z) {
                    pq3 pq3Var = (pq3) ft2Var.get(iIntValue);
                    pq3Var.getClass();
                    xq7.I(ln2Var, new gn2(ln2Var, pq3Var, null, 1));
                } else {
                    pq3 pq3Var2 = (pq3) ft2Var.get(iIntValue);
                    pq3Var2.getClass();
                    xq7.I(ln2Var, new gn2(ln2Var, pq3Var2, null, 0));
                }
                break;
            default:
                jq3 jq3Var = ((Boolean) obj).booleanValue() ? jq3.V : jq3.U;
                tz6 tz6Var = ln2Var.j;
                do {
                    value = tz6Var.getValue();
                    nv2 nv2Var = (nv2) value;
                    if (z) {
                        nv2VarA = nv2.a(nv2Var, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, null, 0L, 0L, false, false, jq3Var, null, 805306367);
                    } else {
                        jq3 jq3Var2 = jq3Var;
                        nv2VarA = nv2.a(nv2Var, null, null, null, null, 0L, 0L, 0L, 0L, false, false, false, false, 0, 0, null, null, null, null, 0L, 0L, false, false, null, jq3Var2, 536870911);
                        jq3Var = jq3Var2;
                    }
                } while (!tz6Var.j(value, nv2VarA));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ lp2(boolean z, ln2 ln2Var, int i) {
        this.U = i;
        this.V = z;
        this.W = ln2Var;
    }
}
