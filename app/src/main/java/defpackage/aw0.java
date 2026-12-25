package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aw0 extends e67 implements q93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ boolean Z;
    public /* synthetic */ Object a0;
    public /* synthetic */ Object b0;
    public /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw0(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    @Override // defpackage.q93
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        int i2 = 5;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                aw0 aw0Var = new aw0(i2, 0, (rp1) obj5);
                aw0Var.a0 = (vd6) obj;
                aw0Var.b0 = (sd6) obj2;
                aw0Var.c0 = (cp0) obj3;
                aw0Var.Z = zBooleanValue;
                return aw0Var.x(mm7Var);
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                aw0 aw0Var2 = new aw0(i2, 1, (rp1) obj5);
                aw0Var2.Z = zBooleanValue2;
                aw0Var2.a0 = (List) obj2;
                aw0Var2.b0 = (er0) obj3;
                aw0Var2.c0 = (zz0) obj4;
                return aw0Var2.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        switch (this.Y) {
            case 0:
                vd6 vd6Var = (vd6) this.a0;
                sd6 sd6Var = (sd6) this.b0;
                cp0 cp0Var = (cp0) this.c0;
                boolean z = this.Z;
                fy9.e(obj);
                if (vd6Var == null || sd6Var == null || z) {
                    return null;
                }
                return new ie3(vd6Var, sd6Var, cp0Var);
            default:
                boolean z2 = this.Z;
                List list = (List) this.a0;
                er0 er0Var = (er0) this.b0;
                zz0 zz0Var = (zz0) this.c0;
                fy9.e(obj);
                return (z2 && oz3.d(zz0Var, yz0.a) && er0Var == null) ? df1.A(list, 1) : kr2.U;
        }
    }
}
