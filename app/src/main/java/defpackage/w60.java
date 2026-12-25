package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w60 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ sq6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w60(sq6 sq6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = sq6Var;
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
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((w60) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        sq6 sq6Var = this.a0;
        switch (i) {
            case 0:
                return new w60(sq6Var, rp1Var, 0);
            case 1:
                return new w60(sq6Var, rp1Var, 1);
            case 2:
                return new w60(sq6Var, rp1Var, 2);
            case 3:
                return new w60(sq6Var, rp1Var, 3);
            case 4:
                return new w60(sq6Var, rp1Var, 4);
            case 5:
                return new w60(sq6Var, rp1Var, 5);
            case 6:
                return new w60(sq6Var, rp1Var, 6);
            case 7:
                return new w60(sq6Var, rp1Var, 7);
            case 8:
                return new w60(sq6Var, rp1Var, 8);
            case 9:
                return new w60(sq6Var, rp1Var, 9);
            case 10:
                return new w60(sq6Var, rp1Var, 10);
            default:
                return new w60(sq6Var, rp1Var, 11);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objB;
        Object objB2;
        int i = this.Y;
        tq6 tq6Var = tq6.V;
        mm7 mm7Var = mm7.a;
        sq6 sq6Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.f(this) == hr1Var ? hr1Var : mm7Var;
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
                    this.Z = 1;
                    return sq6Var.d(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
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
                this.Z = 1;
                if (!((Boolean) sq6Var.c.n(tq6Var)).booleanValue() || (objB = sq6Var.b(tq6Var, sq6Var.f, this)) != hr1Var) {
                    objB = mm7Var;
                }
                return objB == hr1Var ? hr1Var : mm7Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.g(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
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
                this.Z = 1;
                if (!((Boolean) sq6Var.c.n(tq6Var)).booleanValue() || (objB2 = sq6Var.b(tq6Var, sq6Var.f, this)) != hr1Var) {
                    objB2 = mm7Var;
                }
                return objB2 == hr1Var ? hr1Var : mm7Var;
            case 5:
                int i7 = this.Z;
                if (i7 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.f(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i7 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.d(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i8 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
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
                if (((tq6) ((mc2) sq6Var.e.h).getValue()) != tq6.U) {
                    return mm7Var;
                }
                this.Z = 1;
                return sq6Var.g(this) == hr1Var ? hr1Var : mm7Var;
            case 8:
                int i10 = this.Z;
                if (i10 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.d(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i10 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                int i11 = this.Z;
                if (i11 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.f(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i11 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                int i12 = this.Z;
                if (i12 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.d(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i12 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i13 = this.Z;
                if (i13 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return sq6Var.d(this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i13 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
