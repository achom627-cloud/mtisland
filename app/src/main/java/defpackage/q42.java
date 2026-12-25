package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q42 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ b52 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q42(b52 b52Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = b52Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((q42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 1:
                ((q42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 2:
                ((q42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 3:
                ((q42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((q42) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        b52 b52Var = this.a0;
        switch (i) {
            case 0:
                q42 q42Var = new q42(b52Var, rp1Var, 0);
                q42Var.Z = obj;
                return q42Var;
            case 1:
                q42 q42Var2 = new q42(b52Var, rp1Var, 1);
                q42Var2.Z = obj;
                return q42Var2;
            case 2:
                q42 q42Var3 = new q42(b52Var, rp1Var, 2);
                q42Var3.Z = obj;
                return q42Var3;
            case 3:
                q42 q42Var4 = new q42(b52Var, rp1Var, 3);
                q42Var4.Z = obj;
                return q42Var4;
            default:
                q42 q42Var5 = new q42(b52Var, rp1Var, 4);
                q42Var5.Z = obj;
                return q42Var5;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        b52 b52Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                dy4Var.e(b52Var.b.C, Boolean.FALSE);
                break;
            case 1:
                fy9.e(obj);
                dy4Var.e(b52Var.b.B, Boolean.FALSE);
                break;
            case 2:
                fy9.e(obj);
                dy4Var.e(b52Var.b.y, Boolean.FALSE);
                break;
            case 3:
                fy9.e(obj);
                dy4Var.e(b52Var.b.A, Boolean.FALSE);
                break;
            default:
                fy9.e(obj);
                dy4Var.e(b52Var.b.x, Boolean.FALSE);
                break;
        }
        return mm7Var;
    }
}
