package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ft0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ lj Z;
    public final /* synthetic */ zh3 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ xh3 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ float[] e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ fi5 g0;
    public final /* synthetic */ fi5 h0;
    public final /* synthetic */ oy4 i0;
    public final /* synthetic */ rz5 j0;
    public final /* synthetic */ float[] k0;
    public final /* synthetic */ hi5 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft0(lj ljVar, zh3 zh3Var, oy4 oy4Var, xh3 xh3Var, boolean z, float[] fArr, float f, fi5 fi5Var, fi5 fi5Var2, oy4 oy4Var2, rz5 rz5Var, float[] fArr2, hi5 hi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ljVar;
        this.a0 = zh3Var;
        this.b0 = oy4Var;
        this.c0 = xh3Var;
        this.d0 = z;
        this.e0 = fArr;
        this.f0 = f;
        this.g0 = fi5Var;
        this.h0 = fi5Var2;
        this.i0 = oy4Var2;
        this.j0 = rz5Var;
        this.k0 = fArr2;
        this.l0 = hi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ft0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ft0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            tw0 tw0VarO = a5a.o(new bt0(this.Z, this.a0, this.b0, 0));
            et0 et0Var = new et0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0);
            this.Y = 1;
            Object objA = tw0VarO.a(et0Var, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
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
