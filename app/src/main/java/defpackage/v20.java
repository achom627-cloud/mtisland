package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v20 extends zs1 {
    public final Context a;
    public final r80 b;
    public Boolean c;

    public v20(Context context, r80 r80Var) {
        this.a = context;
        this.b = r80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED");
    }

    @Override // defpackage.zs1
    public final void b() {
        this.c = Boolean.valueOf(s5a.c(this.a));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null) {
            if (oz3.d(intent != null ? intent.getAction() : null, "android.os.action.POWER_SAVE_MODE_CHANGED")) {
                boolean zC = s5a.c(context);
                Boolean bool = this.c;
                this.c = Boolean.valueOf(zC);
                if (zC || !oz3.d(bool, Boolean.TRUE)) {
                    return;
                }
                this.b.c();
            }
        }
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
