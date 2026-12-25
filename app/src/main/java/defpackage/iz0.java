package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iz0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ bn0 Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ an0 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ xy6 d0;
    public final /* synthetic */ boolean e0;
    public final /* synthetic */ f26 f0;
    public final /* synthetic */ z83 g0;
    public final /* synthetic */ f26 h0;
    public final /* synthetic */ float i0;
    public final /* synthetic */ gr1 j0;
    public final /* synthetic */ xy6 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz0(bn0 bn0Var, float f, an0 an0Var, float f2, xy6 xy6Var, boolean z, f26 f26Var, z83 z83Var, f26 f26Var2, float f3, gr1 gr1Var, xy6 xy6Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = bn0Var;
        this.a0 = f;
        this.b0 = an0Var;
        this.c0 = f2;
        this.d0 = xy6Var;
        this.e0 = z;
        this.f0 = f26Var;
        this.g0 = z83Var;
        this.h0 = f26Var2;
        this.i0 = f3;
        this.j0 = gr1Var;
        this.k0 = xy6Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((iz0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new iz0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            bn0 bn0Var = this.Z;
            float f = bn0Var.j - (this.a0 * 1.8083184f);
            an0 an0Var = this.b0;
            float fFloatValue = ((Number) an0Var.d.e()).floatValue();
            float fL = qz0.l(an0Var.d);
            float f2 = bn0Var.j;
            if (fL < 0.0f) {
                float f3 = this.c0;
                if (qz0.o(fFloatValue, fL, f, f3) < f2) {
                    float f4 = fL;
                    fL = 0.0f;
                    for (int i2 = 0; i2 < 20; i2++) {
                        float f5 = (f4 + fL) / 2.0f;
                        if (qz0.o(fFloatValue, f5, f, f3) >= f2) {
                            fL = f5;
                        } else {
                            f4 = f5;
                        }
                    }
                }
            }
            lj ljVar = an0Var.d;
            dz0 dz0Var = this.e0 ? null : new dz0(this.f0, this.g0, this.h0, this.i0, this.j0, this.b0, this.k0, 1);
            this.Y = 1;
            Object objB = qz0.B(ljVar, f, this.d0, fL, 0.0f, null, dz0Var, null, null, this, 984);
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
