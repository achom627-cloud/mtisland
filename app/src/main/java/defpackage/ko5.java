package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ko5 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ lj Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ z83 b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ oy4 e0;
    public final /* synthetic */ oy4 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko5(lj ljVar, boolean z, z83 z83Var, Object obj, boolean z2, oy4 oy4Var, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = ljVar;
        this.a0 = z;
        this.b0 = z83Var;
        this.c0 = obj;
        this.d0 = z2;
        this.e0 = oy4Var;
        this.f0 = oy4Var2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((ko5) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new ko5(this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00db A[RETURN] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i == 2) {
                fy9.e(obj);
                return mm7Var;
            }
            if (i == 3) {
                fy9.e(obj);
                return mm7Var;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        xy6 xy6VarE = u2a.e(0.82f, 260.0f, null, 4);
        lj ljVar = this.Z;
        int i2 = ln4.i(((Number) ljVar.e()).floatValue() / 180.0f);
        boolean z = i2 % 2 == 0;
        oy4 oy4Var = this.f0;
        oy4 oy4Var2 = this.e0;
        Object value = z ? oy4Var2.getValue() : oy4Var.getValue();
        boolean z2 = this.a0;
        Object obj2 = this.c0;
        hr1 hr1Var = hr1.U;
        if (z2) {
            z83 z83Var = this.b0;
            if (z83Var.n(value) != null) {
                if (oz3.d(z83Var.n(value), z83Var.n(obj2))) {
                    if (z) {
                        oy4Var2.setValue(obj2);
                    } else {
                        oy4Var.setValue(obj2);
                    }
                    Float f = new Float(i2 * 180.0f);
                    this.Y = 2;
                    if (lj.c(this.Z, f, xy6VarE, null, null, this, 12) == hr1Var) {
                        return hr1Var;
                    }
                    return mm7Var;
                }
                if (z) {
                    oy4Var.setValue(obj2);
                } else {
                    oy4Var2.setValue(obj2);
                }
                Float f2 = new Float((i2 + (this.d0 ? 1 : -1)) * 180.0f);
                this.Y = 3;
                if (lj.c(this.Z, f2, xy6VarE, null, null, this, 12) == hr1Var) {
                    return hr1Var;
                }
                return mm7Var;
            }
        }
        if (z) {
            oy4Var2.setValue(obj2);
        } else {
            oy4Var.setValue(obj2);
        }
        Float f3 = new Float(i2 * 180.0f);
        this.Y = 1;
        if (ljVar.h(this, f3) == hr1Var) {
            return hr1Var;
        }
        return mm7Var;
    }
}
