package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dg6 extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ jg6 a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ fi7 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg6(jg6 jg6Var, Object obj, fi7 fi7Var, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.a0 = jg6Var;
        this.b0 = obj;
        this.c0 = fi7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                break;
        }
        return ((dg6) u(rp1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        switch (this.Y) {
            case 0:
                return new dg6(this.a0, this.b0, this.c0, rp1Var, 0);
            default:
                return new dg6(this.a0, this.b0, this.c0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        float f;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        jg6 jg6Var = this.a0;
        Object obj2 = this.b0;
        fi7 fi7Var = this.c0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    gf gfVar = new gf(jg6Var, obj2, fi7Var, (rp1) null);
                    this.Z = 1;
                    return l69.d(gfVar, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    jg6Var.M();
                    ji5 ji5Var = jg6Var.c;
                    jg6Var.n = Long.MIN_VALUE;
                    jg6Var.Q(0.0f);
                    if (obj2.equals(jg6Var.d.getValue())) {
                        f = -4.0f;
                    } else {
                        f = obj2.equals(ji5Var.getValue()) ? -5.0f : -3.0f;
                    }
                    fi7Var.r(obj2);
                    fi7Var.o(0L);
                    ji5Var.setValue(obj2);
                    jg6Var.Q(0.0f);
                    jg6Var.C(obj2);
                    fi7Var.k(f);
                    if (f == -3.0f) {
                        this.Z = 1;
                        if (jg6.K(jg6Var, this) == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                fi7Var.j();
                return mm7Var;
        }
    }
}
