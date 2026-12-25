package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wy0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ lj Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ xy6 b0;
    public final /* synthetic */ float c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ gr1 f0;
    public final /* synthetic */ an0 g0;
    public final /* synthetic */ xy6 h0;
    public final /* synthetic */ z83 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy0(lj ljVar, float f, xy6 xy6Var, float f2, boolean z, float f3, gr1 gr1Var, an0 an0Var, xy6 xy6Var2, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ljVar;
        this.a0 = f;
        this.b0 = xy6Var;
        this.c0 = f2;
        this.d0 = z;
        this.e0 = f3;
        this.f0 = gr1Var;
        this.g0 = an0Var;
        this.h0 = xy6Var2;
        this.i0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((wy0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new wy0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            lj ljVar = this.Z;
            float fFloatValue = ((this.a0 - ((Number) ljVar.e()).floatValue()) * this.c0) + qz0.l(ljVar);
            float f = this.d0 ? 0.25f : 1.0f;
            vy0 vy0Var = new vy0(this.e0, this.f0, this.g0, this.h0);
            pr0 pr0Var = new pr0(1, this.i0);
            this.Y = 1;
            Object objB = qz0.B(ljVar, this.a0, this.b0, fFloatValue, f, vy0Var, pr0Var, null, null, this, 960);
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
