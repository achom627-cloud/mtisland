package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t92 implements cc4 {
    public final /* synthetic */ int U = 3;
    public final Object V;
    public final Object W;

    public t92(ec4 ec4Var) {
        this.V = ec4Var;
        ub1 ub1Var = ub1.c;
        Class<?> cls = ec4Var.getClass();
        sb1 sb1Var = (sb1) ub1Var.a.get(cls);
        this.W = sb1Var == null ? ub1Var.a(cls, null) : sb1Var;
    }

    @Override // defpackage.cc4
    public final void r(fc4 fc4Var, rb4 rb4Var) {
        int i = this.U;
        Object obj = this.V;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                r92 r92Var = (r92) obj;
                switch (s92.a[rb4Var.ordinal()]) {
                    case 1:
                        r92Var.onCreate(fc4Var);
                        break;
                    case 2:
                        r92Var.onStart(fc4Var);
                        break;
                    case 3:
                        r92Var.onResume(fc4Var);
                        break;
                    case 4:
                        r92Var.onPause(fc4Var);
                        break;
                    case 5:
                        r92Var.onStop(fc4Var);
                        break;
                    case 6:
                        r92Var.onDestroy(fc4Var);
                        break;
                    case 7:
                        ev2.o("ON_ANY must not been send by anybody");
                        break;
                    default:
                        ev2.m();
                        break;
                }
                cc4 cc4Var = (cc4) obj2;
                if (cc4Var != null) {
                    cc4Var.r(fc4Var, rb4Var);
                }
                break;
            case 1:
                if (rb4Var == rb4.ON_START) {
                    ((ic4) obj).f(this);
                    ((e26) obj2).t();
                }
                break;
            case 2:
                ya5 ya5Var = (ya5) obj;
                int i2 = db5.a[rb4Var.ordinal()];
                if (i2 == 1) {
                    ya5Var.g(true);
                    break;
                } else if (i2 == 2) {
                    ya5Var.g(false);
                    break;
                } else if (i2 == 3) {
                    ya5Var.e();
                    ((ic4) obj2).f(this);
                    break;
                }
                break;
            default:
                HashMap map = ((sb1) obj2).a;
                sb1.a((List) map.get(rb4Var), fc4Var, rb4Var, obj);
                sb1.a((List) map.get(rb4.ON_ANY), fc4Var, rb4Var, obj);
                break;
        }
    }

    public t92(r92 r92Var, cc4 cc4Var) {
        r92Var.getClass();
        this.V = r92Var;
        this.W = cc4Var;
    }

    public t92(ic4 ic4Var, e26 e26Var) {
        this.V = ic4Var;
        this.W = e26Var;
    }

    public t92(ya5 ya5Var, eb5 eb5Var, ic4 ic4Var) {
        this.V = ya5Var;
        this.W = ic4Var;
    }
}
