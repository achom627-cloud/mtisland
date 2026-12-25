package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eh8 extends ui8 {
    public final vh8 a;
    public final AtomicInteger b = new AtomicInteger(-2147483647);
    public volatile pe8 c;

    public eh8(fh8 fh8Var, vh8 vh8Var, String str) {
        this.a = vh8Var;
    }

    @Override // defpackage.ui8, defpackage.fl8
    public final void b(pe8 pe8Var) {
        c89.n(pe8Var, "status");
        synchronized (this) {
            try {
                AtomicInteger atomicInteger = this.b;
                if (atomicInteger.get() < 0) {
                    this.c = pe8Var;
                    atomicInteger.addAndGet(Integer.MAX_VALUE);
                    if (atomicInteger.get() != 0) {
                        return;
                    }
                    super.b(pe8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ui8, defpackage.rh8
    public final nh8 e(ng5 ng5Var, od8 od8Var, ia8 ia8Var, wa8[] wa8VarArr) {
        return this.b.get() >= 0 ? new oi8(this.c, oh8.U, wa8VarArr) : this.a.e(ng5Var, od8Var, ia8Var, wa8VarArr);
    }

    @Override // defpackage.ui8
    public final vh8 f() {
        return this.a;
    }
}
