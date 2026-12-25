package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i22 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ v22 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i22(v22 v22Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = v22Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((i22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 1:
                ((i22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 2:
                ((i22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 3:
                ((i22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((i22) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        v22 v22Var = this.a0;
        switch (i) {
            case 0:
                i22 i22Var = new i22(v22Var, rp1Var, 0);
                i22Var.Z = obj;
                return i22Var;
            case 1:
                i22 i22Var2 = new i22(v22Var, rp1Var, 1);
                i22Var2.Z = obj;
                return i22Var2;
            case 2:
                i22 i22Var3 = new i22(v22Var, rp1Var, 2);
                i22Var3.Z = obj;
                return i22Var3;
            case 3:
                i22 i22Var4 = new i22(v22Var, rp1Var, 3);
                i22Var4.Z = obj;
                return i22Var4;
            default:
                i22 i22Var5 = new i22(v22Var, rp1Var, 4);
                i22Var5.Z = obj;
                return i22Var5;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        v22 v22Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                dy4Var.e(v22Var.b.r, Boolean.TRUE);
                break;
            case 1:
                fy9.e(obj);
                dy4Var.e(v22Var.b.q, Boolean.TRUE);
                break;
            case 2:
                fy9.e(obj);
                dy4Var.e(v22Var.b.h, Boolean.TRUE);
                break;
            case 3:
                fy9.e(obj);
                dy4Var.e(v22Var.b.o, Boolean.TRUE);
                break;
            default:
                fy9.e(obj);
                dy4Var.e(v22Var.b.i, Boolean.TRUE);
                break;
        }
        return mm7Var;
    }
}
