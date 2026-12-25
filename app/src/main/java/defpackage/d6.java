package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d6 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ e6 Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d6(e6 e6Var, String str, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = e6Var;
        this.a0 = str;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((d6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
            default:
                ((d6) v(rp1Var, gr1Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        String str = this.a0;
        e6 e6Var = this.Z;
        switch (i) {
            case 0:
                return new d6(e6Var, str, rp1Var, 0);
            default:
                return new d6(e6Var, str, rp1Var, 1);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        String str = this.a0;
        e6 e6Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                t41 t41VarM = e6Var.e.m();
                long j = e6Var.w;
                t41VarM.getClass();
                str.getClass();
                f89.g(t41VarM.a, false, true, new p41(str, j, 0));
                break;
            default:
                fy9.e(obj);
                t41 t41VarM2 = e6Var.e.m();
                long j2 = e6Var.w;
                t41VarM2.getClass();
                str.getClass();
                f89.g(t41VarM2.a, false, true, new p41(str, j2, 1));
                break;
        }
        return mm7Var;
    }
}
