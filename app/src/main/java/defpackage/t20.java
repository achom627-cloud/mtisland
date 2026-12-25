package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class t20 extends zs1 {
    public final r80 a;
    public boolean b;
    public int c = 100;
    public boolean d = true;

    public t20(r80 r80Var) {
        this.a = r80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        return intentFilter;
    }

    @Override // defpackage.zs1
    public final void b() {
        this.d = true;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra < 0 || intExtra2 <= 0) {
            return;
        }
        int i = (int) ((intExtra / intExtra2) * 100.0f);
        boolean z = intent.getIntExtra("plugged", 0) != 0;
        boolean z2 = i >= this.c;
        if (this.d || isInitialStickyBroadcast()) {
            this.d = false;
            this.b = z2;
            return;
        }
        if (z2 && z && !this.b) {
            this.b = true;
            this.a.c();
        }
        if (i < this.c - 2) {
            this.b = false;
        }
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
