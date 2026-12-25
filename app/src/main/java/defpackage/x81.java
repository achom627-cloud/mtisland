package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class x81 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ z81 b0;
    public final /* synthetic */ u13 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(z81 z81Var, u13 u13Var, Object obj, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = z81Var;
        this.c0 = u13Var;
        this.a0 = obj;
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
        return ((x81) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        u13 u13Var = this.c0;
        z81 z81Var = this.b0;
        switch (i) {
            case 0:
                return new x81(z81Var, u13Var, this.a0, rp1Var);
            default:
                x81 x81Var = new x81(z81Var, u13Var, rp1Var);
                x81Var.a0 = obj;
                return x81Var;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        u13 u13Var = this.c0;
        z81 z81Var = this.b0;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                o93 o93Var = z81Var.Y;
                Object obj2 = this.a0;
                this.Z = 1;
                return o93Var.h(u13Var, obj2, this) == hr1Var ? hr1Var : mm7Var;
            default:
                gr1 gr1Var = (gr1) this.a0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j26 j26VarJ = kq5.j(obj);
                t13 t13Var = z81Var.X;
                xq0 xq0Var = new xq0(j26VarJ, gr1Var, z81Var, u13Var);
                this.a0 = null;
                this.Z = 1;
                return t13Var.a(xq0Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(z81 z81Var, u13 u13Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = z81Var;
        this.c0 = u13Var;
    }
}
