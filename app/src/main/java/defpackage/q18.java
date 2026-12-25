package defpackage;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q18 extends n28 {
    public final /* synthetic */ int V = 1;
    public final /* synthetic */ Object W;

    public q18(r18 r18Var) {
        Objects.requireNonNull(r18Var);
        this.W = r18Var;
    }

    @Override // defpackage.n28
    public final void b() {
        switch (this.V) {
            case 0:
                r18 r18Var = (r18) ((yn6) this.W).b;
                r18Var.b.a("unlinkToDeath", new Object[0]);
                ((j28) r18Var.n).d.unlinkToDeath(r18Var.k, 0);
                r18Var.n = null;
                r18Var.g = false;
                return;
            default:
                r18 r18Var2 = (r18) this.W;
                synchronized (r18Var2.f) {
                    try {
                        if (r18Var2.l.get() > 0 && r18Var2.l.decrementAndGet() > 0) {
                            r18Var2.b.a("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        if (r18Var2.n != null) {
                            r18Var2.b.a("Unbind from service.", new Object[0]);
                            r18Var2.a.unbindService(r18Var2.m);
                            r18Var2.g = false;
                            r18Var2.n = null;
                            r18Var2.m = null;
                        }
                        HashSet hashSet = r18Var2.e;
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            ((p87) it.next()).a(new RemoteException(String.valueOf(r18Var2.c).concat(" : Binder has died.")));
                        }
                        hashSet.clear();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    public q18(yn6 yn6Var) {
        this.W = yn6Var;
    }
}
