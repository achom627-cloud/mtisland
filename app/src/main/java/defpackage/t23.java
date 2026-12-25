package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t23 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public Object Z;
    public int a0;
    public /* synthetic */ Object b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t23(o93 o93Var, cn3 cn3Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.Y = 7;
        this.c0 = o93Var;
        this.d0 = cn3Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.d0;
        switch (i) {
            case 0:
                t23 t23Var = new t23((n93) obj4, (rp1) obj3, 0);
                t23Var.b0 = (u13) obj;
                t23Var.c0 = obj2;
                return t23Var.x(mm7Var);
            case 1:
                t23 t23Var2 = new t23((rp1) obj3, (p93) obj4, 1);
                t23Var2.b0 = (u13) obj;
                t23Var2.c0 = (Object[]) obj2;
                return t23Var2.x(mm7Var);
            case 2:
                t23 t23Var3 = new t23((rp1) obj3, (q93) obj4, 2);
                t23Var3.b0 = (u13) obj;
                t23Var3.c0 = (Object[]) obj2;
                return t23Var3.x(mm7Var);
            case 3:
                t23 t23Var4 = new t23((rp1) obj3, (r93) obj4, 3);
                t23Var4.b0 = (u13) obj;
                t23Var4.c0 = (Object[]) obj2;
                return t23Var4.x(mm7Var);
            case 4:
                t23 t23Var5 = new t23((o93) obj4, (rp1) obj3, 4);
                t23Var5.b0 = (u13) obj;
                t23Var5.c0 = (Object[]) obj2;
                return t23Var5.x(mm7Var);
            case 5:
                t23 t23Var6 = new t23((List) obj4, (rp1) obj3, 5);
                t23Var6.b0 = (hl6) obj;
                t23Var6.c0 = (no3) obj2;
                return t23Var6.x(mm7Var);
            case 6:
                t23 t23Var7 = new t23((hc1) obj4, (rp1) obj3, 6);
                t23Var7.b0 = (no3) obj;
                t23Var7.c0 = (z83) obj2;
                return t23Var7.x(mm7Var);
            default:
                t23 t23Var8 = new t23((o93) this.c0, (cn3) obj4, (rp1) obj3);
                t23Var8.Z = (jl6) obj;
                t23Var8.b0 = (no3) obj2;
                return t23Var8.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objK;
        Object objS;
        Object objO;
        Object objG;
        Object objH;
        Object objA;
        y37 y37Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.d0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                u13 u13Var = (u13) this.b0;
                Object obj3 = this.c0;
                int i2 = this.a0;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = u13Var;
                    this.a0 = 1;
                    objK = ((n93) obj2).k(obj3, this);
                    if (objK != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u13Var = (u13) this.Z;
                fy9.e(obj);
                objK = obj;
                this.b0 = null;
                this.c0 = null;
                this.Z = null;
                this.a0 = 2;
                if (u13Var.b(objK, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 1:
                u13 u13Var2 = (u13) this.b0;
                Object[] objArr = (Object[]) this.c0;
                int i3 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    Object obj4 = objArr[0];
                    Object obj5 = objArr[1];
                    Object obj6 = objArr[2];
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = u13Var2;
                    this.a0 = 1;
                    objS = ((p93) obj2).s(obj4, obj5, obj6, this);
                    if (objS != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u13Var2 = (u13) this.Z;
                fy9.e(obj);
                objS = obj;
                this.b0 = null;
                this.c0 = null;
                this.Z = null;
                this.a0 = 2;
                if (u13Var2.b(objS, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 2:
                u13 u13Var3 = (u13) this.b0;
                Object[] objArr2 = (Object[]) this.c0;
                int i4 = this.a0;
                if (i4 == 0) {
                    fy9.e(obj);
                    q93 q93Var = (q93) obj2;
                    Object obj7 = objArr2[0];
                    Object obj8 = objArr2[1];
                    Object obj9 = objArr2[2];
                    Object obj10 = objArr2[3];
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = u13Var3;
                    this.a0 = 1;
                    objO = q93Var.o(obj7, obj8, obj9, obj10, this);
                    if (objO != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 != 1) {
                    if (i4 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u13Var3 = (u13) this.Z;
                fy9.e(obj);
                objO = obj;
                this.b0 = null;
                this.c0 = null;
                this.Z = null;
                this.a0 = 2;
                if (u13Var3.b(objO, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 3:
                u13 u13Var4 = (u13) this.b0;
                Object[] objArr3 = (Object[]) this.c0;
                int i5 = this.a0;
                if (i5 == 0) {
                    fy9.e(obj);
                    r93 r93Var = (r93) obj2;
                    Object obj11 = objArr3[0];
                    Object obj12 = objArr3[1];
                    Object obj13 = objArr3[2];
                    Object obj14 = objArr3[3];
                    Object obj15 = objArr3[4];
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = u13Var4;
                    this.a0 = 1;
                    objG = r93Var.g(obj11, obj12, obj13, obj14, obj15, this);
                    if (objG != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i5 != 1) {
                    if (i5 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u13Var4 = (u13) this.Z;
                fy9.e(obj);
                objG = obj;
                this.b0 = null;
                this.c0 = null;
                this.Z = null;
                this.a0 = 2;
                if (u13Var4.b(objG, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 4:
                u13 u13Var5 = (u13) this.b0;
                Object[] objArr4 = (Object[]) this.c0;
                int i6 = this.a0;
                if (i6 == 0) {
                    fy9.e(obj);
                    Object obj16 = objArr4[0];
                    Object obj17 = objArr4[1];
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = u13Var5;
                    this.a0 = 1;
                    objH = ((o93) obj2).h(obj16, obj17, this);
                    if (objH != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u13Var5 = (u13) this.Z;
                fy9.e(obj);
                objH = obj;
                this.b0 = null;
                this.c0 = null;
                this.Z = null;
                this.a0 = 2;
                if (u13Var5.b(objH, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 5:
                hl6 hl6Var = (hl6) this.b0;
                no3 no3Var = (no3) this.c0;
                int i7 = this.a0;
                if (i7 == 0) {
                    fy9.e(obj);
                    this.b0 = null;
                    this.c0 = null;
                    this.a0 = 1;
                    objA = hl6Var.U.a(no3Var, this);
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        en3 en3Var = (en3) this.Z;
                        fy9.e(obj);
                        return en3Var;
                    }
                    fy9.e(obj);
                    objA = obj;
                }
                en3 en3Var2 = (en3) objA;
                k92 k92VarD = en3Var2.d();
                this.b0 = null;
                this.c0 = null;
                this.Z = en3Var2;
                this.a0 = 2;
                return zm3.b((List) obj2, k92VarD, this) == hr1Var ? hr1Var : en3Var2;
            case 6:
                no3 no3Var2 = (no3) this.b0;
                z83 z83Var = (z83) this.c0;
                int i8 = this.a0;
                if (i8 != 0) {
                    if (i8 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    y37Var = (y37) this.Z;
                    try {
                        fy9.e(obj);
                        y37Var.y0();
                        return mm7Var;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            y37Var.getClass();
                            y37Var.e0(new hi1(th, false));
                            throw th;
                        } catch (Throwable th2) {
                            y37Var.y0();
                            throw th2;
                        }
                    }
                }
                fy9.e(obj);
                y37 y37Var2 = new y37(no3Var2.e);
                vq1 vq1VarQ = ((hc1) obj2).a.W.Q(m7a.d0);
                vq1VarQ.getClass();
                eg4 eg4Var = po3.a;
                y37Var2.b0(new ip1(25, ((t04) vq1VarQ).b0(new ip1(24, y37Var2))));
                try {
                    no3Var2.e = y37Var2;
                    this.b0 = null;
                    this.c0 = null;
                    this.Z = y37Var2;
                    this.a0 = 1;
                    if (z83Var.n(this) == hr1Var) {
                        return hr1Var;
                    }
                    y37Var = y37Var2;
                    y37Var.y0();
                    return mm7Var;
                } catch (Throwable th3) {
                    th = th3;
                    y37Var = y37Var2;
                    y37Var.getClass();
                    y37Var.e0(new hi1(th, false));
                    throw th;
                }
            default:
                jl6 jl6Var = (jl6) this.Z;
                no3 no3Var3 = (no3) this.b0;
                int i9 = this.a0;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                o93 o93Var = (o93) this.c0;
                hl6 hl6Var2 = new hl6(jl6Var, ((cn3) obj2).W);
                this.Z = null;
                this.b0 = null;
                this.a0 = 1;
                Object objH2 = o93Var.h(hl6Var2, no3Var3, this);
                return objH2 == hr1Var ? hr1Var : objH2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t23(rp1 rp1Var, j93 j93Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.d0 = j93Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t23(Object obj, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.d0 = obj;
    }
}
