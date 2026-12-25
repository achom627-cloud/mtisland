package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ey6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ gy6 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ fy6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey6(gy6 gy6Var, int i, fy6 fy6Var, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = gy6Var;
        this.b0 = i;
        this.c0 = fy6Var;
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
        return ((ey6) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new ey6(this.a0, this.b0, this.c0, rp1Var, 0);
            default:
                return new ey6(this.a0, this.b0, this.c0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        fy6 fy6Var = this.c0;
        int i2 = this.b0;
        hr1 hr1Var = hr1.U;
        gy6 gy6Var = this.a0;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    lj ljVar = gy6Var.e;
                    Float f = new Float(1.0f);
                    lj7 lj7VarF = u2a.f(i2, 0, nm2.d, 2);
                    this.Z = 1;
                    if (lj.c(ljVar, f, lj7VarF, null, null, this, 12) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                fy6Var.b.remove(gy6Var);
                return mm7Var;
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    lj ljVar2 = gy6Var.e;
                    Float f2 = new Float(1.0f);
                    lj7 lj7VarF2 = u2a.f(i2, 0, nm2.d, 2);
                    this.Z = 1;
                    if (lj.c(ljVar2, f2, lj7VarF2, null, null, this, 12) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                fy6Var.c.remove(gy6Var);
                return mm7Var;
        }
    }
}
