package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e02 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ d12 a0;
    public final /* synthetic */ boolean b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e02(d12 d12Var, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = d12Var;
        this.b0 = z;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        dy4 dy4Var = (dy4) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((e02) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 1:
                ((e02) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 2:
                ((e02) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 3:
                ((e02) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            case 4:
                ((e02) v(rp1Var, dy4Var)).x(mm7Var);
                break;
            default:
                ((e02) v(rp1Var, dy4Var)).x(mm7Var);
                break;
        }
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        boolean z = this.b0;
        d12 d12Var = this.a0;
        switch (i) {
            case 0:
                e02 e02Var = new e02(d12Var, z, rp1Var, 0);
                e02Var.Z = obj;
                return e02Var;
            case 1:
                e02 e02Var2 = new e02(d12Var, z, rp1Var, 1);
                e02Var2.Z = obj;
                return e02Var2;
            case 2:
                e02 e02Var3 = new e02(d12Var, z, rp1Var, 2);
                e02Var3.Z = obj;
                return e02Var3;
            case 3:
                e02 e02Var4 = new e02(d12Var, z, rp1Var, 3);
                e02Var4.Z = obj;
                return e02Var4;
            case 4:
                e02 e02Var5 = new e02(d12Var, z, rp1Var, 4);
                e02Var5.Z = obj;
                return e02Var5;
            default:
                e02 e02Var6 = new e02(d12Var, z, rp1Var, 5);
                e02Var6.Z = obj;
                return e02Var6;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        boolean z = this.b0;
        d12 d12Var = this.a0;
        dy4 dy4Var = (dy4) this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                dy4Var.e(d12Var.b.K0, Boolean.valueOf(z));
                break;
            case 1:
                fy9.e(obj);
                dy4Var.e(d12Var.b.C0, Boolean.valueOf(z));
                break;
            case 2:
                fy9.e(obj);
                dy4Var.e(d12Var.b.R0, Boolean.valueOf(z));
                break;
            case 3:
                fy9.e(obj);
                dy4Var.e(d12Var.b.O0, Boolean.valueOf(z));
                break;
            case 4:
                fy9.e(obj);
                dy4Var.e(d12Var.b.I0, Boolean.valueOf(z));
                break;
            default:
                fy9.e(obj);
                dy4Var.e(d12Var.b.J0, Boolean.valueOf(z));
                break;
        }
        return mm7Var;
    }
}
