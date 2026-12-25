package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ x6 Z;
    public final /* synthetic */ pq3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6(x6 x6Var, pq3 pq3Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = x6Var;
        this.a0 = pq3Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((v6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 1:
                ((v6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 2:
                ((v6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            case 3:
                ((v6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((v6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        pq3 pq3Var = this.a0;
        x6 x6Var = this.Z;
        switch (i) {
            case 0:
                return new v6(x6Var, pq3Var, rp1Var, 0);
            case 1:
                return new v6(x6Var, pq3Var, rp1Var, 1);
            case 2:
                return new v6(x6Var, pq3Var, rp1Var, 2);
            case 3:
                return new v6(x6Var, pq3Var, rp1Var, 3);
            default:
                return new v6(x6Var, pq3Var, rp1Var, 4);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        x6 x6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                t41 t41VarM = x6Var.e.m();
                long j = x6Var.w;
                t41VarM.getClass();
                pq3 pq3Var = this.a0;
                pq3Var.getClass();
                f89.g(t41VarM.a, false, true, new m41(t41VarM, pq3Var, j, 1));
                break;
            case 1:
                fy9.e(obj);
                t41 t41VarM2 = x6Var.e.m();
                long j2 = x6Var.w;
                t41VarM2.getClass();
                pq3 pq3Var2 = this.a0;
                pq3Var2.getClass();
                f89.g(t41VarM2.a, false, true, new m41(t41VarM2, pq3Var2, j2, 5));
                break;
            case 2:
                fy9.e(obj);
                t41 t41VarM3 = x6Var.e.m();
                long j3 = x6Var.w;
                t41VarM3.getClass();
                pq3 pq3Var3 = this.a0;
                pq3Var3.getClass();
                f89.g(t41VarM3.a, false, true, new m41(t41VarM3, pq3Var3, j3, 2));
                break;
            case 3:
                fy9.e(obj);
                t41 t41VarM4 = x6Var.e.m();
                long j4 = x6Var.w;
                t41VarM4.getClass();
                pq3 pq3Var4 = this.a0;
                pq3Var4.getClass();
                f89.g(t41VarM4.a, false, true, new m41(t41VarM4, pq3Var4, j4, 4));
                break;
            default:
                fy9.e(obj);
                t41 t41VarM5 = x6Var.e.m();
                long j5 = x6Var.w;
                t41VarM5.getClass();
                pq3 pq3Var5 = this.a0;
                pq3Var5.getClass();
                f89.g(t41VarM5.a, false, true, new m41(t41VarM5, pq3Var5, j5, 6));
                break;
        }
        return mm7Var;
    }
}
