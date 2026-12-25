package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l01 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ t13 Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ kw7 c0;
    public final /* synthetic */ float[] d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ fi5 h0;
    public final /* synthetic */ fi5 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l01(t13 t13Var, lj ljVar, boolean z, kw7 kw7Var, float[] fArr, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, fi5 fi5Var, fi5 fi5Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = t13Var;
        this.a0 = ljVar;
        this.b0 = z;
        this.c0 = kw7Var;
        this.d0 = fArr;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
        this.g0 = oy4Var3;
        this.h0 = fi5Var;
        this.i0 = fi5Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((l01) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new l01(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            k01 k01Var = new k01(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, null);
            this.Y = 1;
            Object objF = pz9.f(this.Z, k01Var, this);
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
