package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class od7 extends zs1 {
    public final s80 a;
    public int b = -1;

    public od7(s80 s80Var) {
        this.a = s80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        if (oz3.d(intent != null ? intent.getAction() : null, "android.intent.action.CONFIGURATION_CHANGED")) {
            int i = context.getResources().getConfiguration().uiMode & 48;
            int i2 = this.b;
            if (i2 == -1) {
                this.b = i;
            } else if (i2 != i) {
                this.b = i;
                this.a.n(Boolean.valueOf(i == 32));
            }
        }
    }

    @Override // defpackage.zs1
    public final void b() {
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
