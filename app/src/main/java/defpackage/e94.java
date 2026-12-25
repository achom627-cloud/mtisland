package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e94 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ g94 V;

    public /* synthetic */ e94(g94 g94Var, int i) {
        this.U = i;
        this.V = g94Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        g94 g94Var = this.V;
        switch (i) {
            case 0:
                k84 k84Var = (k84) g94Var.i0.c();
                int iA = k84Var.a();
                int i2 = 0;
                while (i2 < iA) {
                    if (k84Var.b(i2).equals(obj)) {
                        return Integer.valueOf(i2);
                    }
                    i2++;
                }
                i2 = -1;
                return Integer.valueOf(i2);
            default:
                int iIntValue = ((Integer) obj).intValue();
                k84 k84Var2 = (k84) g94Var.i0.c();
                if (iIntValue < 0 || iIntValue >= k84Var2.a()) {
                    yv3.a("Can't scroll to index " + iIntValue + ", it is out of bounds [0, " + k84Var2.a() + ")");
                }
                t7a.e(g94Var.L0(), null, null, new e10(g94Var, iIntValue, (rp1) null, 8), 3);
                return Boolean.TRUE;
        }
    }
}
