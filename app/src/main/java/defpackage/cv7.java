package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cv7 {
    public final String a;
    public final gg3 b;
    public final gr1 c;
    public final int d;
    public final Object e;
    public boolean f;
    public xu7 g;
    public final dq6 h;
    public final t13 i;
    public zj0 j;
    public dz6 k;
    public fz4 l;

    public cv7(String str, gg3 gg3Var, gr1 gr1Var) {
        str.getClass();
        gr1Var.getClass();
        this.a = str;
        this.b = gg3Var;
        this.c = gr1Var;
        lu luVar = bv7.a;
        luVar.getClass();
        this.d = lu.b.incrementAndGet(luVar);
        this.e = new Object();
        dq6 dq6VarB = es9.b(3, 4, null);
        this.h = dq6VarB;
        this.i = pz9.i(dq6VarB);
        lk0 lk0Var = lk0.a;
        this.j = lk0Var;
        if (dq6VarB.r(lk0Var)) {
            return;
        }
        ev2.r("Check failed.");
        throw null;
    }

    public final void a(ph0 ph0Var) {
        zj0 zj0Var;
        synchronized (this.e) {
            try {
                if (this.f) {
                    return;
                }
                this.f = true;
                Log.i("CXCP", "Disconnecting " + this);
                xu7 xu7Var = this.g;
                if (xu7Var != null) {
                    synchronized (xu7Var.V) {
                        xu7Var.W = true;
                    }
                }
                dz6 dz6Var = this.k;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                fz4 fz4Var = this.l;
                if (fz4Var != null) {
                    fz4Var.b();
                }
                synchronized (this.e) {
                    zj0Var = this.j;
                }
                if (!(zj0Var instanceof ck0)) {
                    if (!(zj0Var instanceof dk0)) {
                        b(new dk0(null));
                    }
                    b(new ck0(this.a, de1.V, null, null, null, null, null, null, ph0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(zj0 zj0Var) {
        this.j = zj0Var;
        if (this.h.r(zj0Var)) {
            return;
        }
        e83.m("Failed to emit ", zj0Var, " in ", this);
    }

    public final String toString() {
        return "VirtualCamera-" + this.d;
    }
}
