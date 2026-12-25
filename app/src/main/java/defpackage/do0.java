package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class do0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xl a0;
    public final /* synthetic */ bn0 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ ns1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ do0(xl xlVar, bn0 bn0Var, int i, ns1 ns1Var, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = xlVar;
        this.b0 = bn0Var;
        this.c0 = i;
        this.d0 = ns1Var;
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
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
        }
        return ((do0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 0);
            case 1:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 1);
            case 2:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 2);
            case 3:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 3);
            case 4:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 4);
            case 5:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 5);
            case 6:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 6);
            case 7:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 7);
            case 8:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 8);
            case 9:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 9);
            case 10:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 10);
            case 11:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 11);
            case 12:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 12);
            case 13:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 13);
            case 14:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 14);
            case 15:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 15);
            case 16:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 16);
            case 17:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 17);
            case 18:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 18);
            default:
                return new do0(this.a0, this.b0, this.c0, this.d0, rp1Var, 19);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        bn0 bn0Var = this.b0;
        xl xlVar = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar = ((an0) xlVar.X).c;
                float f = bn0Var.i;
                this.Z = 1;
                return ro0.b(ljVar, f, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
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
                lj ljVar2 = ((an0) xlVar.X).e;
                float f2 = bn0Var.a;
                this.Z = 1;
                return ro0.b(ljVar2, f2, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar3 = ((an0) xlVar.X).g;
                float f3 = bn0Var.b;
                this.Z = 1;
                return ro0.b(ljVar3, f3, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar4 = ((an0) xlVar.X).f;
                float f4 = bn0Var.c;
                this.Z = 1;
                return ro0.b(ljVar4, f4, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar5 = ((an0) xlVar.X).d;
                float f5 = bn0Var.j;
                this.Z = 1;
                return ro0.b(ljVar5, f5, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar6 = ((an0) xlVar.X).h;
                float f6 = bn0Var.g;
                this.Z = 1;
                return ro0.b(ljVar6, f6, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 6:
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
                lj ljVar7 = ((an0) xlVar.X).i;
                float f7 = bn0Var.h;
                this.Z = 1;
                return ro0.b(ljVar7, f7, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar8 = ((an0) xlVar.X).b;
                float f8 = bn0Var.f;
                this.Z = 1;
                return ro0.b(ljVar8, f8, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 8:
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
                lj ljVar9 = ((an0) xlVar.X).a;
                float f9 = bn0Var.e;
                this.Z = 1;
                return ro0.b(ljVar9, f9, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 9:
                int i11 = this.Z;
                if (i11 != 0) {
                    if (i11 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar10 = ((an0) xlVar.X).c;
                float f10 = bn0Var.i;
                this.Z = 1;
                return ro0.b(ljVar10, f10, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 10:
                int i12 = this.Z;
                if (i12 != 0) {
                    if (i12 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar11 = ((an0) xlVar.X).a;
                float f11 = bn0Var.e;
                this.Z = 1;
                return ro0.b(ljVar11, f11, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 11:
                int i13 = this.Z;
                if (i13 != 0) {
                    if (i13 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar12 = ((an0) xlVar.X).c;
                float f12 = bn0Var.i;
                this.Z = 1;
                return ro0.b(ljVar12, f12, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 12:
                int i14 = this.Z;
                if (i14 != 0) {
                    if (i14 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar13 = ((an0) xlVar.X).e;
                float f13 = bn0Var.a;
                this.Z = 1;
                return ro0.b(ljVar13, f13, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 13:
                int i15 = this.Z;
                if (i15 != 0) {
                    if (i15 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar14 = ((an0) xlVar.X).g;
                float f14 = bn0Var.b;
                this.Z = 1;
                return ro0.b(ljVar14, f14, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 14:
                int i16 = this.Z;
                if (i16 != 0) {
                    if (i16 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar15 = ((an0) xlVar.X).f;
                float f15 = bn0Var.c;
                this.Z = 1;
                return ro0.b(ljVar15, f15, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 15:
                int i17 = this.Z;
                if (i17 != 0) {
                    if (i17 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar16 = ((an0) xlVar.X).d;
                float f16 = bn0Var.j;
                this.Z = 1;
                return ro0.b(ljVar16, f16, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 16:
                int i18 = this.Z;
                if (i18 != 0) {
                    if (i18 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar17 = ((an0) xlVar.X).h;
                float f17 = bn0Var.g;
                this.Z = 1;
                return ro0.b(ljVar17, f17, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 17:
                int i19 = this.Z;
                if (i19 != 0) {
                    if (i19 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar18 = ((an0) xlVar.X).i;
                float f18 = bn0Var.h;
                this.Z = 1;
                return ro0.b(ljVar18, f18, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            case 18:
                int i20 = this.Z;
                if (i20 != 0) {
                    if (i20 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar19 = ((an0) xlVar.X).b;
                float f19 = bn0Var.f;
                this.Z = 1;
                return ro0.b(ljVar19, f19, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i21 = this.Z;
                if (i21 != 0) {
                    if (i21 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar20 = ((an0) xlVar.X).a;
                float f20 = bn0Var.e;
                this.Z = 1;
                return ro0.b(ljVar20, f20, this.c0, this.d0, 0, this) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
