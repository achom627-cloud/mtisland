package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.PowerManager;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yc6 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ yc6(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        eq3 eq3VarAsInterface = null;
        Object obj = this.W;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                ed6 ed6Var = (ed6) obj2;
                Context applicationContext = ((Context) obj).getApplicationContext();
                applicationContext.getClass();
                s80 s80Var = ed6Var.a;
                Object systemService = applicationContext.getSystemService("power");
                systemService.getClass();
                boolean zIsInteractive = ((PowerManager) systemService).isInteractive();
                Object systemService2 = applicationContext.getSystemService("keyguard");
                systemService2.getClass();
                boolean zIsDeviceLocked = ((KeyguardManager) systemService2).isDeviceLocked();
                if (!oz3.d(ed6Var.c, Boolean.valueOf(zIsInteractive))) {
                    ed6Var.c = Boolean.valueOf(zIsInteractive);
                    s80Var.n(zIsInteractive ? bd6.a : ad6.a);
                }
                if (oz3.d(ed6Var.d, Boolean.valueOf(zIsDeviceLocked))) {
                    return;
                }
                ed6Var.d = Boolean.valueOf(zIsDeviceLocked);
                s80Var.n(zIsDeviceLocked ? zc6.a : cd6.a);
                return;
            case 1:
                bo6 bo6Var = (bo6) obj2;
                IBinder iBinder = (IBinder) obj;
                if (iBinder != null && iBinder.pingBinder()) {
                    eq3VarAsInterface = dq3.asInterface(iBinder);
                }
                bo6Var.m = eq3VarAsInterface;
                bo6Var.j = false;
                bo6Var.c(true);
                return;
            case 2:
                cr6 cr6Var = (cr6) obj2;
                IBinder iBinder2 = (IBinder) obj;
                Iterator it = cr6Var.d.iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(cr6Var.e, iBinder2);
                }
                return;
            case 3:
                ((on1) ((AtomicReference) obj).get()).accept(new ix((m57) obj2));
                return;
            case 4:
                nd7 nd7Var = (nd7) obj2;
                t57 t57Var = (t57) obj;
                t57 t57Var2 = nd7Var.h;
                if (t57Var2 != null && t57Var2 == t57Var) {
                    nd7Var.h = null;
                    nd7Var.g = null;
                }
                ca2 ca2Var = nd7Var.l;
                if (ca2Var != null) {
                    ca2Var.a();
                    nd7Var.l = null;
                    return;
                }
                return;
            case 5:
                l69.c((gr1) ((j26) obj2).U, null);
                l69.c((gr1) ((j26) obj).U, null);
                return;
            case 6:
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                try {
                    ((b0) obj2).run();
                    return;
                } finally {
                    countDownLatch.countDown();
                }
            case 7:
                ho hoVar = (ho) obj;
                try {
                    ((Runnable) obj2).run();
                    return;
                } finally {
                    hoVar.a();
                }
            case 8:
                Runnable runnable = (Runnable) obj;
                ThreadLocal threadLocal = ((cq7) obj2).c;
                threadLocal.set(Boolean.TRUE);
                try {
                    runnable.run();
                    return;
                } finally {
                    threadLocal.remove();
                }
            default:
                f08 f08Var = (f08) obj2;
                ic4 ic4Var = (ic4) obj;
                if (f08Var.W) {
                    return;
                }
                f08Var.X = ic4Var;
                ic4Var.a(f08Var);
                return;
        }
    }
}
