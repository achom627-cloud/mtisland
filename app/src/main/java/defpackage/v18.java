package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v18 {
    public final z18 a;

    public v18(z18 z18Var) {
        this.a = z18Var;
    }

    public final w5a a(i28 i28Var) {
        int i;
        z18 z18Var = this.a;
        r18 r18Var = z18Var.e;
        if (r18Var == null) {
            return u8a.b(new ny3(-2, null));
        }
        Context context = z18Var.c;
        m28 m28Var = u18.a;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.android.vending", 64);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            i = (applicationInfo != null && applicationInfo.enabled && u18.a(packageInfo.signatures)) ? packageInfo.versionCode : 0;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (i < 82380000) {
            return u8a.b(new ny3(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(i28Var.a, 10);
            z18Var.a.a("requestIntegrityToken(%s)", i28Var);
            p87 p87Var = new p87();
            r18Var.a().post(new p28(r18Var, p87Var, p87Var, new x18(z18Var, p87Var, bArrDecode, p87Var, i28Var)));
            return p87Var.a;
        } catch (IllegalArgumentException e) {
            return u8a.b(new ny3(-13, e));
        }
    }
}
