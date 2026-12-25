package defpackage;

import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o66 {
    public final HashSet a = new HashSet();

    public final void a() {
        if (qaa.b == null) {
            qaa.b = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != qaa.b) {
            ev2.r("Must be called on the Main thread.");
            return;
        }
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            throw uq1.h(it);
        }
    }
}
