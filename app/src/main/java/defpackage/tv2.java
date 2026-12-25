package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tv2 extends zs1 {
    public final s80 a;

    public tv2(s80 s80Var) {
        this.a = s80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("mtcapsule.action.testevent");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        rv2 rv2Var;
        s80 s80Var;
        if (!oz3.d(intent != null ? intent.getAction() : null, "mtcapsule.action.testevent") || (rv2Var = (rv2) df1.I(intent.getIntExtra("notification_type", -1), rv2.D0)) == null || (s80Var = this.a) == null) {
            return;
        }
        s80Var.n(rv2Var);
    }

    @Override // defpackage.zs1
    public final void b() {
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
