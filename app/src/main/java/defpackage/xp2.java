package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xp2 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ yp2 Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ float d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ oy4 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp2(float f, float f2, lj ljVar, lj ljVar2, lj ljVar3, rp1 rp1Var, yp2 yp2Var, oy4 oy4Var) {
        super(2, rp1Var);
        this.Z = yp2Var;
        this.a0 = ljVar;
        this.b0 = ljVar2;
        this.c0 = ljVar3;
        this.d0 = f;
        this.e0 = f2;
        this.f0 = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((xp2) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new xp2(this.d0, this.e0, this.a0, this.b0, this.c0, rp1Var, this.Z, this.f0);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            tw0 tw0VarO = a5a.o(new tp2(this.Z, 1));
            wp2 wp2Var = new wp2(this.d0, this.e0, this.a0, this.b0, this.c0, null, this.Z, this.f0);
            this.Y = 1;
            Object objF = pz9.f(tw0VarO, wp2Var, this);
            hr1 hr1Var = hr1.U;
            if (objF == hr1Var) {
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
