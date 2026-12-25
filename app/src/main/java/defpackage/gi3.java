package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class gi3 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gi3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c7 A[Catch: Exception -> 0x014f, TryCatch #0 {Exception -> 0x014f, blocks: (B:74:0x013b, B:76:0x0148, B:81:0x015b, B:84:0x016b, B:88:0x0175, B:90:0x0179, B:92:0x0184, B:94:0x0191, B:98:0x01a2, B:99:0x01bb, B:96:0x0199, B:100:0x01be, B:102:0x01c7, B:103:0x01d0, B:82:0x0167, B:79:0x0153), top: B:143:0x013b }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01df  */
    @Override // java.util.concurrent.Callable
    public final Object call() throws qe8 {
        Bundle bundle;
        ug8 ug8Var;
        int i;
        int i2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((Runnable) this.b).run();
                return null;
            case 1:
                return ob4.c.a(((c68) this.b).g);
            case 2:
                eg8 eg8Var = (eg8) this.b;
                PackageManager packageManager = eg8Var.d.getPackageManager();
                Intent intent = eg8Var.b;
                List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 268435456);
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    throw new qe8(pe8.l.e("Service not found for intent ".concat(String.valueOf(intent))));
                }
                Intent intent2 = new Intent();
                intent2.setAction(intent.getAction());
                intent2.setData(intent.getData());
                Set<String> categories = intent.getCategories();
                if (categories != null) {
                    Iterator<String> it = categories.iterator();
                    while (it.hasNext()) {
                        intent2.addCategory(it.next());
                    }
                }
                ArrayList arrayList = new ArrayList();
                Iterator<ResolveInfo> it2 = listQueryIntentServices.iterator();
                while (it2.hasNext()) {
                    ServiceInfo serviceInfo = it2.next().serviceInfo;
                    intent2.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                    af8 af8Var = new af8();
                    Intent intentCloneFilter = intent2.cloneFilter();
                    af8Var.a = intentCloneFilter;
                    af8Var.b = eg8Var.c;
                    c89.k("Required property 'bindIntent' unset", intentCloneFilter != null);
                    arrayList.add(new rb8(Collections.singletonList(new bf8(af8Var.a, af8Var.b)), eg8.n));
                }
                zd8 zd8Var = new zd8();
                zd8Var.a = new se8(null, arrayList);
                zd8Var.c = eg8Var.h.a(ec8.Z);
                return zd8Var.a();
            case 3:
                pq8 pq8Var = (pq8) this.b;
                h30 h30Var = pq8Var.d;
                synchronized (h30Var.a) {
                    try {
                        if (h30Var.b != 3) {
                            boolean z = h30Var.b == 1;
                            if (TextUtils.isEmpty(null)) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("accountName", null);
                                uq8.b(bundle, h30Var.d, h30Var.B.longValue());
                            }
                            synchronized (h30Var.a) {
                                ug8Var = h30Var.i;
                                break;
                            }
                            h30 h30Var2 = pq8Var.d;
                            if (ug8Var == null) {
                                h30Var2.C(0);
                                z30 z30Var = pu8.j;
                                h30Var2.B(107, z30Var);
                                pq8Var.d(z30Var);
                            } else {
                                String packageName = h30Var2.g.getPackageName();
                                try {
                                    mf8 mf8Var = (mf8) ug8Var;
                                    if (mf8Var.i(25, packageName, "inapp") == 0) {
                                        h30 h30Var3 = pq8Var.d;
                                        Context context = h30Var3.g;
                                        synchronized (ox8.class) {
                                        }
                                        synchronized (ox8.class) {
                                        }
                                        synchronized (ox8.class) {
                                        }
                                        synchronized (ox8.class) {
                                        }
                                        long jMin = 100;
                                        Exception e = null;
                                        while (true) {
                                            long j = i3;
                                            if (j <= 3) {
                                                try {
                                                    Boolean boolValueOf = Boolean.valueOf(z);
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putString("callingPackage", h30Var3.g.getPackageName());
                                                    uq8.b(bundle2, h30Var3.d, h30Var3.B.longValue());
                                                    if (h30Var3.y != null) {
                                                        bundle2.putBoolean("enablePendingPurchases", true);
                                                    }
                                                    if (h30Var3.y != null) {
                                                        bundle2.putBoolean("enablePendingPurchaseForSubscriptions", true);
                                                    }
                                                    mf8Var.r(h30Var3.g.getPackageName(), bundle2, new jr8(h30Var3, pq8Var, boolValueOf, i3));
                                                } catch (SecurityException e2) {
                                                    pq8Var.e(e2, z, i3);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    if (j != 3) {
                                                        uq8.i("BillingClient", kq5.m(jMin, "Transient error during initialize(), retrying in ", "ms"), e);
                                                        try {
                                                            Thread.sleep(jMin);
                                                            jMin = (long) Math.min(jMin * 2.0d, 60000.0d);
                                                            i3++;
                                                        } catch (InterruptedException e4) {
                                                            Thread.currentThread().interrupt();
                                                            pq8Var.e(e4, z, i3);
                                                        }
                                                    } else {
                                                        pq8Var.e(e, z, i3);
                                                    }
                                                }
                                            }
                                        }
                                        pq8Var.e(e, z, i3);
                                    } else {
                                        int i4 = 3;
                                        int i5 = 29;
                                        while (true) {
                                            if (i5 >= 3) {
                                                try {
                                                    uq8.g("BillingClient", e69.k("trying subs apiVersion: ", i5));
                                                    i4 = bundle == null ? mf8Var.i(i5, packageName, "subs") : mf8Var.j(i5, packageName, "subs", bundle);
                                                    if (i4 == 0) {
                                                        uq8.g("BillingClient", e69.k("highestLevelSupportedForSubs: ", i5));
                                                    } else {
                                                        i5--;
                                                    }
                                                } catch (Exception e5) {
                                                    pq8Var.f(e5, z);
                                                }
                                            } else {
                                                i5 = 0;
                                            }
                                        }
                                        h30 h30Var4 = pq8Var.d;
                                        h30Var4.getClass();
                                        h30Var4.k = i5 >= 3;
                                        if (i5 < 3) {
                                            uq8.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                            i2 = 9;
                                        }
                                        for (int i6 = 29; i6 >= 3; i6--) {
                                            uq8.g("BillingClient", e69.k("trying inapp apiVersion: ", i6));
                                            i4 = bundle == null ? mf8Var.i(i6, packageName, "inapp") : mf8Var.j(i6, packageName, "inapp", bundle);
                                            if (i4 == 0) {
                                                h30Var4.l = i6;
                                                uq8.g("BillingClient", "mHighestLevelSupportedForInApp: " + i6);
                                                h30.p(h30Var4, h30Var4.l);
                                                if (h30Var4.l < 3) {
                                                    uq8.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                                    i2 = 36;
                                                }
                                                i = i2;
                                                h30.q(h30Var4, i4);
                                                if (i4 == 0) {
                                                    pq8Var.c(0, z);
                                                    pq8Var.d(pu8.i);
                                                } else {
                                                    z30 z30Var2 = pu8.b;
                                                    pq8Var.b(z30Var2, i, null, z, 0);
                                                    pq8Var.d(z30Var2);
                                                }
                                            }
                                        }
                                        h30.p(h30Var4, h30Var4.l);
                                        if (h30Var4.l < 3) {
                                            uq8.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                            i2 = 36;
                                        }
                                        i = i2;
                                        h30.q(h30Var4, i4);
                                        if (i4 == 0) {
                                            pq8Var.c(0, z);
                                            pq8Var.d(pu8.i);
                                        } else {
                                            z30 z30Var3 = pu8.b;
                                            pq8Var.b(z30Var3, i, null, z, 0);
                                            pq8Var.d(z30Var3);
                                        }
                                    }
                                } catch (Exception e6) {
                                    pq8Var.f(e6, z);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 4:
                return ob4.c.a(((ol9) this.b).g);
            case 5:
                return ob4.c.a(((m5a) this.b).a);
            default:
                return ob4.c.a(((v6a) this.b).g);
        }
    }
}
