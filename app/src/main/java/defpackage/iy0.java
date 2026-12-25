package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iy0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ an0 Z;
    public final /* synthetic */ bn0 a0;
    public final /* synthetic */ xy6 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ f26 d0;
    public final /* synthetic */ f26 e0;
    public final /* synthetic */ f26 f0;
    public final /* synthetic */ float g0;
    public final /* synthetic */ gr1 h0;
    public final /* synthetic */ xy6 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy0(an0 an0Var, bn0 bn0Var, xy6 xy6Var, float f, f26 f26Var, f26 f26Var2, f26 f26Var3, float f2, gr1 gr1Var, xy6 xy6Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = an0Var;
        this.a0 = bn0Var;
        this.b0 = xy6Var;
        this.c0 = f;
        this.d0 = f26Var;
        this.e0 = f26Var2;
        this.f0 = f26Var3;
        this.g0 = f2;
        this.h0 = gr1Var;
        this.i0 = xy6Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((iy0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new iy0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            an0 an0Var = this.Z;
            lj ljVar = an0Var.d;
            bn0 bn0Var = this.a0;
            float f = bn0Var.j;
            hy0 hy0Var = new hy0(this.d0, this.e0, this.f0, this.g0, bn0Var, this.h0, an0Var, this.i0);
            this.Y = 1;
            Object objB = qz0.B(ljVar, f, this.b0, this.c0, 0.0f, null, null, null, hy0Var, this, 632);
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
        return mm7.a;
    }
}
