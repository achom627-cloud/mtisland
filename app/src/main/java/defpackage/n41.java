package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ long W;

    public /* synthetic */ n41(float f, long j, int i) {
        this.U = i;
        this.V = f;
        this.W = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        w64 w64Var;
        w64 w64Var2;
        int i = this.U;
        long j = this.W;
        mm7 mm7Var = mm7.a;
        float f = this.V;
        switch (i) {
            case 0:
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET minimized_left_anim_speed= ? WHERE card_id =?");
                try {
                    s96VarR0.f(f, 1);
                    s96VarR0.k(2, j);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("UPDATE carditem SET minimized_right_anim_speed= ? WHERE card_id =?");
                try {
                    s96VarR1.f(f, 1);
                    s96VarR1.k(2, j);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 2:
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                s96 s96VarR2 = l96Var3.r0("UPDATE carditem SET player_card_background_blur= ? WHERE card_id =?");
                try {
                    s96VarR2.f(f, 1);
                    s96VarR2.k(2, j);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 3:
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                s96 s96VarR3 = l96Var4.r0("UPDATE carditem SET player_card_background_alpha= ? WHERE card_id =?");
                try {
                    s96VarR3.f(f, 1);
                    s96VarR3.k(2, j);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 4:
                l96 l96Var5 = (l96) obj;
                l96Var5.getClass();
                s96 s96VarR4 = l96Var5.r0("UPDATE carditem SET shortcuts_scale = ? WHERE card_id =?");
                try {
                    s96VarR4.f(f, 1);
                    s96VarR4.k(2, j);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 5:
                lj2 lj2Var = (lj2) obj;
                float fC = lj2Var.C(f);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(lj2Var.C(f) / 2.0f)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                float fC2 = lj2Var.C(f) / 2.0f;
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat);
                lj2Var.r0(this.W, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fC2)) & 4294967295L) | (jFloatToRawIntBits2 << 32), fC, (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                return mm7Var;
            case 6:
                oc0 oc0Var = (oc0) obj;
                oc0Var.getClass();
                return oc0Var.a(new n41(j, xu9.b(f, 0.0f, 1.0f), 7));
            case 7:
                w64 w64Var3 = (w64) obj;
                w64Var3.getClass();
                cm0 cm0Var = w64Var3.U;
                w64Var3.a();
                if (Build.VERSION.SDK_INT < 33) {
                    long j2 = ef1.j;
                    long j3 = this.W;
                    if (ef1.d(j3, j2)) {
                        w64Var = w64Var3;
                    } else {
                        w64Var = w64Var3;
                        lj2.x0(w64Var, j3, 0L, 0L, 0.0f, null, 5, 62);
                    }
                    lj2.h0(w64Var, new lz5(qz8.l(new ef1(ef1.b(f * 0.35f, ef1.e)), new ef1(ef1.i)), null, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() >> 32)) * 0.2f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)) * 0.15f)) & 4294967295L), ht6.d(cm0Var.d()) * 0.7f), 0L, 0L, 0.0f, null, 9, 62);
                }
                return mm7Var;
            case 8:
                w64 w64Var4 = (w64) obj;
                w64Var4.getClass();
                cm0 cm0Var2 = w64Var4.U;
                w64Var4.a();
                if (Build.VERSION.SDK_INT < 33) {
                    if (ef1.d(j, ef1.j)) {
                        w64Var2 = w64Var4;
                    } else {
                        w64Var2 = w64Var4;
                        lj2.x0(w64Var2, ef1.b(ef1.e(j) * 0.3f, j), 0L, 0L, 0.0f, null, 9, 62);
                    }
                    w64 w64Var5 = w64Var2;
                    lj2.h0(w64Var5, new lz5(qz8.l(new ef1(ef1.b(f * 0.35f, ef1.e)), new ef1(ef1.i)), null, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var2.d() >> 32)) * 0.2f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var2.d() & 4294967295L)) * 0.15f)) & 4294967295L), ht6.d(cm0Var2.d()) * 0.7f), 0L, 0L, 0.0f, null, 9, 62);
                }
                return mm7Var;
            case 9:
                w64 w64Var6 = (w64) obj;
                w64Var6.getClass();
                w64Var6.a();
                float fC3 = w64Var6.C(f);
                cm0 cm0Var3 = w64Var6.U;
                float fC4 = w64Var6.C(((w64Var6.F0(Float.intBitsToFloat((int) (cm0Var3.d() & 4294967295L))) - 8.0f) * 0.6f) + 4.0f);
                float f2 = fC3 / 2.0f;
                w64Var6.r0(this.W, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(fC4)) & 4294967295L), (((long) Float.floatToRawIntBits(fC4)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (cm0Var3.d() >> 32)) - f2) << 32), fC3, (480 & 16) != 0 ? 0 : 1, (480 & 256) != 0 ? 3 : 0);
                return mm7Var;
            case 10:
                long j4 = this.W;
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                float fC5 = lj2Var2.C(20.0f);
                float fC6 = lj2Var2.C(34.0f);
                float fC7 = lj2Var2.C(2.5f);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var2.d0() >> 32)) - (fC5 / 2.0f);
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (lj2Var2.d0() & 4294967295L)) - (fC6 / 2.0f);
                long jD0 = lj2Var2.d0();
                ic1 ic1VarJ = lj2Var2.J();
                long jY = ic1VarJ.y();
                ic1VarJ.q().m();
                try {
                    ((i36) ic1VarJ.V).R(f, jD0);
                    long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32);
                    long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fC5)) << 32) | (((long) Float.floatToRawIntBits(fC6)) & 4294967295L);
                    float fC8 = lj2Var2.C(5.0f);
                    lj2.K(lj2Var2, j4, jFloatToRawIntBits3, jFloatToRawIntBits4, (((long) Float.floatToRawIntBits(fC8)) << 32) | (((long) Float.floatToRawIntBits(fC8)) & 4294967295L), new a37(fC7, 0.0f, 0, 0, 30), 0.0f, 224);
                    lj2.x(lj2Var2, j4, fC7 * 0.7f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var2.d0() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((fC7 * 2.6f) + fIntBitsToFloat3)) & 4294967295L), null, 0, 120);
                    return mm7Var;
                } finally {
                    uq1.r(ic1VarJ, jY);
                }
            default:
                l96 l96Var6 = (l96) obj;
                l96Var6.getClass();
                s96 s96VarR5 = l96Var6.r0("UPDATE shortcut SET scale = ? WHERE id =?");
                try {
                    s96VarR5.f(f, 1);
                    s96VarR5.k(2, j);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
        }
    }

    public /* synthetic */ n41(long j, float f, int i) {
        this.U = i;
        this.W = j;
        this.V = f;
    }
}
