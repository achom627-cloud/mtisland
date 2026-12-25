package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qi0 implements oi0 {
    public final xp7 U;
    public final mi0 V;
    public final gh0 W;
    public final cq7 X;
    public final bk0 Y;
    public final String Z;
    public ah0 a0;
    public final int b0;
    public final ju c0;

    public qi0(v2 v2Var, xp7 xp7Var, mi0 mi0Var, gh0 gh0Var, cq7 cq7Var, bk0 bk0Var) {
        v2Var.getClass();
        xp7Var.getClass();
        mi0Var.getClass();
        gh0Var.getClass();
        cq7Var.getClass();
        bk0Var.getClass();
        this.U = xp7Var;
        this.V = mi0Var;
        this.W = gh0Var;
        this.X = cq7Var;
        this.Y = bk0Var;
        String str = v2Var.b;
        this.Z = str;
        ch0 ch0Var = dh0.a;
        ch0Var.getClass();
        this.a0 = ch0Var;
        lu luVar = ri0.a;
        luVar.getClass();
        this.b0 = lu.b.incrementAndGet(luVar);
        this.c0 = f4a.a(false);
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Created " + this + " for " + ((Object) ii0.b(str)));
        }
    }

    @Override // defpackage.oi0
    public final le4 a() {
        return l9a.c(new tq1(0, t7a.e(this.X.a, null, null, new pi0(this, null, 1), 3)));
    }

    @Override // defpackage.oi0
    public final g95 c() {
        return this.Y.b;
    }

    @Override // defpackage.oi0
    public final void d(boolean z) {
        xp7 xp7Var = this.U;
        synchronized (xp7Var.k) {
            xp7Var.n = z;
            yo7 yo7VarH = xp7Var.h();
            if (yo7VarH != null) {
                t7a.e(yo7VarH.b.e, null, null, new o5((rp1) null, yo7VarH, z), 3);
            }
        }
    }

    @Override // defpackage.so7
    public final void e(to7 to7Var) {
        xp7 xp7Var = this.U;
        xp7Var.getClass();
        synchronized (xp7Var.k) {
            if (xp7Var.l.contains(to7Var)) {
                xp7Var.k(xp7Var.l);
            }
        }
    }

    @Override // defpackage.oi0
    public final boolean f() {
        return this.c0.b();
    }

    @Override // defpackage.oi0
    public final void g(Collection collection) {
        collection.getClass();
        this.U.d(df1.m0(collection));
    }

    @Override // defpackage.oi0
    public final void i(ArrayList arrayList) {
        this.U.g(df1.m0(arrayList));
    }

    @Override // defpackage.oi0
    public final void j() {
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", this + " received removed signal. Cleaning up.");
        }
        if (this.c0.a()) {
            t7a.e(this.X.a, null, null, new pi0(this, null, 0), 3);
        }
    }

    @Override // defpackage.oi0
    public final void l(boolean z) {
        xp7 xp7Var = this.U;
        synchronized (xp7Var.k) {
            xp7Var.p = z;
        }
    }

    @Override // defpackage.oi0
    public final mi0 m() {
        return this.V;
    }

    @Override // defpackage.so7
    public final void n(to7 to7Var) {
        this.U.a(to7Var);
    }

    @Override // defpackage.oi0
    public final gh0 o() {
        return this.W;
    }

    @Override // defpackage.so7
    public final void p(to7 to7Var) {
        xp7 xp7Var = this.U;
        xp7Var.getClass();
        synchronized (xp7Var.k) {
            if (xp7Var.m.remove(to7Var)) {
                xp7Var.l();
            }
        }
    }

    @Override // defpackage.oi0
    public final ah0 q() {
        return this.a0;
    }

    @Override // defpackage.so7
    public final void r(to7 to7Var) {
        xp7 xp7Var = this.U;
        xp7Var.getClass();
        synchronized (xp7Var.k) {
            if (xp7Var.l.contains(to7Var)) {
                xp7Var.l();
            }
        }
    }

    @Override // defpackage.oi0
    public final void s(ah0 ah0Var) {
        ah0 ah0Var2;
        if (ah0Var == null) {
            ah0Var2 = dh0.a;
            ah0Var2.getClass();
        } else {
            ah0Var2 = ah0Var;
        }
        this.a0 = ah0Var2;
        if (ah0Var != null) {
            ah0Var.o();
        }
        synchronized (this.U.k) {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInternalAdapter<");
        sb.append((Object) ii0.b(this.Z));
        sb.append('(');
        return hi0.j(this.b0, ")>", sb);
    }
}
