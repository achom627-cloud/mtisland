package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wx7 extends zs1 {
    public final r80 a;
    public final ConnectivityManager b;
    public ux7 c;

    public wx7(Context context, r80 r80Var) {
        this.a = r80Var;
        Object systemService = context.getSystemService("connectivity");
        systemService.getClass();
        this.b = (ConnectivityManager) systemService;
    }

    @Override // defpackage.zs1
    public final IntentFilter a() {
        return new IntentFilter();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    @Override // defpackage.zs1
    public final void b() {
        boolean zBooleanValue;
        gc7 gc7Var = new gc7(11, this);
        ConnectivityManager connectivityManager = this.b;
        connectivityManager.getClass();
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(1).build();
        f26 f26Var = new f26();
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            zBooleanValue = false;
        } else {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            Boolean boolValueOf = networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(1)) : null;
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            } else {
                zBooleanValue = false;
            }
        }
        f26Var.U = zBooleanValue;
        ux7 ux7Var = new ux7(f26Var, gc7Var, 1);
        connectivityManager.registerNetworkCallback(networkRequestBuild, ux7Var);
        this.c = ux7Var;
    }

    @Override // defpackage.zs1
    public final void c() {
        ux7 ux7Var = this.c;
        if (ux7Var != null) {
            this.b.unregisterNetworkCallback(ux7Var);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
    }
}
