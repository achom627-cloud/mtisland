package defpackage;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db2 {
    public static final boolean k;
    public static final AtomicInteger l;
    public static final AtomicInteger m;
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public ie0 d;
    public final le0 e;
    public ie0 f;
    public final le0 g;
    public final Size h;
    public final int i;
    public Class j;

    static {
        new Size(0, 0);
        k = cba.f("DeferrableSurface", 3);
        l = new AtomicInteger(0);
        m = new AtomicInteger(0);
    }

    public db2(int i, Size size) {
        final int i2 = 0;
        this.h = size;
        this.i = i;
        le0 le0VarC = l9a.c(new je0(this) { // from class: bb2
            public final /* synthetic */ db2 V;

            {
                this.V = this;
            }

            @Override // defpackage.je0
            public final Object w(ie0 ie0Var) {
                int i3 = i2;
                db2 db2Var = this.V;
                switch (i3) {
                    case 0:
                        synchronized (db2Var.a) {
                            db2Var.d = ie0Var;
                            break;
                        }
                        return "DeferrableSurface-termination(" + db2Var + ")";
                    default:
                        synchronized (db2Var.a) {
                            db2Var.f = ie0Var;
                            break;
                        }
                        return "DeferrableSurface-close(" + db2Var + ")";
                }
            }
        });
        this.e = le0VarC;
        final int i3 = 1;
        this.g = l9a.c(new je0(this) { // from class: bb2
            public final /* synthetic */ db2 V;

            {
                this.V = this;
            }

            @Override // defpackage.je0
            public final Object w(ie0 ie0Var) {
                int i4 = i3;
                db2 db2Var = this.V;
                switch (i4) {
                    case 0:
                        synchronized (db2Var.a) {
                            db2Var.d = ie0Var;
                            break;
                        }
                        return "DeferrableSurface-termination(" + db2Var + ")";
                    default:
                        synchronized (db2Var.a) {
                            db2Var.f = ie0Var;
                            break;
                        }
                        return "DeferrableSurface-close(" + db2Var + ")";
                }
            }
        });
        if (cba.f("DeferrableSurface", 3)) {
            e(m.incrementAndGet(), l.get(), "Surface created");
            le0VarC.V.a(new kd(15, this, Log.getStackTraceString(new Exception())), faa.c());
        }
    }

    public void a() {
        ie0 ie0Var;
        synchronized (this.a) {
            try {
                if (this.c) {
                    ie0Var = null;
                } else {
                    this.c = true;
                    this.f.a(null);
                    if (this.b == 0) {
                        ie0Var = this.d;
                        this.d = null;
                    } else {
                        ie0Var = null;
                    }
                    if (cba.f("DeferrableSurface", 3)) {
                        cba.b("DeferrableSurface", "surface closed,  useCount=" + this.b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ie0Var != null) {
            ie0Var.a(null);
        }
    }

    public final void b() {
        ie0 ie0Var;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    ie0Var = this.d;
                    this.d = null;
                } else {
                    ie0Var = null;
                }
                if (cba.f("DeferrableSurface", 3)) {
                    cba.b("DeferrableSurface", "use count-1,  useCount=" + this.b + " closed=" + this.c + " " + this);
                    if (this.b == 0) {
                        e(m.get(), l.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ie0Var != null) {
            ie0Var.a(null);
        }
    }

    public final le4 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new st3(1, new cb2("DeferrableSurface already closed.", this));
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new cb2("Cannot begin use on a closed surface.", this);
                }
                this.b = i + 1;
                if (cba.f("DeferrableSurface", 3)) {
                    if (this.b == 1) {
                        e(m.get(), l.incrementAndGet(), "New surface in use");
                    }
                    cba.b("DeferrableSurface", "use count+1, useCount=" + this.b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i, int i2, String str) {
        if (!k && cba.f("DeferrableSurface", 3)) {
            cba.b("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        cba.b("DeferrableSurface", str + "[total_surfaces=" + i + ", used_surfaces=" + i2 + "](" + this + "}");
    }

    public abstract le4 f();
}
