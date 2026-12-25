package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class my0 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ gr1 b0;
    public final /* synthetic */ an0 c0;
    public final /* synthetic */ bn0 d0;
    public final /* synthetic */ xy6 e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ f26 g0;
    public final /* synthetic */ f26 h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ xy6 j0;
    public final /* synthetic */ f26 k0;
    public final /* synthetic */ f26 l0;
    public final /* synthetic */ float m0;
    public final /* synthetic */ xy6 n0;
    public final /* synthetic */ f26 o0;
    public final /* synthetic */ z83 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my0(float f, gr1 gr1Var, an0 an0Var, bn0 bn0Var, xy6 xy6Var, float f2, f26 f26Var, f26 f26Var2, float f3, xy6 xy6Var2, f26 f26Var3, f26 f26Var4, float f4, xy6 xy6Var3, f26 f26Var5, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = f;
        this.b0 = gr1Var;
        this.c0 = an0Var;
        this.d0 = bn0Var;
        this.e0 = xy6Var;
        this.f0 = f2;
        this.g0 = f26Var;
        this.h0 = f26Var2;
        this.i0 = f3;
        this.j0 = xy6Var2;
        this.k0 = f26Var3;
        this.l0 = f26Var4;
        this.m0 = f4;
        this.n0 = xy6Var3;
        this.o0 = f26Var5;
        this.p0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((my0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        my0 my0Var = new my0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, rp1Var);
        my0Var.Z = obj;
        return my0Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        gr1 gr1Var = (gr1) this.Z;
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            long jF = (long) ((qz0.f(0.25f) / this.a0) * 1000.0f);
            this.Z = gr1Var;
            this.Y = 1;
            Object objB = u99.b(jF, this);
            hr1 hr1Var = hr1.U;
            if (objB == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj);
        }
        an0 an0Var = this.c0;
        bn0 bn0Var = this.d0;
        xy6 xy6Var = this.e0;
        float f = this.f0;
        gy0 gy0Var = new gy0(an0Var, bn0Var, xy6Var, f, null, 1);
        gr1 gr1Var2 = this.b0;
        t7a.e(gr1Var2, null, null, gy0Var, 3);
        t7a.e(gr1Var2, null, null, new ly0(an0Var, bn0Var, xy6Var, f, this.g0, this.h0, this.i0, gr1Var2, this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, null), 3);
        return mm7.a;
    }
}
