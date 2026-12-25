package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dw0 extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dw0(int i, int i2, rp1 rp1Var) {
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
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                dw0 dw0Var = new dw0(i2, 0, (rp1) obj3);
                dw0Var.a0 = (ch5) obj;
                dw0Var.Z = zBooleanValue;
                return dw0Var.x(mm7Var);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                dw0 dw0Var2 = new dw0(i2, 1, (rp1) obj3);
                dw0Var2.a0 = (dp0) obj;
                dw0Var2.Z = zBooleanValue2;
                return dw0Var2.x(mm7Var);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                dw0 dw0Var3 = new dw0(i2, 2, (rp1) obj3);
                dw0Var3.a0 = (zz0) obj;
                dw0Var3.Z = zBooleanValue3;
                return dw0Var3.x(mm7Var);
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                dw0 dw0Var4 = new dw0(i2, i2, (rp1) obj3);
                dw0Var4.a0 = (pi3) obj;
                dw0Var4.Z = zBooleanValue4;
                return dw0Var4.x(mm7Var);
            default:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                dw0 dw0Var5 = new dw0(i2, 4, (rp1) obj3);
                dw0Var5.Z = zBooleanValue5;
                dw0Var5.a0 = (er6) obj2;
                return dw0Var5.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                ch5 ch5Var = (ch5) this.a0;
                boolean z = this.Z;
                fy9.e(obj);
                Boolean bool = (Boolean) ch5Var.V;
                bool.getClass();
                return new ch5(bool, Boolean.valueOf(z));
            case 1:
                dp0 dp0Var = (dp0) this.a0;
                boolean z2 = this.Z;
                fy9.e(obj);
                return z2 ? dp0Var.b : dp0Var.a;
            case 2:
                zz0 zz0Var = (zz0) this.a0;
                boolean z3 = this.Z;
                fy9.e(obj);
                return z3 ? wz0.a : zz0Var;
            case 3:
                pi3 pi3Var = (pi3) this.a0;
                boolean z4 = this.Z;
                fy9.e(obj);
                return new ch5(pi3Var, Boolean.valueOf(z4));
            default:
                boolean z5 = this.Z;
                er6 er6Var = (er6) this.a0;
                fy9.e(obj);
                return new ch5(Boolean.valueOf(z5), Boolean.valueOf(er6Var == er6.X));
        }
    }
}
