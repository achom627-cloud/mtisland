package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kt4 extends zs1 {
    public final Context a;
    public final boolean b;
    public final x83 c;
    public Boolean d;
    public final v70 e = new v70(this, new Handler(Looper.getMainLooper()), 1);

    public kt4(Context context, boolean z, x83 x83Var) {
        this.a = context;
        this.b = z;
        this.c = x83Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter();
    }

    @Override // defpackage.zs1
    public final void b() {
        Context context = this.a;
        this.d = po8.e(context);
        context.getContentResolver().registerContentObserver(Settings.Global.CONTENT_URI, true, this.e);
    }

    @Override // defpackage.zs1
    public final void c() {
        this.a.getContentResolver().unregisterContentObserver(this.e);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
