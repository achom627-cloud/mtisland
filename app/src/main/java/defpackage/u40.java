package defpackage;

import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u40 extends zs1 {
    public final s80 a;
    public String c;
    public long d;
    public final LinkedHashSet b = new LinkedHashSet();
    public final Handler e = new Handler(Looper.getMainLooper());

    public u40(s80 s80Var) {
        this.a = s80Var;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED");
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            if (action.equals("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED") || action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED") || action.equals("android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED") || action.equals("android.bluetooth.action.LE_AUDIO_CONNECTION_STATE_CHANGED")) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                String address = null;
                if (bluetoothDevice != null) {
                    try {
                        address = bluetoothDevice.getAddress();
                    } catch (SecurityException unused) {
                    }
                }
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
                    } catch (SecurityException unused2) {
                    }
                }
                int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                LinkedHashSet linkedHashSet = this.b;
                if (intExtra == 0) {
                    if (address != null) {
                        linkedHashSet.remove(address);
                        return;
                    }
                    return;
                }
                if (intExtra == 2 && intExtra2 != 2) {
                    if (address == null || !linkedHashSet.contains(address)) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (address == null || !address.equals(this.c) || jElapsedRealtime - this.d >= 3000) {
                            this.c = address;
                            this.d = jElapsedRealtime;
                            if (address != null) {
                                linkedHashSet.add(address);
                            }
                            this.e.postDelayed(new kd(3, this, bluetoothDevice), 800L);
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // defpackage.zs1
    public final void b() {
    }

    @Override // defpackage.zs1
    public final void c() {
    }
}
