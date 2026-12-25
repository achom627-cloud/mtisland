package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v80 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ vd6 Z;
    public /* synthetic */ boolean a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v80(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 3;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                v80 v80Var = new v80(i2, 0, (rp1) obj3);
                v80Var.a0 = zBooleanValue;
                v80Var.Z = (vd6) obj2;
                return v80Var.x(mm7Var);
            default:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                v80 v80Var2 = new v80(i2, 1, (rp1) obj3);
                v80Var2.Z = (vd6) obj;
                v80Var2.a0 = zBooleanValue2;
                return v80Var2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean z = true;
        switch (this.Y) {
            case 0:
                boolean z2 = this.a0;
                vd6 vd6Var = this.Z;
                fy9.e(obj);
                return Boolean.valueOf(z2 && vd6Var != null);
            default:
                vd6 vd6Var2 = this.Z;
                boolean z3 = this.a0;
                fy9.e(obj);
                if (!z3 && (vd6Var2 == null || vd6Var2.z == yj0.U)) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
