package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eo implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Context V;

    public /* synthetic */ eo(Context context, int i) {
        this.U = i;
        this.V = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.U;
        Context context = this.V;
        switch (i) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (io.b().a.a.isEmpty()) {
                            String strE = hz4.e(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                go.b(systemService, fo.a(strE));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                io.Z = true;
                break;
            case 1:
                io.q(context);
                break;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new eo(context, 3));
                break;
            default:
                gi9.d(context, new gs(1), gi9.a, false);
                break;
        }
    }
}
