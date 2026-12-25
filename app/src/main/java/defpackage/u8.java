package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u8 extends zs1 {
    public final r80 a;

    public u8(r80 r80Var) {
        this.a = r80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!oz3.d(intent != null ? intent.getAction() : null, "android.intent.action.AIRPLANE_MODE") || intent.getBooleanExtra("state", false)) {
            return;
        }
        this.a.c();
    }

    @Override // defpackage.zs1
    public final void b() {
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
