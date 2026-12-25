package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ pq3 V;
    public final /* synthetic */ long W;

    public /* synthetic */ m41(t41 t41Var, pq3 pq3Var, long j, int i) {
        this.U = i;
        this.V = pq3Var;
        this.W = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.W;
        pq3 pq3Var = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET minimized_right_effect= ? WHERE card_id =?");
                try {
                    s96VarR0.s(t41.p(pq3Var), 1);
                    s96VarR0.k(2, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96Var.getClass();
                s96 s96VarR1 = l96Var.r0("UPDATE carditem SET player_card_background_effect = ? WHERE card_id =?");
                try {
                    s96VarR1.s(t41.p(pq3Var), 1);
                    s96VarR1.k(2, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 2:
                l96Var.getClass();
                s96 s96VarR2 = l96Var.r0("UPDATE carditem SET player_card_cover_effect = ? WHERE card_id =?");
                try {
                    s96VarR2.s(t41.p(pq3Var), 1);
                    s96VarR2.k(2, j);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 3:
                l96Var.getClass();
                s96 s96VarR3 = l96Var.r0("UPDATE carditem SET minimized_left_effect= ? WHERE card_id =?");
                try {
                    s96VarR3.s(t41.p(pq3Var), 1);
                    s96VarR3.k(2, j);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 4:
                l96Var.getClass();
                s96 s96VarR4 = l96Var.r0("UPDATE carditem SET player_card_slider_effect = ? WHERE card_id =?");
                try {
                    s96VarR4.s(t41.p(pq3Var), 1);
                    s96VarR4.k(2, j);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 5:
                l96Var.getClass();
                s96 s96VarR5 = l96Var.r0("UPDATE carditem SET player_card_buttons_effect = ? WHERE card_id =?");
                try {
                    s96VarR5.s(t41.p(pq3Var), 1);
                    s96VarR5.k(2, j);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
            case 6:
                l96Var.getClass();
                s96 s96VarR6 = l96Var.r0("UPDATE carditem SET player_card_text_effect = ? WHERE card_id =?");
                try {
                    s96VarR6.s(t41.p(pq3Var), 1);
                    s96VarR6.k(2, j);
                    s96VarR6.m0();
                    return mm7Var;
                } finally {
                    s96VarR6.close();
                }
            default:
                l96Var.getClass();
                s96 s96VarR7 = l96Var.r0("UPDATE carditem SET shortcuts_icon_effect = ? WHERE card_id =?");
                try {
                    s96VarR7.s(t41.p(pq3Var), 1);
                    s96VarR7.k(2, j);
                    s96VarR7.m0();
                    return mm7Var;
                } finally {
                    s96VarR7.close();
                }
        }
    }
}
