package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;
    public final /* synthetic */ long W;

    public /* synthetic */ p41(String str, long j, int i) {
        this.U = i;
        this.V = str;
        this.W = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.W;
        String str = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET barcode_barcode = ? WHERE card_id =?");
                try {
                    s96VarR0.s(str, 1);
                    s96VarR0.k(2, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96Var.getClass();
                s96 s96VarR1 = l96Var.r0("UPDATE carditem SET barcode_label = ? WHERE card_id =?");
                try {
                    s96VarR1.s(str, 1);
                    s96VarR1.k(2, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            default:
                l96Var.getClass();
                s96 s96VarR2 = l96Var.r0("DELETE FROM unselectedapp WHERE package_name = ? AND card_id = ?");
                try {
                    s96VarR2.s(str, 1);
                    s96VarR2.k(2, j);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
        }
    }
}
