package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ey0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ float Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ xy6 c0;
    public final /* synthetic */ Float d0;
    public final /* synthetic */ x83 e0;
    public final /* synthetic */ gr1 f0;
    public final /* synthetic */ x83 g0;
    public final /* synthetic */ x83 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey0(float f, float f2, lj ljVar, xy6 xy6Var, Float f3, x83 x83Var, gr1 gr1Var, x83 x83Var2, x83 x83Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = f;
        this.a0 = f2;
        this.b0 = ljVar;
        this.c0 = xy6Var;
        this.d0 = f3;
        this.e0 = x83Var;
        this.f0 = gr1Var;
        this.g0 = x83Var2;
        this.h0 = x83Var3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ey0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ey0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            float f = (this.a0 * 1.8083184f) + this.Z;
            lj ljVar = this.b0;
            Float f2 = this.d0;
            float fFloatValue = f2 != null ? f2.floatValue() : qz0.l(ljVar);
            final x83 x83Var = this.e0;
            final gr1 gr1Var = this.f0;
            final lj ljVar2 = this.b0;
            final float f3 = this.Z;
            final xy6 xy6Var = this.c0;
            final x83 x83Var2 = this.g0;
            final x83 x83Var3 = this.h0;
            x83 x83Var4 = new x83() { // from class: dy0
                @Override // defpackage.x83
                public final Object c() {
                    x83 x83Var5 = x83Var;
                    if (x83Var5 != null) {
                        x83Var5.c();
                    }
                    t7a.e(gr1Var, null, null, new xj(ljVar2, f3, xy6Var, x83Var2, x83Var3, (rp1) null), 3);
                    return mm7.a;
                }
            };
            this.Y = 1;
            Object objB = qz0.B(ljVar, f, xy6Var, fFloatValue, 0.5f, x83Var4, null, null, null, this, 992);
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
