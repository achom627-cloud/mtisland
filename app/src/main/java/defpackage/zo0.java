package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zo0 extends e67 implements p93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ vd6 Z;
    public /* synthetic */ sd6 a0;
    public /* synthetic */ cp0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 4;
        vd6 vd6Var = (vd6) obj;
        sd6 sd6Var = (sd6) obj2;
        cp0 cp0Var = (cp0) obj3;
        rp1 rp1Var = (rp1) obj4;
        switch (i) {
            case 0:
                zo0 zo0Var = new zo0(i2, 0, rp1Var);
                zo0Var.Z = vd6Var;
                zo0Var.a0 = sd6Var;
                zo0Var.b0 = cp0Var;
                return zo0Var.x(mm7Var);
            case 1:
                zo0 zo0Var2 = new zo0(i2, 1, rp1Var);
                zo0Var2.Z = vd6Var;
                zo0Var2.a0 = sd6Var;
                zo0Var2.b0 = cp0Var;
                return zo0Var2.x(mm7Var);
            case 2:
                zo0 zo0Var3 = new zo0(i2, 2, rp1Var);
                zo0Var3.Z = vd6Var;
                zo0Var3.a0 = sd6Var;
                zo0Var3.b0 = cp0Var;
                return zo0Var3.x(mm7Var);
            default:
                zo0 zo0Var4 = new zo0(i2, 3, rp1Var);
                zo0Var4.Z = vd6Var;
                zo0Var4.a0 = sd6Var;
                zo0Var4.b0 = cp0Var;
                return zo0Var4.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                vd6 vd6Var = this.Z;
                sd6 sd6Var = this.a0;
                cp0 cp0Var = this.b0;
                fy9.e(obj);
                if (vd6Var == null || sd6Var == null) {
                    return null;
                }
                return new ie3(vd6Var, sd6Var, cp0Var);
            case 1:
                vd6 vd6Var2 = this.Z;
                sd6 sd6Var2 = this.a0;
                cp0 cp0Var2 = this.b0;
                fy9.e(obj);
                if (vd6Var2 == null || sd6Var2 == null) {
                    return null;
                }
                return new ie3(vd6Var2, sd6Var2, cp0Var2);
            case 2:
                vd6 vd6Var3 = this.Z;
                sd6 sd6Var3 = this.a0;
                cp0 cp0Var3 = this.b0;
                fy9.e(obj);
                if (vd6Var3 == null || sd6Var3 == null) {
                    return null;
                }
                return new ie3(vd6Var3, sd6Var3, cp0Var3);
            default:
                vd6 vd6Var4 = this.Z;
                sd6 sd6Var4 = this.a0;
                cp0 cp0Var4 = this.b0;
                fy9.e(obj);
                if (vd6Var4 == null || sd6Var4 == null) {
                    return null;
                }
                return new ie3(vd6Var4, sd6Var4, cp0Var4);
        }
    }
}
