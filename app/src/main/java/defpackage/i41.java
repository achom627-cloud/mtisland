package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;

    public /* synthetic */ i41(int i, long j, boolean z) {
        this.U = i;
        this.V = z;
        this.W = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        long j = this.W;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        switch (i) {
            case 0:
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET minimized_use_own_settings= ? WHERE card_id =?");
                try {
                    s96VarR0.k(1, z ? 1L : 0L);
                    s96VarR0.k(2, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("UPDATE carditem SET card_vibration_enabled= ? WHERE card_id =?");
                try {
                    s96VarR1.k(1, z ? 1L : 0L);
                    s96VarR1.k(2, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 2:
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                s96 s96VarR2 = l96Var3.r0("UPDATE carditem SET slider_hide_volume= ? WHERE card_id =?");
                try {
                    s96VarR2.k(1, z ? 1L : 0L);
                    s96VarR2.k(2, j);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 3:
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                s96 s96VarR3 = l96Var4.r0("UPDATE carditem SET charge_show_f= ? WHERE card_id =?");
                try {
                    s96VarR3.k(1, z ? 1L : 0L);
                    s96VarR3.k(2, j);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 4:
                l96 l96Var5 = (l96) obj;
                l96Var5.getClass();
                s96 s96VarR4 = l96Var5.r0("UPDATE carditem SET player_capsule_use_cover_colors = ? WHERE card_id =?");
                try {
                    s96VarR4.k(1, z ? 1L : 0L);
                    s96VarR4.k(2, j);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 5:
                l96 l96Var6 = (l96) obj;
                l96Var6.getClass();
                s96 s96VarR5 = l96Var6.r0("UPDATE carditem SET player_use_cover_colors = ? WHERE card_id =?");
                try {
                    s96VarR5.k(1, z ? 1L : 0L);
                    s96VarR5.k(2, j);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
            case 6:
                l96 l96Var7 = (l96) obj;
                l96Var7.getClass();
                s96 s96VarR6 = l96Var7.r0("UPDATE carditem SET player_card_cover_app_icon= ? WHERE card_id =?");
                try {
                    s96VarR6.k(1, z ? 1L : 0L);
                    s96VarR6.k(2, j);
                    s96VarR6.m0();
                    return mm7Var;
                } finally {
                    s96VarR6.close();
                }
            case 7:
                l96 l96Var8 = (l96) obj;
                l96Var8.getClass();
                s96 s96VarR7 = l96Var8.r0("UPDATE carditem SET player_capsule_right_use_cover_colors = ? WHERE card_id =?");
                try {
                    s96VarR7.k(1, z ? 1L : 0L);
                    s96VarR7.k(2, j);
                    s96VarR7.m0();
                    return mm7Var;
                } finally {
                    s96VarR7.close();
                }
            case 8:
                l96 l96Var9 = (l96) obj;
                l96Var9.getClass();
                s96 s96VarR8 = l96Var9.r0("UPDATE carditem SET player_flip_cover= ? WHERE card_id =?");
                try {
                    s96VarR8.k(1, z ? 1L : 0L);
                    s96VarR8.k(2, j);
                    s96VarR8.m0();
                    return mm7Var;
                } finally {
                    s96VarR8.close();
                }
            case 9:
                l96 l96Var10 = (l96) obj;
                l96Var10.getClass();
                s96 s96VarR9 = l96Var10.r0("UPDATE carditem SET player_rotate_cover= ? WHERE card_id =?");
                try {
                    s96VarR9.k(1, z ? 1L : 0L);
                    s96VarR9.k(2, j);
                    s96VarR9.m0();
                    return mm7Var;
                } finally {
                    s96VarR9.close();
                }
            case 10:
                l96 l96Var11 = (l96) obj;
                l96Var11.getClass();
                s96 s96VarR10 = l96Var11.r0("UPDATE carditem SET player_card_equalizer_animation= ? WHERE card_id =?");
                try {
                    s96VarR10.k(1, z ? 1L : 0L);
                    s96VarR10.k(2, j);
                    s96VarR10.m0();
                    return mm7Var;
                } finally {
                    s96VarR10.close();
                }
            case 11:
                l96 l96Var12 = (l96) obj;
                l96Var12.getClass();
                s96 s96VarR11 = l96Var12.r0("UPDATE carditem SET player_card_app_name= ? WHERE card_id =?");
                try {
                    s96VarR11.k(1, z ? 1L : 0L);
                    s96VarR11.k(2, j);
                    s96VarR11.m0();
                    return mm7Var;
                } finally {
                    s96VarR11.close();
                }
            case 12:
                l96 l96Var13 = (l96) obj;
                l96Var13.getClass();
                s96 s96VarR12 = l96Var13.r0("UPDATE carditem SET shortcuts_collapse_on_click = ? WHERE card_id =?");
                try {
                    s96VarR12.k(1, z ? 1L : 0L);
                    s96VarR12.k(2, j);
                    s96VarR12.m0();
                    return mm7Var;
                } finally {
                    s96VarR12.close();
                }
            case 13:
                l96 l96Var14 = (l96) obj;
                l96Var14.getClass();
                s96 s96VarR13 = l96Var14.r0("UPDATE carditem SET barcode_flip_barcode= ? WHERE card_id =?");
                try {
                    s96VarR13.k(1, z ? 1L : 0L);
                    s96VarR13.k(2, j);
                    s96VarR13.m0();
                    return mm7Var;
                } finally {
                    s96VarR13.close();
                }
            case 14:
                l96 l96Var15 = (l96) obj;
                l96Var15.getClass();
                s96 s96VarR14 = l96Var15.r0("UPDATE carditem SET card_is_enabled = ? WHERE card_id =?");
                try {
                    s96VarR14.k(1, z ? 1L : 0L);
                    s96VarR14.k(2, j);
                    s96VarR14.m0();
                    return mm7Var;
                } finally {
                    s96VarR14.close();
                }
            case 15:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                if (z) {
                    float f = (-lj2Var.C(nh5.c + dj6.k)) / 2.0f;
                    int i2 = st6.a;
                    float fC = lj2Var.C(48.0f) * 0.8f;
                    lj2Var.r0(this.W, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - fC) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) + fC) / 2.0f)) & 4294967295L), lj2Var.C(2.0f), (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                }
                return mm7Var;
            case 16:
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                if (z) {
                    float f2 = (-lj2Var2.C(dj6.g + dj6.k)) / 2.0f;
                    int i3 = st6.a;
                    float fC2 = lj2Var2.C(56.0f);
                    float f3 = 0.8f * fC2;
                    lj2Var2.r0(this.W, (((long) Float.floatToRawIntBits((fC2 - f3) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), (Float.floatToRawIntBits(f2) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fC2 + f3) / 2.0f))), lj2Var2.C(dj6.l), (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                }
                return mm7Var;
            case 17:
                l96 l96Var16 = (l96) obj;
                l96Var16.getClass();
                s96 s96VarR15 = l96Var16.r0("UPDATE shortcut SET vibration = ? WHERE id =? ");
                try {
                    s96VarR15.k(1, z ? 1L : 0L);
                    s96VarR15.k(2, j);
                    s96VarR15.m0();
                    return mm7Var;
                } finally {
                    s96VarR15.close();
                }
            default:
                l96 l96Var17 = (l96) obj;
                l96Var17.getClass();
                s96 s96VarR16 = l96Var17.r0("UPDATE shortcut SET collapse_on_click = ? WHERE id =?");
                try {
                    s96VarR16.k(1, z ? 1L : 0L);
                    s96VarR16.k(2, j);
                    s96VarR16.m0();
                    return mm7Var;
                } finally {
                    s96VarR16.close();
                }
        }
    }
}
