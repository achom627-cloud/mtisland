package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sz0 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ float b0;
    public final /* synthetic */ lj c0;
    public final /* synthetic */ oy4 d0;
    public final /* synthetic */ lj e0;
    public final /* synthetic */ float f0;
    public final /* synthetic */ rz5 g0;
    public final /* synthetic */ float[] h0;
    public final /* synthetic */ ri5 i0;
    public final /* synthetic */ oy4 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz0(boolean z, float f, lj ljVar, oy4 oy4Var, lj ljVar2, float f2, rz5 rz5Var, float[] fArr, ri5 ri5Var, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = z;
        this.b0 = f;
        this.c0 = ljVar;
        this.d0 = oy4Var;
        this.e0 = ljVar2;
        this.f0 = f2;
        this.g0 = rz5Var;
        this.h0 = fArr;
        this.i0 = ri5Var;
        this.j0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((sz0) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        sz0 sz0Var = new sz0(this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, this.h0, this.i0, this.j0, rp1Var);
        sz0Var.Z = obj;
        return sz0Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        hr1 hr1Var;
        hr1 hr1Var2;
        Object objC;
        gr1 gr1Var = (gr1) this.Z;
        int i = this.Y;
        oy4 oy4Var = this.d0;
        oy4 oy4Var2 = this.j0;
        float f = this.b0;
        int i2 = 2;
        Object obj2 = null;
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
                f = f;
                i2 = 2;
                obj2 = null;
                hr1Var = hr1Var3;
            }
            ns1 ns1Var = vz0.a;
            oy4Var2.setValue(Boolean.FALSE);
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
        t7a.e(gr1Var, null, null, new dr(this.c0, null, 4), 3);
        if (this.a0) {
            hr1Var = hr1Var3;
        } else {
            ns1 ns1Var2 = vz0.a;
            x83 x83Var = (x83) oy4Var.getValue();
            this.Z = gr1Var;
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
        ns1 ns1Var3 = vz0.a;
        oy4Var2.setValue(Boolean.FALSE);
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
        t7a.e(gr1Var, null, null, new c10(this.e0, f, null, 2), 3);
        hr1Var = hr1Var3;
        vz0.a(this.f0, oy4Var, this.g0, this.h0, this.i0, 140, 0.55f, 1.0f, 0.9f, 1.6f);
        vz0.a(this.f0, oy4Var, this.g0, this.h0, this.i0, 46, 0.15f, 0.4f, 0.8f, 1.4f);
        oy4Var2.setValue(Boolean.TRUE);
        this.Z = obj2;
        this.Y = i2;
        if (u99.b((long) (1200.0f / f), this) == hr1Var) {
            return hr1Var;
        }
        ns1 ns1Var4 = vz0.a;
        oy4Var2.setValue(Boolean.FALSE);
        Float f4 = new Float(0.0f);
        lj7 lj7VarF3 = u2a.f((int) (900.0f / f), 0, vz0.b, i2);
        this.Z = obj2;
        this.Y = 3;
        hr1Var2 = hr1Var;
        objC = lj.c(this.c0, f4, lj7VarF3, null, null, this, 12);
        if (objC == hr1Var2) {
            return hr1Var2;
        }
        return objC;
    }
}
