package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gs0 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ t13 a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ lj d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;
    public final /* synthetic */ boolean g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gs0(t13 t13Var, lj ljVar, lj ljVar2, lj ljVar3, oy4 oy4Var, oy4 oy4Var2, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = t13Var;
        this.b0 = ljVar;
        this.c0 = ljVar2;
        this.d0 = ljVar3;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
        this.g0 = z;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object A(lj ljVar, oy4 oy4Var, float f, sp1 sp1Var) {
        c01 c01Var;
        if (sp1Var instanceof c01) {
            c01Var = (c01) sp1Var;
            int i = c01Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01Var.Z = i - Integer.MIN_VALUE;
            } else {
                c01Var = new c01(sp1Var);
            }
        } else {
            c01Var = new c01(sp1Var);
        }
        c01 c01Var2 = c01Var;
        Object obj = c01Var2.Y;
        int i2 = c01Var2.Z;
        if (i2 == 0) {
            fy9.e(obj);
            Float f2 = new Float(1.0f);
            lj7 lj7VarF = u2a.f((int) (650.0f / f), 0, d01.d, 2);
            c01Var2.X = oy4Var;
            c01Var2.Z = 1;
            Object objC = lj.c(ljVar, f2, lj7VarF, null, null, c01Var2, 12);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oy4Var = c01Var2.X;
            fy9.e(obj);
        }
        int[] iArr = d01.a;
        oy4Var.setValue(Boolean.FALSE);
        return mm7.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object z(lj ljVar, oy4 oy4Var, float f, sp1 sp1Var) {
        fs0 fs0Var;
        if (sp1Var instanceof fs0) {
            fs0Var = (fs0) sp1Var;
            int i = fs0Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                fs0Var.Z = i - Integer.MIN_VALUE;
            } else {
                fs0Var = new fs0(sp1Var);
            }
        } else {
            fs0Var = new fs0(sp1Var);
        }
        fs0 fs0Var2 = fs0Var;
        Object obj = fs0Var2.Y;
        int i2 = fs0Var2.Z;
        if (i2 == 0) {
            fy9.e(obj);
            Float f2 = new Float(1.0f);
            lj7 lj7VarF = u2a.f((int) (800.0f / f), 0, hs0.d, 2);
            fs0Var2.X = oy4Var;
            fs0Var2.Z = 1;
            Object objC = lj.c(ljVar, f2, lj7VarF, null, null, fs0Var2, 12);
            hr1 hr1Var = hr1.U;
            if (objC == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oy4Var = fs0Var2.X;
            fy9.e(obj);
        }
        int[] iArr = hs0.a;
        oy4Var.setValue(Boolean.FALSE);
        return mm7.a;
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
        return ((gs0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                return new gs0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, rp1Var, 0);
            default:
                return new gs0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        t13 t13Var = this.a0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    es0 es0Var = new es0(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, null, 0);
                    this.Z = 1;
                    return pz9.f(t13Var, es0Var, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i2 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    es0 es0Var2 = new es0(this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, null, 1);
                    this.Z = 1;
                    return pz9.f(t13Var, es0Var2, this) == hr1Var ? hr1Var : mm7Var;
                }
                if (i3 == 1) {
                    fy9.e(obj);
                    return mm7Var;
                }
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
