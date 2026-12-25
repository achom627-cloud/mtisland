package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tu3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ uu3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu3(uu3 uu3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = uu3Var;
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
        return ((tu3) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        uu3 uu3Var = this.a0;
        switch (i) {
            case 0:
                return new tu3(uu3Var, rp1Var, 0);
            case 1:
                return new tu3(uu3Var, rp1Var, 1);
            case 2:
                return new tu3(uu3Var, rp1Var, 2);
            default:
                return new tu3(uu3Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        long j;
        int i = this.Y;
        uu3 uu3Var = this.a0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    lj ljVar = uu3Var.s0;
                    if (ljVar != null) {
                        ma7 ma7VarS = uu3Var.r0;
                        if (ma7VarS == null) {
                            ma7VarS = cn2.s(((hn4) d39.b(uu3Var, jn4.a)).a, (bd7) d39.b(uu3Var, cd7.a));
                        }
                        boolean z = uu3Var.k0;
                        boolean z2 = uu3Var.l0;
                        boolean z3 = uu3Var.p0;
                        if (!z) {
                            j = ma7VarS.n;
                        } else if (z2) {
                            j = ma7VarS.o;
                        } else {
                            j = z3 ? ma7VarS.l : ma7VarS.m;
                        }
                        ef1 ef1Var = new ef1(j);
                        yl ylVarA = uu3Var.k0 ? ox8.a(((hn4) d39.b(uu3Var, jn4.a)).d, 4) : u2a.d();
                        this.Z = 1;
                        obj = lj.c(ljVar, ef1Var, ylVarA, null, null, this, 12);
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                    }
                    return mm7Var;
                }
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    lj ljVar2 = uu3Var.u0;
                    ch2 ch2Var = new ch2((uu3Var.p0 && uu3Var.k0) ? uu3Var.n0 : uu3Var.o0);
                    yl ylVarA2 = uu3Var.k0 ? ox8.a(((hn4) d39.b(uu3Var, jn4.a)).d, 1) : u2a.d();
                    this.Z = 1;
                    if (lj.c(ljVar2, ch2Var, ylVarA2, null, null, this, 12) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    uu3.a1(uu3Var, this);
                    return hr1Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    uu3.a1(uu3Var, this);
                    return hr1Var;
                }
                if (i5 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
