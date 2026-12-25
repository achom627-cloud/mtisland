package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ci8 extends ra8 {
    public final mk8 a;
    public final ra8 b;
    public volatile boolean c;
    public volatile pe8 d;
    public List e = new ArrayList();

    public ci8(mk8 mk8Var, ra8 ra8Var) {
        this.a = mk8Var;
        this.b = ra8Var;
    }

    @Override // defpackage.ra8
    public final void a(od8 od8Var) {
        if (!this.c) {
            e(new ca3(this, od8Var, false, 10));
        } else {
            if (this.d != null) {
                return;
            }
            try {
                this.b.a(od8Var);
            } catch (Throwable th) {
                this.d = pe8.f.d(th).e("Failed to read headers");
                this.a.c("Failed to read headers", th);
            }
        }
    }

    @Override // defpackage.ra8
    public final void b(Object obj) {
        if (!this.c) {
            e(new ju8(this, obj, false, 10));
        } else {
            if (this.d != null) {
                return;
            }
            try {
                this.b.b(obj);
            } catch (Throwable th) {
                this.d = pe8.f.d(th).e("Failed to read message.");
                this.a.c("Failed to read message.", th);
            }
        }
    }

    @Override // defpackage.ra8
    public final void c(pe8 pe8Var, od8 od8Var) {
        e(new x46(3, this, pe8Var, od8Var, false));
    }

    @Override // defpackage.ra8
    public final void d() {
        if (!this.c) {
            e(new rc(21, this));
            return;
        }
        if (this.d != null) {
            return;
        }
        try {
            this.b.d();
        } catch (Throwable th) {
            this.d = pe8.f.d(th).e("Failed to call onReady.");
            this.a.c("Failed to call onReady.", th);
        }
    }

    public final void e(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.c) {
                    runnable.run();
                } else {
                    this.e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
