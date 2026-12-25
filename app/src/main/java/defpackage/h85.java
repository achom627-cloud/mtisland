package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h85 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ m85 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ rt0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h85(m85 m85Var, boolean z, rt0 rt0Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = m85Var;
        this.b0 = z;
        this.c0 = rt0Var;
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
        return ((h85) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new h85(this.a0, this.b0, this.c0, rp1Var, 0);
            case 1:
                return new h85(this.a0, this.b0, this.c0, rp1Var, 1);
            default:
                return new h85(this.a0, this.b0, this.c0, rp1Var, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00da  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z;
        pq3 pq3Var;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        m85 m85Var = this.a0;
        boolean z2 = this.b0;
        rt0 rt0Var = this.c0;
        switch (i) {
            case 0:
                d12 d12Var = m85Var.c;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    boolean z3 = this.b0;
                    long jB = rt0Var.b(z3, false);
                    boolean zC = rt0Var.c(z2, false);
                    this.Z = 1;
                    if (d12Var.k(z3, false, jB, zC, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                if (z2) {
                    z = rt0Var.J;
                } else {
                    z = rt0Var.K;
                }
                this.Z = 3;
                if (d12Var.p(z2, z, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                boolean z4 = this.b0;
                long jB2 = rt0Var.b(z4, true);
                boolean zC2 = rt0Var.c(z2, true);
                this.Z = 2;
                if (d12Var.k(z4, true, jB2, zC2, this) != hr1Var) {
                    if (z2) {
                        z = rt0Var.J;
                    } else {
                        z = rt0Var.K;
                    }
                    this.Z = 3;
                    if (d12Var.p(z2, z, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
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
                d12 d12Var2 = m85Var.c;
                long j = z2 ? rt0Var.B : rt0Var.C;
                this.Z = 1;
                return d12Var2.l(z2, j, this) == hr1Var ? hr1Var : mm7Var;
            default:
                d12 d12Var3 = m85Var.c;
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    gr3 gr3Var = z2 ? rt0Var.x : rt0Var.y;
                    this.Z = 1;
                    if (d12Var3.n(z2, gr3Var, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i4 == 1) {
                    fy9.e(obj);
                } else {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            fy9.e(obj);
                            return mm7Var;
                        }
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                if (z2) {
                    pq3Var = rt0Var.z;
                } else {
                    pq3Var = rt0Var.A;
                }
                this.Z = 3;
                if (d12Var3.m(z2, pq3Var, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
                er3 er3Var = z2 ? rt0Var.v : rt0Var.w;
                this.Z = 2;
                if (d12Var3.o(z2, er3Var, this) != hr1Var) {
                    if (z2) {
                        pq3Var = rt0Var.z;
                    } else {
                        pq3Var = rt0Var.A;
                    }
                    this.Z = 3;
                    if (d12Var3.m(z2, pq3Var, this) != hr1Var) {
                        return mm7Var;
                    }
                }
                return hr1Var;
        }
    }
}
