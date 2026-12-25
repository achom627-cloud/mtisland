package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xu0 extends e67 implements r93 {
    public /* synthetic */ boolean Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ ps1 a0;
    public /* synthetic */ String b0;
    public /* synthetic */ boolean c0;
    public final /* synthetic */ y31 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu0(y31 y31Var, rp1 rp1Var) {
        super(6, rp1Var);
        this.d0 = y31Var;
    }

    @Override // defpackage.r93
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        xu0 xu0Var = new xu0(this.d0, (rp1) obj6);
        xu0Var.Y = zBooleanValue;
        xu0Var.Z = zBooleanValue2;
        xu0Var.a0 = (ps1) obj3;
        xu0Var.b0 = (String) obj4;
        xu0Var.c0 = zBooleanValue3;
        return xu0Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        k21 k21Var = this.d0.a;
        boolean z = this.Y;
        boolean z2 = this.Z;
        ps1 ps1Var = this.a0;
        String str = this.b0;
        boolean z3 = this.c0;
        fy9.e(obj);
        boolean z4 = false;
        boolean z5 = ps1Var != null && z3;
        boolean z6 = z && z2;
        boolean zD = oz3.d(ps1Var != null ? ps1Var.a : null, str);
        x31 x31Var = k21Var.c;
        x31 x31Var2 = x31.Y;
        long j = k21Var.a;
        if (x31Var == x31Var2) {
            Long l = new Long(j);
            if ((!zD || z6) && z5) {
                z4 = true;
            }
            return new ch5(l, Boolean.valueOf(z4));
        }
        Long l2 = new Long(j);
        if (!k21Var.T) {
            z4 = z5;
        } else if ((!zD || z6) && z5) {
            z4 = true;
        }
        return new ch5(l2, Boolean.valueOf(z4));
    }
}
