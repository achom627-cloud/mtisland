package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class rn0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 1;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ oy4 a0;
    public final /* synthetic */ oy4 b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn0(boolean z, zz0 zz0Var, oy4 oy4Var, oy4 oy4Var2, gi5 gi5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.c0 = zz0Var;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.d0 = gi5Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((rn0) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((rn0) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.d0;
        Object obj3 = this.c0;
        switch (i) {
            case 0:
                return new rn0(this.Z, (zz0) obj3, this.a0, this.b0, (gi5) obj2, rp1Var);
            default:
                oy4 oy4Var = this.b0;
                return new rn0(this.Z, this.a0, (lj) obj3, (lj) obj2, oy4Var, rp1Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.b0;
        Object obj2 = this.d0;
        Object obj3 = this.c0;
        boolean z = this.Z;
        oy4 oy4Var2 = this.a0;
        switch (i) {
            case 0:
                zz0 zz0Var = (zz0) obj3;
                fy9.e(obj);
                if (z) {
                    float f = un0.b;
                    if (!oz3.d((zz0) oy4Var2.getValue(), zz0Var)) {
                        un0.c(oy4Var, (gi5) obj2, new ft5(zz0Var));
                    }
                }
                break;
            default:
                fy9.e(obj);
                if (z) {
                    oy4Var2.setValue(null);
                } else if (((Number) ((lj) obj3).e()).floatValue() > 0.0f || ((Number) ((lj) obj2).e()).floatValue() > 0.0f) {
                    oy4Var2.setValue(((x83) oy4Var.getValue()).c());
                }
                break;
        }
        return mm7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn0(boolean z, oy4 oy4Var, lj ljVar, lj ljVar2, oy4 oy4Var2, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = oy4Var;
        this.c0 = ljVar;
        this.d0 = ljVar2;
        this.b0 = oy4Var2;
    }
}
