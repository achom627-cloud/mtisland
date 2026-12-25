package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zt4 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ cu4 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt4(cu4 cu4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = cu4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((zt4) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        cu4 cu4Var = this.a0;
        switch (i) {
            case 0:
                return new zt4(cu4Var, rp1Var, 0);
            case 1:
                return new zt4(cu4Var, rp1Var, 1);
            case 2:
                return new zt4(cu4Var, rp1Var, 2);
            default:
                return new zt4(cu4Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object objA;
        Object objA2;
        int i = this.Y;
        cu4 cu4Var = this.a0;
        hr1 hr1Var = hr1.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (cu4Var.b(this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 1:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (cu4Var.b(this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 2:
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    Map map = cu4Var.b.d().a;
                    du4 du4Var = du4.V;
                    if (!map.containsKey(du4Var) || (objA = cu4.a(cu4Var, du4Var, this)) != hr1Var) {
                        objA = mm7Var;
                    }
                    if (objA == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i5 = this.Z;
                if (i5 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    Map map2 = cu4Var.b.d().a;
                    du4 du4Var2 = du4.W;
                    if (!map2.containsKey(du4Var2) || (objA2 = cu4.a(cu4Var, du4Var2, this)) != hr1Var) {
                        objA2 = mm7Var;
                    }
                    if (objA2 == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i5 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
