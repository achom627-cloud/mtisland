package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o22 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ v22 a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o22(v22 v22Var, int i, rp1 rp1Var, int i2) {
        super(2, rp1Var);
        this.Y = i2;
        this.a0 = v22Var;
        this.b0 = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((o22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((o22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        int i2 = this.b0;
        v22 v22Var = this.a0;
        switch (i) {
            case 0:
                o22 o22Var = new o22(v22Var, i2, rp1Var, 0);
                o22Var.Z = obj;
                return o22Var;
            default:
                o22 o22Var2 = new o22(v22Var, i2, rp1Var, 1);
                o22Var2.Z = obj;
                return o22Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = this.b0;
        v22 v22Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                hi0.s(i2, dy4Var, v22Var.b.f);
                break;
            default:
                fy9.e(obj);
                hi0.s(i2, dy4Var, v22Var.b.c);
                break;
        }
        return mm7Var;
    }
}
