package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p10 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ u10 Z;
    public final /* synthetic */ er3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p10(u10 u10Var, er3 er3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = u10Var;
        this.a0 = er3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((p10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((p10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((p10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((p10) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        er3 er3Var = this.a0;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                return new p10(u10Var, er3Var, rp1Var, 0);
            case 1:
                return new p10(u10Var, er3Var, rp1Var, 1);
            case 2:
                return new p10(u10Var, er3Var, rp1Var, 2);
            default:
                return new p10(u10Var, er3Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        er3 er3Var = this.a0;
        mm7 mm7Var = mm7.a;
        u10 u10Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                t41 t41VarM = u10Var.e.m();
                long j = u10Var.w;
                t41VarM.getClass();
                er3 er3Var2 = this.a0;
                er3Var2.getClass();
                f89.g(t41VarM.a, false, true, new e41(t41VarM, er3Var2, j, 2));
                break;
            case 1:
                fy9.e(obj);
                t41 t41VarM2 = u10Var.e.m();
                long j2 = u10Var.w;
                t41VarM2.getClass();
                er3 er3Var3 = this.a0;
                er3Var3.getClass();
                f89.g(t41VarM2.a, false, true, new e41(t41VarM2, er3Var3, j2, 4));
                break;
            case 2:
                fy9.e(obj);
                u10Var.e.m().f0(u10Var.w, er3Var);
                break;
            default:
                fy9.e(obj);
                u10Var.e.m().i0(u10Var.w, er3Var);
                break;
        }
        return mm7Var;
    }
}
