package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bo6 {
    public final Context a;
    public final ir6 b;
    public final b52 c;
    public final g32 d;
    public final r07 e;
    public final Handler f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public eq3 m;
    public x83 n;
    public dz6 o;
    public final xn6 p;
    public final xn6 q;
    public final g77 r;
    public final yn6 s;

    public bo6(Context context, ir6 ir6Var, b52 b52Var, g32 g32Var, r07 r07Var) {
        ir6Var.getClass();
        b52Var.getClass();
        g32Var.getClass();
        r07Var.getClass();
        this.a = context;
        this.b = ir6Var;
        this.c = b52Var;
        this.d = g32Var;
        this.e = r07Var;
        this.f = new Handler(Looper.getMainLooper());
        this.n = new gg1(2);
        this.p = new xn6(this, 0);
        this.q = new xn6(this, 1);
        this.r = new g77(new fa5(19, this));
        this.s = new yn6(0, this);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070  */
    public final void a(boolean z) {
        Object g66Var;
        Handler handler = this.f;
        xn6 xn6Var = this.p;
        handler.removeCallbacks(xn6Var);
        xn6 xn6Var2 = this.q;
        handler.removeCallbacks(xn6Var2);
        Log.d("ShadeBlockController", "touch " + (z ? "down" : "up") + ": active=" + this.g + " bound=" + this.l + " connected=" + (this.m != null));
        if (!this.g) {
            this.i = false;
            return;
        }
        if (!z) {
            handler.postDelayed(xn6Var2, 300L);
            return;
        }
        this.i = true;
        c(false);
        eq3 eq3Var = this.m;
        if (eq3Var != null) {
            try {
                eq3Var.collapse();
                g66Var = mm7.a;
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            if (j66.a(g66Var) != null) {
                this.n.c();
            }
        } else {
            this.n.c();
        }
        handler.postDelayed(xn6Var, 10000L);
    }

    public final void b(boolean z) {
        if (z == this.g) {
            return;
        }
        Log.i("ShadeBlockController", "active=" + z);
        this.g = z;
        g77 g77Var = this.r;
        Object g66Var = mm7.a;
        if (!z) {
            this.i = false;
            c(false);
            if (this.l) {
                this.l = false;
                this.m = null;
                try {
                    zq6.h((yq6) g77Var.getValue());
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                Throwable thA = j66.a(g66Var);
                if (thA != null) {
                    Log.w("ShadeBlockController", "unbind failed", thA);
                    return;
                }
                return;
            }
            return;
        }
        if (this.l) {
            return;
        }
        try {
            int iC = zq6.c();
            Log.i("ShadeBlockController", "bind, shizuku version=" + iC);
            if (iC >= 10) {
                yq6 yq6Var = (yq6) g77Var.getValue();
                Map map = dr6.a;
                yq6Var.getClass();
                String className = yq6Var.a.getClassName();
                Map map2 = dr6.a;
                cr6 cr6Var = (cr6) map2.get(className);
                if (cr6Var == null) {
                    cr6Var = new cr6(yq6Var);
                    map2.put(className, cr6Var);
                }
                yn6 yn6Var = this.s;
                if (yn6Var != null) {
                    cr6Var.d.add(yn6Var);
                }
                try {
                    ((fq3) zq6.f()).a(cr6Var, yq6.a(yq6Var));
                    this.l = true;
                } catch (RemoteException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (Throwable th2) {
            g66Var = new g66(th2);
        }
        Throwable thA2 = j66.a(g66Var);
        if (thA2 != null) {
            Log.w("ShadeBlockController", "bind failed", thA2);
        }
    }

    public final void c(boolean z) {
        Object g66Var;
        boolean z2 = this.g && (this.i || this.h);
        if (z2 != this.j || z) {
            this.j = z2;
            eq3 eq3Var = this.m;
            Log.d("ShadeBlockController", "blocked=" + z2 + " via " + (eq3Var != null ? "service" : "cmd"));
            r07 r07Var = this.e;
            if (eq3Var != null) {
                try {
                    eq3Var.setExpandDisabled(z2);
                    g66Var = mm7.a;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (!(g66Var instanceof g66)) {
                    if (this.k) {
                        this.k = false;
                        tz6 tz6Var = r07Var.j;
                        Boolean bool = Boolean.FALSE;
                        tz6Var.getClass();
                        tz6Var.l(null, bool);
                        return;
                    }
                    return;
                }
            }
            if (z2 || this.k) {
                this.k = z2;
                tz6 tz6Var2 = r07Var.j;
                Boolean boolValueOf = Boolean.valueOf(z2);
                tz6Var2.getClass();
                tz6Var2.l(null, boolValueOf);
            }
        }
    }
}
