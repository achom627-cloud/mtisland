package defpackage;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.billingclient.api.ProxyBillingActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class h30 {
    public ExecutorService A;
    public final Long B;
    public final j79 C;
    public final String c;
    public final String d;
    public volatile tc2 f;
    public final Context g;
    public final i58 h;
    public volatile ug8 i;
    public volatile pq8 j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final g68 y;
    public fr8 z;
    public final Object a = new Object();
    public volatile int b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public h30(g68 g68Var, Context context, i86 i86Var, g30 g30Var) {
        int i = fr8.W;
        this.z = ls8.d0;
        long jNextLong = new Random().nextLong();
        this.B = Long.valueOf(jNextLong);
        this.C = so8.a;
        this.c = "9.1.0";
        String strN = n();
        this.d = strN;
        this.g = context.getApplicationContext();
        je9 je9VarY = qe9.y();
        je9VarY.h();
        if (strN != null) {
            je9VarY.b();
            qe9.x((qe9) je9VarY.V, strN);
        }
        je9VarY.g(this.g.getPackageName());
        je9VarY.b();
        qe9.C((qe9) je9VarY.V, jNextLong);
        je9VarY.b();
        qe9.v((qe9) je9VarY.V);
        je9VarY.c(Build.VERSION.SDK_INT);
        je9VarY.f();
        r(je9VarY, context);
        try {
            je9VarY.d(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            uq8.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new i58(this.g, (qe9) je9VarY.a());
        if (i86Var == null) {
            uq8.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new tc2(this.g, i86Var, this.h);
        this.y = g68Var;
        this.g.getPackageName();
    }

    public static Future h(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new ca3(22, futureSubmit, runnable), (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            uq8.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static String n() {
        try {
            return (String) v90.class.getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void p(h30 h30Var, int i) {
        h30Var.l = i;
        h30Var.x = i >= 28;
        h30Var.w = i >= 26;
        h30Var.v = i >= 24;
        h30Var.u = i >= 21;
        h30Var.t = i >= 20;
        h30Var.s = i >= 19;
        h30Var.r = i >= 17;
        h30Var.q = i >= 16;
        h30Var.p = i >= 15;
        h30Var.o = i >= 14;
        h30Var.n = i >= 9;
        h30Var.m = i >= 6;
    }

    public static void q(h30 h30Var, int i) {
        if (i != 0) {
            h30Var.C(0);
            return;
        }
        synchronized (h30Var.a) {
            try {
                if (h30Var.b == 3) {
                    return;
                }
                h30Var.C(2);
                tc2 tc2Var = h30Var.f != null ? h30Var.f : null;
                if (tc2Var != null) {
                    boolean z = h30Var.u;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    tc2Var.a = z;
                    b9a b9aVar = (b9a) tc2Var.f;
                    Context context = (Context) tc2Var.b;
                    b9aVar.a(context, intentFilter2);
                    boolean z2 = tc2Var.a;
                    b9a b9aVar2 = (b9a) tc2Var.e;
                    if (!z2) {
                        b9aVar2.a(context, intentFilter);
                        return;
                    }
                    synchronized (b9aVar2) {
                        try {
                            if (b9aVar2.a) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(b9aVar2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != b9aVar2.b ? 4 : 2);
                            } else {
                                context.registerReceiver(b9aVar2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            b9aVar2.a = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final void r(je9 je9Var, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i = (int) (memoryInfo.totalMem / 1048576);
                je9Var.b();
                qe9.u((qe9) je9Var.V, i);
                String str = Build.BRAND;
                je9Var.b();
                qe9.q((qe9) je9Var.V);
                String str2 = Build.MODEL;
                je9Var.b();
                qe9.t((qe9) je9Var.V);
                String str3 = Build.MANUFACTURER;
                je9Var.b();
                qe9.s((qe9) je9Var.V);
                String str4 = Build.FINGERPRINT;
                je9Var.b();
                qe9.r((qe9) je9Var.V);
            }
        } catch (RuntimeException e) {
            uq8.i("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    public final void A(hc9 hc9Var) {
        try {
            i58 i58Var = this.h;
            int i = this.l;
            i58Var.getClass();
            try {
                je9 je9Var = (je9) ((qe9) i58Var.U).l();
                je9Var.b();
                qe9.B((qe9) je9Var.V, i);
                qe9 qe9Var = (qe9) je9Var.a();
                i58Var.U = qe9Var;
                try {
                    i58Var.w(hc9Var, qe9Var);
                } catch (Throwable th) {
                    uq8.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                uq8.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            uq8.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void B(int i, z30 z30Var) {
        try {
            int i2 = gu8.a;
            mb9 mb9Var = (mb9) gu8.b(i, 6, z30Var, null, pd9.V).l();
            yi9 yi9VarO = fj9.o();
            yi9VarO.c(false);
            yi9VarO.d();
            mb9Var.d(yi9VarO);
            z((tb9) mb9Var.a());
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void C(int i) {
        String str;
        String str2;
        synchronized (this.a) {
            try {
                if (this.b == 3) {
                    return;
                }
                int i2 = this.b;
                if (i2 == 0) {
                    str = "DISCONNECTED";
                } else if (i2 != 1) {
                    str = i2 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i == 0) {
                    str2 = "DISCONNECTED";
                } else if (i != 1) {
                    str2 = i != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                uq8.g("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.b = i;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(q30 q30Var) {
        int i;
        z30 z30VarK;
        z30 z30Var;
        synchronized (this.a) {
            try {
                if (G()) {
                    z30VarK = k();
                } else {
                    if (this.b == 1) {
                        uq8.h("BillingClient", "Client is already in the process of connecting to billing service.");
                        z30Var = pu8.d;
                        B(37, z30Var);
                    } else if (this.b == 3) {
                        uq8.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        z30Var = pu8.j;
                        B(38, z30Var);
                    } else {
                        C(1);
                        E();
                        uq8.g("BillingClient", "Starting in-app billing setup.");
                        this.j = new pq8(this, q30Var);
                        pq8 pq8Var = this.j;
                        synchronized (pq8Var.d.a) {
                            mp8 mp8Var = pq8Var.b;
                            mp8Var.c = 0L;
                            mp8Var.b = false;
                            mp8Var.a();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            i = 41;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            i = 40;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    uq8.h("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.c);
                                    synchronized (this.a) {
                                        try {
                                            if (this.b == 2) {
                                                z30VarK = k();
                                            } else if (this.b != 1) {
                                                uq8.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                z30Var = pu8.j;
                                                B(105, z30Var);
                                            } else {
                                                pq8 pq8Var2 = this.j;
                                                if (this.g.bindService(intent2, pq8Var2, 1)) {
                                                    uq8.g("BillingClient", "Service was bonded successfully.");
                                                    z30VarK = null;
                                                } else {
                                                    uq8.h("BillingClient", "Connection to Billing service is blocked.");
                                                    i = 39;
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                uq8.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        C(0);
                        uq8.g("BillingClient", "Billing service unavailable on device.");
                        z30 z30Var2 = pu8.b;
                        B(i, z30Var2);
                        z30VarK = z30Var2;
                    }
                    z30VarK = z30Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z30VarK != null) {
            q30Var.d(z30VarK);
        }
    }

    public final void E() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                    this.i = null;
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        uq8.i("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } catch (Throwable th2) {
                        this.i = null;
                        this.j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean F(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        j79 j79Var = this.C;
        if (j79Var == null) {
            b66.d("ticker");
            return false;
        }
        long jF = j79Var.f();
        int i = f89.c;
        long jF2 = j;
        for (int i2 = 1; i2 <= i; i2++) {
            try {
                if (Math.max(0L, jF2) <= 0) {
                    uq8.h("BillingClient", "No time remaining for reconnection attempt.");
                    return G();
                }
                uq8.g("BillingClient", "Already connected or not opted into auto reconnection.");
                z30 z30Var = pu8.i;
                timeUnit.getClass();
                int i3 = z30Var.a;
                if (i3 == 0) {
                    uq8.g("BillingClient", "Reconnection succeeded with result: " + i3);
                    return G();
                }
                uq8.h("BillingClient", "Reconnection failed with result: " + i3);
                jF2 = j - (((j79Var.f() - jF) + 0) / 1000000);
                long jPow = ((long) Math.pow(2.0d, i2 - 1)) * 1000;
                if (jF2 < jPow) {
                    uq8.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return G();
                }
                if (i2 < i && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jF2 = j - (((j79Var.f() - jF) + 0) / 1000000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        uq8.i("BillingClient", "Error sleeping during reconnection attempt: ", e);
                    }
                }
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                uq8.i("BillingClient", "Error during reconnection attempt: ", e2);
            }
        }
        uq8.h("BillingClient", "Max retries reached.");
        return G();
    }

    public final boolean G() {
        boolean z;
        synchronized (this.a) {
            try {
                z = false;
                if (this.b == 2 && this.i != null && this.j != null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void H(z30 z30Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new ca3(7, this, z30Var));
    }

    public void a(v2 v2Var, m30 m30Var) {
        if (h(new k88(this, m30Var, v2Var, 1), 30000L, new ju8(7, this, m30Var), i(), g()) == null) {
            z30 z30VarL = l();
            t(25, 3, z30VarL);
            m30Var.a(z30VarL);
        }
    }

    public void b(m30 m30Var, nn1 nn1Var) {
        if (h(new k88(this, m30Var, nn1Var, 2), 30000L, new x46(5, this, m30Var, nn1Var), i(), g()) == null) {
            z30 z30VarL = l();
            t(25, 4, z30VarL);
            m30Var.b(z30VarL, nn1Var.V);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #5 {, blocks: (B:20:0x004f, B:22:0x0053), top: B:50:0x004f, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void c() {
        ExecutorService executorService;
        try {
            int i = gu8.a;
            A(gu8.c(12, pd9.V));
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
        synchronized (this.a) {
            try {
                if (this.f != null) {
                    tc2 tc2Var = this.f;
                    b9a b9aVar = (b9a) tc2Var.e;
                    Context context = (Context) tc2Var.b;
                    b9aVar.b(context);
                    ((b9a) tc2Var.f).b(context);
                    try {
                        uq8.g("BillingClient", "Unbinding from service.");
                        E();
                    } catch (Throwable th2) {
                        uq8.i("BillingClient", "There was an exception while unbinding from the service while ending connection!", th2);
                    }
                    try {
                        synchronized (this) {
                            executorService = this.A;
                            if (executorService != null) {
                                executorService.shutdownNow();
                                this.A = null;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            uq8.i("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th3);
                        } catch (Throwable th4) {
                            C(3);
                            throw th4;
                        }
                    }
                    C(3);
                } else {
                    uq8.g("BillingClient", "Unbinding from service.");
                    E();
                    synchronized (this) {
                        executorService = this.A;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.A = null;
                        }
                        C(3);
                    }
                }
            } catch (Throwable th5) {
                uq8.i("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th5);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0314 A[EDGE_INSN: B:133:0x0314->B:100:0x0256 BREAK  A[LOOP:6: B:94:0x0220->B:113:0x02a0]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [h30] */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r5v11, types: [long] */
    /* JADX WARN: Type inference failed for: r5v12, types: [long] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r7v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    public z30 d(Activity activity, final j30 j30Var) {
        String str;
        String str2;
        z30 z30VarA;
        ev5 ev5Var;
        z30 z30VarA2;
        long j;
        boolean z;
        ?? r6;
        Future futureH;
        String str3;
        ?? r7;
        ?? r4;
        ?? r8;
        ?? r5;
        int iB;
        int i;
        String string;
        String str4;
        boolean z2;
        String str5;
        ArrayList arrayList;
        boolean z3;
        int i2;
        long jNextLong = new Random().nextLong();
        if (this.f == null || ((i86) this.f.c) == null) {
            z30 z30Var = pu8.r;
            u(12, z30Var, jNextLong);
            return z30Var;
        }
        try {
            uq8.g("BillingClient", "Already connected or not opted into auto reconnection.");
            z30 z30Var2 = pu8.i;
            TimeUnit.MILLISECONDS.getClass();
            int i3 = z30Var2.a;
            if (i3 == 0) {
                uq8.g("BillingClient", "Reconnection succeeded with result: " + i3);
            } else {
                uq8.h("BillingClient", "Reconnection failed with result: " + i3);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            uq8.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        if (!G()) {
            z30 z30Var3 = pu8.j;
            u(2, z30Var3, jNextLong);
            H(z30Var3);
            return z30Var3;
        }
        synchronized (this.a) {
            try {
                if (this.j != null) {
                    this.j.getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll((ArrayList) j30Var.e);
        wq8 wq8Var = (wq8) j30Var.d;
        Iterator it = arrayList2.iterator();
        if ((it.hasNext() ? it.next() : null) != null) {
            e83.s();
            return null;
        }
        kq8 kq8Var = (kq8) wq8Var.iterator();
        i30 i30Var = (i30) (kq8Var.hasNext() ? kq8Var.next() : null);
        hv5 hv5Var = i30Var.a;
        String str6 = hv5Var.c;
        String str7 = hv5Var.d;
        if (str7.equals("subs") && !this.k) {
            uq8.h("BillingClient", "Current client doesn't support subscriptions.");
            z30 z30Var4 = pu8.l;
            w(9, z30Var4, jNextLong, false);
            H(z30Var4);
            return z30Var4;
        }
        ((lo8) j30Var.c).getClass();
        if (!j30Var.b) {
            wq8 wq8Var2 = (wq8) j30Var.d;
            if (wq8Var2 != null) {
                int size = wq8Var2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((i30) wq8Var2.get(i4)).getClass();
                }
            }
        } else if (!this.m) {
            uq8.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            z30 z30Var5 = pu8.f;
            w(18, z30Var5, jNextLong, false);
            H(z30Var5);
            return z30Var5;
        }
        if (arrayList2.size() > 1 && !this.q) {
            uq8.h("BillingClient", "Current client doesn't support multi-item purchases.");
            z30 z30Var6 = pu8.m;
            w(19, z30Var6, jNextLong, false);
            H(z30Var6);
            return z30Var6;
        }
        if (!wq8Var.isEmpty() && !this.r) {
            uq8.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            z30 z30Var7 = pu8.p;
            w(20, z30Var7, jNextLong, false);
            H(z30Var7);
            return z30Var7;
        }
        kq8 kq8VarListIterator = wq8Var.listIterator(0);
        while (kq8VarListIterator.hasNext()) {
            String str8 = ((i30) kq8VarListIterator.next()).b;
            if (str8 != null) {
                if (str8.contains(":") && !this.x) {
                    uq8.h("BillingClient", "Current Play Store version doesn't support gift code purchase.");
                    z30 z30Var8 = pu8.o;
                    w(143, z30Var8, jNextLong, false);
                    H(z30Var8);
                    return z30Var8;
                }
            }
        }
        if (!((wq8) j30Var.d).isEmpty()) {
            i30 i30Var2 = (i30) ((wq8) j30Var.d).get(0);
            int i5 = 1;
            str = null;
            while (true) {
                if (i5 >= ((wq8) j30Var.d).size()) {
                    str2 = str6;
                    hv5 hv5Var2 = i30Var2.a;
                    String strOptString = hv5Var2.b.optString("packageName");
                    HashMap map = new HashMap();
                    HashSet hashSet = new HashSet();
                    wq8 wq8Var3 = (wq8) j30Var.d;
                    int size2 = wq8Var3.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            wq8 wq8Var4 = wq8Var3;
                            i30 i30Var3 = (i30) wq8Var3.get(i6);
                            i30Var3.getClass();
                            int i7 = size2;
                            hv5 hv5Var3 = i30Var3.a;
                            int i8 = i6;
                            ArrayList arrayList3 = hv5Var3.i;
                            String str9 = hv5Var3.c;
                            if (arrayList3 != null && i30Var3.b == null) {
                                z30VarA = pu8.a("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + str9, 5);
                                break;
                            }
                            if (map.containsKey(str9)) {
                                z30VarA = pu8.a("ProductId can not be duplicated. Invalid product id: " + str9 + ".", 5);
                                break;
                            }
                            map.put(str9, i30Var3);
                            if (!hv5Var2.d.equals("play_pass_subs") && !hv5Var3.d.equals("play_pass_subs") && !strOptString.equals(hv5Var3.b.optString("packageName"))) {
                                z30VarA = pu8.a("All products must have the same package name.", 5);
                                break;
                            }
                            i6 = i8 + 1;
                            size2 = i7;
                            wq8Var3 = wq8Var4;
                            hashSet = hashSet;
                        } else {
                            Iterator it2 = hashSet.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    ArrayList arrayList4 = hv5Var2.j;
                                    String str10 = i30Var2.b;
                                    if (str10 != null && arrayList4 != null) {
                                        int size3 = arrayList4.size();
                                        int i9 = 0;
                                        do {
                                            if (i9 >= size3) {
                                                ev5Var = null;
                                                break;
                                            }
                                            Object obj = arrayList4.get(i9);
                                            i9++;
                                            ev5Var = (ev5) obj;
                                        } while (!str10.equals(ev5Var.d));
                                        if (ev5Var != null && ev5Var.g != null) {
                                            z30VarA = pu8.a("Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.", 5);
                                            break;
                                        }
                                        z30VarA = pu8.i;
                                        break;
                                    }
                                    z30VarA = pu8.i;
                                    break;
                                }
                                String str11 = (String) it2.next();
                                if (map.containsKey(str11)) {
                                    ((i30) map.get(str11)).getClass();
                                    z30VarA = pu8.a("OldProductId must not be one of the products to be purchased. Invalid old product id: " + str11 + ".", 5);
                                    break;
                                }
                            }
                        }
                    }
                    z30VarA2 = z30VarA;
                    break;
                }
                i30 i30Var4 = (i30) ((wq8) j30Var.d).get(i5);
                str2 = str6;
                if (!i30Var4.a.d.equals(i30Var2.a.d) && !i30Var4.a.d.equals("play_pass_subs")) {
                    z30VarA2 = pu8.a("All products should have same ProductType.", 5);
                    break;
                }
                i5++;
                str6 = str2;
            }
        } else {
            str2 = str6;
            z30VarA2 = pu8.i;
            str = null;
        }
        if (z30VarA2 != pu8.i) {
            w(108, z30VarA2, jNextLong, false);
            H(z30VarA2);
            return z30VarA2;
        }
        long j2 = r4;
        if (this.m) {
            boolean z4 = this.n;
            boolean z5 = this.s;
            this.y.getClass();
            this.y.getClass();
            String str12 = this.d;
            long jLongValue = this.B.longValue();
            this.g.getPackageName();
            z = false;
            final Bundle bundle = new Bundle();
            uq8.b(bundle, str12, jLongValue);
            bundle.putLong("billingClientTransactionId", j2);
            ((lo8) j30Var.c).getClass();
            if (TextUtils.isEmpty(str)) {
                str4 = str;
            } else {
                str4 = str;
                bundle.putString("accountId", str4);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("obfuscatedProfileId", str4);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str4)));
            }
            ((lo8) j30Var.c).getClass();
            if (!TextUtils.isEmpty(str4)) {
                ((lo8) j30Var.c).getClass();
                bundle.putString("oldSkuPurchaseToken", str4);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("oldSkuPurchaseId", str4);
            }
            ((lo8) j30Var.c).getClass();
            if (!TextUtils.isEmpty(str4)) {
                ((lo8) j30Var.c).getClass();
                bundle.putString("originalExternalTransactionId", str4);
            }
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("paymentsPurchaseParams", str4);
            }
            if (z4) {
                z2 = true;
                bundle.putBoolean("enablePendingPurchases", true);
            } else {
                z2 = true;
            }
            if (z5) {
                bundle.putBoolean("enablePendingPurchaseForSubscriptions", z2);
            }
            ArrayList arrayList5 = new ArrayList();
            kq8 kq8VarListIterator2 = ((wq8) j30Var.d).listIterator(0);
            while (kq8VarListIterator2.hasNext()) {
                ((i30) kq8VarListIterator2.next()).getClass();
            }
            if (!arrayList5.isEmpty()) {
                zw8 zw8VarO = cx8.o();
                zw8VarO.b();
                cx8.p((cx8) zw8VarO.V, arrayList5);
                bundle.putByteArray("subscriptionProductReplacementParamsList", ((cx8) zw8VarO.a()).b());
            }
            if (arrayList2.isEmpty()) {
                ArrayList<String> arrayList6 = new ArrayList<>(wq8Var.size() - 1);
                ArrayList<String> arrayList7 = new ArrayList<>(wq8Var.size() - 1);
                ArrayList<String> arrayList8 = new ArrayList<>();
                ArrayList<String> arrayList9 = new ArrayList<>();
                ArrayList<String> arrayList10 = new ArrayList<>();
                ArrayList<Integer> arrayList11 = new ArrayList<>();
                int i10 = 0;
                while (i10 < wq8Var.size()) {
                    i30 i30Var5 = (i30) wq8Var.get(i10);
                    hv5 hv5Var4 = i30Var5.a;
                    long j3 = j2;
                    if (!hv5Var4.g.isEmpty()) {
                        arrayList8.add(hv5Var4.g);
                    }
                    String str13 = i30Var5.b;
                    arrayList9.add(str13);
                    if (TextUtils.isEmpty(str13) || (arrayList = hv5Var4.j) == null || arrayList.isEmpty()) {
                        str5 = hv5Var4.h;
                        break;
                    }
                    int size4 = arrayList.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size4) {
                            str5 = hv5Var4.h;
                            break;
                        }
                        Object obj2 = arrayList.get(i11);
                        int i12 = i11 + 1;
                        ArrayList arrayList12 = arrayList;
                        ev5 ev5Var2 = (ev5) obj2;
                        if (!TextUtils.isEmpty(ev5Var2.f) && Objects.equals(ev5Var2.d, str13)) {
                            str5 = ev5Var2.f;
                            break;
                        }
                        i11 = i12;
                        arrayList = arrayList12;
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        arrayList10.add(str5);
                    }
                    if (i10 > 0) {
                        arrayList6.add(((i30) wq8Var.get(i10)).a.c);
                        arrayList7.add(((i30) wq8Var.get(i10)).a.d);
                    }
                    i10++;
                    j2 = j3;
                }
                j = j2;
                bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList9);
                if (!arrayList11.isEmpty()) {
                    bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList11);
                }
                if (!arrayList8.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList8);
                }
                if (!arrayList10.isEmpty()) {
                    bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList10);
                }
                if (!arrayList6.isEmpty()) {
                    bundle.putStringArrayList("additionalSkus", arrayList6);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList7);
                }
            } else {
                ArrayList<String> arrayList13 = new ArrayList<>();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                new ArrayList();
                Iterator it3 = arrayList2.iterator();
                if (it3.hasNext()) {
                    throw uq1.h(it3);
                }
                if (!arrayList13.isEmpty()) {
                    bundle.putStringArrayList("skuDetailsTokens", arrayList13);
                }
                if (arrayList2.size() > 1) {
                    ArrayList<String> arrayList14 = new ArrayList<>(arrayList2.size() - 1);
                    ArrayList<String> arrayList15 = new ArrayList<>(arrayList2.size() - 1);
                    if (arrayList2.size() > 1) {
                        arrayList2.get(1).getClass();
                        e83.s();
                        return null;
                    }
                    bundle.putStringArrayList("additionalSkus", arrayList14);
                    bundle.putStringArrayList("additionalSkuTypes", arrayList15);
                }
                j = j2;
            }
            if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.o) {
                z30 z30Var9 = pu8.n;
                w(21, z30Var9, j, false);
                H(z30Var9);
                return z30Var9;
            }
            if (TextUtils.isEmpty(i30Var.a.b.optString("packageName"))) {
                z3 = false;
            } else {
                bundle.putString("skuPackageName", i30Var.a.b.optString("packageName"));
                z3 = true;
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("accountName", null);
            }
            Intent intent = activity.getIntent();
            if (intent == null) {
                uq8.h("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                bundle.putString("proxyPackage", stringExtra);
                try {
                    bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                } catch (PackageManager.NameNotFoundException unused) {
                    bundle.putString("proxyPackageVersion", "package not found");
                }
            }
            if (this.x) {
                i2 = 28;
            } else if (this.r && !wq8Var.isEmpty()) {
                i2 = 17;
            } else if (this.p && z3) {
                i2 = 15;
            } else {
                i2 = this.n ? 9 : 6;
            }
            final int i13 = i2;
            final String str14 = str2;
            final String str15 = str7;
            futureH = h(new Callable(i13, str14, str15, j30Var, bundle) { // from class: s78
                public final /* synthetic */ int b;
                public final /* synthetic */ String c;
                public final /* synthetic */ String d;
                public final /* synthetic */ Bundle e;

                {
                    this.e = bundle;
                }

                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    ug8 ug8Var;
                    h30 h30Var = this.a;
                    int i14 = this.b;
                    String str16 = this.c;
                    String str17 = this.d;
                    Bundle bundle2 = this.e;
                    try {
                        synchronized (h30Var.a) {
                            ug8Var = h30Var.i;
                        }
                        if (ug8Var == null) {
                            return uq8.c(107, pu8.j);
                        }
                        return ((mf8) ug8Var).n(i14, h30Var.g.getPackageName(), str16, str17, bundle2);
                    } catch (DeadObjectException e2) {
                        z30 z30Var10 = pu8.j;
                        String strA = gu8.a(e2);
                        bundleC = uq8.c(5, z30Var10);
                        if (strA != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                        }
                        return bundleC;
                    } catch (Exception e3) {
                        z30 z30Var11 = pu8.h;
                        String strA2 = gu8.a(e3);
                        bundleC = uq8.c(5, z30Var11);
                        if (strA2 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                        }
                        return bundleC;
                    }
                }
            }, 5000L, null, this.e, g());
            str3 = str15;
            r6 = bundle;
        } else {
            j = j2;
            z = false;
            String str16 = str7;
            r6 = 5000;
            futureH = h(new k88(this, str2, str16, 0), 5000L, null, this.e, g());
            str3 = str16;
        }
        try {
            try {
                if (futureH == null) {
                    try {
                        z30 z30Var10 = pu8.c;
                        w(25, z30Var10, j, z);
                        H(z30Var10);
                        return z30Var10;
                    } catch (CancellationException | TimeoutException e2) {
                        e = e2;
                        r8 = z;
                        r5 = j;
                        uq8.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        z30 z30Var11 = pu8.k;
                        x(4, z30Var11, gu8.a(e), r5, r8);
                        H(z30Var11);
                        return z30Var11;
                    } catch (Exception e3) {
                        e = e3;
                        r7 = z;
                        r4 = j;
                        uq8.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        z30 z30Var12 = pu8.j;
                        x(5, z30Var12, gu8.a(e), r4, r7);
                        H(z30Var12);
                        return z30Var12;
                    }
                }
                boolean z6 = z;
                long j4 = j;
                Bundle bundle2 = (Bundle) futureH.get(5000L, TimeUnit.MILLISECONDS);
                int iA = uq8.a("BillingClient", bundle2);
                String strF = uq8.f("BillingClient", bundle2);
                if (iA == 0) {
                    Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                    intent2.putExtra("BUY_INTENT", (PendingIntent) bundle2.getParcelable("BUY_INTENT"));
                    intent2.putExtra("billingClientTransactionId", j4);
                    intent2.putExtra("wasServiceAutoReconnected", z6);
                    activity.startActivity(intent2);
                    return pu8.i;
                }
                uq8.h("BillingClient", e69.k("Unable to buy item, Error response code: ", iA));
                z30 z30VarA3 = pu8.a(strF, iA);
                if (bundle2 == null) {
                    i = 1;
                    iB = 1;
                } else {
                    try {
                        Object obj3 = bundle2.get("LOG_REASON");
                        if (obj3 != null) {
                            if (obj3 instanceof Integer) {
                                iB = zi8.b(((Integer) obj3).intValue());
                                i = 1;
                            } else {
                                uq8.h("BillingClient", "Unexpected type for bundle log reason: " + obj3.getClass().getName());
                            }
                        }
                    } catch (Throwable th2) {
                        uq8.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th2.getMessage())));
                    }
                    i = 1;
                    iB = 1;
                }
                if (iB == i) {
                    iB = 23;
                }
                if (bundle2 == null) {
                    string = null;
                } else {
                    try {
                        string = bundle2.getString("ADDITIONAL_LOG_DETAILS");
                    } catch (Throwable th3) {
                        uq8.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th3.getMessage())));
                        string = null;
                    }
                }
                try {
                    x(iB, z30VarA3, string, j4, z6);
                    H(z30VarA3);
                    return z30VarA3;
                } catch (CancellationException | TimeoutException e4) {
                    e = e4;
                    r5 = j4;
                    r8 = z6;
                    uq8.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                    z30 z30Var13 = pu8.k;
                    x(4, z30Var13, gu8.a(e), r5, r8);
                    H(z30Var13);
                    return z30Var13;
                } catch (Exception e5) {
                    e = e5;
                    r4 = j4;
                    r7 = z6;
                    uq8.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                    z30 z30Var14 = pu8.j;
                    x(5, z30Var14, gu8.a(e), r4, r7);
                    H(z30Var14);
                    return z30Var14;
                }
            } catch (Exception e6) {
                e = e6;
                r4 = str3;
                r7 = r6;
            }
        } catch (CancellationException | TimeoutException e7) {
            e = e7;
            r5 = str3;
            r8 = r6;
        }
    }

    public void e(zm4 zm4Var, q30 q30Var) {
        if (h(new k88(this, q30Var, zm4Var, 3), 30000L, new ju8(22, this, q30Var), i(), g()) == null) {
            z30 z30VarL = l();
            t(25, 7, z30VarL);
            kq8 kq8Var = wq8.V;
            sr8 sr8Var = sr8.Y;
            z30VarL.getClass();
            wl0 wl0Var = q30Var.U;
            if (wl0Var.w() instanceof p45) {
                if (z30VarL.a == 0) {
                    wl0Var.j(sr8Var);
                } else {
                    wl0Var.j(new g66(new k30(kq5.n("Query failed: ", z30VarL.a))));
                }
            }
        }
    }

    public void f(q30 q30Var) {
        D(q30Var);
    }

    public final synchronized ExecutorService g() {
        try {
            if (this.A == null) {
                this.A = Executors.newFixedThreadPool(uq8.a, new pp8(this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.A;
    }

    public final Handler i() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final cf j(z30 z30Var, int i, String str, Exception exc) {
        uq8.i("BillingClient", str, exc);
        v(i, 7, z30Var, gu8.a(exc));
        return new cf(z30Var.a, z30Var.c, new ArrayList(), new ArrayList());
    }

    public final z30 k() {
        uq8.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        ac9 ac9VarP = hc9.p();
        ac9VarP.b();
        hc9.o((hc9) ac9VarP.V, 6);
        yi9 yi9VarO = fj9.o();
        yi9VarO.b();
        fj9.t((fj9) yi9VarO.V);
        yi9VarO.c(false);
        yi9VarO.d();
        ac9VarP.b();
        hc9.t((hc9) ac9VarP.V, (fj9) yi9VarO.a());
        A((hc9) ac9VarP.a());
        return pu8.i;
    }

    public final z30 l() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return pu8.j;
                }
            }
            return pu8.h;
        }
    }

    public final void m() {
        if (TextUtils.isEmpty(null)) {
            this.g.getPackageName();
        }
    }

    public final void o(m30 m30Var, z30 z30Var, int i, Exception exc) {
        uq8.i("BillingClient", "Error in acknowledge purchase!", exc);
        v(i, 3, z30Var, gu8.a(exc));
        m30Var.a(z30Var);
    }

    public final i58 s(z30 z30Var, int i, String str, Exception exc) {
        v(i, 9, z30Var, gu8.a(exc));
        uq8.i("BillingClient", str, exc);
        return new i58(z30Var, null, false);
    }

    public final void t(int i, int i2, z30 z30Var) {
        try {
            int i3 = gu8.a;
            z(gu8.b(i, i2, z30Var, null, pd9.V));
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void u(int i, z30 z30Var, long j) {
        try {
            int i2 = gu8.a;
            try {
                this.h.j(gu8.b(i, 2, z30Var, null, pd9.V), this.l, j);
            } catch (Throwable th) {
                uq8.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            uq8.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void v(int i, int i2, z30 z30Var, String str) {
        try {
            int i3 = gu8.a;
            z(gu8.b(i, i2, z30Var, str, pd9.V));
        } catch (Throwable th) {
            uq8.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void w(int i, z30 z30Var, long j, boolean z) {
        try {
            int i2 = gu8.a;
            try {
                this.h.o(gu8.b(i, 2, z30Var, null, pd9.V), this.l, j, z);
            } catch (Throwable th) {
                uq8.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            uq8.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void x(int i, z30 z30Var, String str, long j, boolean z) {
        try {
            int i2 = gu8.a;
            try {
                this.h.o(gu8.b(i, 2, z30Var, str, pd9.V), this.l, j, z);
            } catch (Throwable th) {
                uq8.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            uq8.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void y(m30 m30Var, String str, z30 z30Var, int i, String str2, Exception exc) {
        uq8.i("BillingClient", str2, exc);
        v(i, 4, z30Var, gu8.a(exc));
        m30Var.b(z30Var, str);
    }

    public final void z(tb9 tb9Var) {
        try {
            i58 i58Var = this.h;
            int i = this.l;
            i58Var.getClass();
            try {
                je9 je9Var = (je9) ((qe9) i58Var.U).l();
                je9Var.b();
                qe9.B((qe9) je9Var.V, i);
                i58Var.U = (qe9) je9Var.a();
                i58Var.f(tb9Var);
            } catch (Throwable th) {
                uq8.i("BillingLogger", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            uq8.i("BillingClient", "Unable to log.", th2);
        }
    }

    public h30(g68 g68Var, Context context, g30 g30Var) {
        int i = fr8.W;
        this.z = ls8.d0;
        long jNextLong = new Random().nextLong();
        this.B = Long.valueOf(jNextLong);
        this.C = so8.a;
        this.c = "9.1.0";
        String strN = n();
        this.d = strN;
        this.g = context.getApplicationContext();
        je9 je9VarY = qe9.y();
        je9VarY.h();
        if (strN != null) {
            je9VarY.b();
            qe9.x((qe9) je9VarY.V, strN);
        }
        je9VarY.g(this.g.getPackageName());
        je9VarY.b();
        qe9.C((qe9) je9VarY.V, jNextLong);
        je9VarY.b();
        qe9.v((qe9) je9VarY.V);
        je9VarY.c(Build.VERSION.SDK_INT);
        je9VarY.f();
        r(je9VarY, context);
        try {
            je9VarY.d(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            uq8.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new i58(this.g, (qe9) je9VarY.a());
        uq8.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new tc2(this.g, null, this.h);
        this.y = g68Var;
        this.g.getPackageName();
    }
}
