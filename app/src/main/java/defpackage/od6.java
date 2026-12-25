package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class od6 implements u13 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public od6(oy4 oy4Var, h26 h26Var, h26 h26Var2, g26 g26Var, gi5 gi5Var, fi5 fi5Var, fi5 fi5Var2) {
        this.V = oy4Var;
        this.W = h26Var;
        this.X = h26Var2;
        this.Y = g26Var;
        this.Z = gi5Var;
        this.a0 = fi5Var;
        this.b0 = fi5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x010b  */
    /* JADX WARN: Code duplicated, block: B:37:0x010f  */
    /* JADX WARN: Code duplicated, block: B:41:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x012c  */
    /* JADX WARN: Code duplicated, block: B:44:0x013a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:0x0150  */
    /* JADX WARN: Code duplicated, block: B:48:0x0153  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    @Override // defpackage.u13
    public final Object b(Object obj, rp1 rp1Var) {
        js2 js2Var;
        boolean z;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Z;
        oy4 oy4Var = this.V;
        Object obj3 = this.Y;
        Object obj4 = this.a0;
        Object obj5 = this.b0;
        Object obj6 = this.W;
        Object obj7 = this.X;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) obj2;
                ch5 ch5Var = (ch5) obj;
                lj ljVar = (lj) obj3;
                js2 js2Var2 = (js2) ch5Var.U;
                boolean zBooleanValue = ((Boolean) ch5Var.V).booleanValue();
                rp1 rp1Var2 = null;
                if (js2Var2 == js2.W && !zBooleanValue) {
                    uz4 uz4VarA = ((q05) obj6).a();
                    if (!oz3.d(uz4VarA != null ? uz4VarA.Z : null, ((uz4) obj7).Z)) {
                        js2Var = js2.V;
                        if (js2Var2 == js2Var) {
                            float f = pd6.a;
                            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                                if (js2Var2 == js2Var) {
                                    float f2 = pd6.a;
                                    if (((Boolean) oy4Var.getValue()).booleanValue()) {
                                        oy4Var.setValue(Boolean.FALSE);
                                        if (((Number) ljVar.e()).floatValue() >= 1.0f) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            float[] fArr = (float[]) obj4;
                                            fArr[0] = 0.88f;
                                            fArr[1] = 0.0f;
                                            fArr[2] = -pd6.c(1.0f);
                                        }
                                        t7a.e(gr1Var, null, null, new m10(z, ljVar, (ey) obj5, rp1Var2, 13), 3);
                                    }
                                }
                            } else if (js2Var2 == js2Var) {
                                float f3 = pd6.a;
                                if (((Boolean) oy4Var.getValue()).booleanValue()) {
                                    oy4Var.setValue(Boolean.FALSE);
                                    if (((Number) ljVar.e()).floatValue() >= 1.0f) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        float[] fArr2 = (float[]) obj4;
                                        fArr2[0] = 0.88f;
                                        fArr2[1] = 0.0f;
                                        fArr2[2] = -pd6.c(1.0f);
                                    }
                                    t7a.e(gr1Var, null, null, new m10(z, ljVar, (ey) obj5, rp1Var2, 13), 3);
                                }
                            }
                        } else if (js2Var2 == js2Var) {
                            float f4 = pd6.a;
                            if (((Boolean) oy4Var.getValue()).booleanValue()) {
                                oy4Var.setValue(Boolean.FALSE);
                                if (((Number) ljVar.e()).floatValue() >= 1.0f) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    float[] fArr3 = (float[]) obj4;
                                    fArr3[0] = 0.88f;
                                    fArr3[1] = 0.0f;
                                    fArr3[2] = -pd6.c(1.0f);
                                }
                                t7a.e(gr1Var, null, null, new m10(z, ljVar, (ey) obj5, rp1Var2, 13), 3);
                            }
                        }
                    } else {
                        float f5 = pd6.a;
                        oy4Var.setValue(Boolean.TRUE);
                        if (((Number) ljVar.e()).floatValue() < 1.0f) {
                            t7a.e(gr1Var, null, null, new qh5(ljVar, null, 10), 3);
                        }
                    }
                } else {
                    js2Var = js2.V;
                    if (js2Var2 == js2Var) {
                        float f6 = pd6.a;
                        if (((Boolean) oy4Var.getValue()).booleanValue() && !zBooleanValue) {
                            t7a.e(gr1Var, null, null, new qh5(ljVar, null, 11), 3);
                        } else if (js2Var2 == js2Var) {
                            float f7 = pd6.a;
                            if (((Boolean) oy4Var.getValue()).booleanValue() && zBooleanValue) {
                                oy4Var.setValue(Boolean.FALSE);
                                if (((Number) ljVar.e()).floatValue() >= 1.0f) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    float[] fArr4 = (float[]) obj4;
                                    fArr4[0] = 0.88f;
                                    fArr4[1] = 0.0f;
                                    fArr4[2] = -pd6.c(1.0f);
                                }
                                t7a.e(gr1Var, null, null, new m10(z, ljVar, (ey) obj5, rp1Var2, 13), 3);
                            }
                        }
                    } else if (js2Var2 == js2Var) {
                        float f8 = pd6.a;
                        if (((Boolean) oy4Var.getValue()).booleanValue()) {
                            oy4Var.setValue(Boolean.FALSE);
                            if (((Number) ljVar.e()).floatValue() >= 1.0f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                float[] fArr5 = (float[]) obj4;
                                fArr5[0] = 0.88f;
                                fArr5[1] = 0.0f;
                                fArr5[2] = -pd6.c(1.0f);
                            }
                            t7a.e(gr1Var, null, null, new m10(z, ljVar, (ey) obj5, rp1Var2, 13), 3);
                        }
                    }
                }
                break;
            default:
                ij7 ij7Var = (ij7) obj;
                h26 h26Var = (h26) obj7;
                h26 h26Var2 = (h26) obj6;
                fi5 fi5Var = (fi5) obj5;
                fi5 fi5Var2 = (fi5) obj4;
                g26 g26Var = (g26) obj3;
                int iIntValue = ((Number) ij7Var.U).intValue();
                int iIntValue2 = ((Number) ij7Var.V).intValue();
                if (((Boolean) ij7Var.W).booleanValue()) {
                    oy4Var.setValue(Boolean.TRUE);
                    int i2 = h26Var2.U;
                    float f9 = ((iIntValue > i2 ? 24.0f : iIntValue < i2 ? -24.0f : iIntValue2 - h26Var.U) * 0.18f) + (g26Var.U * 0.82f);
                    g26Var.U = f9;
                    float fAbs = Math.abs(f9);
                    if (fAbs > 2.5f) {
                        ((gi5) obj2).i(g26Var.U <= 0.0f ? -1 : 1);
                        float fB = xu9.b((fAbs - 2.5f) * Math.signum(g26Var.U) * 0.4f, -8.0f, 8.0f);
                        fi5Var2.k(fB);
                        fi5Var.k(xu9.b(Math.abs(fB) / 12.0f, 0.0f, 1.0f));
                    } else {
                        fi5Var2.k(0.0f);
                        fi5Var.k(0.0f);
                    }
                } else {
                    g26Var.U = 0.0f;
                    fi5Var2.k(0.0f);
                    fi5Var.k(0.0f);
                }
                h26Var2.U = iIntValue;
                h26Var.U = iIntValue2;
                break;
        }
        return mm7Var;
    }

    public od6(q05 q05Var, uz4 uz4Var, lj ljVar, gr1 gr1Var, float[] fArr, oy4 oy4Var, ey eyVar) {
        this.W = q05Var;
        this.X = uz4Var;
        this.Y = ljVar;
        this.Z = gr1Var;
        this.a0 = fArr;
        this.V = oy4Var;
        this.b0 = eyVar;
    }
}
