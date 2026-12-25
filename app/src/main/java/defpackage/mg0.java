package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mg0 implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ mg0(qg0 qg0Var, pg0 pg0Var, z46 z46Var, int i) {
        this.U = 0;
        this.W = qg0Var;
        this.X = z46Var;
        this.V = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        Object obj = this.X;
        int i2 = this.V;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                ((qg0) obj2).d(pg0.c((z46) obj), i2);
                break;
            case 1:
                ti1 ti1Var = (ti1) obj2;
                Serializable serializable = (Serializable) ((i86) obj).V;
                String str = (String) ti1Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    f4 f4Var = (f4) ti1Var.e.get(str);
                    if ((f4Var != null ? f4Var.a : null) != null) {
                        a4 a4Var = f4Var.a;
                        if (ti1Var.d.remove(str)) {
                            a4Var.a(serializable);
                        }
                    } else {
                        ti1Var.g.remove(str);
                        ti1Var.f.put(str, serializable);
                    }
                    break;
                }
                break;
            case 2:
                ((ti1) obj2).a(i2, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            default:
                ((lv5) ((tc2) obj2).c).n(i2, obj);
                break;
        }
    }

    public /* synthetic */ mg0(Object obj, int i, Object obj2, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = i;
        this.X = obj2;
    }
}
