package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k02 extends e67 implements n93 {
    public /* synthetic */ Object Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ d12 b0;
    public final /* synthetic */ long c0;
    public final /* synthetic */ boolean d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k02(boolean z, boolean z2, d12 d12Var, long j, boolean z3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = z;
        this.a0 = z2;
        this.b0 = d12Var;
        this.c0 = j;
        this.d0 = z3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        k02 k02Var = (k02) v((rp1) obj2, (dy4) obj);
        mm7 mm7Var = mm7.a;
        k02Var.x(mm7Var);
        return mm7Var;
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        k02 k02Var = new k02(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
        k02Var.Y = obj;
        return k02Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ty1 ty1Var = this.b0.b;
        dy4 dy4Var = (dy4) this.Y;
        fy9.e(obj);
        boolean z = this.a0;
        boolean z2 = this.d0;
        long j = this.c0;
        boolean z3 = this.Z;
        if (z3 && !z) {
            dy4Var.e(ty1Var.U0, new Long(j));
            dy4Var.e(ty1Var.W0, Boolean.valueOf(z2));
        } else if (z3) {
            dy4Var.e(ty1Var.V0, new Long(j));
            dy4Var.e(ty1Var.X0, Boolean.valueOf(z2));
        } else if (z) {
            dy4Var.e(ty1Var.Z0, new Long(j));
            dy4Var.e(ty1Var.b1, Boolean.valueOf(z2));
        } else {
            dy4Var.e(ty1Var.Y0, new Long(j));
            dy4Var.e(ty1Var.a1, Boolean.valueOf(z2));
        }
        return mm7.a;
    }
}
