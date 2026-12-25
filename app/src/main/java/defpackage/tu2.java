package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tu2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ av2 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu2(av2 av2Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = av2Var;
        this.b0 = i;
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
        }
        return ((tu2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        av2 av2Var = this.a0;
        switch (i) {
            case 0:
                return new tu2(av2Var, rp1Var);
            case 1:
                return new tu2(av2Var, this.b0, rp1Var, 1);
            case 2:
                return new tu2(av2Var, this.b0, rp1Var, 2);
            default:
                return new tu2(av2Var, this.b0, rp1Var, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        boolean z;
        rv2 rv2Var;
        int i2 = this.Y;
        mm7 mm7Var = mm7.a;
        av2 av2Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i2) {
            case 0:
                s62 s62Var = av2Var.b;
                int i3 = this.b0;
                if (i3 == 0) {
                    fy9.e(obj);
                    nv2 nv2Var = (nv2) av2Var.l.U.getValue();
                    i = ((nv2Var == null || !nv2Var.a) ? 0 : 1) ^ 1;
                    t13 t13VarD = s62Var.d();
                    this.Z = i;
                    this.b0 = 1;
                    obj = pz9.k(t13VarD, this);
                    if (obj != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2 || i3 == 3) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.Z;
                fy9.e(obj);
                int iIntValue = ((Number) obj).intValue();
                if (i == 0 || ((Boolean) av2Var.j.U.getValue()).booleanValue()) {
                    z = i != 0;
                    rv2Var = av2Var.i;
                    this.Z = i;
                    this.b0 = 3;
                    if (s62Var.x(z, rv2Var, this) != hr1Var) {
                        return mm7Var;
                    }
                } else {
                    float f = gn1.a;
                    if (iIntValue >= 2) {
                        dq6 dq6Var = av2Var.m;
                        jl7 jl7Var = new jl7("unlock_pro/");
                        this.Z = i;
                        this.b0 = 2;
                        if (dq6Var.b(jl7Var, this) != hr1Var) {
                            return mm7Var;
                        }
                    } else {
                        if (i != 0) {
                        }
                        rv2Var = av2Var.i;
                        this.Z = i;
                        this.b0 = 3;
                        if (s62Var.x(z, rv2Var, this) != hr1Var) {
                            return mm7Var;
                        }
                    }
                }
                return hr1Var;
            case 1:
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
                s62 s62Var2 = av2Var.b;
                int i5 = this.b0;
                rv2 rv2Var2 = av2Var.i;
                this.Z = 1;
                return s62Var2.r(i5, rv2Var2, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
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
                s62 s62Var3 = av2Var.b;
                int i7 = this.b0;
                rv2 rv2Var3 = av2Var.i;
                this.Z = 1;
                return s62Var3.t(i7, rv2Var3, this) == hr1Var ? hr1Var : mm7Var;
            default:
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
                s62 s62Var4 = av2Var.b;
                int i9 = this.b0;
                rv2 rv2Var4 = av2Var.i;
                this.Z = 1;
                return s62Var4.u(i9, rv2Var4, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu2(av2 av2Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 0;
        this.a0 = av2Var;
    }
}
