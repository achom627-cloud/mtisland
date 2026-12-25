package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cu7 {
    public final du7 a = new du7();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        du7 du7Var = this.a;
        if (du7Var != null) {
            if (du7Var.d) {
                du7.a(autoCloseable);
                return;
            }
            synchronized (du7Var.a) {
                autoCloseable2 = (AutoCloseable) du7Var.b.put(str, autoCloseable);
            }
            du7.a(autoCloseable2);
        }
    }

    public final void b() {
        du7 du7Var = this.a;
        if (du7Var != null && !du7Var.d) {
            du7Var.d = true;
            synchronized (du7Var.a) {
                try {
                    Iterator it = du7Var.b.values().iterator();
                    while (it.hasNext()) {
                        du7.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = du7Var.c.iterator();
                    while (it2.hasNext()) {
                        du7.a((AutoCloseable) it2.next());
                    }
                    du7Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        du7 du7Var = this.a;
        if (du7Var == null) {
            return null;
        }
        synchronized (du7Var.a) {
            autoCloseable = (AutoCloseable) du7Var.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
