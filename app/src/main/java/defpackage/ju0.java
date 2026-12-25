package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ju0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qx0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ju0(int i, qx0 qx0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qx0Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((ju0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.a0;
        switch (i) {
            case 0:
                return new ju0(0, qx0Var, rp1Var);
            case 1:
                return new ju0(1, qx0Var, rp1Var);
            case 2:
                return new ju0(2, qx0Var, rp1Var);
            case 3:
                return new ju0(3, qx0Var, rp1Var);
            case 4:
                return new ju0(4, qx0Var, rp1Var);
            case 5:
                return new ju0(5, qx0Var, rp1Var);
            case 6:
                return new ju0(6, qx0Var, rp1Var);
            default:
                return new ju0(7, qx0Var, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        int i = this.Y;
        Object obj2 = wz0.a;
        int i2 = 3;
        int i3 = 4;
        mm7 mm7Var = mm7.a;
        qx0 qx0Var = this.a0;
        hr1 hr1Var = hr1.U;
        int i4 = 1;
        rp1 rp1Var = null;
        switch (i) {
            case 0:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                g06 g06Var = qx0Var.G0;
                oq0 oq0Var = new oq0(2, 2, null);
                this.Z = 1;
                Object objL = pz9.l(g06Var, oq0Var, this);
                return objL == hr1Var ? hr1Var : objL;
            case 1:
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                g06 g06Var2 = qx0Var.g0;
                sy1 sy1Var = qx0Var.f;
                t13 t13VarI = pz9.i(new x72(g06Var2, pz9.i(new vv1(sy1Var.a.v(), sy1Var, 5)), new n5(i2, i4, rp1Var), 2));
                c6 c6Var = new c6(qx0Var, rp1Var, i3);
                this.Z = 1;
                return pz9.f(t13VarI, c6Var, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                t13 t13VarI2 = pz9.i(qx0Var.g.d());
                ef efVar = new ef(6, qx0Var);
                this.Z = 1;
                return t13VarI2.a(efVar, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i8 = this.Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                tz6 tz6Var = qx0Var.H;
                this.Z = 1;
                tz6Var.b(obj2, this);
                return mm7Var == hr1Var ? hr1Var : mm7Var;
            case 4:
                int i9 = this.Z;
                if (i9 != 0) {
                    if (i9 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                t41 t41VarM = qx0Var.h.m();
                x31 x31Var = x31.W;
                this.Z = 1;
                t41VarM.getClass();
                Object objH = f89.h(this, t41VarM.a, false, true, new c60(t41VarM, 19));
                if (objH != hr1Var) {
                    objH = mm7Var;
                }
                return objH == hr1Var ? hr1Var : mm7Var;
            case 5:
                g06 g06Var3 = qx0Var.r0;
                int i10 = this.Z;
                if (i10 != 0) {
                    if (i10 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                zz0 zz0Var = (zz0) qx0Var.I.U.getValue();
                if (((rt0) g06Var3.U.getValue()).c && ((rt0) g06Var3.U.getValue()).b == c85.U && (zz0Var instanceof xz0)) {
                    g21 g21Var = ((xz0) zz0Var).a;
                    if (g21Var instanceof z11) {
                        ((z11) g21Var).b.t.c();
                    }
                }
                if (qx0Var.x0.getValue() != null) {
                    obj2 = yz0.a;
                }
                tz6 tz6Var2 = qx0Var.H;
                this.Z = 1;
                tz6Var2.b(obj2, this);
                return mm7Var == hr1Var ? hr1Var : mm7Var;
            case 6:
                int i11 = this.Z;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                g06 g06Var4 = qx0Var.G0;
                oq0 oq0Var2 = new oq0(2, 3, null);
                this.Z = 1;
                Object objL2 = pz9.l(g06Var4, oq0Var2, this);
                return objL2 == hr1Var ? hr1Var : objL2;
            default:
                int i12 = this.Z;
                if (i12 != 0) {
                    if (i12 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                g06 g06Var5 = qx0Var.G0;
                oq0 oq0Var3 = new oq0(2, 4, null);
                this.Z = 1;
                Object objL3 = pz9.l(g06Var5, oq0Var3, this);
                return objL3 == hr1Var ? hr1Var : objL3;
        }
    }
}
