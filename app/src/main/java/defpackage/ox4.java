package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class ox4 extends pe4 {
    @Override // defpackage.pe4
    public final void f(Object obj) {
        pe4.a("setValue");
        this.g++;
        this.e = obj;
        b(null);
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == pe4.k;
            this.f = obj;
        }
        if (z) {
            hs hsVarD = hs.d();
            rc rcVar = this.j;
            ra2 ra2Var = hsVarD.b;
            if (ra2Var.d == null) {
                synchronized (ra2Var.b) {
                    try {
                        if (ra2Var.d == null) {
                            ra2Var.d = Handler.createAsync(Looper.getMainLooper());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ra2Var.d.post(rcVar);
        }
    }
}
