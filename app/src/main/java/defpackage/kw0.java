package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kw0 extends e67 implements o93 {
    public /* synthetic */ boolean Y;
    public /* synthetic */ boolean Z;

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        kw0 kw0Var = new kw0(3, (rp1) obj3);
        kw0Var.Y = zBooleanValue;
        kw0Var.Z = zBooleanValue2;
        return kw0Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z = this.Y;
        boolean z2 = this.Z;
        fy9.e(obj);
        return Boolean.valueOf(z && z2);
    }
}
