package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dr extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ lj a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dr(lj ljVar, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ljVar;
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
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                break;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                break;
        }
        return ((dr) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        lj ljVar = this.a0;
        switch (i) {
            case 0:
                return new dr(ljVar, rp1Var, 0);
            case 1:
                return new dr(ljVar, rp1Var, 1);
            case 2:
                return new dr(ljVar, rp1Var, 2);
            case 3:
                return new dr(ljVar, rp1Var, 3);
            case 4:
                return new dr(ljVar, rp1Var, 4);
            case 5:
                return new dr(ljVar, rp1Var, 5);
            case 6:
                return new dr(ljVar, rp1Var, 6);
            case 7:
                return new dr(ljVar, rp1Var, 7);
            case 8:
                return new dr(ljVar, rp1Var, 8);
            case 9:
                return new dr(ljVar, rp1Var, 9);
            case 10:
                return new dr(ljVar, rp1Var, 10);
            case 11:
                return new dr(ljVar, rp1Var, 11);
            case 12:
                return new dr(ljVar, rp1Var, 12);
            case 13:
                return new dr(ljVar, rp1Var, 13);
            case 14:
                return new dr(ljVar, rp1Var, 14);
            case 15:
                return new dr(ljVar, rp1Var, 15);
            case 16:
                return new dr(ljVar, rp1Var, 16);
            case 17:
                return new dr(ljVar, rp1Var, 17);
            case 18:
                return new dr(ljVar, rp1Var, 18);
            case 19:
                return new dr(ljVar, rp1Var, 19);
            case 20:
                return new dr(ljVar, rp1Var, 20);
            case 21:
                return new dr(ljVar, rp1Var, 21);
            case 22:
                return new dr(ljVar, rp1Var, 22);
            case 23:
                return new dr(ljVar, rp1Var, 23);
            case 24:
                return new dr(ljVar, rp1Var, 24);
            case 25:
                return new dr(ljVar, rp1Var, 25);
            case 26:
                return new dr(ljVar, rp1Var, 26);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return new dr(ljVar, rp1Var, 27);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new dr(ljVar, rp1Var, 28);
            default:
                return new dr(ljVar, rp1Var, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:369:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:390:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:438:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object obj2;
        Float f;
        xy6 xy6VarE;
        Float f2;
        lj7 lj7Var;
        lj ljVar;
        ch2 ch2Var;
        lj7 lj7Var2;
        Float f3;
        lj7 lj7Var3;
        lj ljVar2;
        Float f4;
        lj7 lj7Var4;
        Float f5;
        lj7 lj7Var5;
        Float f6;
        lj7 lj7Var6;
        int i = this.Y;
        lj ljVar3 = this.a0;
        mm7 mm7Var = mm7.a;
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
                Float f7 = new Float(1.0f);
                xy6 xy6VarE2 = u2a.e(0.65f, 400.0f, null, 4);
                this.Z = 1;
                return lj.c(this.a0, f7, xy6VarE2, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    Float f8 = new Float(0.0f);
                    this.Z = 1;
                    return lj.c(this.a0, f8, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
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
                    if (((Number) ljVar3.e()).floatValue() > 0.05f) {
                        Float f9 = new Float(0.2f);
                        lj7 lj7VarF = u2a.f(160, 0, vz0.b, 2);
                        this.Z = 1;
                        if (lj.c(this.a0, f9, lj7VarF, null, null, this, 12) != hr1Var) {
                        }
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
                fy9.e(obj);
                Float f10 = new Float(1.0f);
                xy6 xy6VarE3 = u2a.e(1.0f, 1500.0f, null, 4);
                this.Z = 2;
                if (lj.c(this.a0, f10, xy6VarE3, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 3:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    if (((Number) ljVar3.e()).floatValue() > 0.05f) {
                        Float f11 = new Float(0.2f);
                        lj7 lj7VarF2 = u2a.f(160, 0, vz0.b, 2);
                        this.Z = 1;
                        if (lj.c(this.a0, f11, lj7VarF2, null, null, this, 12) != hr1Var) {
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
                Float f12 = new Float(1.0f);
                xy6 xy6VarE4 = u2a.e(1.0f, 1500.0f, null, 4);
                this.Z = 2;
                if (lj.c(this.a0, f12, xy6VarE4, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 4:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    if (((Number) ljVar3.e()).floatValue() > 0.05f) {
                        Float f13 = new Float(0.2f);
                        lj7 lj7VarF3 = u2a.f(160, 0, vz0.b, 2);
                        this.Z = 1;
                        obj2 = null;
                        if (lj.c(this.a0, f13, lj7VarF3, null, null, this, 12) != hr1Var) {
                        }
                        return hr1Var;
                    }
                    f = new Float(1.0f);
                    xy6VarE = u2a.e(r4, 1500.0f, obj2, 4);
                    this.Z = 2;
                    if (lj.c(this.a0, f, xy6VarE, null, null, this, 12) != hr1Var) {
                        return mm7Var;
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
                fy9.e(obj);
                obj2 = null;
                f = new Float(1.0f);
                xy6VarE = u2a.e(r4, 1500.0f, obj2, 4);
                this.Z = 2;
                if (lj.c(this.a0, f, xy6VarE, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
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
                Float f14 = new Float(1.0f);
                xy6 xy6VarE5 = u2a.e(0.8f, 1500.0f, null, 4);
                this.Z = 1;
                return lj.c(this.a0, f14, xy6VarE5, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                Float f15 = new Float(0.0f);
                xy6 xy6VarE6 = u2a.e(1.0f, 200.0f, null, 4);
                this.Z = 1;
                return lj.c(this.a0, f15, xy6VarE6, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                Float f16 = new Float(0.0f);
                xy6 xy6VarE7 = u2a.e(1.0f, 200.0f, null, 4);
                this.Z = 1;
                return lj.c(this.a0, f16, xy6VarE7, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                Float f17 = new Float(0.0f);
                xy6 xy6VarE8 = u2a.e(0.8f, 1500.0f, null, 4);
                this.Z = 1;
                return lj.c(this.a0, f17, xy6VarE8, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                Float f18 = new Float(0.0f);
                xy6 xy6VarE9 = u2a.e(0.8f, 210.0f, null, 4);
                this.Z = 1;
                return lj.c(this.a0, f18, xy6VarE9, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 10:
                int i12 = this.Z;
                if (i12 == 0) {
                    fy9.e(obj);
                    Float f19 = new Float(0.92f);
                    this.Z = 1;
                    if (ljVar3.h(this, f19) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i12 != 1) {
                    if (i12 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f20 = new Float(1.0f);
                xy6 xy6Var = rk3.k;
                this.Z = 2;
                if (lj.c(this.a0, f20, xy6Var, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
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
                Float f21 = new Float(1.0f);
                lj7 lj7VarF4 = u2a.f(120, 0, null, 6);
                this.Z = 1;
                return lj.c(this.a0, f21, lj7VarF4, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 12:
                int i14 = this.Z;
                if (i14 == 0) {
                    fy9.e(obj);
                    Float f22 = new Float(10.0f);
                    lj7 lj7Var7 = mn1.d;
                    this.Z = 1;
                    if (lj.c(this.a0, f22, lj7Var7, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i14 == 1) {
                    fy9.e(obj);
                } else {
                    if (i14 != 2) {
                        if (i14 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                f2 = new Float(0.0f);
                lj7Var = mn1.k;
                this.Z = 3;
                if (lj.c(this.a0, f2, lj7Var, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                Float f23 = new Float(-5.0f);
                lj7 lj7Var8 = mn1.i;
                this.Z = 2;
                if (lj.c(this.a0, f23, lj7Var8, null, null, this, 12) != hr1Var) {
                    f2 = new Float(0.0f);
                    lj7Var = mn1.k;
                    this.Z = 3;
                    if (lj.c(this.a0, f2, lj7Var, null, null, this, 12) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 13:
                int i15 = this.Z;
                lj ljVar4 = this.a0;
                if (i15 == 0) {
                    fy9.e(obj);
                    ch2 ch2Var2 = new ch2(st6.d * 0.95f);
                    ljVar = ljVar4;
                    lj7 lj7Var9 = mn1.c;
                    this.Z = 1;
                    if (lj.c(ljVar, ch2Var2, lj7Var9, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i15 == 1) {
                    fy9.e(obj);
                    ljVar = ljVar4;
                } else {
                    if (i15 != 2) {
                        if (i15 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    ljVar = ljVar4;
                }
                ch2Var = new ch2(st6.d);
                lj7Var2 = mn1.l;
                this.Z = 3;
                if (lj.c(ljVar, ch2Var, lj7Var2, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                ch2 ch2Var3 = new ch2(st6.d * 1.1f);
                lj7 lj7Var10 = mn1.j;
                this.Z = 2;
                if (lj.c(ljVar, ch2Var3, lj7Var10, null, null, this, 12) != hr1Var) {
                    ch2Var = new ch2(st6.d);
                    lj7Var2 = mn1.l;
                    this.Z = 3;
                    if (lj.c(ljVar, ch2Var, lj7Var2, null, null, this, 12) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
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
                Float f24 = new Float(0.0f);
                lj7 lj7Var11 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f24, lj7Var11, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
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
                int i18 = st6.a;
                ch2 ch2Var4 = new ch2(24.0f);
                lj7 lj7Var12 = mn1.c;
                this.Z = 1;
                return lj.c(this.a0, ch2Var4, lj7Var12, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 16:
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
                ef1 ef1Var = new ef1(ef1.i);
                lj7 lj7Var13 = mn1.b;
                this.Z = 1;
                return lj.c(this.a0, ef1Var, lj7Var13, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 17:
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
                Float f25 = new Float(360.0f);
                iv3 iv3VarB = u2a.b(u2a.f(4666, 0, nm2.d, 2), c46.U, 0L, 4);
                this.Z = 1;
                return lj.c(this.a0, f25, iv3VarB, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 18:
                int i21 = this.Z;
                if (i21 == 0) {
                    fy9.e(obj);
                    ch2 ch2Var5 = new ch2(st6.d);
                    this.Z = 1;
                    return lj.c(this.a0, ch2Var5, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
                }
                if (i21 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                int i22 = this.Z;
                if (i22 == 0) {
                    fy9.e(obj);
                    Float f26 = new Float(10.0f);
                    lj7 lj7Var14 = mn1.d;
                    this.Z = 1;
                    if (lj.c(this.a0, f26, lj7Var14, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i22 == 1) {
                    fy9.e(obj);
                } else {
                    if (i22 != 2) {
                        if (i22 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                f3 = new Float(0.0f);
                lj7Var3 = mn1.k;
                this.Z = 3;
                if (lj.c(this.a0, f3, lj7Var3, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                Float f27 = new Float(-5.0f);
                lj7 lj7Var15 = mn1.i;
                this.Z = 2;
                if (lj.c(this.a0, f27, lj7Var15, null, null, this, 12) != hr1Var) {
                    f3 = new Float(0.0f);
                    lj7Var3 = mn1.k;
                    this.Z = 3;
                    if (lj.c(this.a0, f3, lj7Var3, null, null, this, 12) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 20:
                int i23 = this.Z;
                lj ljVar5 = this.a0;
                if (i23 == 0) {
                    fy9.e(obj);
                    Float f28 = new Float(mn1.m);
                    ljVar2 = ljVar5;
                    lj7 lj7Var16 = mn1.d;
                    this.Z = 1;
                    if (lj.c(ljVar2, f28, lj7Var16, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i23 == 1) {
                    fy9.e(obj);
                    ljVar2 = ljVar5;
                } else {
                    if (i23 != 2) {
                        if (i23 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                    ljVar2 = ljVar5;
                }
                ns1 ns1Var = mn1.a;
                f4 = new Float(0.0f);
                lj7Var4 = mn1.k;
                this.Z = 3;
                if (lj.c(ljVar2, f4, lj7Var4, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                Float f29 = new Float(mn1.n);
                lj7 lj7Var17 = mn1.i;
                this.Z = 2;
                if (lj.c(ljVar2, f29, lj7Var17, null, null, this, 12) != hr1Var) {
                    ns1 ns1Var2 = mn1.a;
                    f4 = new Float(0.0f);
                    lj7Var4 = mn1.k;
                    this.Z = 3;
                    if (lj.c(ljVar2, f4, lj7Var4, null, null, this, 12) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 21:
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
                Float f30 = new Float(1.0f);
                lj7 lj7Var18 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f30, lj7Var18, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 22:
                int i25 = this.Z;
                if (i25 != 0) {
                    if (i25 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                int i26 = st6.a;
                ch2 ch2Var6 = new ch2(24.0f);
                this.Z = 1;
                return lj.c(this.a0, ch2Var6, null, null, null, this, 14) == hr1Var ? hr1Var : mm7Var;
            case 23:
                int i27 = this.Z;
                if (i27 != 0) {
                    if (i27 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f31 = new Float(-15.0f);
                lj7 lj7Var19 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f31, lj7Var19, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 24:
                int i28 = this.Z;
                if (i28 != 0) {
                    if (i28 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ns1 ns1Var3 = mn1.a;
                Float f32 = new Float(0.0f);
                lj7 lj7Var20 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f32, lj7Var20, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 25:
                int i29 = this.Z;
                if (i29 != 0) {
                    if (i29 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f33 = new Float(0.0f);
                lj7 lj7Var21 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f33, lj7Var21, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            case 26:
                int i30 = this.Z;
                if (i30 == 0) {
                    fy9.e(obj);
                    Float f34 = new Float(10.0f);
                    lj7 lj7Var22 = mn1.d;
                    this.Z = 1;
                    if (lj.c(this.a0, f34, lj7Var22, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i30 == 1) {
                    fy9.e(obj);
                } else {
                    if (i30 != 2) {
                        if (i30 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                f5 = new Float(0.0f);
                lj7Var5 = mn1.k;
                this.Z = 3;
                if (lj.c(this.a0, f5, lj7Var5, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                Float f35 = new Float(-5.0f);
                lj7 lj7Var23 = mn1.i;
                this.Z = 2;
                if (lj.c(this.a0, f35, lj7Var23, null, null, this, 12) != hr1Var) {
                    f5 = new Float(0.0f);
                    lj7Var5 = mn1.k;
                    this.Z = 3;
                    if (lj.c(this.a0, f5, lj7Var5, null, null, this, 12) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                int i31 = this.Z;
                if (i31 == 0) {
                    fy9.e(obj);
                    Float f36 = new Float(mn1.m);
                    lj7 lj7Var24 = mn1.d;
                    this.Z = 1;
                    if (lj.c(this.a0, f36, lj7Var24, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i31 == 1) {
                    fy9.e(obj);
                } else {
                    if (i31 != 2) {
                        if (i31 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ns1 ns1Var4 = mn1.a;
                f6 = new Float(0.0f);
                lj7Var6 = mn1.k;
                this.Z = 3;
                if (lj.c(this.a0, f6, lj7Var6, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                Float f37 = new Float(mn1.n);
                lj7 lj7Var25 = mn1.i;
                this.Z = 2;
                if (lj.c(this.a0, f37, lj7Var25, null, null, this, 12) != hr1Var) {
                    ns1 ns1Var5 = mn1.a;
                    f6 = new Float(0.0f);
                    lj7Var6 = mn1.k;
                    this.Z = 3;
                    if (lj.c(this.a0, f6, lj7Var6, null, null, this, 12) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                int i32 = this.Z;
                if (i32 != 0) {
                    if (i32 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f38 = new Float(1.0f);
                lj7 lj7Var26 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f38, lj7Var26, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
            default:
                int i33 = this.Z;
                if (i33 != 0) {
                    if (i33 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Float f39 = new Float(-15.0f);
                lj7 lj7Var27 = mn1.d;
                this.Z = 1;
                return lj.c(this.a0, f39, lj7Var27, null, null, this, 12) == hr1Var ? hr1Var : mm7Var;
        }
    }
}
