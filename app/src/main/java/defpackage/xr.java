package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xr implements hq2, d28 {
    public Context U;

    public /* synthetic */ xr(Context context, boolean z) {
        this.U = context;
    }

    @Override // defpackage.e28
    public Object a() {
        return this.U;
    }

    @Override // defpackage.hq2
    public void b(cs9 cs9Var) {
        sl1 sl1Var = new sl1("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), sl1Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new k(10, this, cs9Var, threadPoolExecutor));
    }

    public hv1 c() {
        Context context = this.U;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        hv1 hv1Var = new hv1();
        hv1Var.U = og2.a(p79.a);
        int i = 1;
        zr1 zr1Var = new zr1(i, context);
        hv1Var.V = zr1Var;
        int i2 = 0;
        hv1Var.W = og2.a(new fr4(zr1Var, new zr1(i2, zr1Var), i2));
        zr1 zr1Var2 = hv1Var.V;
        hv1Var.X = new qv2(zr1Var2, 1);
        ix5 ix5VarA = og2.a(new fr4(hv1Var.X, og2.a(new qv2(zr1Var2, 0)), i));
        hv1Var.Y = ix5VarA;
        kw2 kw2Var = new kw2(i);
        zr1 zr1Var3 = hv1Var.V;
        vb6 vb6Var = new vb6(zr1Var3, ix5VarA, kw2Var, i2);
        ix5 ix5Var = hv1Var.U;
        ix5 ix5Var2 = hv1Var.W;
        hv1Var.Z = og2.a(new vb6(new fa2(ix5Var, ix5Var2, vb6Var, ix5VarA, ix5VarA), new jo7(zr1Var3, ix5Var2, ix5VarA, vb6Var, ix5Var, ix5VarA, ix5VarA), new a08(ix5Var, ix5VarA, vb6Var, ix5VarA), i));
        return hv1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.List] */
    public ArrayList d() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = this.U;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) MlKitComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", MlKitComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new vl9(4, (String) it.next()));
        }
        return arrayList2;
    }
}
