package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yt0 implements z83 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ a07 c0;
    public final /* synthetic */ Object d0;

    public /* synthetic */ yt0(float f, x16 x16Var, x16 x16Var2, tw6 tw6Var, h26 h26Var, dt7 dt7Var, oy4 oy4Var, fi5 fi5Var, gi5 gi5Var) {
        this.Y = f;
        this.V = x16Var;
        this.W = x16Var2;
        this.d0 = tw6Var;
        this.Z = h26Var;
        this.a0 = dt7Var;
        this.X = oy4Var;
        this.b0 = fi5Var;
        this.c0 = gi5Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        float fMin;
        int i = this.U;
        oy4 oy4Var = this.X;
        mm7 mm7Var = mm7.a;
        a07 a07Var = this.c0;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.d0;
        Object obj6 = this.W;
        Object obj7 = this.V;
        switch (i) {
            case 0:
                i26 i26Var = (i26) obj7;
                g26 g26Var = (g26) obj6;
                rl5 rl5Var = (rl5) obj5;
                oy4 oy4Var2 = (oy4) obj4;
                rz5 rz5Var = (rz5) obj3;
                float[] fArr = (float[]) obj2;
                hi5 hi5Var = (hi5) a07Var;
                long jLongValue = ((Long) obj).longValue();
                long j = i26Var.U;
                fMin = j >= 0 ? Math.min((jLongValue - j) / 1.0E9f, 0.05f) : 0.0f;
                i26Var.U = jLongValue;
                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                    float f = (18.0f * fMin) + g26Var.U;
                    g26Var.U = f;
                    int i2 = (int) f;
                    if (i2 > 0) {
                        g26Var.U = f - i2;
                        waa.c(oy4Var2, rz5Var, fArr, this.Y, rl5Var, i2, 0.1f, 0.4f, 0.7f, 1.2f, 0.15f);
                    }
                }
                float[] fArr2 = rl5Var.f;
                float[] fArr3 = rl5Var.e;
                float[] fArr4 = rl5Var.b;
                float[] fArr5 = rl5Var.a;
                float fExp = (float) Math.exp((-2.4f) * fMin);
                int i3 = 0;
                while (true) {
                    int i4 = rl5Var.l;
                    if (i3 >= i4) {
                        hi5Var.j(jLongValue);
                        break;
                    } else {
                        float[] fArr6 = rl5Var.g;
                        float f2 = fArr6[i3] + fMin;
                        fArr6[i3] = f2;
                        float[] fArr7 = rl5Var.h;
                        if (f2 >= fArr7[i3]) {
                            int i5 = i4 - 1;
                            rl5Var.l = i5;
                            if (i3 != i5) {
                                fArr5[i3] = fArr5[i5];
                                fArr4[i3] = fArr4[i5];
                                float[] fArr8 = rl5Var.c;
                                fArr8[i3] = fArr8[i5];
                                float[] fArr9 = rl5Var.d;
                                fArr9[i3] = fArr9[i5];
                                fArr3[i3] = fArr3[i5];
                                fArr2[i3] = fArr2[i5];
                                fArr6[i3] = fArr6[i5];
                                fArr7[i3] = fArr7[i5];
                                int[] iArr = rl5Var.i;
                                iArr[i3] = iArr[i5];
                                int[] iArr2 = rl5Var.j;
                                iArr2[i3] = iArr2[i5];
                                int[] iArr3 = rl5Var.k;
                                iArr3[i3] = iArr3[i5];
                            }
                        } else {
                            fArr3[i3] = fArr3[i3] * fExp;
                            fArr2[i3] = fArr2[i3] * fExp;
                            fArr5[i3] = (fArr3[i3] * fMin) + fArr5[i3];
                            fArr4[i3] = (fArr2[i3] * fMin) + fArr4[i3];
                            i3++;
                        }
                    }
                }
                break;
            case 1:
                i26 i26Var2 = (i26) obj7;
                g26 g26Var2 = (g26) obj6;
                ri5 ri5Var = (ri5) obj5;
                oy4 oy4Var3 = (oy4) obj4;
                rz5 rz5Var2 = (rz5) obj3;
                float[] fArr10 = (float[]) obj2;
                hi5 hi5Var2 = (hi5) a07Var;
                long jLongValue2 = ((Long) obj).longValue();
                long j2 = i26Var2.U;
                fMin = j2 >= 0 ? Math.min((jLongValue2 - j2) / 1.0E9f, 0.05f) : 0.0f;
                i26Var2.U = jLongValue2;
                ns1 ns1Var = vz0.a;
                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                    float f3 = (45.0f * fMin) + g26Var2.U;
                    g26Var2.U = f3;
                    int i6 = (int) f3;
                    if (i6 > 0) {
                        g26Var2.U = f3 - i6;
                        vz0.a(this.Y, oy4Var3, rz5Var2, fArr10, ri5Var, i6, 0.1f, 0.45f, 0.7f, 1.3f);
                    }
                }
                float[] fArr11 = ri5Var.f;
                float[] fArr12 = ri5Var.e;
                float[] fArr13 = ri5Var.b;
                float[] fArr14 = ri5Var.a;
                float fExp2 = (float) Math.exp((-2.4f) * fMin);
                int i7 = 0;
                while (true) {
                    int i8 = ri5Var.m;
                    if (i7 >= i8) {
                        hi5Var2.j(jLongValue2);
                        break;
                    } else {
                        float[] fArr15 = ri5Var.g;
                        float f4 = fArr15[i7] + fMin;
                        fArr15[i7] = f4;
                        float[] fArr16 = ri5Var.h;
                        if (f4 >= fArr16[i7]) {
                            int i9 = i8 - 1;
                            ri5Var.m = i9;
                            if (i7 != i9) {
                                fArr14[i7] = fArr14[i9];
                                fArr13[i7] = fArr13[i9];
                                float[] fArr17 = ri5Var.c;
                                fArr17[i7] = fArr17[i9];
                                float[] fArr18 = ri5Var.d;
                                fArr18[i7] = fArr18[i9];
                                fArr12[i7] = fArr12[i9];
                                fArr11[i7] = fArr11[i9];
                                fArr15[i7] = fArr15[i9];
                                fArr16[i7] = fArr16[i9];
                                float[] fArr19 = ri5Var.i;
                                fArr19[i7] = fArr19[i9];
                                float[] fArr20 = ri5Var.j;
                                fArr20[i7] = fArr20[i9];
                                float[] fArr21 = ri5Var.k;
                                fArr21[i7] = fArr21[i9];
                                int[] iArr4 = ri5Var.l;
                                iArr4[i7] = iArr4[i9];
                            }
                        } else {
                            fArr12[i7] = fArr12[i7] * fExp2;
                            fArr11[i7] = fArr11[i7] * fExp2;
                            fArr14[i7] = (fArr12[i7] * fMin) + fArr14[i7];
                            fArr13[i7] = (fArr11[i7] * fMin) + fArr13[i7];
                            i7++;
                        }
                    }
                }
                break;
            default:
                lq5 lq5Var = (lq5) obj;
                he6.z(this.Y, (x16) obj7, (x16) obj6, (tw6) obj5, (h26) obj4, (dt7) obj3, this.X, (fi5) obj2, (gi5) a07Var, Float.intBitsToFloat((int) (lq5Var.c & 4294967295L)));
                lq5Var.a();
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ yt0(i26 i26Var, g26 g26Var, ri5 ri5Var, oy4 oy4Var, float f, oy4 oy4Var2, rz5 rz5Var, float[] fArr, hi5 hi5Var) {
        this.V = i26Var;
        this.W = g26Var;
        this.d0 = ri5Var;
        this.X = oy4Var;
        this.Y = f;
        this.Z = oy4Var2;
        this.a0 = rz5Var;
        this.b0 = fArr;
        this.c0 = hi5Var;
    }

    public /* synthetic */ yt0(i26 i26Var, g26 g26Var, rl5 rl5Var, oy4 oy4Var, oy4 oy4Var2, rz5 rz5Var, float[] fArr, float f, hi5 hi5Var) {
        this.V = i26Var;
        this.W = g26Var;
        this.d0 = rl5Var;
        this.X = oy4Var;
        this.Z = oy4Var2;
        this.a0 = rz5Var;
        this.b0 = fArr;
        this.Y = f;
        this.c0 = hi5Var;
    }
}
