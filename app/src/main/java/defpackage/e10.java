package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(v94 v94Var, int i, int i2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 9;
        this.b0 = v94Var;
        this.Z = i;
        this.a0 = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 7:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 8:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                ((e10) v((rp1) obj2, (xe6) obj)).x(mm7Var);
                return mm7Var;
            case 10:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 11:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 12:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((e10) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        int i2 = this.a0;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                return new e10((rc2) obj2, i2, rp1Var, 0);
            case 1:
                return new e10((u10) obj2, i2, rp1Var, 1);
            case 2:
                return new e10((da0) obj2, i2, rp1Var, 2);
            case 3:
                return new e10((gi5) obj2, i2, rp1Var, 3);
            case 4:
                return new e10(rp1Var, (z83) obj2, i2);
            case 5:
                return new e10((v92) obj2, i2, rp1Var, 5);
            case 6:
                return new e10((k81) obj2, i2, rp1Var, 6);
            case 7:
                return new e10((lb2) obj2, rp1Var, i2);
            case 8:
                return new e10((g94) obj2, i2, rp1Var, 8);
            case 9:
                return new e10((v94) obj2, this.Z, i2, rp1Var);
            case 10:
                return new e10((bx4) obj2, i2, rp1Var, 10);
            case 11:
                return new e10((m85) obj2, i2, rp1Var, 11);
            case 12:
                return new e10((wn6) obj2, i2, rp1Var, 12);
            default:
                return new e10((rx7) obj2, i2, rp1Var, 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        lj ljVar;
        Float f;
        int i = this.Y;
        pl7 pl7Var = pl7.a;
        int i2 = 0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        int i3 = this.a0;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                rc2 rc2Var = (rc2) obj2;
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
                float fI = rc2Var.r0.i();
                lj ljVarA = pk4.a(fI);
                float f2 = 1.0f + fI;
                ljVarA.j(new Float(fI), new Float(f2));
                Float f3 = new Float(f2);
                iv3 iv3VarB = u2a.b(u2a.f(i3, 0, nm2.d, 2), c46.U, 0L, 4);
                d10 d10Var = new d10(rc2Var, i2);
                this.Z = 1;
                return lj.c(ljVarA, f3, iv3VarB, null, d10Var, this, 4) == hr1Var ? hr1Var : mm7Var;
            case 1:
                u10 u10Var = (u10) obj2;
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
                u10Var.e.r().b(new ff1(i3, 1));
                dq6 dq6Var = u10Var.q;
                this.Z = 1;
                return dq6Var.b(pl7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                da0 da0Var = (da0) obj2;
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    lj ljVar2 = da0Var.g;
                    Float f4 = new Float(0.0f);
                    this.Z = 1;
                    if (ljVar2.h(this, f4) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 == 1) {
                    fy9.e(obj);
                } else {
                    if (i6 != 2) {
                        if (i6 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                ljVar = da0Var.g;
                f = new Float(0.0f);
                this.Z = 3;
                if (ljVar.h(this, f) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                lj ljVar3 = da0Var.g;
                Float f5 = new Float(1.0f);
                lj7 lj7VarF = u2a.f(i3, 0, nm2.d, 2);
                this.Z = 2;
                if (lj.c(ljVar3, f5, lj7VarF, null, null, this, 12) != hr1Var) {
                    ljVar = da0Var.g;
                    f = new Float(0.0f);
                    this.Z = 3;
                    if (ljVar.h(this, f) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 3:
                int i7 = this.Z;
                if (i7 != 0) {
                    if (i7 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                tw0 tw0VarO = a5a.o(new o8(15, (gi5) obj2));
                pn0 pn0Var = new pn0(i3, null);
                this.Z = 1;
                Object objL = pz9.l(tw0VarO, pn0Var, this);
                return objL == hr1Var ? hr1Var : objL;
            case 4:
                int i8 = this.Z;
                if (i8 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(i3, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i8 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                z83 z83Var = (z83) obj2;
                if (z83Var == null) {
                    return mm7Var;
                }
                z83Var.n(et7.Y);
                return mm7Var;
            case 5:
                int i9 = this.Z;
                if (i9 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return ug5.g((v92) obj2, i3, null, this, 6) == hr1Var ? hr1Var : mm7Var;
                }
                if (i9 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                k81 k81Var = (k81) obj2;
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
                k81Var.b.r().b(new ff1(i3, 1));
                dq6 dq6Var2 = k81Var.f;
                this.Z = 1;
                return dq6Var2.b(pl7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 7:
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
                eb2 eb2VarI = lb2.j((lb2) obj2).i(i3);
                this.Z = 1;
                Object objK = ((ei1) eb2VarI).k(this);
                return objK == hr1Var ? hr1Var : objK;
            case 8:
                int i12 = this.Z;
                if (i12 == 0) {
                    fy9.e(obj);
                    a94 a94Var = ((g94) obj2).j0;
                    this.Z = 1;
                    return a94Var.c(i3, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i12 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                fy9.e(obj);
                ((v94) obj2).m(this.Z, i3, true);
                return mm7Var;
            case 10:
                int i13 = this.Z;
                if (i13 == 0) {
                    fy9.e(obj);
                    sy1 sy1Var = ((bx4) obj2).b;
                    this.Z = 1;
                    return sy1Var.q(i3, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i13 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                int i14 = this.Z;
                if (i14 == 0) {
                    fy9.e(obj);
                    d12 d12Var = ((m85) obj2).c;
                    this.Z = 1;
                    return d12Var.w(i3, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i14 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                int i15 = this.Z;
                if (i15 == 0) {
                    fy9.e(obj);
                    v22 v22Var = ((wn6) obj2).h;
                    this.Z = 1;
                    return v22Var.l(i3, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i15 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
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
                dq6 dq6Var3 = ((rx7) obj2).i;
                ol7 ol7Var = new ol7(i3);
                this.Z = 1;
                return dq6Var3.b(ol7Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(lb2 lb2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = 7;
        this.b0 = lb2Var;
        this.a0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e10(rp1 rp1Var, z83 z83Var, int i) {
        super(2, rp1Var);
        this.Y = 4;
        this.a0 = i;
        this.b0 = z83Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e10(Object obj, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.b0 = obj;
        this.a0 = i;
    }
}
