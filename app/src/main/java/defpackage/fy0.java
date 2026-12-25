package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fy0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public float b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(an0 an0Var, ed0 ed0Var, float f, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = an0Var;
        this.c0 = ed0Var;
        this.b0 = f;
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
        }
        return ((fy0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                return new fy0((an0) this.a0, (ed0) obj2, this.b0, rp1Var);
            case 1:
                return new fy0((an0) this.a0, this.b0, (yl) obj2, rp1Var, 1);
            case 2:
                return new fy0(this.b0, (jg6) this.a0, (uz4) obj2, rp1Var);
            case 3:
                return new fy0((v94) this.a0, this.b0, (oy4) obj2, rp1Var, 3);
            case 4:
                return new fy0((vg) this.a0, this.b0, (yl) obj2, rp1Var, 4);
            default:
                fy0 fy0Var = new fy0((fi7) obj2, rp1Var);
                fy0Var.a0 = obj;
                return fy0Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objA;
        gr1 gr1Var;
        float fI;
        int i = this.Y;
        int i2 = 6;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.c0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar = ((an0) this.a0).j;
                xy6 xy6VarT = qz0.t(this.b0, g58.k, (ed0) obj2);
                this.Z = 1;
                return qz0.B(ljVar, 0.0f, xy6VarT, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
            case 1:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return qz0.B(((an0) this.a0).j, this.b0, (yl) obj2, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                jg6 jg6Var = (jg6) this.a0;
                float f = this.b0;
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    if (f > 0.0f) {
                        this.Z = 1;
                        if (jg6Var.O(f, jg6Var.c.getValue(), this) != hr1Var) {
                        }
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
                fy9.e(obj);
                if (f != 0.0f) {
                    return mm7Var;
                }
                uz4 uz4Var = (uz4) obj2;
                this.Z = 2;
                fi7 fi7Var = jg6Var.f;
                if (fi7Var == null || ((oz3.d(jg6Var.d.getValue(), uz4Var) && oz3.d(jg6Var.c.getValue(), uz4Var)) || (objA = bz4.a(jg6Var.m, new dg6(jg6Var, uz4Var, fi7Var, null, 1), this)) != hr1Var)) {
                    objA = mm7Var;
                }
                if (objA != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 3:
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
                tw0 tw0VarO = a5a.o(new fj2((v94) this.a0, i2));
                df5 df5Var = new df5(this.b0, (oy4) obj2);
                this.Z = 1;
                return tw0VarO.a(df5Var, this) == hr1Var ? hr1Var : mm7Var;
            case 4:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return lj.c(((vg) this.a0).o0, new Float(this.b0), (yl) obj2, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    gr1 gr1Var2 = (gr1) this.a0;
                    gr1Var = gr1Var2;
                    fI = p7a.i(gr1Var2.g());
                } else {
                    if (i8 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fI = this.b0;
                    gr1Var = (gr1) this.a0;
                    fy9.e(obj);
                }
                while (l69.f(gr1Var)) {
                    q60 q60Var = new q60((fi7) obj2, fI, i2);
                    this.a0 = gr1Var;
                    this.b0 = fI;
                    this.Z = 1;
                    xq1 xq1Var = this.V;
                    xq1Var.getClass();
                    if (op8.b(xq1Var).a(q60Var, this) == hr1Var) {
                        return hr1Var;
                    }
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(float f, jg6 jg6Var, uz4 uz4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.b0 = f;
        this.a0 = jg6Var;
        this.c0 = uz4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy0(fi7 fi7Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.c0 = fi7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy0(Object obj, float f, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = f;
        this.c0 = obj2;
    }
}
