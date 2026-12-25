package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qz1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ d12 a0;
    public final /* synthetic */ long b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qz1(d12 d12Var, long j, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = d12Var;
        this.b0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((qz1) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 1:
                ((qz1) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((qz1) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        switch (this.Y) {
            case 0:
                qz1 qz1Var = new qz1(this.a0, this.b0, rp1Var, 0);
                qz1Var.Z = obj;
                return qz1Var;
            case 1:
                qz1 qz1Var2 = new qz1(this.a0, this.b0, rp1Var, 1);
                qz1Var2.Z = obj;
                return qz1Var2;
            default:
                qz1 qz1Var3 = new qz1(this.a0, this.b0, rp1Var, 2);
                qz1Var3.Z = obj;
                return qz1Var3;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Long l;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        long j = this.b0;
        d12 d12Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                ty1 ty1Var = d12Var.b;
                for (ch5 ch5Var : qz8.l(new ch5(ty1Var.m1, ty1Var.o1), new ch5(ty1Var.n1, ty1Var.p1), new ch5(ty1Var.U0, ty1Var.W0), new ch5(ty1Var.V0, ty1Var.X0), new ch5(ty1Var.Y0, ty1Var.a1), new ch5(ty1Var.Z0, ty1Var.b1))) {
                    bs5 bs5Var = (bs5) ch5Var.U;
                    bs5 bs5Var2 = (bs5) ch5Var.V;
                    if (oz3.d(dy4Var.c(bs5Var2), Boolean.FALSE) && (l = (Long) dy4Var.c(bs5Var)) != null && l.longValue() == j) {
                        dy4Var.f(bs5Var, new Long(1L));
                        dy4Var.f(bs5Var2, Boolean.TRUE);
                    }
                }
                break;
            case 1:
                fy9.e(obj);
                dy4Var.e(d12Var.b.G0, new Long(j));
                break;
            default:
                fy9.e(obj);
                dy4Var.e(d12Var.b.E0, new Long(j));
                break;
        }
        return mm7Var;
    }
}
