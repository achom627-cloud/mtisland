package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zn6 extends e67 implements r93 {
    public /* synthetic */ boolean Y;
    public /* synthetic */ er6 Z;
    public /* synthetic */ boolean a0;
    public /* synthetic */ zz0 b0;
    public /* synthetic */ boolean c0;

    public zn6(rp1 rp1Var) {
        super(6, rp1Var);
    }

    @Override // defpackage.r93
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj5).booleanValue();
        zn6 zn6Var = new zn6((rp1) obj6);
        zn6Var.Y = zBooleanValue;
        zn6Var.Z = (er6) obj2;
        zn6Var.a0 = zBooleanValue2;
        zn6Var.b0 = (zz0) obj4;
        zn6Var.c0 = zBooleanValue3;
        return zn6Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z = this.Y;
        er6 er6Var = this.Z;
        boolean z2 = this.a0;
        zz0 zz0Var = this.b0;
        boolean z3 = this.c0;
        fy9.e(obj);
        return new ch5(Boolean.valueOf(z && z2 && er6Var == er6.X && !z3), Boolean.valueOf(zz0Var instanceof xz0));
    }
}
