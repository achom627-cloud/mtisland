package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.do7;
import defpackage.ic1;
import defpackage.io7;
import defpackage.mi7;
import defpackage.nu5;
import defpackage.nx;
import defpackage.w8;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        mi7.b(context);
        ic1 ic1VarA = nx.a();
        ic1VarA.D(queryParameter);
        ic1VarA.X = nu5.b(iIntValue);
        if (queryParameter2 != null) {
            ic1VarA.W = Base64.decode(queryParameter2, 0);
        }
        io7 io7Var = mi7.a().d;
        io7Var.e.execute(new do7(io7Var, ic1VarA.j(), i, new w8(0)));
    }
}
