package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aw7 extends zs1 {
    public final q80 a;
    public final ConnectivityManager b;
    public zv7 c;
    public boolean d;
    public final Handler e;
    public yv7 f;

    public aw7(Context context, q80 q80Var) {
        this.a = q80Var;
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        this.b = (ConnectivityManager) systemService;
        this.e = new Handler(Looper.getMainLooper());
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter();
    }

    @Override // defpackage.zs1
    public final void b() {
        if (this.c != null) {
            return;
        }
        this.c = new zv7(this, 0);
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().removeCapability(15).build();
        zv7 zv7Var = this.c;
        zv7Var.getClass();
        this.b.registerNetworkCallback(networkRequestBuild, zv7Var);
        e();
    }

    @Override // defpackage.zs1
    public final void c() {
        zv7 zv7Var = this.c;
        if (zv7Var != null) {
            this.b.unregisterNetworkCallback(zv7Var);
        }
        this.c = null;
        yv7 yv7Var = this.f;
        if (yv7Var != null) {
            this.e.removeCallbacks(yv7Var);
        }
        this.d = false;
    }

    public final void d() {
        ConnectivityManager connectivityManager = this.b;
        Network[] allNetworks = connectivityManager.getAllNetworks();
        allNetworks.getClass();
        boolean z = false;
        for (Network network : allNetworks) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            Log.d("VPN", "caps=" + networkCapabilities);
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                z = true;
                break;
            }
        }
        if (z == this.d) {
            return;
        }
        this.d = z;
        Log.d("VPN", "VPN changed=" + z);
        if (z) {
            return;
        }
        this.a.c();
    }

    public final void e() {
        yv7 yv7Var = this.f;
        Handler handler = this.e;
        if (yv7Var != null) {
            handler.removeCallbacks(yv7Var);
        }
        yv7 yv7Var2 = new yv7(this, 0);
        this.f = yv7Var2;
        handler.postDelayed(yv7Var2, 300L);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
