package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.os.BatteryManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sq7 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public Object b;
    public final Object c;

    public /* synthetic */ sq7(int i, oy4 oy4Var, Object obj) {
        this.a = i;
        this.b = obj;
        this.c = oy4Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ba1 ba1Var;
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                BatteryManager batteryManager = (BatteryManager) this.b;
                context.getClass();
                intent.getClass();
                int intExtra = intent.getIntExtra("level", -1);
                int intExtra2 = intent.getIntExtra("scale", -1);
                int i2 = (intExtra < 0 || intExtra2 <= 0) ? 0 : (int) ((intExtra * 100.0f) / intExtra2);
                int intExtra3 = intent.getIntExtra("voltage", -1);
                float f = intExtra3 / 1000.0f;
                int intProperty = batteryManager.getIntProperty(2);
                double dAbs = (intExtra3 <= 0 || intProperty == Integer.MIN_VALUE) ? 0.0d : (Math.abs(intProperty) / 1000000.0d) * ((double) f);
                float intExtra4 = intent.getIntExtra("temperature", -1) / 10.0f;
                long jComputeChargeTimeRemaining = batteryManager.computeChargeTimeRemaining();
                int intExtra5 = intent.getIntExtra("plugged", -1);
                if (intExtra5 == 1) {
                    ba1Var = ba1.V;
                } else if (intExtra5 == 2) {
                    ba1Var = ba1.W;
                } else if (intExtra5 != 4) {
                    ba1Var = intent.getIntExtra("status", -1) == 5 ? ba1.Y : ba1.U;
                } else {
                    ba1Var = ba1.X;
                }
                ((oy4) obj).setValue(new u20(ba1Var, i2, f, intExtra4, intProperty, dAbs, jComputeChargeTimeRemaining));
                return;
            case 1:
                if (oz3.d(intent != null ? intent.getAction() : null, "android.media.RINGER_MODE_CHANGED")) {
                    ((gi5) obj).i(((AudioManager) this.b).getRingerMode());
                    return;
                }
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    Object obj2 = ((e26) obj).W;
                    throw null;
                }
                return;
        }
    }

    public sq7(e26 e26Var) {
        this.a = 2;
        this.c = e26Var;
    }
}
