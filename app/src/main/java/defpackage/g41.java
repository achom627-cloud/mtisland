package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ long X;

    public /* synthetic */ g41(long j, boolean z, long j2, int i) {
        this.U = i;
        this.V = j;
        this.W = z;
        this.X = j2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        long j = this.X;
        boolean z = this.W;
        long j2 = this.V;
        l96 l96Var = (l96) obj;
        switch (i) {
            case 0:
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET minimized_right_night_color_id = ? , minimized_right_night_color_is_default =? WHERE card_id =?");
                try {
                    s96VarR0.k(1, j2);
                    s96VarR0.k(2, z ? 1L : 0L);
                    s96VarR0.k(3, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96Var.getClass();
                s96 s96VarR1 = l96Var.r0("UPDATE carditem SET minimized_right_day_color_id = ? , minimized_right_day_color_is_default =? WHERE card_id =?");
                try {
                    s96VarR1.k(1, j2);
                    s96VarR1.k(2, z ? 1L : 0L);
                    s96VarR1.k(3, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 2:
                l96Var.getClass();
                s96 s96VarR2 = l96Var.r0("UPDATE carditem SET minimized_left_night_color_id = ?, minimized_left_night_color_is_default =? WHERE card_id =?");
                try {
                    s96VarR2.k(1, j2);
                    s96VarR2.k(2, z ? 1L : 0L);
                    s96VarR2.k(3, j);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 3:
                l96Var.getClass();
                s96 s96VarR3 = l96Var.r0("UPDATE carditem SET timer_color_combination_two_id = ? , timer_color_combination_two_is_default = ? WHERE card_id =?");
                try {
                    s96VarR3.k(1, j2);
                    s96VarR3.k(2, z ? 1L : 0L);
                    s96VarR3.k(3, j);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 4:
                l96Var.getClass();
                s96 s96VarR4 = l96Var.r0("UPDATE carditem SET toggle_color_combination_id= ? , toggle_color_is_default = ? WHERE card_id =?");
                try {
                    s96VarR4.k(1, j2);
                    s96VarR4.k(2, z ? 1L : 0L);
                    s96VarR4.k(3, j);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 5:
                l96Var.getClass();
                s96 s96VarR5 = l96Var.r0("UPDATE carditem SET shortcuts_color_combination_id = ? , shortcuts_color_is_default = ? WHERE card_id =?");
                try {
                    s96VarR5.k(1, j2);
                    s96VarR5.k(2, z ? 1L : 0L);
                    s96VarR5.k(3, j);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
            case 6:
                l96Var.getClass();
                s96 s96VarR6 = l96Var.r0("UPDATE carditem SET timer_color_combination_one_id = ? , timer_color_combination_one_is_default = ? WHERE card_id =?");
                try {
                    s96VarR6.k(1, j2);
                    s96VarR6.k(2, z ? 1L : 0L);
                    s96VarR6.k(3, j);
                    s96VarR6.m0();
                    return mm7Var;
                } finally {
                    s96VarR6.close();
                }
            case 7:
                l96Var.getClass();
                s96 s96VarR7 = l96Var.r0("UPDATE carditem SET progress_icon_color_combination_id = ? , progress_icon_color_is_default = ? WHERE card_id =?");
                try {
                    s96VarR7.k(1, j2);
                    s96VarR7.k(2, z ? 1L : 0L);
                    s96VarR7.k(3, j);
                    s96VarR7.m0();
                    return mm7Var;
                } finally {
                    s96VarR7.close();
                }
            case 8:
                l96Var.getClass();
                s96 s96VarR8 = l96Var.r0("UPDATE carditem SET minimized_left_day_color_id = ?, minimized_left_day_color_is_default =? WHERE card_id =?");
                try {
                    s96VarR8.k(1, j2);
                    s96VarR8.k(2, z ? 1L : 0L);
                    s96VarR8.k(3, j);
                    s96VarR8.m0();
                    return mm7Var;
                } finally {
                    s96VarR8.close();
                }
            case 9:
                l96Var.getClass();
                s96 s96VarR9 = l96Var.r0("UPDATE carditem SET slider_color_combination_id= ? , slider_color_is_default = ? WHERE card_id =?");
                try {
                    s96VarR9.k(1, j2);
                    s96VarR9.k(2, z ? 1L : 0L);
                    s96VarR9.k(3, j);
                    s96VarR9.m0();
                    return mm7Var;
                } finally {
                    s96VarR9.close();
                }
            case 10:
                l96Var.getClass();
                s96 s96VarR10 = l96Var.r0("UPDATE carditem SET charge_indicator_color_combination_button_id = ? , charge_indicator_color_combination_button_is_default = ? WHERE card_id =?");
                try {
                    s96VarR10.k(1, j2);
                    s96VarR10.k(2, z ? 1L : 0L);
                    s96VarR10.k(3, j);
                    s96VarR10.m0();
                    return mm7Var;
                } finally {
                    s96VarR10.close();
                }
            case 11:
                l96Var.getClass();
                s96 s96VarR11 = l96Var.r0("UPDATE carditem SET barcode_color_combination_id = ? , barcode_color_is_default = ? WHERE card_id =?");
                try {
                    s96VarR11.k(1, j2);
                    s96VarR11.k(2, z ? 1L : 0L);
                    s96VarR11.k(3, j);
                    s96VarR11.m0();
                    return mm7Var;
                } finally {
                    s96VarR11.close();
                }
            default:
                l96Var.getClass();
                s96 s96VarR12 = l96Var.r0("UPDATE shortcut SET color_combination_id = ? , color_combination_is_default = ? WHERE id =?");
                try {
                    s96VarR12.k(1, j2);
                    s96VarR12.k(2, z ? 1L : 0L);
                    s96VarR12.k(3, j);
                    s96VarR12.m0();
                    return mm7Var;
                } finally {
                    s96VarR12.close();
                }
        }
    }
}
