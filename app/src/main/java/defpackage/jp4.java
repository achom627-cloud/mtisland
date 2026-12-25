package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jp4 implements u13 {
    public final /* synthetic */ j26 U;
    public final /* synthetic */ np4 V;
    public final /* synthetic */ pp4 W;
    public final /* synthetic */ j26 X;
    public final /* synthetic */ ez4 Y;
    public final /* synthetic */ gp4 Z;
    public final /* synthetic */ j26 a0;
    public final /* synthetic */ cv5 b0;
    public final /* synthetic */ j26 c0;

    public jp4(j26 j26Var, np4 np4Var, pp4 pp4Var, j26 j26Var2, ez4 ez4Var, gp4 gp4Var, j26 j26Var3, cv5 cv5Var, j26 j26Var4) {
        this.U = j26Var;
        this.V = np4Var;
        this.W = pp4Var;
        this.X = j26Var2;
        this.Y = ez4Var;
        this.Z = gp4Var;
        this.a0 = j26Var3;
        this.b0 = cv5Var;
        this.c0 = j26Var4;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.u13
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object b(List list, rp1 rp1Var) throws Throwable {
        ip4 ip4Var;
        if (rp1Var instanceof ip4) {
            ip4Var = (ip4) rp1Var;
            int i = ip4Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ip4Var.Z = i - Integer.MIN_VALUE;
            } else {
                ip4Var = new ip4(this, rp1Var);
            }
        } else {
            ip4Var = new ip4(this, rp1Var);
        }
        ip4 ip4Var2 = ip4Var;
        Object obj = ip4Var2.X;
        int i2 = ip4Var2.Z;
        j26 j26Var = this.U;
        hr1 hr1Var = hr1.U;
        if (i2 == 0) {
            fy9.e(obj);
            da2 da2Var = af2.a;
            ei3 ei3Var = yj4.a.Z;
            wc3 wc3Var = new wc3(j26Var, (Object) list, (Object) this.V, (rp1) null, 4);
            ip4Var2.Z = 1;
            if (t7a.g(ei3Var, wc3Var, ip4Var2) != hr1Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        ip4Var2.Z = 2;
        Object objB = cp4.B(this.W, j26Var, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, ip4Var2);
        return objB == hr1Var ? hr1Var : objB;
    }
}
