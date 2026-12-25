package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class no4 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public ez4 Z;
    public j26 a0;
    public cv5 b0;
    public j26 c0;
    public int d0;
    public final /* synthetic */ ez4 e0;
    public final /* synthetic */ j26 f0;
    public final /* synthetic */ cv5 g0;
    public final /* synthetic */ j26 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no4(ez4 ez4Var, j26 j26Var, cv5 cv5Var, j26 j26Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.e0 = ez4Var;
        this.f0 = j26Var;
        this.g0 = cv5Var;
        this.h0 = j26Var2;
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
        return ((no4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new no4(this.e0, this.f0, this.h0, this.g0, rp1Var);
            default:
                return new no4(this.e0, this.f0, this.g0, this.h0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        j26 j26Var = this.h0;
        cv5 cv5Var = this.g0;
        j26 j26Var2 = this.f0;
        ez4 ez4Var = this.e0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.d0;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = ez4Var;
                    this.a0 = j26Var2;
                    this.c0 = j26Var;
                    this.b0 = cv5Var;
                    this.d0 = 1;
                    if (ez4Var.h(this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    cv5Var = this.b0;
                    j26Var = this.c0;
                    j26Var2 = this.a0;
                    ez4Var = this.Z;
                    fy9.e(obj);
                }
                try {
                    j26Var2.U = null;
                    j26Var.U = null;
                    cv5Var.c(null);
                    return mm7Var;
                } finally {
                    ez4Var.g(null);
                }
            default:
                int i3 = this.d0;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = ez4Var;
                    this.a0 = j26Var2;
                    this.b0 = cv5Var;
                    this.c0 = j26Var;
                    this.d0 = 1;
                    if (ez4Var.h(this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j26Var = this.c0;
                    cv5Var = this.b0;
                    j26Var2 = this.a0;
                    ez4Var = this.Z;
                    fy9.e(obj);
                }
                try {
                    cp4.H(j26Var);
                    j26Var2.U = null;
                    cv5Var.c(null);
                    return mm7Var;
                } finally {
                    ez4Var.g(null);
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public no4(ez4 ez4Var, j26 j26Var, j26 j26Var2, cv5 cv5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.e0 = ez4Var;
        this.f0 = j26Var;
        this.h0 = j26Var2;
        this.g0 = cv5Var;
    }
}
