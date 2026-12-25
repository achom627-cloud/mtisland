package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qu1 extends e67 implements n93 {
    public int Y;
    public final /* synthetic */ xq1 Z;
    public final /* synthetic */ c86 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ boolean c0;
    public final /* synthetic */ z83 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu1(xq1 xq1Var, c86 c86Var, boolean z, boolean z2, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Z = xq1Var;
        this.a0 = c86Var;
        this.b0 = z;
        this.c0 = z2;
        this.d0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((qu1) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        return new qu1(this.Z, this.a0, this.b0, this.c0, this.d0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        int i = this.Y;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        pu1 pu1Var = new pu1(this.a0, this.b0, this.c0, this.d0, (rp1) null);
        this.Y = 1;
        Object objG = t7a.g(this.Z, pu1Var, this);
        hr1 hr1Var = hr1.U;
        return objG == hr1Var ? hr1Var : objG;
    }
}
