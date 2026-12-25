package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z67 extends f66 implements n93 {
    public lq5 W;
    public h26 X;
    public int Y;
    public int Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ j26 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ j26 g0;
    public final /* synthetic */ dt7 h0;
    public final /* synthetic */ oy4 i0;
    public final /* synthetic */ oy4 j0;
    public final /* synthetic */ oy4 k0;
    public final /* synthetic */ float l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z67(oy4 oy4Var, boolean z, j26 j26Var, float f, j26 j26Var2, dt7 dt7Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, float f2, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = oy4Var;
        this.d0 = z;
        this.e0 = j26Var;
        this.f0 = f;
        this.g0 = j26Var2;
        this.h0 = dt7Var;
        this.i0 = oy4Var2;
        this.j0 = oy4Var3;
        this.k0 = oy4Var4;
        this.l0 = f2;
    }

    public static final void z(j26 j26Var, float f, float f2, float f3, float f4, float f5, x16 x16Var, j26 j26Var2, h26 h26Var, dt7 dt7Var, oy4 oy4Var, oy4 oy4Var2, float f6) {
        z83 z83Var;
        ((oy4) j26Var.U).setValue(Float.valueOf(xu9.b(f6 - f, f2, f3)));
        int iC = xu9.c((int) ((((f4 / 2.0f) + ((Number) ((oy4) j26Var.U).getValue()).floatValue()) - f5) / (x16Var.c - x16Var.a)), 0, qz8.i((List) j26Var2.U));
        if (iC == h26Var.U) {
            return;
        }
        h26Var.U = iC;
        dt7Var.d();
        if (!((Boolean) oy4Var.getValue()).booleanValue() || (z83Var = (z83) oy4Var2.getValue()) == null) {
            return;
        }
        z83Var.n(Integer.valueOf(iC));
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((z67) v((rp1) obj2, (k67) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        z67 z67Var = new z67(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, rp1Var);
        z67Var.b0 = obj;
        return z67Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[LOOP:0: B:48:0x010e->B:103:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:56:0x012c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0184  */
    /* JADX WARN: Code duplicated, block: B:76:0x018b  */
    /* JADX WARN: Code duplicated, block: B:79:0x019b  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0243  */
    /* JADX WARN: Code duplicated, block: B:90:0x0259  */
    /* JADX WARN: Code duplicated, block: B:95:0x0279  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objB;
        float f;
        char c;
        int i;
        Object objD;
        lq5 lq5Var;
        int i2;
        Object objC;
        dt7 dt7Var;
        pk1 pk1Var;
        final x16 x16Var;
        float f2;
        pk1 pk1Var2;
        float f3;
        final float f4;
        float fIntBitsToFloat;
        final h26 h26Var;
        oy4 oy4Var;
        long j;
        z83 z83Var;
        int i3;
        h26 h26Var2;
        x16 x16Var2;
        Iterator it;
        Object obj2;
        lq5 lq5Var2;
        Integer numA;
        int iIntValue;
        z83 z83Var2;
        Object next;
        pk1 pk1Var3;
        z83 z83Var3;
        x16 x16Var3;
        k67 k67Var = (k67) this.b0;
        int i4 = this.a0;
        final oy4 oy4Var2 = this.i0;
        oy4 oy4Var3 = this.k0;
        final j26 j26Var = this.g0;
        final oy4 oy4Var4 = this.j0;
        oy4 oy4Var5 = this.c0;
        float f5 = this.f0;
        mm7 mm7Var = mm7.a;
        final j26 j26Var2 = this.e0;
        lq5 lq5Var3 = null;
        hr1 hr1Var = hr1.U;
        if (i4 == 0) {
            fy9.e(obj);
            this.b0 = k67Var;
            this.a0 = 1;
            objB = i87.b(k67Var, this, 2);
            if (objB != hr1Var) {
            }
            return hr1Var;
        }
        if (i4 == 1) {
            fy9.e(obj);
            objB = obj;
        } else {
            if (i4 == 2) {
                i2 = this.Y;
                lq5Var = this.W;
                fy9.e(obj);
                f = f5;
                c = ' ';
                dt7Var = this.h0;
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
                    lq5Var2 = (lq5) obj2;
                    if (lq5Var2 != null) {
                        iIntValue = numA.intValue();
                        dt7Var.e();
                        z83Var2 = (z83) oy4Var4.getValue();
                        if (z83Var2 != null) {
                            z83Var2.n(new Integer(iIntValue));
                            return mm7Var;
                        }
                    }
                } else {
                    pk1Var = (pk1) df1.H((List) j26Var2.U);
                    if (pk1Var != null) {
                        f2 = x16Var.a;
                        final float f6 = f2 + f;
                        pk1Var2 = (pk1) df1.Q((List) j26Var2.U);
                        if (pk1Var2 != null) {
                            f3 = f2;
                        } else {
                            f3 = f2;
                        }
                        final float f7 = f3 + f;
                        f4 = (x16Var.c - f2) - (f * 2.0f);
                        if (i2 != 0) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c >> c)) - ((Number) ((oy4) j26Var.U).getValue()).floatValue();
                        } else {
                            fIntBitsToFloat = f4 / 2.0f;
                        }
                        int iIntValue2 = ((Number) oy4Var5.getValue()).intValue();
                        h26Var = new h26();
                        h26Var.U = iIntValue2;
                        oy4Var3.setValue(Boolean.TRUE);
                        if (i2 == 0) {
                            dt7Var.e();
                        }
                        final float f8 = fIntBitsToFloat;
                        oy4Var = oy4Var3;
                        z(j26Var, f8, f6, f7, f4, this.l0, x16Var, j26Var2, h26Var, this.h0, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var3.c >> c)));
                        oy4Var4 = oy4Var4;
                        oy4Var2 = oy4Var2;
                        j = lq5Var3.a;
                        j26Var = j26Var;
                        final float f9 = this.l0;
                        final dt7 dt7Var2 = this.h0;
                        z83Var = new z83() { // from class: y67
                            @Override // defpackage.z83
                            public final Object n(Object obj3) {
                                lq5 lq5Var4 = (lq5) obj3;
                                z67.z(j26Var, f8, f6, f7, f4, f9, x16Var, j26Var2, h26Var, dt7Var2, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var4.c >> 32)));
                                lq5Var4.a();
                                return mm7.a;
                            }
                        };
                        j26Var2 = j26Var2;
                        this.b0 = null;
                        this.W = null;
                        this.X = h26Var;
                        this.Y = i2;
                        i3 = iIntValue2;
                        this.Z = i3;
                        this.a0 = 5;
                        if (hi2.i(k67Var, j, z83Var, this) == hr1Var) {
                            return hr1Var;
                        }
                        h26Var2 = h26Var;
                    }
                }
                return mm7Var;
            }
            if (i4 == 3) {
                i2 = this.Y;
                lq5Var = this.W;
                fy9.e(obj);
                objC = obj;
                f = f5;
                c = ' ';
                lq5Var3 = (lq5) objC;
                dt7Var = this.h0;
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
                    lq5Var2 = (lq5) obj2;
                    if (lq5Var2 != null) {
                        iIntValue = numA.intValue();
                        dt7Var.e();
                        z83Var2 = (z83) oy4Var4.getValue();
                        if (z83Var2 != null) {
                            z83Var2.n(new Integer(iIntValue));
                            return mm7Var;
                        }
                    }
                } else {
                    pk1Var = (pk1) df1.H((List) j26Var2.U);
                    if (pk1Var != null) {
                        f2 = x16Var.a;
                        final float f10 = f2 + f;
                        pk1Var2 = (pk1) df1.Q((List) j26Var2.U);
                        if (pk1Var2 != null) {
                            f3 = f2;
                        } else {
                            f3 = f2;
                        }
                        final float f11 = f3 + f;
                        f4 = (x16Var.c - f2) - (f * 2.0f);
                        if (i2 != 0) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c >> c)) - ((Number) ((oy4) j26Var.U).getValue()).floatValue();
                        } else {
                            fIntBitsToFloat = f4 / 2.0f;
                        }
                        int iIntValue3 = ((Number) oy4Var5.getValue()).intValue();
                        h26Var = new h26();
                        h26Var.U = iIntValue3;
                        oy4Var3.setValue(Boolean.TRUE);
                        if (i2 == 0) {
                            dt7Var.e();
                        }
                        final float f12 = fIntBitsToFloat;
                        oy4Var = oy4Var3;
                        z(j26Var, f12, f10, f11, f4, this.l0, x16Var, j26Var2, h26Var, this.h0, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var3.c >> c)));
                        oy4Var4 = oy4Var4;
                        oy4Var2 = oy4Var2;
                        j = lq5Var3.a;
                        j26Var = j26Var;
                        final float f13 = this.l0;
                        final dt7 dt7Var3 = this.h0;
                        z83Var = new z83() { // from class: y67
                            @Override // defpackage.z83
                            public final Object n(Object obj3) {
                                lq5 lq5Var4 = (lq5) obj3;
                                z67.z(j26Var, f12, f10, f11, f4, f13, x16Var, j26Var2, h26Var, dt7Var3, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var4.c >> 32)));
                                lq5Var4.a();
                                return mm7.a;
                            }
                        };
                        j26Var2 = j26Var2;
                        this.b0 = null;
                        this.W = null;
                        this.X = h26Var;
                        this.Y = i2;
                        i3 = iIntValue3;
                        this.Z = i3;
                        this.a0 = 5;
                        if (hi2.i(k67Var, j, z83Var, this) == hr1Var) {
                            return hr1Var;
                        }
                        h26Var2 = h26Var;
                    }
                }
                return mm7Var;
            }
            if (i4 == 4) {
                i2 = this.Y;
                lq5Var = this.W;
                fy9.e(obj);
                objD = obj;
                f = f5;
                c = ' ';
                lq5Var3 = (lq5) objD;
                dt7Var = this.h0;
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
                    lq5Var2 = (lq5) obj2;
                    if (lq5Var2 != null && ag9.e(lq5Var2) && !lq5Var2.c() && (numA = a77.a(j26Var2, Float.intBitsToFloat((int) (lq5Var2.c >> c)))) != null) {
                        iIntValue = numA.intValue();
                        dt7Var.e();
                        z83Var2 = (z83) oy4Var4.getValue();
                        if (z83Var2 != null) {
                            z83Var2.n(new Integer(iIntValue));
                            return mm7Var;
                        }
                    }
                } else {
                    pk1Var = (pk1) df1.H((List) j26Var2.U);
                    if (pk1Var != null && (x16Var = pk1Var.j) != null) {
                        f2 = x16Var.a;
                        final float f14 = f2 + f;
                        pk1Var2 = (pk1) df1.Q((List) j26Var2.U);
                        if (pk1Var2 != null || (x16Var2 = pk1Var2.j) == null) {
                            f3 = f2;
                        } else {
                            f3 = x16Var2.a;
                        }
                        final float f15 = f3 + f;
                        f4 = (x16Var.c - f2) - (f * 2.0f);
                        if (i2 != 0) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c >> c)) - ((Number) ((oy4) j26Var.U).getValue()).floatValue();
                        } else {
                            fIntBitsToFloat = f4 / 2.0f;
                        }
                        int iIntValue4 = ((Number) oy4Var5.getValue()).intValue();
                        h26Var = new h26();
                        h26Var.U = iIntValue4;
                        oy4Var3.setValue(Boolean.TRUE);
                        if (i2 == 0) {
                            dt7Var.e();
                        }
                        final float f16 = fIntBitsToFloat;
                        oy4Var = oy4Var3;
                        z(j26Var, f16, f14, f15, f4, this.l0, x16Var, j26Var2, h26Var, this.h0, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var3.c >> c)));
                        oy4Var4 = oy4Var4;
                        oy4Var2 = oy4Var2;
                        j = lq5Var3.a;
                        j26Var = j26Var;
                        final float f17 = this.l0;
                        final dt7 dt7Var4 = this.h0;
                        z83Var = new z83() { // from class: y67
                            @Override // defpackage.z83
                            public final Object n(Object obj3) {
                                lq5 lq5Var4 = (lq5) obj3;
                                z67.z(j26Var, f16, f14, f15, f4, f17, x16Var, j26Var2, h26Var, dt7Var4, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var4.c >> 32)));
                                lq5Var4.a();
                                return mm7.a;
                            }
                        };
                        j26Var2 = j26Var2;
                        this.b0 = null;
                        this.W = null;
                        this.X = h26Var;
                        this.Y = i2;
                        i3 = iIntValue4;
                        this.Z = i3;
                        this.a0 = 5;
                        if (hi2.i(k67Var, j, z83Var, this) == hr1Var) {
                            return hr1Var;
                        }
                        h26Var2 = h26Var;
                    }
                }
                return mm7Var;
            }
            if (i4 != 5) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = this.Z;
            h26Var2 = this.X;
            fy9.e(obj);
            oy4Var = oy4Var3;
            f = f5;
        }
        oy4Var.setValue(Boolean.FALSE);
        pk1Var3 = (pk1) df1.I(h26Var2.U, (List) j26Var2.U);
        if (pk1Var3 != null && (x16Var3 = pk1Var3.j) != null) {
            ((oy4) j26Var.U).setValue(new Float(x16Var3.a + f));
        }
        if (!((Boolean) oy4Var2.getValue()).booleanValue() && h26Var2.U != i3 && (z83Var3 = (z83) oy4Var4.getValue()) != null) {
            z83Var3.n(new Integer(h26Var2.U));
        }
        return mm7Var;
        lq5 lq5Var4 = (lq5) objB;
        f = f5;
        c = ' ';
        Integer numA2 = a77.a(j26Var2, Float.intBitsToFloat((int) (lq5Var4.c >> 32)));
        if (numA2 != null) {
            i = numA2.intValue() != ((Number) oy4Var5.getValue()).intValue() ? 0 : 1;
        }
        if (this.d0) {
            long j2 = lq5Var4.a;
            if (i != 0) {
                nj6 nj6Var = new nj6(26);
                this.b0 = k67Var;
                this.W = lq5Var4;
                this.Y = i;
                this.a0 = 3;
                objC = hi2.c(k67Var, j2, nj6Var, this);
                if (objC != hr1Var) {
                    lq5Var = lq5Var4;
                    i2 = i;
                    lq5Var3 = (lq5) objC;
                    dt7Var = this.h0;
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
                        lq5Var2 = (lq5) obj2;
                        if (lq5Var2 != null) {
                            iIntValue = numA.intValue();
                            dt7Var.e();
                            z83Var2 = (z83) oy4Var4.getValue();
                            if (z83Var2 != null) {
                                z83Var2.n(new Integer(iIntValue));
                                return mm7Var;
                            }
                        }
                    } else {
                        pk1Var = (pk1) df1.H((List) j26Var2.U);
                        if (pk1Var != null) {
                            f2 = x16Var.a;
                            final float f18 = f2 + f;
                            pk1Var2 = (pk1) df1.Q((List) j26Var2.U);
                            if (pk1Var2 != null) {
                                f3 = f2;
                            } else {
                                f3 = f2;
                            }
                            final float f19 = f3 + f;
                            f4 = (x16Var.c - f2) - (f * 2.0f);
                            if (i2 != 0) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c >> c)) - ((Number) ((oy4) j26Var.U).getValue()).floatValue();
                            } else {
                                fIntBitsToFloat = f4 / 2.0f;
                            }
                            int iIntValue5 = ((Number) oy4Var5.getValue()).intValue();
                            h26Var = new h26();
                            h26Var.U = iIntValue5;
                            oy4Var3.setValue(Boolean.TRUE);
                            if (i2 == 0) {
                                dt7Var.e();
                            }
                            final float f110 = fIntBitsToFloat;
                            oy4Var = oy4Var3;
                            z(j26Var, f110, f18, f19, f4, this.l0, x16Var, j26Var2, h26Var, this.h0, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var3.c >> c)));
                            oy4Var4 = oy4Var4;
                            oy4Var2 = oy4Var2;
                            j = lq5Var3.a;
                            j26Var = j26Var;
                            final float f111 = this.l0;
                            final dt7 dt7Var5 = this.h0;
                            z83Var = new z83() { // from class: y67
                                @Override // defpackage.z83
                                public final Object n(Object obj3) {
                                    lq5 lq5Var5 = (lq5) obj3;
                                    z67.z(j26Var, f110, f18, f19, f4, f111, x16Var, j26Var2, h26Var, dt7Var5, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var5.c >> 32)));
                                    lq5Var5.a();
                                    return mm7.a;
                                }
                            };
                            j26Var2 = j26Var2;
                            this.b0 = null;
                            this.W = null;
                            this.X = h26Var;
                            this.Y = i2;
                            i3 = iIntValue5;
                            this.Z = i3;
                            this.a0 = 5;
                            if (hi2.i(k67Var, j, z83Var, this) == hr1Var) {
                                return hr1Var;
                            }
                            h26Var2 = h26Var;
                            oy4Var.setValue(Boolean.FALSE);
                            pk1Var3 = (pk1) df1.I(h26Var2.U, (List) j26Var2.U);
                            if (pk1Var3 != null) {
                                ((oy4) j26Var.U).setValue(new Float(x16Var3.a + f));
                            }
                            if (!((Boolean) oy4Var2.getValue()).booleanValue()) {
                                z83Var3.n(new Integer(h26Var2.U));
                            }
                        }
                    }
                    return mm7Var;
                }
            } else {
                this.b0 = k67Var;
                this.W = lq5Var4;
                this.Y = i;
                this.a0 = 4;
                objD = hi2.d(k67Var, j2, this);
                if (objD != hr1Var) {
                    lq5Var = lq5Var4;
                    i2 = i;
                    lq5Var3 = (lq5) objD;
                    dt7Var = this.h0;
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
                        lq5Var2 = (lq5) obj2;
                        if (lq5Var2 != null) {
                            iIntValue = numA.intValue();
                            dt7Var.e();
                            z83Var2 = (z83) oy4Var4.getValue();
                            if (z83Var2 != null) {
                                z83Var2.n(new Integer(iIntValue));
                                return mm7Var;
                            }
                        }
                    } else {
                        pk1Var = (pk1) df1.H((List) j26Var2.U);
                        if (pk1Var != null) {
                            f2 = x16Var.a;
                            final float f112 = f2 + f;
                            pk1Var2 = (pk1) df1.Q((List) j26Var2.U);
                            if (pk1Var2 != null) {
                                f3 = f2;
                            } else {
                                f3 = f2;
                            }
                            final float f113 = f3 + f;
                            f4 = (x16Var.c - f2) - (f * 2.0f);
                            if (i2 != 0) {
                                fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c >> c)) - ((Number) ((oy4) j26Var.U).getValue()).floatValue();
                            } else {
                                fIntBitsToFloat = f4 / 2.0f;
                            }
                            int iIntValue6 = ((Number) oy4Var5.getValue()).intValue();
                            h26Var = new h26();
                            h26Var.U = iIntValue6;
                            oy4Var3.setValue(Boolean.TRUE);
                            if (i2 == 0) {
                                dt7Var.e();
                            }
                            final float f114 = fIntBitsToFloat;
                            oy4Var = oy4Var3;
                            z(j26Var, f114, f112, f113, f4, this.l0, x16Var, j26Var2, h26Var, this.h0, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var3.c >> c)));
                            oy4Var4 = oy4Var4;
                            oy4Var2 = oy4Var2;
                            j = lq5Var3.a;
                            j26Var = j26Var;
                            final float f115 = this.l0;
                            final dt7 dt7Var6 = this.h0;
                            z83Var = new z83() { // from class: y67
                                @Override // defpackage.z83
                                public final Object n(Object obj3) {
                                    lq5 lq5Var5 = (lq5) obj3;
                                    z67.z(j26Var, f114, f112, f113, f4, f115, x16Var, j26Var2, h26Var, dt7Var6, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var5.c >> 32)));
                                    lq5Var5.a();
                                    return mm7.a;
                                }
                            };
                            j26Var2 = j26Var2;
                            this.b0 = null;
                            this.W = null;
                            this.X = h26Var;
                            this.Y = i2;
                            i3 = iIntValue6;
                            this.Z = i3;
                            this.a0 = 5;
                            if (hi2.i(k67Var, j, z83Var, this) == hr1Var) {
                                return hr1Var;
                            }
                            h26Var2 = h26Var;
                            oy4Var.setValue(Boolean.FALSE);
                            pk1Var3 = (pk1) df1.I(h26Var2.U, (List) j26Var2.U);
                            if (pk1Var3 != null) {
                                ((oy4) j26Var.U).setValue(new Float(x16Var3.a + f));
                            }
                            if (!((Boolean) oy4Var2.getValue()).booleanValue()) {
                                z83Var3.n(new Integer(h26Var2.U));
                            }
                        }
                    }
                    return mm7Var;
                }
            }
        } else {
            this.b0 = k67Var;
            this.W = lq5Var4;
            this.Y = i;
            this.a0 = 2;
            if (i87.i(k67Var, eq5.V, this) != hr1Var) {
                lq5Var = lq5Var4;
                i2 = i;
                dt7Var = this.h0;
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
                    lq5Var2 = (lq5) obj2;
                    if (lq5Var2 != null) {
                        iIntValue = numA.intValue();
                        dt7Var.e();
                        z83Var2 = (z83) oy4Var4.getValue();
                        if (z83Var2 != null) {
                            z83Var2.n(new Integer(iIntValue));
                            return mm7Var;
                        }
                    }
                } else {
                    pk1Var = (pk1) df1.H((List) j26Var2.U);
                    if (pk1Var != null) {
                        f2 = x16Var.a;
                        final float f116 = f2 + f;
                        pk1Var2 = (pk1) df1.Q((List) j26Var2.U);
                        if (pk1Var2 != null) {
                            f3 = f2;
                        } else {
                            f3 = f2;
                        }
                        final float f117 = f3 + f;
                        f4 = (x16Var.c - f2) - (f * 2.0f);
                        if (i2 != 0) {
                            fIntBitsToFloat = Float.intBitsToFloat((int) (lq5Var.c >> c)) - ((Number) ((oy4) j26Var.U).getValue()).floatValue();
                        } else {
                            fIntBitsToFloat = f4 / 2.0f;
                        }
                        int iIntValue7 = ((Number) oy4Var5.getValue()).intValue();
                        h26Var = new h26();
                        h26Var.U = iIntValue7;
                        oy4Var3.setValue(Boolean.TRUE);
                        if (i2 == 0) {
                            dt7Var.e();
                        }
                        final float f118 = fIntBitsToFloat;
                        oy4Var = oy4Var3;
                        z(j26Var, f118, f116, f117, f4, this.l0, x16Var, j26Var2, h26Var, this.h0, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var3.c >> c)));
                        oy4Var4 = oy4Var4;
                        oy4Var2 = oy4Var2;
                        j = lq5Var3.a;
                        j26Var = j26Var;
                        final float f119 = this.l0;
                        final dt7 dt7Var7 = this.h0;
                        z83Var = new z83() { // from class: y67
                            @Override // defpackage.z83
                            public final Object n(Object obj3) {
                                lq5 lq5Var5 = (lq5) obj3;
                                z67.z(j26Var, f118, f116, f117, f4, f119, x16Var, j26Var2, h26Var, dt7Var7, oy4Var2, oy4Var4, Float.intBitsToFloat((int) (lq5Var5.c >> 32)));
                                lq5Var5.a();
                                return mm7.a;
                            }
                        };
                        j26Var2 = j26Var2;
                        this.b0 = null;
                        this.W = null;
                        this.X = h26Var;
                        this.Y = i2;
                        i3 = iIntValue7;
                        this.Z = i3;
                        this.a0 = 5;
                        if (hi2.i(k67Var, j, z83Var, this) == hr1Var) {
                            return hr1Var;
                        }
                        h26Var2 = h26Var;
                        oy4Var.setValue(Boolean.FALSE);
                        pk1Var3 = (pk1) df1.I(h26Var2.U, (List) j26Var2.U);
                        if (pk1Var3 != null) {
                            ((oy4) j26Var.U).setValue(new Float(x16Var3.a + f));
                        }
                        if (!((Boolean) oy4Var2.getValue()).booleanValue()) {
                            z83Var3.n(new Integer(h26Var2.U));
                        }
                    }
                }
                return mm7Var;
            }
        }
        return hr1Var;
    }
}
