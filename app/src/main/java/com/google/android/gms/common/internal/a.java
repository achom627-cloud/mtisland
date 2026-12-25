package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import defpackage.au9;
import defpackage.b48;
import defpackage.b66;
import defpackage.ba9;
import defpackage.bf3;
import defpackage.bn9;
import defpackage.cf3;
import defpackage.df3;
import defpackage.dy8;
import defpackage.e86;
import defpackage.ef3;
import defpackage.ev2;
import defpackage.g48;
import defpackage.k48;
import defpackage.my2;
import defpackage.ni9;
import defpackage.nm1;
import defpackage.q28;
import defpackage.rc;
import defpackage.rp3;
import defpackage.sd3;
import defpackage.sm;
import defpackage.sm8;
import defpackage.th7;
import defpackage.v00;
import defpackage.w09;
import defpackage.w28;
import defpackage.wt8;
import defpackage.xo;
import defpackage.yv8;
import defpackage.zw7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements sm {
    public static final my2[] x = new my2[0];
    public volatile String a;
    public e86 b;
    public final Context c;
    public final au9 d;
    public final sm8 e;
    public final Object f;
    public final Object g;
    public k48 h;
    public v00 i;
    public IInterface j;
    public final ArrayList k;
    public yv8 l;
    public int m;
    public final th7 n;
    public final zw7 o;
    public final int p;
    public final String q;
    public volatile String r;
    public nm1 s;
    public boolean t;
    public volatile ba9 u;
    public final AtomicInteger v;
    public final Set w;

    public a(Context context, Looper looper, int i, xo xoVar, df3 df3Var, ef3 ef3Var) {
        synchronized (au9.g) {
            try {
                if (au9.h == null) {
                    au9.h = new au9(context.getApplicationContext(), context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        au9 au9Var = au9.h;
        Object obj = bf3.c;
        ni9.e(df3Var);
        ni9.e(ef3Var);
        th7 th7Var = new th7(7, df3Var);
        zw7 zw7Var = new zw7(3, ef3Var);
        String str = (String) xoVar.d;
        this.a = null;
        this.f = new Object();
        this.g = new Object();
        this.k = new ArrayList();
        this.m = 1;
        this.s = null;
        this.t = false;
        this.u = null;
        this.v = new AtomicInteger(0);
        ni9.f(context, "Context must not be null");
        this.c = context;
        ni9.f(looper, "Looper must not be null");
        ni9.f(au9Var, "Supervisor must not be null");
        this.d = au9Var;
        this.e = new sm8(this, looper);
        this.p = i;
        this.n = th7Var;
        this.o = zw7Var;
        this.q = str;
        Set set = (Set) xoVar.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                ev2.r("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.w = set;
    }

    @Override // defpackage.sm
    public final Set a() {
        return j() ? this.w : Collections.EMPTY_SET;
    }

    @Override // defpackage.sm
    public final void b(String str) {
        this.a = str;
        m();
    }

    @Override // defpackage.sm
    public final boolean d() {
        boolean z;
        synchronized (this.f) {
            int i = this.m;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    @Override // defpackage.sm
    public final my2[] e() {
        ba9 ba9Var = this.u;
        if (ba9Var == null) {
            return null;
        }
        return ba9Var.V;
    }

    @Override // defpackage.sm
    public final void f() {
        if (!isConnected() || this.b == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    @Override // defpackage.sm
    public final void g(v00 v00Var) {
        this.i = v00Var;
        u(2, null);
    }

    @Override // defpackage.sm
    public final void h(zw7 zw7Var) {
        ((w28) zw7Var.V).p.m.post(new rc(16, zw7Var));
    }

    @Override // defpackage.sm
    public final String i() {
        return this.a;
    }

    @Override // defpackage.sm
    public final boolean isConnected() {
        boolean z;
        synchronized (this.f) {
            z = this.m == 4;
        }
        return z;
    }

    @Override // defpackage.sm
    public boolean j() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sm
    public final void k(rp3 rp3Var, Set set) {
        Bundle bundleO = o();
        String str = this.r;
        int i = this.p;
        int i2 = cf3.a;
        Scope[] scopeArr = sd3.i0;
        Bundle bundle = new Bundle();
        my2[] my2VarArr = sd3.j0;
        sd3 sd3Var = new sd3(6, i, i2, null, null, scopeArr, bundle, null, my2VarArr, my2VarArr, true, 0, false, str);
        sd3Var.X = this.c.getPackageName();
        sd3Var.a0 = bundleO;
        if (set != null) {
            sd3Var.Z = (Scope[]) set.toArray(new Scope[0]);
        }
        if (j()) {
            sd3Var.b0 = new Account("<<default account>>", "com.google");
            if (rp3Var != 0) {
                sd3Var.Y = ((q28) rp3Var).e;
            }
        }
        sd3Var.c0 = x;
        sd3Var.d0 = n();
        if (this instanceof b48) {
            sd3Var.g0 = true;
        }
        try {
            try {
                synchronized (this.g) {
                    try {
                        k48 k48Var = this.h;
                        if (k48Var != null) {
                            k48Var.a(new wt8(this, this.v.get()), sd3Var);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i3 = this.v.get();
                dy8 dy8Var = new dy8(this, 8, null, null);
                sm8 sm8Var = this.e;
                sm8Var.sendMessage(sm8Var.obtainMessage(1, i3, -1, dy8Var));
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i4 = this.v.get();
            sm8 sm8Var2 = this.e;
            sm8Var2.sendMessage(sm8Var2.obtainMessage(6, i4, 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public abstract IInterface l(IBinder iBinder);

    public final void m() {
        this.v.incrementAndGet();
        ArrayList arrayList = this.k;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    g48 g48Var = (g48) arrayList.get(i);
                    synchronized (g48Var) {
                        g48Var.a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.g) {
            this.h = null;
        }
        u(1, null);
    }

    public my2[] n() {
        return x;
    }

    public Bundle o() {
        return new Bundle();
    }

    public final IInterface p() {
        IInterface iInterface;
        synchronized (this.f) {
            try {
                if (this.m == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                iInterface = this.j;
                ni9.f(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public abstract String q();

    public abstract String r();

    public boolean s() {
        return c() >= 211700000;
    }

    public final /* synthetic */ boolean t(int i, int i2, IInterface iInterface) {
        synchronized (this.f) {
            try {
                if (this.m != i) {
                    return false;
                }
                u(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(int i, IInterface iInterface) {
        e86 e86Var;
        if ((i == 4) != (iInterface != null)) {
            b66.j();
            return;
        }
        synchronized (this.f) {
            try {
                this.m = i;
                this.j = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    yv8 yv8Var = this.l;
                    if (yv8Var != null) {
                        au9 au9Var = this.d;
                        String str = this.b.a;
                        ni9.e(str);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        au9Var.b(str, yv8Var, this.b.b);
                        this.l = null;
                    }
                } else if (i == 2 || i == 3) {
                    yv8 yv8Var2 = this.l;
                    if (yv8Var2 != null && (e86Var = this.b) != null) {
                        String str2 = e86Var.a;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        au9 au9Var2 = this.d;
                        String str3 = this.b.a;
                        ni9.e(str3);
                        this.b.getClass();
                        if (this.q == null) {
                            this.c.getClass();
                        }
                        au9Var2.b(str3, yv8Var2, this.b.b);
                        this.v.incrementAndGet();
                    }
                    yv8 yv8Var3 = new yv8(this, this.v.get());
                    this.l = yv8Var3;
                    String strR = r();
                    boolean zS = s();
                    this.b = new e86(strR, zS);
                    if (zS && c() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.b.a)));
                    }
                    au9 au9Var3 = this.d;
                    String str4 = this.b.a;
                    ni9.e(str4);
                    this.b.getClass();
                    String name = this.q;
                    if (name == null) {
                        name = this.c.getClass().getName();
                    }
                    nm1 nm1VarA = au9Var3.a(new bn9(str4, this.b.b), yv8Var3, name);
                    if (!(nm1VarA.V == 0)) {
                        String str5 = this.b.a;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str5);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = nm1VarA.V;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (nm1VarA.W != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", nm1VarA.W);
                        }
                        int i3 = this.v.get();
                        w09 w09Var = new w09(this, i2, bundle);
                        sm8 sm8Var = this.e;
                        sm8Var.sendMessage(sm8Var.obtainMessage(7, i3, -1, w09Var));
                    }
                } else if (i == 4) {
                    ni9.e(iInterface);
                    System.currentTimeMillis();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
