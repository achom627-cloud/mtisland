package defpackage;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v46 extends Thread {
    public final int U;

    public v46(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.U = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.U);
        super.run();
    }
}
