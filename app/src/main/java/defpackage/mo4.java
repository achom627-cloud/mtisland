package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mo4 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ ez4 a0;
    public final /* synthetic */ j26 b0;
    public final /* synthetic */ j26 c0;
    public final /* synthetic */ pp4 d0;
    public final /* synthetic */ cv5 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo4(ez4 ez4Var, j26 j26Var, j26 j26Var2, pp4 pp4Var, cv5 cv5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ez4Var;
        this.b0 = j26Var;
        this.c0 = j26Var2;
        this.d0 = pp4Var;
        this.e0 = cv5Var;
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
        }
        return ((mo4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new mo4(this.a0, this.b0, this.c0, this.e0, this.d0, rp1Var);
            default:
                return new mo4(this.a0, this.b0, this.c0, this.d0, this.e0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(150L, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                this.Z = 2;
                if (cp4.D(this, this.d0, this.a0, this.e0, this.b0, this.c0) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    return cp4.E(this, this.d0, this.a0, this.e0, this.b0, this.c0) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo4(ez4 ez4Var, j26 j26Var, j26 j26Var2, cv5 cv5Var, pp4 pp4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ez4Var;
        this.b0 = j26Var;
        this.c0 = j26Var2;
        this.e0 = cv5Var;
        this.d0 = pp4Var;
    }
}
