package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ j21 V;

    public /* synthetic */ c41(t41 t41Var, j21 j21Var, int i) {
        this.U = i;
        this.V = j21Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        j21 j21Var = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("SELECT MAX(position) FROM carditem WHERE card_is_dynamic = false AND gesture = ?");
                try {
                    s96VarR0.s(t41.g(j21Var), 1);
                    return Integer.valueOf(s96VarR0.m0() ? (int) s96VarR0.getLong(0) : 0);
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96Var.getClass();
                s96 s96VarR1 = l96Var.r0("SELECT COUNT(*) FROM carditem WHERE card_is_dynamic = false AND gesture = ?");
                try {
                    s96VarR1.s(t41.g(j21Var), 1);
                    return Integer.valueOf(s96VarR1.m0() ? (int) s96VarR1.getLong(0) : 0);
                } finally {
                    s96VarR1.close();
                }
            default:
                l96Var.getClass();
                s96 s96VarR2 = l96Var.r0("UPDATE carditem SET is_start_position = false WHERE gesture = ?");
                try {
                    s96VarR2.s(t41.g(j21Var), 1);
                    s96VarR2.m0();
                    return mm7.a;
                } finally {
                    s96VarR2.close();
                }
        }
    }
}
