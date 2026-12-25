package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k86 extends zs1 {
    public final Context a;
    public final r80 b;
    public boolean c;
    public boolean d;
    public final v70 e = new v70(this, new Handler(Looper.getMainLooper()), 2);

    public k86(Context context, r80 r80Var) {
        this.a = context;
        this.b = r80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter();
    }

    @Override // defpackage.zs1
    public final void b() {
        if (this.c) {
            return;
        }
        Context context = this.a;
        this.d = Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) == 1;
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, this.e);
        this.c = true;
    }

    @Override // defpackage.zs1
    public final void c() {
        if (this.c) {
            this.a.getContentResolver().unregisterContentObserver(this.e);
            this.c = false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
