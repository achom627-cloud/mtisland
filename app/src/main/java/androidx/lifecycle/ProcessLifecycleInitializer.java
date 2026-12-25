package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.ev2;
import defpackage.ic1;
import defpackage.kr2;
import defpackage.pv3;
import defpackage.rb4;
import defpackage.vu5;
import defpackage.wu5;
import defpackage.yb4;
import defpackage.zb4;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements pv3 {
    @Override // defpackage.pv3
    public final List a() {
        return kr2.U;
    }

    @Override // defpackage.pv3
    public final Object b(Context context) {
        context.getClass();
        ic1 ic1VarT = ic1.t(context);
        ic1VarT.getClass();
        if (!((HashSet) ic1VarT.W).contains(ProcessLifecycleInitializer.class)) {
            ev2.r("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!zb4.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new yb4());
        }
        wu5 wu5Var = wu5.b0;
        wu5Var.getClass();
        wu5Var.Y = new Handler();
        wu5Var.Z.d(rb4.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new vu5(wu5Var));
        return wu5Var;
    }
}
