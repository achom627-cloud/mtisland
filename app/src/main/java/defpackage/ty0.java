package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ty0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public ds1 Z;
    public int a0;
    public /* synthetic */ Object b0;
    public final /* synthetic */ an0 c0;
    public final /* synthetic */ bn0 d0;
    public final /* synthetic */ x83 e0;
    public final /* synthetic */ x83 f0;
    public final /* synthetic */ ed0 g0;
    public final /* synthetic */ xy6 h0;
    public final /* synthetic */ xy6 i0;
    public final /* synthetic */ float j0;
    public final /* synthetic */ float k0;
    public final /* synthetic */ xy6 l0;
    public final /* synthetic */ xy6 m0;
    public final /* synthetic */ xy6 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty0(an0 an0Var, bn0 bn0Var, x83 x83Var, x83 x83Var2, ed0 ed0Var, xy6 xy6Var, xy6 xy6Var2, float f, float f2, xy6 xy6Var3, xy6 xy6Var4, xy6 xy6Var5, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = an0Var;
        this.d0 = bn0Var;
        this.e0 = x83Var;
        this.f0 = x83Var2;
        this.g0 = ed0Var;
        this.h0 = xy6Var;
        this.i0 = xy6Var2;
        this.j0 = f;
        this.k0 = f2;
        this.l0 = xy6Var3;
        this.m0 = xy6Var4;
        this.n0 = xy6Var5;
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
        return ((ty0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                ty0 ty0Var = new ty0(this.c0, this.d0, this.e0, this.f0, this.h0, this.i0, this.j0, this.l0, this.k0, this.m0, this.n0, this.g0, rp1Var);
                ty0Var.b0 = obj;
                return ty0Var;
            default:
                ty0 ty0Var2 = new ty0(this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, rp1Var);
                ty0Var2.b0 = obj;
                return ty0Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ds1 ds1Var;
        ds1 ds1Var2;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.f0;
        x83 x83Var2 = this.e0;
        bn0 bn0Var = this.d0;
        an0 an0Var = this.c0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.b0;
                int i2 = this.a0;
                if (i2 == 0) {
                    fy9.e(obj);
                    ds1 ds1VarD = qz0.d(gr1Var, an0Var.d, bn0Var.j, x83Var2);
                    sy0 sy0Var = new sy0(this.c0, this.h0, this.d0, this.i0, this.j0, this.l0, this.k0, this.m0, this.n0, this.g0, (rp1) null);
                    this.b0 = null;
                    this.Z = ds1VarD;
                    this.a0 = 1;
                    if (l69.d(sy0Var, this) == hr1Var) {
                        return hr1Var;
                    }
                    ds1Var = ds1VarD;
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ds1Var = this.Z;
                    fy9.e(obj);
                }
                ((dz6) ds1Var.V).m(null);
                ((up0) ds1Var.W).c();
                x83Var.c();
                return mm7Var;
            default:
                gr1 gr1Var2 = (gr1) this.b0;
                int i3 = this.a0;
                if (i3 == 0) {
                    fy9.e(obj);
                    ds1 ds1VarD2 = qz0.d(gr1Var2, an0Var.d, bn0Var.j, x83Var2);
                    sy0 sy0Var2 = new sy0(this.g0, this.c0, this.d0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, (rp1) null);
                    this.b0 = null;
                    this.Z = ds1VarD2;
                    this.a0 = 1;
                    if (l69.d(sy0Var2, this) == hr1Var) {
                        return hr1Var;
                    }
                    ds1Var2 = ds1VarD2;
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ds1Var2 = this.Z;
                    fy9.e(obj);
                }
                ((dz6) ds1Var2.V).m(null);
                ((up0) ds1Var2.W).c();
                x83Var.c();
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty0(an0 an0Var, bn0 bn0Var, x83 x83Var, x83 x83Var2, xy6 xy6Var, xy6 xy6Var2, float f, xy6 xy6Var3, float f2, xy6 xy6Var4, xy6 xy6Var5, ed0 ed0Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.c0 = an0Var;
        this.d0 = bn0Var;
        this.e0 = x83Var;
        this.f0 = x83Var2;
        this.h0 = xy6Var;
        this.i0 = xy6Var2;
        this.j0 = f;
        this.l0 = xy6Var3;
        this.k0 = f2;
        this.m0 = xy6Var4;
        this.n0 = xy6Var5;
        this.g0 = ed0Var;
    }
}
