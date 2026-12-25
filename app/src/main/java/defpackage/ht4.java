package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ht4 {
    public static final Object b = new Object();
    public static ht4 c;
    public fj1 a;

    public static ht4 c() {
        ht4 ht4Var;
        synchronized (b) {
            ni9.g("MlKitContext has not been initialized", c != null);
            ht4Var = c;
            ni9.e(ht4Var);
        }
        return ht4Var;
    }

    public static ht4 d(Context context) {
        HashMap map;
        ht4 ht4Var;
        synchronized (b) {
            ni9.g("MlKitContext is already initialized", c == null);
            ht4 ht4Var2 = new ht4();
            c = ht4Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            new g68(13);
            xr xrVar = new xr();
            xrVar.U = context;
            ArrayList arrayListD = xrVar.d();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.addAll(arrayListD);
            arrayList2.add(ki1.b(context, Context.class, new Class[0]));
            arrayList2.add(ki1.b(ht4Var2, ht4.class, new Class[0]));
            fj1 fj1Var = new fj1(arrayList, arrayList2);
            ht4Var2.a = fj1Var;
            AtomicReference atomicReference = fj1Var.f;
            Boolean bool = Boolean.TRUE;
            do {
                if (atomicReference.compareAndSet(null, bool)) {
                    synchronized (fj1Var) {
                        map = new HashMap(fj1Var.b);
                    }
                    fj1Var.g(map, true);
                    break;
                }
            } while (atomicReference.get() == null);
            ht4Var = c;
        }
        return ht4Var;
    }

    public final Object a(Class cls) {
        ni9.g("MlKitContext has been deleted", c == this);
        ni9.e(this.a);
        return this.a.b(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
