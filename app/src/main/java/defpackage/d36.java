package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class d36 extends e67 implements n93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ Context b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d36(Context context, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = context;
        this.Z = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((d36) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((d36) v((rp1) obj2, (cv5) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Context context = this.b0;
        switch (i) {
            case 0:
                d36 d36Var = new d36(context, this.Z, rp1Var);
                d36Var.a0 = obj;
                return d36Var;
            default:
                d36 d36Var2 = new d36(context, rp1Var);
                d36Var2.a0 = obj;
                return d36Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object g66Var;
        int i = this.Y;
        Context context = this.b0;
        switch (i) {
            case 0:
                fy9.e(obj);
                int i2 = this.Z;
                try {
                    context.getClass();
                    g66Var = kw9.a(context, i2);
                    break;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                Throwable thA = j66.a(g66Var);
                if (thA != null) {
                    Log.e("SecureLottie", "Failed to load Lottie " + i2, thA);
                }
                if (g66Var instanceof g66) {
                    return null;
                }
                return g66Var;
            default:
                cv5 cv5Var = (cv5) this.a0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                    so soVar = new so(2, cv5Var);
                    Intent intentRegisterReceiver = context.registerReceiver(soVar, intentFilter);
                    if (intentRegisterReceiver != null) {
                        int intExtra = intentRegisterReceiver.getIntExtra("status", 1);
                        cv5Var.Z.c(Boolean.valueOf(intExtra == 2 || intExtra == 5));
                    }
                    ga5 ga5Var = new ga5(28, context, soVar);
                    this.a0 = null;
                    this.Z = 1;
                    Object objD = es9.d(cv5Var, ga5Var, this);
                    hr1 hr1Var = hr1.U;
                    if (objD == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d36(Context context, rp1 rp1Var) {
        super(2, rp1Var);
        this.b0 = context;
    }
}
