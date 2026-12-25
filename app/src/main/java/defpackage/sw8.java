package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sw8 extends BroadcastReceiver {
    public z30 a;
    public boolean b = false;
    public final iu8 c;

    public sw8(i58 i58Var) {
        this.c = i58Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            uq8.h("ProxyBillingReceiver", "Null intent!");
            return;
        }
        uq8.g("ProxyBillingReceiver", "Received intent action: ".concat(String.valueOf(intent.getAction())));
        boolean zEquals = Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
        iu8 iu8Var = this.c;
        if (zEquals) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                uq8.h("ProxyBillingReceiver", "Missing RESPONSE_CODE in intent.");
                if (iu8Var != null) {
                    ((i58) iu8Var).r(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            y30 y30VarA = z30.a();
            y30VarA.U = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("DEBUG_MESSAGE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            y30VarA.W = stringExtra;
            z30 z30VarR = y30VarA.r();
            this.a = z30VarR;
            if (iu8Var != null) {
                ((i58) iu8Var).r(z30VarR, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            uq8.h("ProxyBillingReceiver", "Unexpected broadcast action: ".concat(String.valueOf(intent.getAction())));
            return;
        }
        this.b = true;
        if (iu8Var != null) {
            long longExtra = intent.getLongExtra("billingClientTransactionId", 0L);
            i58 i58Var = (i58) iu8Var;
            try {
                vd9 vd9VarO = fe9.o();
                vd9VarO.b();
                fe9.t((fe9) vd9VarO.V, 4);
                pd9 pd9Var = pd9.a0;
                vd9VarO.b();
                fe9.p((fe9) vd9VarO.V, pd9Var);
                fe9 fe9Var = (fe9) vd9VarO.a();
                mg9 mg9VarQ = tg9.q();
                qe9 qe9Var = (qe9) i58Var.U;
                if (longExtra != 0) {
                    je9 je9Var = (je9) qe9Var.l();
                    je9Var.e(longExtra);
                    qe9Var = (qe9) je9Var.a();
                }
                mg9VarQ.c(qe9Var);
                mg9VarQ.b();
                tg9.u((tg9) mg9VarQ.V, fe9Var);
                ((kl0) i58Var.V).q((tg9) mg9VarQ.a());
            } catch (Throwable th) {
                uq8.i("BillingLogger", "Unable to log.", th);
            }
        }
    }
}
