package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qb3 extends zs1 {
    public static final /* synthetic */ int b = 0;
    public final s80 a;

    public qb3(s80 s80Var) {
        this.a = s80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("mtcapsule.action.longpress");
        intentFilter.addAction("mtcapsule.action.doubletap");
        intentFilter.addAction("mtcapsule.action.swipeleft");
        intentFilter.addAction("mtcapsule.action.swiperight");
        intentFilter.addAction("mtcapsule.action.tap");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        boolean zD = oz3.d(action, "mtcapsule.action.tap");
        s80 s80Var = this.a;
        if (zD) {
            if (s80Var != null) {
                s80Var.n(j21.U);
                return;
            }
            return;
        }
        if (oz3.d(action, "mtcapsule.action.longpress")) {
            if (s80Var != null) {
                s80Var.n(j21.V);
            }
        } else if (oz3.d(action, "mtcapsule.action.doubletap")) {
            if (s80Var != null) {
                s80Var.n(j21.W);
            }
        } else if (oz3.d(action, "mtcapsule.action.swipeleft")) {
            if (s80Var != null) {
                s80Var.n(j21.Y);
            }
        } else {
            if (!oz3.d(action, "mtcapsule.action.swiperight") || s80Var == null) {
                return;
            }
            s80Var.n(j21.Z);
        }
    }

    @Override // defpackage.zs1
    public final void b() {
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
