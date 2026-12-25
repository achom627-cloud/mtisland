package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ys9 {
    public static final gh2 a = new gh2();

    public static final void a(long j, hd7 hd7Var, n93 n93Var, ra3 ra3Var, int i) {
        ra3Var.c0(-684938728);
        int i2 = (ra3Var.e(j) ? 4 : 2) | i | (ra3Var.f(hd7Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(n93Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            ql1 ql1Var = nc7.a;
            e39.b(new gx5[]{ao1.a.a(new ef1(j)), ql1Var.a(((hd7) ra3Var.j(ql1Var)).d(hd7Var))}, n93Var, ra3Var, ((i2 >> 3) & 112) | 8);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fx5(j, hd7Var, n93Var, i, 0);
        }
    }

    public static final Object b(Context context, Class cls) {
        Application application;
        Context applicationContext = context.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            Context baseContext = applicationContext;
            while (baseContext instanceof ContextWrapper) {
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
                if (baseContext instanceof Application) {
                    application = (Application) baseContext;
                }
            }
            e83.z(applicationContext, "Could not find an Application in the given context: ");
            return null;
        }
        application = (Application) applicationContext;
        return at9.c(application, cls);
    }
}
