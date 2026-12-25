package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.service.NotificationService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p75 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ p75(gc2 gc2Var) {
        this.U = 21;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                a75 a75Var = (a75) obj;
                int i2 = NotificationService.D0;
                a75Var.getClass();
                return a75Var.a;
            case 1:
                k21 k21Var = (k21) obj;
                int i3 = NotificationService.D0;
                return new ch5(k21Var != null ? Long.valueOf(k21Var.a) : null, k21Var != null ? Boolean.valueOf(k21Var.K) : null);
            case 2:
                m95 m95Var = (m95) obj;
                if (m95Var.D()) {
                    m95Var.U.Q();
                }
                return mm7Var;
            case 3:
                y95 y95Var = (y95) obj;
                y95Var.getClass();
                y95Var.i = false;
                y95Var.j = false;
                y95Var.f = true;
                return mm7Var;
            case 4:
                y95 y95Var2 = (y95) obj;
                y95Var2.getClass();
                y95Var2.c.add(xd0.d);
                return mm7Var;
            case 5:
                ((z95) obj).getClass();
                return mm7Var;
            case 6:
                ((k21) obj).getClass();
                return kr2.U;
            case 7:
                zk6 zk6Var = (zk6) obj;
                zk6Var.getClass();
                o34[] o34VarArr = xk6.a;
                zk6Var.b(wk6.j, mm7Var);
                return mm7Var;
            case 8:
                qk5 qk5Var = (qk5) obj;
                int i4 = qf.a;
                i07 i07Var = id.b;
                qk5Var.getClass();
                Context context = (Context) h39.c(qk5Var, i07Var);
                dc2 dc2Var = (dc2) h39.c(qk5Var, ol1.h);
                if5 if5Var = (if5) h39.c(qk5Var, jf5.a);
                if (if5Var == null) {
                    return null;
                }
                return new je(context, dc2Var, if5Var.a, if5Var.b);
            case 9:
                u64 u64Var = (u64) obj;
                if (u64Var.I()) {
                    u64.U(u64Var, false, 7);
                }
                return mm7Var;
            case 10:
                u64 u64Var2 = (u64) obj;
                if (u64Var2.I()) {
                    u64.W(u64Var2, false, 7);
                }
                return mm7Var;
            case 11:
                u64 u64Var3 = (u64) obj;
                if (u64Var3.I()) {
                    u64Var3.G();
                }
                return mm7Var;
            case 12:
                u64 u64Var4 = (u64) obj;
                if (u64Var4.I()) {
                    u64Var4.V(false);
                }
                return mm7Var;
            case 13:
                u64 u64Var5 = (u64) obj;
                if (u64Var5.I()) {
                    u64Var5.V(false);
                }
                return mm7Var;
            case 14:
                u64 u64Var6 = (u64) obj;
                if (u64Var6.I()) {
                    u64Var6.T(false);
                }
                return mm7Var;
            case 15:
                u64 u64Var7 = (u64) obj;
                if (u64Var7.I()) {
                    u64Var7.T(false);
                }
                return mm7Var;
            case 16:
                obj.getClass();
                return Boolean.valueOf(!((pf5) obj).D());
            case 17:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.r(0.8333333f);
                v66Var.s(0.8333333f);
                return mm7Var;
            case 18:
                oc0 oc0Var = (oc0) obj;
                oc0Var.getClass();
                return oc0Var.a(new p75(19));
            case 19:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                w64Var.a();
                if (Build.VERSION.SDK_INT < 33 && ch2.a(1.25f, 3.0f) > 0) {
                    lj2.x0(w64Var, ef1.b(0.1f, ef1.b), 0L, 0L, 0.0f, null, 9, 62);
                }
                return mm7Var;
            case 20:
                p75 p75Var = ul5.a;
                return mm7Var;
            case 21:
                throw uq1.g(obj);
            case 22:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.j(1);
                return mm7Var;
            case 23:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                v66Var3.j(1);
                return mm7Var;
            case 24:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.h(u2a.e(0.55f, 200.0f, null, 4), 0.3f, 4).a(ts2.e(u2a.f(120, 73, null, 4), 2)), ts2.i(u2a.f(220, 0, nm2.a, 2), 0.3f, 4).a(ts2.g(u2a.f(147, 73, null, 4), 2))), ln4.d(2));
            case 25:
                k21 k21Var2 = (k21) obj;
                k21Var2.getClass();
                i07 i07Var2 = lp5.a;
                return qz8.l(k21Var2.M, k21Var2.h0, Boolean.valueOf(k21Var2.p0), k21Var2.v0, Boolean.valueOf(k21Var2.t0));
            case 26:
                k21 k21Var3 = (k21) obj;
                k21Var3.getClass();
                return lp5.b(k21Var3);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                k21 k21Var4 = (k21) obj;
                k21Var4.getClass();
                i07 i07Var3 = lp5.a;
                return qz8.l(k21Var4.M, k21Var4.h0, Boolean.valueOf(k21Var4.p0), k21Var4.v0, Boolean.valueOf(k21Var4.t0));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                k21 k21Var5 = (k21) obj;
                k21Var5.getClass();
                return lp5.b(k21Var5);
            default:
                k21 k21Var6 = (k21) obj;
                k21Var6.getClass();
                return lp5.b(k21Var6);
        }
    }

    public /* synthetic */ p75(int i) {
        this.U = i;
    }
}
