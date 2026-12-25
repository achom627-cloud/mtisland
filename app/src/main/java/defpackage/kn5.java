package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kn5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ qx0 a0;
    public final /* synthetic */ k21 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ gi5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn5(qx0 qx0Var, k21 k21Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, gi5 gi5Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = qx0Var;
        this.b0 = k21Var;
        this.c0 = oy4Var;
        this.d0 = oy4Var2;
        this.e0 = oy4Var3;
        this.f0 = oy4Var4;
        this.g0 = oy4Var5;
        this.h0 = gi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((kn5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((kn5) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return hr1Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new kn5(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 0);
            default:
                return new kn5(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        qx0 qx0Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        fy9.e(obj);
                    }
                    return null;
                }
                fy9.e(obj);
                g06 g06Var = qx0Var.o0;
                jn5 jn5Var = new jn5(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, null, 0);
                g06Var.getClass();
                this.Z = 1;
                if (pz9.f(g06Var, jn5Var, this) == hr1Var) {
                    return hr1Var;
                }
                ev2.r("SharedFlow never completes, this call should never return.");
                return null;
            default:
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        fy9.e(obj);
                    }
                    return null;
                }
                fy9.e(obj);
                g06 g06Var2 = qx0Var.o0;
                jn5 jn5Var2 = new jn5(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, null, 1);
                g06Var2.getClass();
                this.Z = 1;
                if (pz9.f(g06Var2, jn5Var2, this) == hr1Var) {
                    return hr1Var;
                }
                ev2.r("SharedFlow never completes, this call should never return.");
                return null;
        }
    }
}
