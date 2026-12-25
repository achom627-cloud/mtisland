package com.pryshedko.mtisland.appgetsurewidgets;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.g66;
import defpackage.i70;
import defpackage.j21;
import defpackage.oz3;
import defpackage.xq7;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class GestureWidgetReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        Object g66Var;
        context.getClass();
        intent.getClass();
        if (oz3.d(intent.getAction(), "com.pryshedko.mtisland.action.WIDGET_GESTURE") && (stringExtra = intent.getStringExtra("gesture")) != null) {
            try {
                g66Var = j21.valueOf(stringExtra);
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            if (g66Var instanceof g66) {
                g66Var = null;
            }
            j21 j21Var = (j21) g66Var;
            if (j21Var == null || j21Var == j21.X) {
                return;
            }
            xq7.a0(context, i70.e(j21Var));
        }
    }
}
