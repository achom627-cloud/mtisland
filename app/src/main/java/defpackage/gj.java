package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gj extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ fi5 a0;
    public final /* synthetic */ dt7 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gj(fi5 fi5Var, dt7 dt7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = fi5Var;
        this.b0 = dt7Var;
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
        return ((gj) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new gj(this.a0, this.b0, rp1Var, 0);
            default:
                return new gj(this.a0, this.b0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        dt7 dt7Var = this.b0;
        fi5 fi5Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    t13 t13VarI = pz9.i(a5a.o(new dj(fi5Var, i2)));
                    fj fjVar = new fj(dt7Var, 0);
                    this.Z = 1;
                    Object objA = t13VarI.a(new gr(10, new h26(), fjVar), this);
                    if (objA != hr1Var) {
                        objA = mm7Var;
                    }
                    if (objA == hr1Var) {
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
            default:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    t13 t13VarI2 = pz9.i(a5a.o(new dj(fi5Var, 7)));
                    fj fjVar2 = new fj(dt7Var, 1);
                    this.Z = 1;
                    Object objA2 = t13VarI2.a(new gr(10, new h26(), fjVar2), this);
                    if (objA2 != hr1Var) {
                        objA2 = mm7Var;
                    }
                    if (objA2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
