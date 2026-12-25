package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class oo0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ an0 a0;
    public final /* synthetic */ bn0 b0;
    public final /* synthetic */ xy6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oo0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = an0Var;
        this.b0 = bn0Var;
        this.c0 = xy6Var;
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
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
        }
        return ((oo0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 0);
            case 1:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 1);
            case 2:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 2);
            case 3:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 3);
            case 4:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 4);
            case 5:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 5);
            case 6:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 6);
            case 7:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 7);
            case 8:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 8);
            case 9:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 9);
            case 10:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 10);
            case 11:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 11);
            case 12:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 12);
            case 13:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 13);
            case 14:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 14);
            case 15:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 15);
            case 16:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 16);
            case 17:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 17);
            case 18:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 18);
            case 19:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 19);
            case 20:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 20);
            case 21:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 21);
            default:
                return new oo0(this.a0, this.b0, this.c0, rp1Var, 22);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        bn0 bn0Var = this.b0;
        an0 an0Var = this.a0;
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
                lj ljVar = an0Var.d;
                Float f = new Float(bn0Var.j);
                this.Z = 1;
                return lj.c(ljVar, f, this.c0, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar2 = an0Var.c;
                Float f2 = new Float(bn0Var.i);
                this.Z = 1;
                return lj.c(ljVar2, f2, this.c0, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar3 = an0Var.a;
                Float f3 = new Float(bn0Var.e);
                this.Z = 1;
                return lj.c(ljVar3, f3, this.c0, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar4 = an0Var.b;
                Float f4 = new Float(bn0Var.f);
                this.Z = 1;
                return lj.c(ljVar4, f4, this.c0, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar5 = an0Var.h;
                Float f5 = new Float(bn0Var.g);
                this.Z = 1;
                return lj.c(ljVar5, f5, this.c0, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar6 = an0Var.h;
                float f6 = bn0Var.g;
                this.Z = 1;
                return qz0.B(ljVar6, f6, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar7 = an0Var.i;
                float f7 = bn0Var.h;
                this.Z = 1;
                return qz0.B(ljVar7, f7, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar8 = an0Var.g;
                float f8 = bn0Var.b;
                this.Z = 1;
                return qz0.B(ljVar8, f8, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar9 = an0Var.f;
                float f9 = bn0Var.c;
                this.Z = 1;
                return qz0.B(ljVar9, f9, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar10 = an0Var.h;
                float f10 = bn0Var.g;
                this.Z = 1;
                return qz0.B(ljVar10, f10, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar11 = an0Var.i;
                float f11 = bn0Var.h;
                this.Z = 1;
                return qz0.B(ljVar11, f11, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar12 = an0Var.g;
                float f12 = bn0Var.b;
                this.Z = 1;
                return qz0.B(ljVar12, f12, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar13 = an0Var.f;
                float f13 = bn0Var.c;
                this.Z = 1;
                return qz0.B(ljVar13, f13, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar14 = an0Var.h;
                float f14 = bn0Var.g;
                this.Z = 1;
                return qz0.B(ljVar14, f14, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar15 = an0Var.i;
                float f15 = bn0Var.h;
                this.Z = 1;
                return qz0.B(ljVar15, f15, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar16 = an0Var.g;
                float f16 = bn0Var.b;
                this.Z = 1;
                return qz0.B(ljVar16, f16, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar17 = an0Var.f;
                float f17 = bn0Var.c;
                this.Z = 1;
                return qz0.B(ljVar17, f17, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar18 = an0Var.f;
                float f18 = bn0Var.c;
                this.Z = 1;
                return qz0.B(ljVar18, f18, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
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
                lj ljVar19 = an0Var.h;
                float f19 = bn0Var.g;
                this.Z = 1;
                return qz0.B(ljVar19, f19, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
            case 19:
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
                lj ljVar20 = an0Var.i;
                float f20 = bn0Var.h;
                this.Z = 1;
                return qz0.B(ljVar20, f20, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
            case 20:
                int i22 = this.Z;
                if (i22 != 0) {
                    if (i22 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar21 = an0Var.g;
                float f21 = bn0Var.b;
                this.Z = 1;
                return qz0.B(ljVar21, f21, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
            case 21:
                int i23 = this.Z;
                if (i23 != 0) {
                    if (i23 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar22 = an0Var.d;
                float f22 = bn0Var.j;
                this.Z = 1;
                return qz0.B(ljVar22, f22, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
            default:
                int i24 = this.Z;
                if (i24 != 0) {
                    if (i24 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                lj ljVar23 = an0Var.b;
                float f23 = bn0Var.f;
                this.Z = 1;
                return qz0.B(ljVar23, f23, this.c0, 0.0f, 0.0f, null, null, null, null, this, 1020) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
