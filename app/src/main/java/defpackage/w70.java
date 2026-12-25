package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w70 extends zs1 {
    public final s80 a;
    public final ContentResolver b;
    public final v70 c = new v70(this, new Handler(Looper.getMainLooper()), 0);

    public w70(Context context, s80 s80Var) {
        this.a = s80Var;
        this.b = context.getContentResolver();
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter();
    }

    @Override // defpackage.zs1
    public final void b() {
        this.b.registerContentObserver(Settings.System.getUriFor("screen_brightness_mode"), false, this.c);
    }

    @Override // defpackage.zs1
    public final void c() {
        this.b.unregisterContentObserver(this.c);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
