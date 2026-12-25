package defpackage;

import android.os.Looper;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pe4 {
    public static final Object k = new Object();
    public final Object a;
    public final ca6 b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final rc j;

    public pe4() {
        this.a = new Object();
        this.b = new ca6();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new rc(10, this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        hs.d().b.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        ev2.r(kq5.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(oe4 oe4Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (oe4Var != null) {
                if (oe4Var.b) {
                    int i = oe4Var.c;
                    int i2 = this.g;
                    if (i < i2) {
                        oe4Var.c = i2;
                        oe4Var.a.a(this.e);
                    }
                }
                oe4Var = null;
            } else {
                ca6 ca6Var = this.b;
                ca6Var.getClass();
                aa6 aa6Var = new aa6(ca6Var);
                ca6Var.W.put(aa6Var, Boolean.FALSE);
                while (aa6Var.hasNext()) {
                    oe4 oe4Var2 = (oe4) ((Map.Entry) aa6Var.next()).getValue();
                    if (oe4Var2.b) {
                        int i3 = oe4Var2.c;
                        int i4 = this.g;
                        if (i3 < i4) {
                            oe4Var2.c = i4;
                            oe4Var2.a.a(this.e);
                        }
                    }
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final Object c() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void d(k95 k95Var) {
        oe4 oe4Var;
        a("observeForever");
        oe4 oe4Var2 = new oe4(this, k95Var);
        ca6 ca6Var = this.b;
        z96 z96Var = ca6Var.U;
        while (z96Var != null && !z96Var.U.equals(k95Var)) {
            z96Var = z96Var.W;
        }
        if (z96Var != null) {
            oe4Var = z96Var.V;
        } else {
            z96 z96Var2 = new z96(k95Var, oe4Var2);
            ca6Var.X++;
            z96 z96Var3 = ca6Var.V;
            if (z96Var3 == null) {
                ca6Var.U = z96Var2;
                ca6Var.V = z96Var2;
            } else {
                z96Var3.W = z96Var2;
                z96Var2.X = z96Var3;
                ca6Var.V = z96Var2;
            }
            oe4Var = null;
        }
        if (oe4Var != null) {
            return;
        }
        oe4Var2.a(true);
    }

    public final void e(k95 k95Var) {
        a("removeObserver");
        ca6 ca6Var = this.b;
        WeakHashMap weakHashMap = ca6Var.W;
        z96 z96Var = ca6Var.U;
        while (z96Var != null && !z96Var.U.equals(k95Var)) {
            z96Var = z96Var.W;
        }
        oe4 oe4Var = null;
        if (z96Var != null) {
            ca6Var.X--;
            if (!weakHashMap.isEmpty()) {
                Iterator it = weakHashMap.keySet().iterator();
                while (it.hasNext()) {
                    ((ba6) it.next()).a(z96Var);
                }
            }
            z96 z96Var2 = z96Var.X;
            z96 z96Var3 = z96Var.W;
            if (z96Var2 != null) {
                z96Var2.W = z96Var3;
            } else {
                ca6Var.U = z96Var3;
            }
            z96 z96Var4 = z96Var.W;
            if (z96Var4 != null) {
                z96Var4.X = z96Var2;
            } else {
                ca6Var.V = z96Var2;
            }
            z96Var.W = null;
            z96Var.X = null;
            oe4Var = z96Var.V;
        }
        if (oe4Var == null) {
            return;
        }
        oe4Var.a(false);
    }

    public abstract void f(Object obj);

    public pe4(Object obj) {
        this.a = new Object();
        this.b = new ca6();
        this.c = 0;
        this.f = k;
        this.j = new rc(10, this);
        this.e = obj;
        this.g = 0;
    }
}
