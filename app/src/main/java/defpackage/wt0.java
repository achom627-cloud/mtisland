package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wt0 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ float e0;
    public final /* synthetic */ rz5 f0;
    public final /* synthetic */ float[] g0;
    public final /* synthetic */ rl5 h0;
    public final /* synthetic */ oy4 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt0(boolean z, float f, lj ljVar, oy4 oy4Var, float f2, rz5 rz5Var, float[] fArr, rl5 rl5Var, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = z;
        this.b0 = f;
        this.c0 = ljVar;
        this.d0 = oy4Var;
        this.e0 = f2;
        this.f0 = rz5Var;
        this.g0 = fArr;
        this.h0 = rl5Var;
        this.i0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((wt0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        wt0 wt0Var = new wt0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, rp1Var);
        wt0Var.Z = obj;
        return wt0Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0109  */
    /* JADX WARN: Code duplicated, block: B:32:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object obj2;
        hr1 hr1Var;
        hr1 hr1Var2;
        Object objC;
        gr1 gr1Var = (gr1) this.Z;
        int i = this.Y;
        float f = this.b0;
        oy4 oy4Var = this.i0;
        oy4 oy4Var2 = this.d0;
        int i2 = 2;
        hr1 hr1Var3 = hr1.U;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
            } else {
                if (i != 2) {
                    if (i == 3) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                i2 = 2;
                obj2 = null;
                hr1Var = hr1Var3;
            }
            oy4Var.setValue(Boolean.FALSE);
            Float f2 = new Float(0.0f);
            lj7 lj7VarF = u2a.f((int) (900.0f / f), 0, vz0.b, i2);
            this.Z = obj2;
            this.Y = 3;
            hr1Var2 = hr1Var;
            objC = lj.c(this.c0, f2, lj7VarF, null, null, this, 12);
            if (objC == hr1Var2) {
                return hr1Var2;
            }
            return objC;
        }
        fy9.e(obj);
        t7a.e(gr1Var, null, null, new dr(this.c0, null, 2), 3);
        if (this.a0) {
            obj2 = null;
            hr1Var = hr1Var3;
        } else {
            x83 x83Var = (x83) oy4Var2.getValue();
            this.Z = null;
            this.Y = 1;
            if (vz0.b(x83Var, this) == hr1Var3) {
                return hr1Var3;
            }
        }
        this.Z = obj2;
        this.Y = i2;
        if (u99.b((long) (1200.0f / f), this) == hr1Var) {
            return hr1Var;
        }
        oy4Var.setValue(Boolean.FALSE);
        Float f3 = new Float(0.0f);
        lj7 lj7VarF2 = u2a.f((int) (900.0f / f), 0, vz0.b, i2);
        this.Z = obj2;
        this.Y = 3;
        hr1Var2 = hr1Var;
        objC = lj.c(this.c0, f3, lj7VarF2, null, null, this, 12);
        if (objC == hr1Var2) {
            return hr1Var2;
        }
        return objC;
        rs1 rs1Var = (rs1) ((x83) oy4Var2.getValue()).c();
        if (pt0.e(rs1Var)) {
            rq1 rq1VarB = ay0.b(rs1Var);
            x16 x16VarA = pt0.a(rs1Var);
            float f4 = ((x16VarA.d - x16VarA.b) + (x16VarA.c - x16VarA.a)) * 2.0f;
            float f5 = this.e0;
            int iC = xu9.c((int) (f4 / (7.0f * f5)), 8, 120);
            rz5 rz5Var = this.f0;
            float fC = rz5Var.c();
            for (int i3 = 0; i3 < iC; i3++) {
                waa.f(this.g0, f5, this.h0, rz5Var, ((i3 + fC) / iC) % 1.0f, rq1VarB, rs1Var, ((rz5Var.c() - 0.5f) * 0.1f) + 0.8f, (rz5Var.c() * 0.2f) + 0.95f, 2);
            }
        }
        hr1Var = hr1Var3;
        obj2 = null;
        waa.c(oy4Var2, this.f0, this.g0, this.e0, this.h0, 50, 0.45f, 1.0f, 0.9f, 1.5f, 0.35f);
        oy4Var.setValue(Boolean.TRUE);
        this.Z = obj2;
        this.Y = i2;
        if (u99.b((long) (1200.0f / f), this) == hr1Var) {
            return hr1Var;
        }
        oy4Var.setValue(Boolean.FALSE);
        Float f6 = new Float(0.0f);
        lj7 lj7VarF3 = u2a.f((int) (900.0f / f), 0, vz0.b, i2);
        this.Z = obj2;
        this.Y = 3;
        hr1Var2 = hr1Var;
        objC = lj.c(this.c0, f6, lj7VarF3, null, null, this, 12);
        if (objC == hr1Var2) {
            return hr1Var2;
        }
        return objC;
    }
}
