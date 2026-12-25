package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tv7 extends zs1 {
    public final s80 a;
    public final AudioManager b;
    public int c;

    public tv7(Context context, s80 s80Var) {
        this.a = s80Var;
        Object systemService = context.getSystemService("audio");
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        this.b = audioManager;
        this.c = audioManager.getRingerMode();
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
        return intentFilter;
    }

    @Override // defpackage.zs1
    public final void b() {
        this.c = this.b.getRingerMode();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (oz3.d(intent != null ? intent.getAction() : null, "android.media.RINGER_MODE_CHANGED")) {
            int ringerMode = this.b.getRingerMode();
            if (this.c != ringerMode) {
                this.a.n(Integer.valueOf(ringerMode));
            }
            this.c = ringerMode;
        }
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
