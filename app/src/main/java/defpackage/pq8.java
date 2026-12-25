package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pq8 implements ServiceConnection {
    public final q30 a;
    public final mp8 b;
    public final mp8 c;
    public final /* synthetic */ h30 d;

    public pq8(h30 h30Var, q30 q30Var) {
        this.d = h30Var;
        j79 j79Var = h30Var.C;
        this.b = new mp8(j79Var);
        this.c = new mp8(j79Var);
        this.a = q30Var;
    }

    public final Long a(boolean z) {
        h30 h30Var = this.d;
        try {
            if (z) {
                synchronized (h30Var.a) {
                    try {
                        mp8 mp8Var = this.b;
                        if (!mp8Var.b) {
                            return null;
                        }
                        long jF = mp8Var.a.f();
                        if (!mp8Var.b) {
                            throw new IllegalStateException("This stopwatch is already stopped.");
                        }
                        mp8Var.b = false;
                        long j = (jF - mp8Var.d) + mp8Var.c;
                        mp8Var.c = j;
                        return Long.valueOf(j / 1000000);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            synchronized (h30Var.a) {
                try {
                    mp8 mp8Var2 = this.c;
                    if (!mp8Var2.b) {
                        return null;
                    }
                    long jF2 = mp8Var2.a.f();
                    if (!mp8Var2.b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    mp8Var2.b = false;
                    long j2 = (jF2 - mp8Var2.d) + mp8Var2.c;
                    mp8Var2.c = j2;
                    return Long.valueOf(j2 / 1000000);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            uq8.i("BillingClient", "Exception getting connection establishment duration.", th3);
            return null;
        }
        uq8.i("BillingClient", "Exception getting connection establishment duration.", th3);
        return null;
    }

    public final void b(z30 z30Var, int i, String str, boolean z, int i2) {
        try {
            lc9 lc9VarP = yc9.p();
            int i3 = z30Var.a;
            lc9VarP.b();
            yc9.o((yc9) lc9VarP.V, i3);
            String str2 = z30Var.c;
            lc9VarP.b();
            yc9.r((yc9) lc9VarP.V, str2);
            lc9VarP.b();
            yc9.u((yc9) lc9VarP.V, i);
            lc9VarP.b();
            yc9.s((yc9) lc9VarP.V, i2);
            if (str != null) {
                lc9VarP.b();
                yc9.q((yc9) lc9VarP.V, str);
            }
            Long lA = a(z);
            h30 h30Var = this.d;
            if (!z) {
                ai9 ai9VarO = hi9.o();
                ai9VarO.b();
                hi9.p((hi9) ai9VarO.V, (yc9) lc9VarP.a());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    ai9VarO.b();
                    hi9.q((hi9) ai9VarO.V, jLongValue);
                }
                h30Var.h.t((hi9) ai9VarO.a());
                return;
            }
            yi9 yi9VarO = fj9.o();
            yi9VarO.c(false);
            yi9VarO.d();
            yi9VarO.b();
            fj9.s((fj9) yi9VarO.V, i2);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                yi9VarO.b();
                fj9.r((fj9) yi9VarO.V, jLongValue2);
            }
            mb9 mb9VarR = tb9.r();
            mb9VarR.c(lc9VarP);
            mb9VarR.b();
            tb9.q((tb9) mb9VarR.V, 6);
            mb9VarR.d(yi9VarO);
            h30Var.z((tb9) mb9VarR.a());
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void c(int i, boolean z) {
        try {
            Long lA = a(z);
            h30 h30Var = this.d;
            if (!z) {
                ai9 ai9VarO = hi9.o();
                lc9 lc9VarP = yc9.p();
                lc9VarP.b();
                yc9.o((yc9) lc9VarP.V, 0);
                lc9VarP.b();
                yc9.s((yc9) lc9VarP.V, i);
                ai9VarO.b();
                hi9.p((hi9) ai9VarO.V, (yc9) lc9VarP.a());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    ai9VarO.b();
                    hi9.q((hi9) ai9VarO.V, jLongValue);
                }
                h30Var.h.t((hi9) ai9VarO.a());
                return;
            }
            ac9 ac9VarP = hc9.p();
            ac9VarP.b();
            hc9.o((hc9) ac9VarP.V, 6);
            yi9 yi9VarO = fj9.o();
            yi9VarO.c(false);
            yi9VarO.d();
            yi9VarO.b();
            fj9.s((fj9) yi9VarO.V, i);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                yi9VarO.b();
                fj9.r((fj9) yi9VarO.V, jLongValue2);
            }
            ac9VarP.b();
            hc9.t((hc9) ac9VarP.V, (fj9) yi9VarO.a());
            h30Var.A((hc9) ac9VarP.a());
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void d(z30 z30Var) {
        h30 h30Var = this.d;
        synchronized (h30Var.a) {
            try {
                if (h30Var.b == 3) {
                    return;
                }
                try {
                    this.a.d(z30Var);
                } catch (Throwable th) {
                    uq8.i("BillingClient", "Exception while calling onBillingSetupFinished.", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(Exception exc, boolean z, int i) {
        int i2;
        uq8.i("BillingClient", "Exception while invoking initialize AIDL method", exc);
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 132;
        } else if (exc instanceof RemoteException) {
            i2 = 134;
        } else {
            i2 = exc instanceof SecurityException ? 133 : 131;
        }
        int i3 = i2;
        String strA = gu8.a(exc);
        this.d.C(0);
        b(z2 ? pu8.j : pu8.h, i3, strA, z, i);
        d(z2 ? pu8.j : pu8.h);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    public final void f(Exception exc, boolean z) {
        int i;
        int i2;
        String strA;
        z30 z30Var;
        z30 z30Var2;
        uq8.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", exc);
        boolean z2 = exc instanceof DeadObjectException;
        if (z2) {
            i2 = 91;
        } else {
            if (!(exc instanceof RemoteException)) {
                if (exc instanceof SecurityException) {
                    i2 = 92;
                } else {
                    i = 42;
                }
                if (uq1.a(i, 42)) {
                    strA = gu8.a(exc);
                } else {
                    strA = null;
                }
                String str = strA;
                this.d.C(0);
                if (z2) {
                    z30Var = pu8.j;
                } else {
                    z30Var = pu8.h;
                }
                b(z30Var, i, str, z, 0);
                if (z2) {
                    z30Var2 = pu8.j;
                } else {
                    z30Var2 = pu8.h;
                }
                d(z30Var2);
            }
            i2 = 90;
        }
        i = i2;
        if (uq1.a(i, 42)) {
            strA = gu8.a(exc);
        } else {
            strA = null;
        }
        String str2 = strA;
        this.d.C(0);
        if (z2) {
            z30Var = pu8.j;
        } else {
            z30Var = pu8.h;
        }
        b(z30Var, i, str2, z, 0);
        if (z2) {
            z30Var2 = pu8.j;
        } else {
            z30Var2 = pu8.h;
        }
        d(z30Var2);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z;
        uq8.h("BillingClient", "Billing service died.");
        try {
            h30 h30Var = this.d;
            synchronized (h30Var.a) {
                z = true;
                if (h30Var.b != 1) {
                    z = false;
                }
            }
            i58 i58Var = h30Var.h;
            if (z) {
                mb9 mb9VarR = tb9.r();
                mb9VarR.b();
                tb9.q((tb9) mb9VarR.V, 6);
                lc9 lc9VarP = yc9.p();
                lc9VarP.b();
                yc9.u((yc9) lc9VarP.V, 110);
                mb9VarR.c(lc9VarP);
                yi9 yi9VarO = fj9.o();
                yi9VarO.c(false);
                yi9VarO.d();
                mb9VarR.d(yi9VarO);
                i58Var.f((tb9) mb9VarR.a());
            } else {
                i58Var.q(id9.o());
            }
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
        h30 h30Var2 = this.d;
        synchronized (h30Var2.a) {
            if (h30Var2.b != 3 && h30Var2.b != 0) {
                h30Var2.C(0);
                h30Var2.E();
                try {
                    this.a.getClass();
                } catch (Throwable th2) {
                    uq8.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ug8 mf8Var;
        uq8.g("BillingClient", "Billing service connected.");
        h30 h30Var = this.d;
        synchronized (h30Var.a) {
            try {
                int i = 3;
                if (h30Var.b == 3) {
                    return;
                }
                int i2 = cg8.e;
                if (iBinder == null) {
                    mf8Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    mf8Var = iInterfaceQueryLocalInterface instanceof ug8 ? (ug8) iInterfaceQueryLocalInterface : new mf8(iBinder, "com.android.vending.billing.IInAppBillingService", 3);
                }
                h30Var.i = mf8Var;
                if (h30.h(new gi3(i, this), 30000L, new lq8(0, this), h30Var.i(), h30Var.g()) == null) {
                    z30 z30VarL = h30Var.l();
                    h30Var.B(25, z30VarL);
                    d(z30VarL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        uq8.h("BillingClient", "Billing service disconnected.");
        try {
            h30 h30Var = this.d;
            synchronized (h30Var.a) {
                z = true;
                if (h30Var.b != 1) {
                    z = false;
                }
            }
            i58 i58Var = h30Var.h;
            if (z) {
                mb9 mb9VarR = tb9.r();
                mb9VarR.b();
                tb9.q((tb9) mb9VarR.V, 6);
                lc9 lc9VarP = yc9.p();
                lc9VarP.b();
                yc9.u((yc9) lc9VarP.V, 109);
                mb9VarR.c(lc9VarP);
                yi9 yi9VarO = fj9.o();
                yi9VarO.c(false);
                yi9VarO.d();
                mb9VarR.d(yi9VarO);
                i58Var.f((tb9) mb9VarR.a());
            } else {
                i58Var.u(ui9.o());
            }
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
        h30 h30Var2 = this.d;
        synchronized (h30Var2.a) {
            try {
                if (f89.d) {
                    if (h30Var2.b != 3 && h30Var2.b != 0) {
                        mp8 mp8Var = this.c;
                        mp8Var.c = 0L;
                        mp8Var.b = false;
                        mp8Var.a();
                    }
                    return;
                }
                mp8 mp8Var2 = this.c;
                mp8Var2.c = 0L;
                mp8Var2.b = false;
                mp8Var2.a();
                if (h30Var2.b == 3) {
                    return;
                }
                h30Var2.C(0);
                try {
                    this.a.getClass();
                } catch (Throwable th2) {
                    uq8.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
