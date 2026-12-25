package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ny0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ an0 a0;
    public final /* synthetic */ xy6 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ny0(an0 an0Var, xy6 xy6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = an0Var;
        this.b0 = xy6Var;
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
        }
        return ((ny0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xy6 xy6Var = this.b0;
        an0 an0Var = this.a0;
        switch (i) {
            case 0:
                return new ny0(an0Var, xy6Var, rp1Var, 0);
            case 1:
                return new ny0(an0Var, xy6Var, rp1Var, 1);
            case 2:
                return new ny0(an0Var, xy6Var, rp1Var, 2);
            case 3:
                return new ny0(an0Var, xy6Var, rp1Var, 3);
            case 4:
                return new ny0(an0Var, xy6Var, rp1Var, 4);
            case 5:
                return new ny0(an0Var, xy6Var, rp1Var, 5);
            default:
                return new ny0(an0Var, xy6Var, rp1Var, 6);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        an0 an0Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    lj ljVar = an0Var.k;
                    this.Z = 1;
                    return qz0.B(ljVar, 1.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    lj ljVar2 = an0Var.j;
                    this.Z = 1;
                    return qz0.B(ljVar2, 0.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    lj ljVar3 = an0Var.k;
                    this.Z = 1;
                    return qz0.B(ljVar3, 1.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    lj ljVar4 = an0Var.k;
                    this.Z = 1;
                    return qz0.B(ljVar4, 1.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    lj ljVar5 = an0Var.k;
                    this.Z = 1;
                    return qz0.B(ljVar5, 1.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    lj ljVar6 = an0Var.j;
                    this.Z = 1;
                    return qz0.B(ljVar6, 0.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                    lj ljVar7 = an0Var.k;
                    this.Z = 1;
                    return qz0.B(ljVar7, 1.0f, this.b0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
