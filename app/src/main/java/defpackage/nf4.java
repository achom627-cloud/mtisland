package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nf4 extends zs1 {
    public final Context a;
    public final r80 b;
    public boolean c;

    public nf4(Context context, r80 r80Var) {
        this.a = context;
        this.b = r80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter("android.location.MODE_CHANGED");
    }

    @Override // defpackage.zs1
    public final void b() {
        this.c = vaa.b(this.a);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null) {
            if (oz3.d(intent != null ? intent.getAction() : null, "android.location.MODE_CHANGED")) {
                boolean zB = vaa.b(context);
                if (!zB && this.c) {
                    this.b.c();
                }
                this.c = zB;
            }
        }
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
