package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b9a extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ tc2 c;

    public b9a(tc2 tc2Var, boolean z) {
        this.c = tc2Var;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context) {
        if (!this.a) {
            uq8.h("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.a = false;
        }
    }

    public final void c(Bundle bundle, z30 z30Var, int i, pd9 pd9Var, long j, boolean z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            tc2 tc2Var = this.c;
            if (byteArray != null) {
                ((i58) ((iu8) tc2Var.d)).l(tb9.s(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD")), j, z);
            } else {
                ((i58) ((iu8) tc2Var.d)).l(gu8.b(23, i, z30Var, null, pd9Var), j, z);
            }
        } catch (Throwable unused) {
            uq8.h("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        pd9 pd9Var;
        z30 z30VarE;
        long j;
        z30 z30Var;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        pd9 pd9Var2 = pd9.X;
        pd9 pd9Var3 = pd9.W;
        pd9 pd9Var4 = pd9.Y;
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    pd9Var = pd9Var4;
                } else {
                    pd9Var = pd9.V;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                pd9Var = pd9Var2;
            } else {
                pd9Var = pd9.V;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            pd9Var = pd9Var3;
        } else {
            pd9Var = pd9.V;
        }
        int i = (pd9Var.equals(pd9Var2) || pd9Var.equals(pd9Var4)) ? 2 : pd9Var.equals(pd9Var3) ? 32 : 1;
        Bundle extras = intent.getExtras();
        tc2 tc2Var = this.c;
        if (extras == null) {
            uq8.h("BillingBroadcastManager", "Bundle is null.");
            iu8 iu8Var = (iu8) tc2Var.d;
            z30 z30Var2 = pu8.h;
            ((i58) iu8Var).f(gu8.b(11, i, z30Var2, null, pd9Var));
            i86 i86Var = (i86) tc2Var.c;
            if (i86Var != null) {
                i86Var.r(z30Var2, null);
                return;
            }
            return;
        }
        if (i == 2) {
            int i2 = uq8.a;
            y30 y30VarA = z30.a();
            y30VarA.U = uq8.a("BillingBroadcastManager", intent.getExtras());
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                uq8.h("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    uq8.g("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        uq8.h("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                    y30VarA.V = iIntValue;
                    y30VarA.W = uq8.f("BillingBroadcastManager", intent.getExtras());
                    z30VarE = y30VarA.r();
                }
            }
            iIntValue = 0;
            y30VarA.V = iIntValue;
            y30VarA.W = uq8.f("BillingBroadcastManager", intent.getExtras());
            z30VarE = y30VarA.r();
        } else {
            z30VarE = uq8.e(intent, "BillingBroadcastManager");
        }
        long j2 = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!pd9Var.equals(pd9Var3) && !pd9Var.equals(pd9Var2)) {
            if (pd9Var.equals(pd9Var4)) {
                if (z30VarE.a != 0) {
                    c(extras, z30VarE, i, pd9Var, j2, z);
                    i86 i86Var2 = (i86) tc2Var.c;
                    kq8 kq8Var = wq8.V;
                    i86Var2.r(z30VarE, sr8.Y);
                    return;
                }
                tc2Var.getClass();
                uq8.h("BillingBroadcastManager", "No valid alternative billing listener is registered.");
                iu8 iu8Var2 = (iu8) tc2Var.d;
                z30 z30Var3 = pu8.h;
                ((i58) iu8Var2).l(gu8.b(141, i, z30Var3, null, pd9Var), j2, z);
                i86 i86Var3 = (i86) tc2Var.c;
                kq8 kq8Var2 = wq8.V;
                i86Var3.r(z30Var3, sr8.Y);
                return;
            }
            return;
        }
        fr8 fr8Var = (fr8) tc2Var.g;
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            j = 0;
            hy5 hy5VarJ = uq8.j(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"), fr8Var);
            if (hy5VarJ == null) {
                uq8.g("BillingHelper", "Couldn't find single purchase data as well.");
                arrayList = null;
            } else {
                arrayList.add(hy5VarJ);
            }
        } else {
            j = 0;
            uq8.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
            for (int i3 = 0; i3 < stringArrayList.size() && i3 < stringArrayList2.size(); i3++) {
                hy5 hy5VarJ2 = uq8.j(stringArrayList.get(i3), stringArrayList2.get(i3), fr8Var);
                if (hy5VarJ2 != null) {
                    arrayList.add(hy5VarJ2);
                }
            }
        }
        if (z30VarE.a == 0) {
            iu8 iu8Var3 = (iu8) tc2Var.d;
            hc9 hc9VarC = gu8.c(i, pd9Var);
            i58 i58Var = (i58) iu8Var3;
            i58Var.getClass();
            try {
                ac9 ac9Var = (ac9) hc9VarC.l();
                rf9 rf9Var = (rf9) hc9VarC.q().l();
                rf9Var.b();
                ig9.p((ig9) rf9Var.V, z);
                ac9Var.b();
                hc9.s((hc9) ac9Var.V, (ig9) rf9Var.a());
                hc9 hc9Var = (hc9) ac9Var.a();
                qe9 qe9Var = (qe9) i58Var.U;
                if (j2 != j) {
                    je9 je9Var = (je9) qe9Var.l();
                    je9Var.e(j2);
                    qe9Var = (qe9) je9Var.a();
                }
                i58Var.w(hc9Var, qe9Var);
            } catch (Throwable th) {
                uq8.i("BillingLogger", "Unable to log.", th);
            }
            z30Var = z30VarE;
        } else {
            z30Var = z30VarE;
            c(extras, z30Var, i, pd9Var, j2, z);
        }
        ((i86) tc2Var.c).r(z30Var, arrayList);
    }
}
