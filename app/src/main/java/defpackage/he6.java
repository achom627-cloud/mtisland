package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he6 extends f66 implements n93 {
    public lq5 W;
    public h26 X;
    public int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ dt7 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ tw6 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ gi5 f0;
    public final /* synthetic */ fi5 g0;
    public final /* synthetic */ oy4 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public he6(dt7 dt7Var, oy4 oy4Var, tw6 tw6Var, oy4 oy4Var2, gi5 gi5Var, fi5 fi5Var, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = dt7Var;
        this.c0 = oy4Var;
        this.d0 = tw6Var;
        this.e0 = oy4Var2;
        this.f0 = gi5Var;
        this.g0 = fi5Var;
        this.h0 = oy4Var3;
    }

    public static final void z(float f, x16 x16Var, x16 x16Var2, tw6 tw6Var, h26 h26Var, dt7 dt7Var, oy4 oy4Var, fi5 fi5Var, gi5 gi5Var, float f2) {
        int iIntValue;
        float f3 = f2 - f;
        float f4 = x16Var.b;
        float fB = xu9.b(f3, f4, x16Var2.b);
        xy6 xy6Var = ie6.a;
        fi5Var.k(fB);
        float fI = fi5Var.i();
        x16 x16Var3 = (x16) df1.I(h26Var.U, tw6Var);
        Integer numA = kd3.a(tw6Var, ((x16Var3 != null ? x16Var3.d - x16Var3.b : x16Var.d - f4) / 2.0f) + fI);
        if (numA == null || (iIntValue = numA.intValue()) == h26Var.U) {
            return;
        }
        h26Var.U = iIntValue;
        dt7Var.d();
        gi5Var.i(iIntValue);
        ((z83) oy4Var.getValue()).n(numA);
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((he6) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        he6 he6Var = new he6(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
        he6Var.a0 = obj;
        return he6Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x009c  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:49:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x013e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x016d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0172  */
    /* JADX WARN: Code duplicated, block: B:72:0x0181  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[LOOP:0: B:41:0x00e6->B:84:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objB;
        long j;
        int i;
        hr1 hr1Var;
        Object objD;
        lq5 lq5Var;
        int i2;
        Object objF;
        lq5 lq5Var2;
        lq5 lq5Var3;
        oy4 oy4Var;
        x16 x16Var;
        x16 x16Var2;
        float f;
        float fIntBitsToFloat;
        h26 h26Var;
        hr1 hr1Var2;
        long j2;
        yt0 yt0Var;
        h26 h26Var2;
        Iterator it;
        Object obj2;
        lq5 lq5Var4;
        Integer numA;
        Object next;
        k67 k67Var = (k67) this.a0;
        int i3 = this.Z;
        oy4 oy4Var2 = this.h0;
        gi5 gi5Var = this.f0;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var3 = this.c0;
        dt7 dt7Var = this.b0;
        tw6 tw6Var = this.d0;
        hr1 hr1Var3 = hr1.U;
        if (i3 != 0) {
            if (i3 == 1) {
                fy9.e(obj);
                objB = obj;
            } else {
                if (i3 == 2) {
                    i2 = this.Y;
                    lq5 lq5Var5 = this.W;
                    fy9.e(obj);
                    lq5Var = lq5Var5;
                    hr1Var = hr1Var3;
                    j = 4294967295L;
                    objF = obj;
                    lq5Var2 = (lq5) objF;
                    lq5Var3 = lq5Var2;
                    oy4Var = this.e0;
                    if (lq5Var3 == null) {
                        it = k67Var.Z.n0.a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            next = it.next();
                            if (hg9.c(((lq5) next).a, lq5Var.a)) {
                                obj2 = next;
                                break;
                            }
                        }
                        lq5Var4 = (lq5) obj2;
                        if (lq5Var4 != null) {
                            int iIntValue = numA.intValue();
                            dt7Var.e();
                            xy6 xy6Var = ie6.a;
                            gi5Var.i(iIntValue);
                            ((z83) oy4Var.getValue()).n(new Integer(iIntValue));
                            return mm7Var;
                        }
                    } else {
                        x16Var = (x16) df1.H(tw6Var);
                        if (x16Var != null) {
                            if (x16Var.d - x16Var.b <= 0.0f) {
                                x16Var = null;
                            }
                            if (x16Var != null) {
                                x16 x16Var3 = (x16) df1.P(tw6Var);
                                x16Var2 = (x16) df1.I(((Number) oy4Var3.getValue()).intValue(), tw6Var);
                                if (x16Var2 == null) {
                                    x16Var2 = x16Var;
                                }
                                f = x16Var2.b;
                                if (i2 != 0) {
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c & j)) - f;
                                } else {
                                    fIntBitsToFloat = (x16Var2.d - f) / 2.0f;
                                }
                                h26Var = new h26();
                                h26Var.U = ((Number) oy4Var3.getValue()).intValue();
                                xy6 xy6Var2 = ie6.a;
                                this.g0.k(f);
                                oy4Var2.setValue(Boolean.TRUE);
                                if (i2 == 0) {
                                    dt7Var.e();
                                }
                                hr1Var2 = hr1Var;
                                z(fIntBitsToFloat, x16Var, x16Var3, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var, Float.intBitsToFloat((int) (lq5Var3.c & j)));
                                j2 = lq5Var3.a;
                                yt0Var = new yt0(fIntBitsToFloat, x16Var, x16Var3, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var);
                                gi5Var = gi5Var;
                                this.a0 = null;
                                this.W = null;
                                this.X = h26Var;
                                this.Y = i2;
                                this.Z = 4;
                                if (hi2.m(k67Var, j2, yt0Var, this) == hr1Var2) {
                                    return hr1Var2;
                                }
                                h26Var2 = h26Var;
                            }
                        }
                    }
                    return mm7Var;
                }
                if (i3 == 3) {
                    i2 = this.Y;
                    lq5 lq5Var6 = this.W;
                    fy9.e(obj);
                    lq5Var = lq5Var6;
                    hr1Var = hr1Var3;
                    j = 4294967295L;
                    objD = obj;
                    lq5Var2 = (lq5) objD;
                    lq5Var3 = lq5Var2;
                    oy4Var = this.e0;
                    if (lq5Var3 == null) {
                        it = k67Var.Z.n0.a.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            next = it.next();
                            if (hg9.c(((lq5) next).a, lq5Var.a)) {
                                obj2 = next;
                                break;
                            }
                        }
                        lq5Var4 = (lq5) obj2;
                        if (lq5Var4 != null && ag9.e(lq5Var4) && !lq5Var4.c() && (numA = kd3.a(tw6Var, Float.intBitsToFloat((int) (lq5Var4.c & j)))) != null) {
                            int iIntValue2 = numA.intValue();
                            dt7Var.e();
                            xy6 xy6Var3 = ie6.a;
                            gi5Var.i(iIntValue2);
                            ((z83) oy4Var.getValue()).n(new Integer(iIntValue2));
                            return mm7Var;
                        }
                    } else {
                        x16Var = (x16) df1.H(tw6Var);
                        if (x16Var != null) {
                            if (x16Var.d - x16Var.b <= 0.0f) {
                                x16Var = null;
                            }
                            if (x16Var != null) {
                                x16 x16Var4 = (x16) df1.P(tw6Var);
                                x16Var2 = (x16) df1.I(((Number) oy4Var3.getValue()).intValue(), tw6Var);
                                if (x16Var2 == null) {
                                    x16Var2 = x16Var;
                                }
                                f = x16Var2.b;
                                if (i2 != 0) {
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c & j)) - f;
                                } else {
                                    fIntBitsToFloat = (x16Var2.d - f) / 2.0f;
                                }
                                h26Var = new h26();
                                h26Var.U = ((Number) oy4Var3.getValue()).intValue();
                                xy6 xy6Var4 = ie6.a;
                                this.g0.k(f);
                                oy4Var2.setValue(Boolean.TRUE);
                                if (i2 == 0) {
                                    dt7Var.e();
                                }
                                hr1Var2 = hr1Var;
                                z(fIntBitsToFloat, x16Var, x16Var4, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var, Float.intBitsToFloat((int) (lq5Var3.c & j)));
                                j2 = lq5Var3.a;
                                yt0Var = new yt0(fIntBitsToFloat, x16Var, x16Var4, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var);
                                gi5Var = gi5Var;
                                this.a0 = null;
                                this.W = null;
                                this.X = h26Var;
                                this.Y = i2;
                                this.Z = 4;
                                if (hi2.m(k67Var, j2, yt0Var, this) == hr1Var2) {
                                    return hr1Var2;
                                }
                                h26Var2 = h26Var;
                            }
                        }
                    }
                    return mm7Var;
                }
                if (i3 != 4) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h26Var2 = this.X;
                fy9.e(obj);
            }
            int i4 = h26Var2.U;
            xy6 xy6Var5 = ie6.a;
            gi5Var.i(i4);
            oy4Var2.setValue(Boolean.FALSE);
            return mm7Var;
        }
        fy9.e(obj);
        this.a0 = k67Var;
        this.Z = 1;
        objB = i87.b(k67Var, this, 2);
        if (objB == hr1Var3) {
            return hr1Var3;
        }
        lq5 lq5Var7 = (lq5) objB;
        dt7Var.d();
        j = 4294967295L;
        Integer numA2 = kd3.a(tw6Var, Float.intBitsToFloat((int) (lq5Var7.c & 4294967295L)));
        if (numA2 == null) {
            i = 0;
        } else if (numA2.intValue() == ((Number) oy4Var3.getValue()).intValue()) {
            i = 1;
        } else {
            i = 0;
        }
        long j3 = lq5Var7.a;
        if (i == 0) {
            hr1Var = hr1Var3;
            this.a0 = k67Var;
            this.W = lq5Var7;
            this.Y = i;
            this.Z = 3;
            objD = hi2.d(k67Var, j3, this);
            if (objD == hr1Var) {
                return hr1Var;
            }
            lq5Var = lq5Var7;
            i2 = i;
            lq5Var2 = (lq5) objD;
            lq5Var3 = lq5Var2;
            oy4Var = this.e0;
            if (lq5Var3 == null) {
                it = k67Var.Z.n0.a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    next = it.next();
                    if (hg9.c(((lq5) next).a, lq5Var.a)) {
                        obj2 = next;
                        break;
                    }
                }
                lq5Var4 = (lq5) obj2;
                if (lq5Var4 != null) {
                    int iIntValue3 = numA.intValue();
                    dt7Var.e();
                    xy6 xy6Var6 = ie6.a;
                    gi5Var.i(iIntValue3);
                    ((z83) oy4Var.getValue()).n(new Integer(iIntValue3));
                    return mm7Var;
                }
            } else {
                x16Var = (x16) df1.H(tw6Var);
                if (x16Var != null) {
                    if (x16Var.d - x16Var.b <= 0.0f) {
                        x16Var = null;
                    }
                    if (x16Var != null) {
                        x16 x16Var5 = (x16) df1.P(tw6Var);
                        x16Var2 = (x16) df1.I(((Number) oy4Var3.getValue()).intValue(), tw6Var);
                        if (x16Var2 == null) {
                            x16Var2 = x16Var;
                        }
                        f = x16Var2.b;
                        if (i2 != 0) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c & j)) - f;
                        } else {
                            fIntBitsToFloat = (x16Var2.d - f) / 2.0f;
                        }
                        h26Var = new h26();
                        h26Var.U = ((Number) oy4Var3.getValue()).intValue();
                        xy6 xy6Var7 = ie6.a;
                        this.g0.k(f);
                        oy4Var2.setValue(Boolean.TRUE);
                        if (i2 == 0) {
                            dt7Var.e();
                        }
                        hr1Var2 = hr1Var;
                        z(fIntBitsToFloat, x16Var, x16Var5, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var, Float.intBitsToFloat((int) (lq5Var3.c & j)));
                        j2 = lq5Var3.a;
                        yt0Var = new yt0(fIntBitsToFloat, x16Var, x16Var5, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var);
                        gi5Var = gi5Var;
                        this.a0 = null;
                        this.W = null;
                        this.X = h26Var;
                        this.Y = i2;
                        this.Z = 4;
                        if (hi2.m(k67Var, j2, yt0Var, this) == hr1Var2) {
                            return hr1Var2;
                        }
                        h26Var2 = h26Var;
                        int i5 = h26Var2.U;
                        xy6 xy6Var8 = ie6.a;
                        gi5Var.i(i5);
                        oy4Var2.setValue(Boolean.FALSE);
                        return mm7Var;
                    }
                }
            }
            return mm7Var;
        }
        fb6 fb6Var = new fb6(18, (byte) 0);
        this.a0 = k67Var;
        this.W = lq5Var7;
        this.Y = i;
        this.Z = 2;
        objF = hi2.f(k67Var, j3, fb6Var, this);
        hr1Var = hr1Var3;
        if (objF == hr1Var) {
            return hr1Var;
        }
        lq5Var = lq5Var7;
        i2 = i;
        lq5Var2 = (lq5) objF;
        lq5Var3 = lq5Var2;
        oy4Var = this.e0;
        if (lq5Var3 == null) {
            it = k67Var.Z.n0.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj2 = null;
                    break;
                }
                next = it.next();
                if (hg9.c(((lq5) next).a, lq5Var.a)) {
                    obj2 = next;
                    break;
                }
            }
            lq5Var4 = (lq5) obj2;
            if (lq5Var4 != null) {
                int iIntValue4 = numA.intValue();
                dt7Var.e();
                xy6 xy6Var9 = ie6.a;
                gi5Var.i(iIntValue4);
                ((z83) oy4Var.getValue()).n(new Integer(iIntValue4));
                return mm7Var;
            }
        } else {
            x16Var = (x16) df1.H(tw6Var);
            if (x16Var != null) {
                if (x16Var.d - x16Var.b <= 0.0f) {
                    x16Var = null;
                }
                if (x16Var != null) {
                    x16 x16Var6 = (x16) df1.P(tw6Var);
                    x16Var2 = (x16) df1.I(((Number) oy4Var3.getValue()).intValue(), tw6Var);
                    if (x16Var2 == null) {
                        x16Var2 = x16Var;
                    }
                    f = x16Var2.b;
                    if (i2 != 0) {
                        fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c & j)) - f;
                    } else {
                        fIntBitsToFloat = (x16Var2.d - f) / 2.0f;
                    }
                    h26Var = new h26();
                    h26Var.U = ((Number) oy4Var3.getValue()).intValue();
                    xy6 xy6Var10 = ie6.a;
                    this.g0.k(f);
                    oy4Var2.setValue(Boolean.TRUE);
                    if (i2 == 0) {
                        dt7Var.e();
                    }
                    hr1Var2 = hr1Var;
                    z(fIntBitsToFloat, x16Var, x16Var6, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var, Float.intBitsToFloat((int) (lq5Var3.c & j)));
                    j2 = lq5Var3.a;
                    yt0Var = new yt0(fIntBitsToFloat, x16Var, x16Var6, this.d0, h26Var, this.b0, oy4Var, this.g0, gi5Var);
                    gi5Var = gi5Var;
                    this.a0 = null;
                    this.W = null;
                    this.X = h26Var;
                    this.Y = i2;
                    this.Z = 4;
                    if (hi2.m(k67Var, j2, yt0Var, this) == hr1Var2) {
                        return hr1Var2;
                    }
                    h26Var2 = h26Var;
                    int i6 = h26Var2.U;
                    xy6 xy6Var11 = ie6.a;
                    gi5Var.i(i6);
                    oy4Var2.setValue(Boolean.FALSE);
                    return mm7Var;
                }
            }
        }
        return mm7Var;
    }
}
