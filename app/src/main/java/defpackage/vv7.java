package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vv7 extends BroadcastReceiver {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ cv5 b;
    public final /* synthetic */ xv7 c;

    public vv7(xv7 xv7Var, cv5 cv5Var) {
        this.c = xv7Var;
        this.b = cv5Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = this.a;
        xv7 xv7Var = this.c;
        cv5 cv5Var = this.b;
        context.getClass();
        intent.getClass();
        switch (i) {
            case 0:
                wv7.z(cv5Var, xv7Var);
                break;
            default:
                if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
                    cv5Var.c(Integer.valueOf(xv7Var.b.getRingerMode()));
                }
                break;
        }
    }

    public vv7(cv5 cv5Var, xv7 xv7Var) {
        this.b = cv5Var;
        this.c = xv7Var;
    }
}
