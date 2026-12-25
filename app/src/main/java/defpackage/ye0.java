package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ye0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ cf0 V;

    public /* synthetic */ ye0(cf0 cf0Var, int i) {
        this.U = i;
        this.V = cf0Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        boolean z;
        int i = this.U;
        cf0 cf0Var = this.V;
        switch (i) {
            case 0:
                synchronized (cf0Var.q) {
                    cf0Var.s = ih0.b;
                    Log.d("CXCP", cf0Var + " is closed");
                }
                re0 re0Var = cf0Var.o;
                Log.d("CXCP", cf0Var + " finalized");
                synchronized (re0Var.f) {
                    re0Var.g.remove(cf0Var);
                }
                ei1 ei1Var = cf0Var.x;
                mm7 mm7Var = mm7.a;
                ei1Var.e0(mm7Var);
                l69.c(cf0Var.a, null);
                return mm7Var;
            default:
                ((mm7) obj).getClass();
                synchronized (cf0Var.q) {
                    z = cf0Var.r;
                }
                return Boolean.valueOf(z);
        }
    }
}
