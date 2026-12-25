package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cu8 extends h30 {
    public final Context D;
    public volatile int E;
    public volatile xm8 F;
    public volatile yn6 G;
    public volatile ScheduledExecutorService H;

    public cu8(g68 g68Var, Context context, g30 g30Var) {
        super(g68Var, context, g30Var);
        this.E = 0;
        this.D = context;
    }

    public final synchronized boolean L() {
        return (this.E != 2 || this.F == null || this.G == null) ? false : true;
    }

    public final xu8 M(int i) {
        int i2 = 0;
        if (!L()) {
            uq8.h("BillingClientTesting", "Billing Override Service is not ready.");
            N(94, 28, pu8.a("Billing Override Service connection is disconnected.", -1));
            return new su8(0);
        }
        ts8 ts8Var = new ts8(this, i, i2);
        tr9 tr9Var = new tr9();
        tr9Var.c = new v3a();
        xz9 xz9Var = new xz9(tr9Var);
        tr9Var.b = xz9Var;
        tr9Var.a = ts8.class;
        try {
            ts8Var.o(tr9Var);
            tr9Var.a = "billingOverrideService.getBillingOverride";
            return xz9Var;
        } catch (Exception e) {
            y09 y09Var = new y09(e);
            x79 x79Var = np9.Z;
            tx9 tx9Var = xz9Var.V;
            if (x79Var.s(tx9Var, null, y09Var)) {
                np9.d(tx9Var);
            }
            return xz9Var;
        }
    }

    public final void N(int i, int i2, z30 z30Var) {
        int i3 = gu8.a;
        tb9 tb9VarB = gu8.b(i, i2, z30Var, null, pd9.V);
        Objects.requireNonNull(tb9VarB, "ApiFailure should not be null");
        this.h.f(tb9VarB);
    }

    public final void O(int i) {
        int i2 = gu8.a;
        hc9 hc9VarC = gu8.c(i, pd9.V);
        Objects.requireNonNull(hc9VarC, "ApiSuccess should not be null");
        i58 i58Var = this.h;
        i58Var.getClass();
        try {
            i58Var.w(hc9VarC, (qe9) i58Var.U);
        } catch (Throwable th) {
            uq8.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void P(int i, on1 on1Var, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        xu8 xu8VarM = M(i);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.H == null) {
                    this.H = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.H;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!xu8VarM.isDone()) {
            kv8 kv8Var = new kv8();
            kv8Var.b0 = xu8VarM;
            lq8 lq8Var = new lq8();
            lq8Var.V = kv8Var;
            kv8Var.c0 = scheduledExecutorService.schedule(lq8Var, 28500L, timeUnit);
            xu8VarM.b(lq8Var, bu8.U);
            xu8VarM = kv8Var;
        }
        sf sfVar = new sf(this, i, on1Var, runnable);
        xu8VarM.b(new ju8(0, xu8VarM, sfVar), g());
    }

    @Override // defpackage.h30
    public final void a(v2 v2Var, m30 m30Var) {
        P(3, new qm2(4, m30Var), new x46(8, this, v2Var, m30Var));
    }

    @Override // defpackage.h30
    public final void b(final m30 m30Var, final nn1 nn1Var) {
        P(4, new on1() { // from class: ms8
            @Override // defpackage.on1
            public final void accept(Object obj) {
                String str = nn1Var.V;
                m30Var.b((z30) obj, str);
            }
        }, new x46(7, this, nn1Var, m30Var));
    }

    @Override // defpackage.h30
    public final void c() {
        synchronized (this) {
            O(27);
            try {
                try {
                    if (this.G != null && this.F != null) {
                        uq8.g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.D.unbindService(this.G);
                        this.G = new yn6(2, this);
                    }
                    this.F = null;
                    if (this.H != null) {
                        this.H.shutdownNow();
                        this.H = null;
                    }
                } catch (RuntimeException e) {
                    uq8.i("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e);
                }
                this.E = 3;
            } catch (Throwable th) {
                this.E = 3;
                throw th;
            }
        }
        super.c();
    }

    @Override // defpackage.h30
    public final z30 d(Activity activity, j30 j30Var) {
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) M(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e) {
            N(102, 28, pu8.s);
            uq8.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e);
        } catch (Exception e2) {
            if (e2 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            N(95, 28, pu8.s);
            uq8.i("BillingClientTesting", "An error occurred while retrieving billing override.", e2);
        }
        if (iIntValue > 0) {
            z30 z30VarA = pu8.a("Billing override value was set by a license tester.", iIntValue);
            N(93, 2, z30VarA);
            H(z30VarA);
            return z30VarA;
        }
        try {
            return super.d(activity, j30Var);
        } catch (Exception e3) {
            z30 z30Var = pu8.h;
            N(103, 2, z30Var);
            uq8.i("BillingClientTesting", "An internal error occurred.", e3);
            return z30Var;
        }
    }

    @Override // defpackage.h30
    public final void e(zm4 zm4Var, q30 q30Var) {
        P(7, new qm2(3, q30Var), new x46(6, this, zm4Var, q30Var));
    }

    @Override // defpackage.h30
    public final void f(q30 q30Var) {
        synchronized (this) {
            if (L()) {
                uq8.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                O(26);
            } else {
                int i = 1;
                if (this.E == 1) {
                    uq8.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
                } else if (this.E == 3) {
                    uq8.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                    N(38, 26, pu8.a("Billing Override Service connection is disconnected.", -1));
                } else {
                    this.E = 1;
                    uq8.g("BillingClientTesting", "Starting Billing Override Service setup.");
                    this.G = new yn6(2, this);
                    Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                    intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                    Context context = this.D;
                    List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                                uq8.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                if (context.bindService(intent2, this.G, 1)) {
                                    uq8.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                                } else {
                                    uq8.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                                }
                            }
                            i = 39;
                        }
                    }
                    this.E = 0;
                    uq8.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                    N(i, 26, pu8.a("Billing Override Service unavailable on device.", 2));
                }
            }
        }
        D(q30Var);
    }

    public cu8(g68 g68Var, Context context, i86 i86Var, g30 g30Var) {
        super(g68Var, context, i86Var, g30Var);
        this.E = 0;
        this.D = context;
    }
}
