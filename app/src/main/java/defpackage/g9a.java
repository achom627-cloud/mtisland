package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g9a {
    public static final int a(int i, k84 k84Var, Object obj) {
        int iE;
        return (obj == null || k84Var.a() == 0 || (i < k84Var.a() && obj.equals(k84Var.b(i))) || (iE = k84Var.e(obj)) == -1) ? i : iE;
    }

    public static final x83 b(ji4 ji4Var, float f, hs4 hs4Var, ra3 ra3Var, int i, int i2) {
        ji4 ji4Var2;
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        hs4 hs4Var2 = (i2 & 4) != 0 ? null : hs4Var;
        zh4 zh4VarE = t18.e(ra3Var);
        Float fValueOf = Float.valueOf(f2);
        Integer numValueOf = hs4Var2 != null ? Integer.valueOf(hs4Var2.a) : null;
        boolean z = true;
        boolean zH = ra3Var.h(ji4Var) | ra3Var.f(zh4VarE) | ((((i & 112) ^ 48) > 32 && ra3Var.c(f2)) || (i & 48) == 32);
        if ((((i & 896) ^ 384) <= 256 || !ra3Var.f(hs4Var2)) && (i & 384) != 256) {
            z = false;
        }
        boolean z2 = zH | z;
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (z2 || objO == obj) {
            ji4Var2 = ji4Var;
            Object xjVar = new xj(ji4Var2, zh4VarE, f2, hs4Var2, (rp1) null, 1);
            ra3Var.k0(xjVar);
            objO = xjVar;
        } else {
            ji4Var2 = ji4Var;
        }
        f79.e(ji4Var2, fValueOf, numValueOf, (n93) objO, ra3Var);
        boolean zF = ra3Var.f(zh4VarE);
        Object objO2 = ra3Var.O();
        if (zF || objO2 == obj) {
            objO2 = new rd0(zh4VarE, 0);
            ra3Var.k0(objO2);
        }
        return (x83) objO2;
    }

    public static void c(PendingIntent pendingIntent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            pendingIntent.send();
            return;
        }
        try {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            if (i >= 36) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(activityOptionsMakeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }
}
