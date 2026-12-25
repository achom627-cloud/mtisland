package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y4 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ r5 V;

    public /* synthetic */ y4(r5 r5Var, int i) {
        this.U = i;
        this.V = r5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = null;
        boolean z = true;
        char c = 1;
        r5 r5Var = this.V;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (i) {
            case 0:
                xq7.I(r5Var, new p5(r5Var, "", rp1Var, c == true ? 1 : 0));
                xq7.I(r5Var, new o5(r5Var, objArr2 == true ? 1 : 0, rp1Var, objArr == true ? 1 : 0));
                break;
            default:
                xq7.I(r5Var, new o5(r5Var, z, rp1Var, i2));
                break;
        }
        return mm7Var;
    }
}
