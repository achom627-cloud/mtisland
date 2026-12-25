package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kx0 extends e67 implements p93 {
    public /* synthetic */ boolean Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ boolean a0;

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        kx0 kx0Var = new kx0(4, (rp1) obj4);
        kx0Var.Y = zBooleanValue;
        kx0Var.Z = zBooleanValue2;
        kx0Var.a0 = zBooleanValue3;
        return kx0Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i;
        boolean z = this.Y;
        boolean z2 = this.Z;
        boolean z3 = this.a0;
        fy9.e(obj);
        if (z3) {
            i = 2;
        } else {
            i = (z && z2) ? 1 : 0;
        }
        return new Integer(i);
    }
}
