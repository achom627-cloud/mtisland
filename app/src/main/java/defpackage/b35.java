package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b35 extends y93 implements z83 {
    public static final b35 b0 = new b35(1, ym1.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);

    @Override // defpackage.z83
    public final Object n(Object obj) {
        Context applicationContext = ((Context) obj).getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && jz9.a(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                return new xm1(connectivityManager);
            } catch (Exception unused) {
            }
        }
        return wm1.a;
    }
}
