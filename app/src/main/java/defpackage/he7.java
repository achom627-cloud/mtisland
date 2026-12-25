package defpackage;

import android.os.Handler;
import android.util.Log;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he7 {
    public final gr1 a;
    public final gr1 b;
    public final zq1 c;
    public final zq1 d;
    public final Executor e;
    public final zq1 f;
    public final g77 g;
    public final g77 h;

    public he7(gr1 gr1Var, gr1 gr1Var2, Executor executor, zq1 zq1Var, Executor executor2, zq1 zq1Var2, Executor executor3, zq1 zq1Var3, x83 x83Var, yd7 yd7Var) {
        gr1Var.getClass();
        gr1Var2.getClass();
        this.a = gr1Var;
        this.b = gr1Var2;
        this.c = zq1Var;
        this.d = zq1Var2;
        this.e = executor3;
        this.f = zq1Var3;
        this.g = new g77(new v07(6, x83Var));
        this.h = new g77(new gc7(2, yd7Var));
    }

    public final Handler a() {
        return (Handler) this.g.getValue();
    }

    public final Object b(long j, z83 z83Var) {
        try {
            return t7a.f(this.c, new nt0(this, z83Var, j, (rp1) null));
        } catch (InterruptedException e) {
            Log.i("CXCP", "runBlockingCheckedOrNull cancelled by thread interruption", e);
            return null;
        }
    }
}
