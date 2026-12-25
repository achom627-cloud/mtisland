package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ jq3 V;
    public final /* synthetic */ long W;

    public /* synthetic */ o41(t41 t41Var, jq3 jq3Var, long j, int i) {
        this.U = i;
        this.V = jq3Var;
        this.W = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.W;
        jq3 jq3Var = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET minimized_left_icon_animation= ? WHERE card_id =?");
                try {
                    s96VarR0.s(t41.n(jq3Var), 1);
                    s96VarR0.k(2, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            default:
                l96Var.getClass();
                s96 s96VarR1 = l96Var.r0("UPDATE carditem SET minimized_right_icon_animation= ? WHERE card_id =?");
                try {
                    s96VarR1.s(t41.n(jq3Var), 1);
                    s96VarR1.k(2, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
        }
    }
}
