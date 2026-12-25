package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class du extends Thread {
    public final /* synthetic */ int U = 0;

    public /* synthetic */ du(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.U) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ts8 ts8Var = eu.h;
                ReentrantLock reentrantLock = eu.j;
                reentrantLock.lock();
                try {
                    eu euVarM = cn2.m();
                    if (euVarM == eu.i) {
                        eu.i = null;
                        return;
                    } else {
                        reentrantLock.unlock();
                        if (euVarM != null) {
                            euVarM.k();
                        }
                    }
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
        }
    }

    public /* synthetic */ du(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
