package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vs0 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ t13 Z;
    public final /* synthetic */ rz5 a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ oy4 g0;
    public final /* synthetic */ oy4 h0;
    public final /* synthetic */ oy4 i0;
    public final /* synthetic */ fi5 j0;
    public final /* synthetic */ boolean k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs0(t13 t13Var, rz5 rz5Var, lj ljVar, lj ljVar2, lj ljVar3, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, fi5 fi5Var, boolean z, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = t13Var;
        this.a0 = rz5Var;
        this.b0 = ljVar;
        this.c0 = ljVar2;
        this.d0 = ljVar3;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
        this.g0 = oy4Var3;
        this.h0 = oy4Var4;
        this.i0 = oy4Var5;
        this.j0 = fi5Var;
        this.k0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object z(lj ljVar, oy4 oy4Var, float f, sp1 sp1Var) {
        us0 us0Var;
        if (sp1Var instanceof us0) {
            us0Var = (us0) sp1Var;
            int i = us0Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                us0Var.Z = i - Integer.MIN_VALUE;
            } else {
                us0Var = new us0(sp1Var);
            }
        } else {
            us0Var = new us0(sp1Var);
        }
        us0 us0Var2 = us0Var;
        Object obj = us0Var2.Y;
        int i2 = us0Var2.Z;
        if (i2 == 0) {
            fy9.e(obj);
            Float f2 = new Float(1.0f);
            lj7 lj7VarF = u2a.f((int) (650.0f / f), 0, ws0.b, 2);
            us0Var2.X = oy4Var;
            us0Var2.Z = 1;
            Object objC = lj.c(ljVar, f2, lj7VarF, null, null, us0Var2, 12);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oy4Var = us0Var2.X;
            fy9.e(obj);
        }
        ns1 ns1Var = ws0.a;
        oy4Var.setValue(Boolean.FALSE);
        return mm7.a;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((vs0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new vs0(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        if (i == 0) {
            fy9.e(obj);
            ts0 ts0Var = new ts0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, this.k0, null);
            this.Y = 1;
            Object objF = pz9.f(this.Z, ts0Var, this);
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
