package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.TetheringManager;
import android.net.TetheringManager$TetheringEventCallback;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ml3 extends zs1 {
    public final Context a;
    public final r80 b;
    public final TetheringManager c;
    public TetheringManager$TetheringEventCallback d;
    public boolean e;

    public ml3(Context context, r80 r80Var) {
        this.a = context;
        this.b = r80Var;
        this.c = Build.VERSION.SDK_INT >= 36 ? t90.d(context.getSystemService(t90.f())) : null;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter();
    }

    @Override // defpackage.zs1
    public final void b() {
        if (this.d == null || Build.VERSION.SDK_INT >= 36) {
            this.d = new kl3(this, 1);
            TetheringManager tetheringManager = this.c;
            if (tetheringManager != null) {
                Executor mainExecutor = this.a.getMainExecutor();
                TetheringManager$TetheringEventCallback tetheringManager$TetheringEventCallback = this.d;
                tetheringManager$TetheringEventCallback.getClass();
                tetheringManager.registerTetheringEventCallback(mainExecutor, tetheringManager$TetheringEventCallback);
            }
        }
    }

    @Override // defpackage.zs1
    public final void c() {
        TetheringManager$TetheringEventCallback tetheringManager$TetheringEventCallback;
        TetheringManager tetheringManager;
        if (Build.VERSION.SDK_INT >= 36 && (tetheringManager$TetheringEventCallback = this.d) != null && (tetheringManager = this.c) != null) {
            tetheringManager.unregisterTetheringEventCallback(tetheringManager$TetheringEventCallback);
        }
        this.d = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
