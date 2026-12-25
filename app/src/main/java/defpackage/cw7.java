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
public final class cw7 extends zs1 {
    public final r80 a;
    public final ConnectivityManager b;
    public zv7 c;
    public boolean d;
    public final Handler e;
    public bw7 f;

    public cw7(Context context, r80 r80Var) {
        this.a = r80Var;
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
        this.c = new zv7(this, 1);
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
        bw7 bw7Var = this.f;
        if (bw7Var != null) {
            this.e.removeCallbacks(bw7Var);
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
            this.a.c();
        }
    }

    public final void e() {
        bw7 bw7Var = this.f;
        Handler handler = this.e;
        if (bw7Var != null) {
            handler.removeCallbacks(bw7Var);
        }
        bw7 bw7Var2 = new bw7(this, 0);
        this.f = bw7Var2;
        handler.postDelayed(bw7Var2, 300L);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
