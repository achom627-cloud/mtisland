package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class l06 implements Runnable {
    public final fe0 U;
    public volatile AtomicInteger V = new AtomicInteger(0);
    public final /* synthetic */ o06 W;

    public l06(o06 o06Var, fe0 fe0Var) {
        this.W = o06Var;
        this.U = fe0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gh5 gh5Var;
        String strConcat = "OkHttp ".concat(this.W.V.a.f());
        o06 o06Var = this.W;
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(strConcat);
        try {
            o06Var.Z.h();
            boolean z = false;
            try {
                try {
                    try {
                        this.U.a(o06Var, o06Var.g());
                        gh5Var = o06Var.U.a;
                    } catch (IOException e) {
                        e = e;
                        z = true;
                        if (z) {
                            kb kbVar = xl5.a;
                            kb kbVar2 = xl5.a;
                            String strConcat2 = "Callback failure for ".concat(o06.a(o06Var));
                            kbVar2.getClass();
                            Log.i("OkHttp", strConcat2, e);
                        } else {
                            this.U.m(o06Var, e);
                        }
                        gh5Var = o06Var.U.a;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        o06Var.d();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.initCause(th);
                            this.U.m(o06Var, iOException);
                        }
                        if (!(th instanceof InterruptedException)) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                        gh5Var = o06Var.U.a;
                    }
                } catch (Throwable th2) {
                    gh5 gh5Var2 = o06Var.U.a;
                    gh5Var2.getClass();
                    gh5.G(gh5Var2, null, this, 3);
                    throw th2;
                }
            } catch (IOException e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
            gh5Var.getClass();
            gh5.G(gh5Var, null, this, 3);
            threadCurrentThread.setName(name);
        } catch (Throwable th4) {
            threadCurrentThread.setName(name);
            throw th4;
        }
    }
}
