package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vu2 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ av2 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu2(av2 av2Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.b0 = av2Var;
        this.a0 = z;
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
        }
        return ((vu2) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.a0;
        av2 av2Var = this.b0;
        switch (i) {
            case 0:
                return new vu2(z, av2Var, rp1Var, 0);
            case 1:
                return new vu2(z, av2Var, rp1Var, 1);
            default:
                return new vu2(av2Var, z, rp1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.a0;
        av2 av2Var = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                s62 s62Var = av2Var.b;
                rv2 rv2Var = av2Var.i;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    if (z) {
                        this.Z = 1;
                        if (s62Var.r(-1, rv2Var, this) != hr1Var) {
                        }
                    } else {
                        this.Z = 2;
                        if (s62Var.u(-1, rv2Var, this) != hr1Var) {
                        }
                    }
                    return hr1Var;
                }
                if (i2 == 1 || i2 == 2) {
                    fy9.e(obj);
                } else {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                this.Z = 4;
                if (s62Var.f(1.0f, z, rv2Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                this.Z = 3;
                if (s62Var.m(jq3.U, z, rv2Var, this) != hr1Var) {
                    this.Z = 4;
                    if (s62Var.f(1.0f, z, rv2Var, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
            case 1:
                s62 s62Var2 = av2Var.b;
                rv2 rv2Var2 = av2Var.i;
                int i3 = this.Z;
                pq3 pq3Var = pq3.U;
                switch (i3) {
                    case 0:
                        fy9.e(obj);
                        gr3 gr3Var = gr3.V;
                        if (z) {
                            List list = sv2.a;
                            rv2Var2.getClass();
                            this.Z = 1;
                            if (s62Var2.p(gr3Var, rv2Var2, this) != hr1Var) {
                                List list2 = sv2.a;
                                rv2Var2.getClass();
                                this.Z = 2;
                                if (s62Var2.s(5, rv2Var2, this) != hr1Var) {
                                    this.Z = 3;
                                    if (s62Var2.n(pq3Var, rv2Var2, this) != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            }
                        } else {
                            List list3 = sv2.a;
                            rv2Var2.getClass();
                            this.Z = 4;
                            if (s62Var2.q(gr3Var, rv2Var2, this) != hr1Var) {
                                List list4 = sv2.a;
                                rv2Var2.getClass();
                                this.Z = 5;
                                if (s62Var2.v(5, rv2Var2, this) != hr1Var) {
                                    this.Z = 6;
                                    if (s62Var2.o(pq3Var, rv2Var2, this) != hr1Var) {
                                        return mm7Var;
                                    }
                                }
                            }
                        }
                        return hr1Var;
                    case 1:
                        fy9.e(obj);
                        List list5 = sv2.a;
                        rv2Var2.getClass();
                        this.Z = 2;
                        if (s62Var2.s(5, rv2Var2, this) != hr1Var) {
                            this.Z = 3;
                            if (s62Var2.n(pq3Var, rv2Var2, this) != hr1Var) {
                                return mm7Var;
                            }
                        }
                        return hr1Var;
                    case 2:
                        fy9.e(obj);
                        this.Z = 3;
                        if (s62Var2.n(pq3Var, rv2Var2, this) != hr1Var) {
                            return mm7Var;
                        }
                        return hr1Var;
                    case 3:
                    case 6:
                        fy9.e(obj);
                        return mm7Var;
                    case 4:
                        fy9.e(obj);
                        List list6 = sv2.a;
                        rv2Var2.getClass();
                        this.Z = 5;
                        if (s62Var2.v(5, rv2Var2, this) != hr1Var) {
                            this.Z = 6;
                            if (s62Var2.o(pq3Var, rv2Var2, this) != hr1Var) {
                                return mm7Var;
                            }
                        }
                        return hr1Var;
                    case 5:
                        fy9.e(obj);
                        this.Z = 6;
                        if (s62Var2.o(pq3Var, rv2Var2, this) != hr1Var) {
                            return mm7Var;
                        }
                        return hr1Var;
                    default:
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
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
                s62 s62Var3 = av2Var.b;
                rv2 rv2Var3 = av2Var.i;
                this.Z = 1;
                return s62Var3.w(z, rv2Var3, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vu2(boolean z, av2 av2Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = z;
        this.b0 = av2Var;
    }
}
