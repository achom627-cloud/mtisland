package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vr1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ xr1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr1(xr1 xr1Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = xr1Var;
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
        return ((vr1) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        xr1 xr1Var = this.a0;
        switch (i) {
            case 0:
                return new vr1(xr1Var, rp1Var, 0);
            case 1:
                return new vr1(xr1Var, rp1Var, 1);
            case 2:
                return new vr1(xr1Var, rp1Var, 2);
            default:
                return new vr1(xr1Var, rp1Var, 3);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        xr1 xr1Var = this.a0;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var = xr1Var.d;
                List list = td2.b;
                jl7 jl7Var = new jl7(td2.c(rh3.a0));
                this.Z = 1;
                return dq6Var.b(jl7Var, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                g06 g06Var = xr1Var.k;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var2 = xr1Var.d;
                List list2 = ud2.b;
                String str = ((mr6) g06Var.U.getValue()).s;
                int i4 = ((mr6) g06Var.U.getValue()).t;
                str.getClass();
                jl7 jl7Var2 = new jl7("icon_picker/" + str + "/" + i4);
                this.Z = 1;
                return dq6Var2.b(jl7Var2, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dq6 dq6Var3 = xr1Var.d;
                jl7 jl7Var3 = new jl7("macrodroid/");
                this.Z = 1;
                return dq6Var3.b(jl7Var3, this) == hr1Var ? hr1Var : mm7Var;
            default:
                int i6 = this.Z;
                if (i6 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(200L, this) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                xr1Var.c.p().c((mr6) xr1Var.f.getValue());
                dq6 dq6Var4 = xr1Var.d;
                this.Z = 2;
                if (dq6Var4.b(kl7.a, this) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
        }
    }
}
