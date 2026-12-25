package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ed6 extends zs1 {
    public final s80 a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public Boolean c;
    public Boolean d;

    public ed6(s80 s80Var) {
        this.a = s80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        return intentFilter;
    }

    public final void d(Context context) {
        Handler handler = this.b;
        handler.removeCallbacksAndMessages(null);
        Iterator it = qz8.l(0L, 100L, 300L, 700L, 1500L).iterator();
        while (it.hasNext()) {
            handler.postDelayed(new yc6(0, this, context), ((Number) it.next()).longValue());
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -2128145023:
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        Boolean bool = this.c;
                        Boolean bool2 = Boolean.FALSE;
                        if (!oz3.d(bool, bool2)) {
                            this.c = bool2;
                            this.a.n(ad6.a);
                        }
                        d(context);
                        break;
                    }
                    break;
                case -1454123155:
                    if (action.equals("android.intent.action.SCREEN_ON")) {
                        d(context);
                    }
                    break;
                case 823795052:
                    if (action.equals("android.intent.action.USER_PRESENT")) {
                        d(context);
                        break;
                    }
                    break;
                case 833559602:
                    if (action.equals("android.intent.action.USER_UNLOCKED")) {
                        d(context);
                        break;
                    }
                    break;
                case 870701415:
                    if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
                        d(context);
                        break;
                    }
                    break;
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
