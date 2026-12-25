package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import com.pryshedko.mtisland.service.NotificationService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa9 {
    public static final qg a = new qg(3);

    public static final void a(x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        x83Var2.getClass();
        ra3Var.c0(-552211104);
        int i2 = (ra3Var.h(x83Var2) ? 32 : 16) | i;
        int i3 = 0;
        int i4 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new xs1(3, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(950337653, new xb2(x83Var, x83Var2, i3), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xb2(x83Var, x83Var2, i, i4);
        }
    }

    public static final void b(Context context) {
        context.getClass();
        Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        Bundle bundle = new Bundle();
        String str = context.getPackageName() + "/" + NotificationService.class.getName();
        bundle.putString(":settings:fragment_args_key", str);
        intent.putExtra(":settings:fragment_args_key", str);
        intent.putExtra(":settings:show_fragment_args", bundle);
        try {
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public static final boolean c(Context context) {
        context.getClass();
        return jz9.a(context, "android.permission.CALL_PHONE") == 0;
    }

    public static final boolean d(Context context) {
        context.getClass();
        String packageName = context.getPackageName();
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (string != null) {
            packageName.getClass();
            if (r27.w(string, packageName, false)) {
                return true;
            }
        }
        return false;
    }

    public static int e(int i) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = iArr[i2];
            int i4 = i3 - 1;
            if (i3 == 0) {
                throw null;
            }
            if (i4 == i) {
                return i3;
            }
        }
        return 1;
    }
}
