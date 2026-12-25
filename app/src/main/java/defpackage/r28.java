package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r28 {
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ int a;

    public sm a(Context context, Looper looper, xo xoVar, Object obj, df3 df3Var, ef3 ef3Var) {
        int i = this.a;
        switch (i) {
            case 0:
                xoVar.getClass();
                Integer num = (Integer) xoVar.f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new ps6(context, looper, xoVar, bundle, df3Var, ef3Var);
            case 1:
                throw uq1.g(obj);
            default:
                w28 w28Var = (w28) df3Var;
                w28 w28Var2 = (w28) ef3Var;
                switch (i) {
                    case 2:
                        return new w38(context, looper, xoVar, (x87) obj, w28Var, w28Var2);
                    case 3:
                        return new b48(context, looper, 308, xoVar, w28Var, w28Var2);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
        }
    }
}
