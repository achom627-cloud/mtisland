package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yf2 extends zs1 {
    public final r80 a;

    public yf2(r80 r80Var) {
        this.a = r80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter("android.app.action.INTERRUPTION_FILTER_CHANGED");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null) {
            if (oz3.d(intent != null ? intent.getAction() : null, "android.app.action.INTERRUPTION_FILTER_CHANGED")) {
                int currentInterruptionFilter = ((NotificationManager) context.getSystemService(NotificationManager.class)).getCurrentInterruptionFilter();
                if (currentInterruptionFilter == 2 || currentInterruptionFilter == 3 || currentInterruptionFilter == 4) {
                    this.a.c();
                }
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
