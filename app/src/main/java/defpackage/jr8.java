package defpackage;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jr8 extends f28 {
    public final pq8 e;
    public final Boolean f;
    public final int g;
    public final /* synthetic */ h30 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr8(h30 h30Var, pq8 pq8Var, Boolean bool, int i) {
        super("com.android.vending.billing.IInAppBillingInitializeCallback", 2);
        Objects.requireNonNull(h30Var);
        this.h = h30Var;
        this.e = pq8Var;
        this.f = bool;
        this.g = i;
    }

    @Override // defpackage.f28
    public final boolean e(Parcel parcel, int i) {
        fr8 ss8Var;
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) tj8.a(parcel);
        int iDataAvail = parcel.dataAvail();
        if (iDataAvail > 0) {
            throw new BadParcelableException(kq5.n("Parcel data not fully consumed, unread size: ", iDataAvail));
        }
        if (bundle == null) {
            uq8.h("BillingClient", "Response bundle is null.");
            h(this.e, pu8.h, 122, this.f.booleanValue(), null, this.g);
            return true;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            uq8.h("BillingClient", "Response bundle doesn't contain a response code");
            h(this.e, pu8.h, 129, this.f.booleanValue(), null, this.g);
            return true;
        }
        if (bundle.getInt("RESPONSE_CODE") != 0) {
            h(this.e, pu8.a(bundle.getString("DEBUG_MESSAGE", ""), bundle.getInt("RESPONSE_CODE")), 130, this.f.booleanValue(), kq5.n("Response code from Phonesky: ", bundle.getInt("RESPONSE_CODE")), this.g);
            return true;
        }
        if (!bundle.containsKey("BILLING_API_VERSION_KEY")) {
            uq8.h("BillingClient", "Billing API version not found in response bundle.");
            h(this.e, pu8.h, 128, this.f.booleanValue(), null, this.g);
            return true;
        }
        int i2 = bundle.getInt("BILLING_API_VERSION_KEY");
        h30 h30Var = this.h;
        h30.p(h30Var, i2);
        h30Var.k = i2 >= 3;
        Bundle bundle2 = bundle.getBundle("EXPERIMENT_VALUES_KEY");
        if (bundle2 != null) {
            try {
                bundle2.getBoolean("DELEGATION_API_ENABLED_KEY");
            } catch (Throwable th) {
                uq8.i("BillingClient", "Error reading EnableDelegationApi experiment flag: ".concat(bundle2.toString()), th);
            }
            try {
                bundle2.getLong("AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable th2) {
                uq8.i("BillingClient", "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th2);
            }
            try {
                f89.b = bundle2.getLong("AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY");
            } catch (Throwable th3) {
                uq8.i("BillingClient", "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: ".concat(bundle2.toString()), th3);
            }
            try {
                f89.c = bundle2.getInt("AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY");
            } catch (Throwable th4) {
                uq8.i("BillingClient", "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: ".concat(bundle2.toString()), th4);
            }
            try {
                f89.d = bundle2.getBoolean("ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK");
            } catch (Throwable th5) {
                uq8.i("BillingClient", "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: ".concat(bundle2.toString()), th5);
            }
        }
        Bundle bundle3 = bundle.getBundle("ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY");
        if (bundle3 != null) {
            Object[] objArrCopyOf = new Object[4];
            int i3 = 0;
            for (ux8 ux8Var : ux8.values()) {
                if (bundle3.getBoolean(ux8Var.name(), false)) {
                    int length = objArrCopyOf.length;
                    int i4 = i3 + 1;
                    int iE = m79.e(length, i4);
                    if (iE > length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iE);
                    }
                    objArrCopyOf[i3] = ux8Var;
                    i3 = i4;
                }
            }
            h30 h30Var2 = this.h;
            if (i3 == 0) {
                ss8Var = ls8.d0;
            } else if (i3 != 1) {
                ss8Var = fr8.m(i3, objArrCopyOf);
                ss8Var.size();
            } else {
                Object obj = objArrCopyOf[0];
                Objects.requireNonNull(obj);
                ss8Var = new ss8(obj);
            }
            h30Var2.z = ss8Var;
            if (h30Var2.f != null) {
                h30Var2.f.g = h30Var2.z;
            }
        }
        h30 h30Var3 = this.h;
        if (h30Var3.l < 3) {
            uq8.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
            h(this.e, pu8.b, 36, this.f.booleanValue(), null, this.g);
        } else {
            pq8 pq8Var = this.e;
            Boolean bool = this.f;
            int i5 = this.g;
            boolean zBooleanValue = bool.booleanValue();
            h30.q(h30Var3, 0);
            synchronized (h30Var3.a) {
                try {
                    if (h30Var3.b != 3) {
                        pq8Var.c(i5, zBooleanValue);
                        pq8Var.d(pu8.i);
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }
        return true;
    }

    public final void h(pq8 pq8Var, z30 z30Var, int i, boolean z, String str, int i2) {
        this.h.C(0);
        pq8Var.b(z30Var, i, str, z, i2);
        pq8Var.d(z30Var);
    }
}
