package defpackage;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w40 extends zs1 {
    public final r80 a;
    public String b;
    public long c;
    public final LinkedHashSet d = new LinkedHashSet();

    public w40(r80 r80Var) {
        this.a = r80Var;
    }

    public static boolean d(w40 w40Var, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (str.equals(w40Var.b) && jElapsedRealtime - w40Var.c < 3000) {
            return true;
        }
        w40Var.b = str;
        w40Var.c = jElapsedRealtime;
        return false;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED");
        return intentFilter;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        if (context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        if (action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED") || action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") || action.equals("android.bluetooth.adapter.action.STATE_CHANGED") || action.equals("android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED") || action.equals("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED")) {
            int iHashCode = action.hashCode();
            r80 r80Var = this.a;
            LinkedHashSet linkedHashSet = this.d;
            switch (iHashCode) {
                case -1765714821:
                    if (!action.equals("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED")) {
                        return;
                    }
                    break;
                case -1530327060:
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED") && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1) == 10 && !linkedHashSet.isEmpty()) {
                        linkedHashSet.clear();
                        if (d(this, "adapter_off")) {
                            return;
                        }
                        r80Var.c();
                        return;
                    }
                    return;
                case -612790895:
                    if (!action.equals("android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED")) {
                        return;
                    }
                    break;
                case 545516589:
                    if (!action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        return;
                    }
                    break;
                case 1244161670:
                    if (!action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            if (bluetoothDevice != null) {
                try {
                    BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
                    if (bluetoothClass != null) {
                        int majorDeviceClass = bluetoothClass.getMajorDeviceClass();
                        int deviceClass = bluetoothClass.getDeviceClass();
                        if (majorDeviceClass != 1024 && deviceClass != 1028 && deviceClass != 1048 && deviceClass != 1044 && deviceClass != 1056) {
                            return;
                        }
                    }
                } catch (SecurityException unused) {
                }
            }
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
            int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
            String address = null;
            if (bluetoothDevice != null) {
                try {
                    address = bluetoothDevice.getAddress();
                } catch (SecurityException unused2) {
                }
            }
            if (address == null) {
                return;
            }
            String strL = hi0.l(action, "_", address);
            if (intExtra != 0) {
                if (intExtra != 2) {
                    return;
                }
                linkedHashSet.add(strL);
            } else {
                if (intExtra2 == 0 || !linkedHashSet.remove(strL) || d(this, "disc_".concat(strL))) {
                    return;
                }
                r80Var.c();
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
