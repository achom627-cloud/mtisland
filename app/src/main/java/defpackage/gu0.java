package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gu0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public final /* synthetic */ lj a0;
    public final /* synthetic */ zh3 b0;
    public final /* synthetic */ oy4 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ float[] f0;
    public final /* synthetic */ float[] g0;
    public final /* synthetic */ float[] h0;
    public final /* synthetic */ fi5 i0;
    public final /* synthetic */ fi5 j0;
    public final /* synthetic */ oy4 k0;
    public final /* synthetic */ rz5 l0;
    public final /* synthetic */ float[] m0;
    public final /* synthetic */ hi5 n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu0(lj ljVar, zh3 zh3Var, oy4 oy4Var, jz5 jz5Var, boolean z, float f, float[] fArr, float[] fArr2, float[] fArr3, rz5 rz5Var, float[] fArr4, fi5 fi5Var, fi5 fi5Var2, oy4 oy4Var2, hi5 hi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.b0 = zh3Var;
        this.c0 = oy4Var;
        this.o0 = jz5Var;
        this.d0 = z;
        this.e0 = f;
        this.f0 = fArr;
        this.g0 = fArr2;
        this.h0 = fArr3;
        this.l0 = rz5Var;
        this.m0 = fArr4;
        this.i0 = fi5Var;
        this.j0 = fi5Var2;
        this.k0 = oy4Var2;
        this.n0 = hi5Var;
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
        return ((gu0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.o0;
        switch (i) {
            case 0:
                return new gu0(this.a0, this.b0, this.c0, (jz5) obj2, this.d0, this.e0, this.f0, this.g0, this.h0, this.l0, this.m0, this.i0, this.j0, this.k0, this.n0, rp1Var);
            default:
                return new gu0(this.a0, this.b0, this.c0, (kw7) obj2, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.o0;
        oy4 oy4Var = this.c0;
        zh3 zh3Var = this.b0;
        lj ljVar = this.a0;
        hr1 hr1Var = hr1.U;
        int i2 = 1;
        switch (i) {
            case 0:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    tw0 tw0VarO = a5a.o(new bt0(ljVar, zh3Var, oy4Var, i2));
                    fu0 fu0Var = new fu0(this.a0, this.b0, this.c0, (jz5) obj2, this.d0, this.e0, this.f0, this.g0, this.h0, this.l0, this.m0, this.i0, this.j0, this.k0, this.n0);
                    this.Z = 1;
                    if (tw0VarO.a(fu0Var, this) == hr1Var) {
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
                    tw0 tw0VarO2 = a5a.o(new bt0(ljVar, zh3Var, oy4Var, 2));
                    fu0 fu0Var2 = new fu0(this.a0, this.b0, this.c0, (kw7) obj2, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, this.l0, this.m0, this.n0);
                    this.Z = 1;
                    if (tw0VarO2.a(fu0Var2, this) == hr1Var) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu0(lj ljVar, zh3 zh3Var, oy4 oy4Var, kw7 kw7Var, boolean z, float f, float[] fArr, float[] fArr2, float[] fArr3, fi5 fi5Var, fi5 fi5Var2, oy4 oy4Var2, rz5 rz5Var, float[] fArr4, hi5 hi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = ljVar;
        this.b0 = zh3Var;
        this.c0 = oy4Var;
        this.o0 = kw7Var;
        this.d0 = z;
        this.e0 = f;
        this.f0 = fArr;
        this.g0 = fArr2;
        this.h0 = fArr3;
        this.i0 = fi5Var;
        this.j0 = fi5Var2;
        this.k0 = oy4Var2;
        this.l0 = rz5Var;
        this.m0 = fArr4;
        this.n0 = hi5Var;
    }
}
