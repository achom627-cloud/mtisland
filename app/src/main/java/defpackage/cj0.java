package defpackage;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cj0 {
    public final gv1 a;
    public final int b;
    public final Object c;
    public boolean d;

    public cj0(gv1 gv1Var) {
        this.a = gv1Var;
        lu luVar = ej0.a;
        luVar.getClass();
        this.b = lu.b.incrementAndGet(luVar);
        this.c = new Object();
    }

    public final wk0 a() {
        wk0 wk0Var;
        synchronized (this.c) {
            if (this.d) {
                throw new IllegalStateException("Check failed.");
            }
            wk0Var = (wk0) this.a.z.get();
        }
        return wk0Var;
    }

    public final oh0 b() {
        oh0 oh0Var;
        synchronized (this.c) {
            if (this.d) {
                throw new IllegalStateException("Check failed.");
            }
            oh0Var = (oh0) this.a.x.get();
        }
        return oh0Var;
    }

    public final ci0 c(uh0 uh0Var, ai0 ai0Var) {
        try {
            Trace.beginSection("CXCP#CameraGraph-" + ((Object) ii0.b(uh0Var.a)));
            return (ci0) new fv1(this.a.c, new fw3(uh0Var, ai0Var)).s.get();
        } finally {
            Trace.endSection();
        }
    }

    public final String toString() {
        return "CameraPipe-" + this.b;
    }
}
