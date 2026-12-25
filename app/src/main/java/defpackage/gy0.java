package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gy0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ float d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gy0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, float f, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = an0Var;
        this.b0 = bn0Var;
        this.c0 = xy6Var;
        this.d0 = f;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((gy0) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((gy0) v((rp1) obj2, (xe6) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        switch (i) {
            case 0:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 0);
            case 1:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 1);
            case 2:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 2);
            case 3:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 3);
            case 4:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 4);
            case 5:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 5);
            case 6:
                return new gy0((an0) this.a0, (bn0) obj3, (xy6) obj2, this.d0, rp1Var, 6);
            default:
                gy0 gy0Var = new gy0(this.d0, (yl) obj3, (g26) obj2, rp1Var);
                gy0Var.a0 = obj;
                return gy0Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        float f = this.d0;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.c0;
        Object obj3 = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return qz0.B(((an0) this.a0).b, ((bn0) obj3).f, (xy6) obj2, this.d0, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                bn0 bn0Var = (bn0) obj3;
                an0 an0Var = (an0) this.a0;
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
                lj ljVar = an0Var.a;
                float fN = qz0.n(qz0.l(ljVar), ((Number) an0Var.a.e()).floatValue(), bn0Var.e, f, 0.0f);
                this.Z = 1;
                return qz0.B(ljVar, bn0Var.e, (xy6) obj2, fN, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
            case 2:
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar2 = ((an0) this.a0).b;
                float f2 = ((bn0) obj3).f;
                float fU = qz0.u(ljVar2, f2, f, 0.5f);
                this.Z = 1;
                return qz0.B(ljVar2, f2, (xy6) obj2, fU, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar3 = ((an0) this.a0).a;
                float f3 = ((bn0) obj3).e;
                xy6 xy6Var = (xy6) obj2;
                float fU2 = qz0.u(ljVar3, f3, f, 0.0f);
                this.Z = 1;
                return qz0.B(ljVar3, f3, xy6Var, fU2, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
            case 4:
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
                lj ljVar4 = ((an0) this.a0).c;
                float f4 = ((bn0) obj3).i;
                xy6 xy6Var2 = (xy6) obj2;
                float fU3 = qz0.u(ljVar4, f4, f, 0.0f);
                this.Z = 1;
                return qz0.B(ljVar4, f4, xy6Var2, fU3, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
            case 5:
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
                lj ljVar5 = ((an0) this.a0).d;
                float f5 = ((bn0) obj3).j;
                xy6 xy6Var3 = (xy6) obj2;
                float fU4 = qz0.u(ljVar5, f5, f, 0.0f);
                this.Z = 1;
                return qz0.B(ljVar5, f5, xy6Var3, fU4, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
            case 6:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return qz0.B(((an0) this.a0).a, ((bn0) obj3).e, (xy6) obj2, this.d0, 0.0f, null, null, null, null, this, 1016) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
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
                yl ylVar = (yl) obj3;
                ow4 ow4Var = new ow4(23, (g26) obj2, (xe6) this.a0);
                this.Z = 1;
                return p7a.c(0.0f, this.d0, ylVar, ow4Var, this, 4) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy0(float f, yl ylVar, g26 g26Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 7;
        this.d0 = f;
        this.b0 = ylVar;
        this.c0 = g26Var;
    }
}
