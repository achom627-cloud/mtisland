package defpackage;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ag8 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ eg8 V;

    public /* synthetic */ ag8(eg8 eg8Var, int i) {
        this.U = i;
        this.V = eg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        eg8 eg8Var = this.V;
        switch (i) {
            case 0:
                we8 we8Var = eg8Var.g;
                we8Var.c();
                c89.j(eg8Var.m != null);
                c89.j(eg8Var.m.isDone());
                fn8 fn8Var = eg8Var.l;
                fn8Var.getClass();
                o29 o29Var = eg8Var.m;
                o29Var.a(new ca3(24, o29Var, new zw7(8, eg8Var, fn8Var)), we8Var);
                eg8Var.m = null;
                if (eg8Var.k) {
                    eg8Var.k = false;
                    eg8Var.e();
                }
                break;
            case 1:
                so soVar = eg8Var.i;
                if (soVar != null) {
                    eg8Var.d.unregisterReceiver(soVar);
                    eg8Var.i = null;
                }
                break;
            case 2:
                c89.k("Already registered!", eg8Var.i == null);
                eg8Var.i = new so(4, eg8Var);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addDataScheme("package");
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                Context context = eg8Var.d;
                context.registerReceiver(eg8Var.i, intentFilter);
                context.registerReceiver(eg8Var.i, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                break;
            default:
                eg8Var.e();
                break;
        }
    }
}
