package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ox0 extends e67 implements q93 {
    public /* synthetic */ boolean Y;
    public /* synthetic */ vd6 Z;
    public /* synthetic */ boolean a0;
    public /* synthetic */ boolean b0;
    public final /* synthetic */ qx0 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox0(qx0 qx0Var, rp1 rp1Var) {
        super(5, rp1Var);
        this.c0 = qx0Var;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        ox0 ox0Var = new ox0(this.c0, (rp1) obj5);
        ox0Var.Y = zBooleanValue;
        ox0Var.Z = (vd6) obj2;
        ox0Var.a0 = zBooleanValue2;
        ox0Var.b0 = zBooleanValue3;
        return ox0Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z = this.Y;
        vd6 vd6Var = this.Z;
        boolean z2 = this.a0;
        boolean z3 = this.b0;
        fy9.e(obj);
        this.c0.b(fm0.o);
        boolean z4 = false;
        if (!z3 ? !(!z || z2 || vd6Var == null) : !(!z || vd6Var == null)) {
            z4 = true;
        }
        return Boolean.valueOf(z4);
    }
}
