package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gn0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;

    public /* synthetic */ gn0(int i, long j, long j2) {
        this.U = i;
        this.V = j;
        this.W = j2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        long j = this.W;
        long j2 = this.V;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) * 0.1f;
                float f = 4.0f;
                float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - (3.0f * fIntBitsToFloat)) / 4.0f;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) * 0.88f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) * 0.12f;
                int i2 = 0;
                while (i2 < 4) {
                    int i3 = i2 + 1;
                    float f2 = ((fIntBitsToFloat3 - fIntBitsToFloat4) * i3) / f;
                    long j3 = i2 < 3 ? j2 : j;
                    long jFloatToRawIntBits = Float.floatToRawIntBits((fIntBitsToFloat2 + fIntBitsToFloat) * i2);
                    float f3 = fIntBitsToFloat2;
                    float f4 = f3 / 2.0f;
                    lj2.K(lj2Var, j3, (jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3 - f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), null, 0.0f, 240);
                    fIntBitsToFloat3 = fIntBitsToFloat3;
                    i2 = i3;
                    fIntBitsToFloat = fIntBitsToFloat;
                    fIntBitsToFloat2 = f3;
                    f = 4.0f;
                }
                return mm7Var;
            case 1:
                long j4 = this.W;
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) * 0.14f;
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) * 0.1f;
                float fIntBitsToFloat7 = (Float.intBitsToFloat((int) (lj2Var2.d() >> 32)) - fIntBitsToFloat5) - fIntBitsToFloat6;
                float fIntBitsToFloat8 = Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) * 0.92f;
                float fIntBitsToFloat9 = (Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) - fIntBitsToFloat8) / 2.0f;
                float f5 = 0.32f * fIntBitsToFloat8;
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat9)) & 4294967295L);
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fIntBitsToFloat7)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat8)) & 4294967295L);
                long j5 = this.V;
                lj2.K(lj2Var2, j5, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits2, null, 0.0f, 240);
                float f6 = fIntBitsToFloat7 * 0.66f;
                float fIntBitsToFloat10 = Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L));
                ic1 ic1VarJ = lj2Var2.J();
                long jY = ic1VarJ.y();
                ic1VarJ.q().m();
                try {
                    ((i36) ic1VarJ.V).F(0.0f, 0.0f, f6, fIntBitsToFloat10, 1);
                    lj2.K(lj2Var2, j4, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat9)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat7)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat8)) & 4294967295L), jFloatToRawIntBits2, null, 0.0f, 240);
                    ic1VarJ.q().j();
                    ic1VarJ.H(jY);
                    long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fIntBitsToFloat7 + fIntBitsToFloat6)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var2.d() & 4294967295L)) / 2.0f) - (0.2f * fIntBitsToFloat8))) & 4294967295L);
                    long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat8 * 0.4f)) & 4294967295L);
                    float f7 = fIntBitsToFloat5 / 2.0f;
                    lj2.K(lj2Var2, j5, jFloatToRawIntBits5, jFloatToRawIntBits6, (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), null, 0.0f, 240);
                    return mm7Var;
                } catch (Throwable th) {
                    uq1.r(ic1VarJ, jY);
                    throw th;
                }
            case 2:
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET minimized_right_content_id= ? WHERE card_id =?");
                try {
                    s96VarR0.k(1, j2);
                    s96VarR0.k(2, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 3:
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("UPDATE carditem SET minimized_left_content_id= ? WHERE card_id =?");
                try {
                    s96VarR1.k(1, j2);
                    s96VarR1.k(2, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 4:
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                s96 s96VarR2 = l96Var3.r0("UPDATE carditem SET player_card_disable_duration= ? WHERE card_id =?");
                try {
                    s96VarR2.k(1, j2);
                    s96VarR2.k(2, j);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 5:
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                s96 s96VarR3 = l96Var4.r0("UPDATE carditem SET slider_track_color_combination= ? WHERE card_id =?");
                try {
                    s96VarR3.k(1, j2);
                    s96VarR3.k(2, j);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 6:
                l96 l96Var5 = (l96) obj;
                l96Var5.getClass();
                s96 s96VarR4 = l96Var5.r0("UPDATE carditem SET player_color_combination_id = ? WHERE card_id =?");
                try {
                    s96VarR4.k(1, j2);
                    s96VarR4.k(2, j);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 7:
                l96 l96Var6 = (l96) obj;
                l96Var6.getClass();
                s96 s96VarR5 = l96Var6.r0("UPDATE carditem SET progress_progress_color_combination_id= ? WHERE card_id =?");
                try {
                    s96VarR5.k(1, j2);
                    s96VarR5.k(2, j);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
            case 8:
                l96 l96Var7 = (l96) obj;
                l96Var7.getClass();
                s96 s96VarR6 = l96Var7.r0("UPDATE carditem SET charge_indicator_color_combination_two_id= ? WHERE card_id =?");
                try {
                    s96VarR6.k(1, j2);
                    s96VarR6.k(2, j);
                    s96VarR6.m0();
                    return mm7Var;
                } finally {
                    s96VarR6.close();
                }
            case 9:
                l96 l96Var8 = (l96) obj;
                l96Var8.getClass();
                s96 s96VarR7 = l96Var8.r0("UPDATE carditem SET timer_color_combination_time_id= ? WHERE card_id =?");
                try {
                    s96VarR7.k(1, j2);
                    s96VarR7.k(2, j);
                    s96VarR7.m0();
                    return mm7Var;
                } finally {
                    s96VarR7.close();
                }
            default:
                l96 l96Var9 = (l96) obj;
                l96Var9.getClass();
                s96 s96VarR8 = l96Var9.r0("UPDATE carditem SET charge_indicator_color_combination_one_id= ? WHERE card_id =?");
                try {
                    s96VarR8.k(1, j2);
                    s96VarR8.k(2, j);
                    s96VarR8.m0();
                    return mm7Var;
                } finally {
                    s96VarR8.close();
                }
        }
    }
}
