package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r18 {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final m28 b;
    public boolean g;
    public final Intent h;
    public final m7a i;
    public yn6 m;
    public l28 n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final o28 k = new IBinder.DeathRecipient() { // from class: o28
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            r18 r18Var = this.a;
            m28 m28Var = r18Var.b;
            int i = 0;
            m28Var.a("reportBinderDeath", new Object[0]);
            if (r18Var.j.get() != null) {
                e83.s();
                return;
            }
            m28Var.a("%s : Binder has died.", r18Var.c);
            ArrayList arrayList = r18Var.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((n28) obj).a(new RemoteException(String.valueOf(r18Var.c).concat(" : Binder has died.")));
            }
            arrayList.clear();
            synchronized (r18Var.f) {
                HashSet hashSet = r18Var.e;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((p87) it.next()).a(new RemoteException(String.valueOf(r18Var.c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final String c = "IntegrityService";
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [o28] */
    public r18(Context context, m28 m28Var, Intent intent, m7a m7aVar) {
        this.a = context;
        this.b = m28Var;
        this.h = intent;
        this.i = m7aVar;
    }

    public static void b(r18 r18Var, x18 x18Var) {
        l28 l28Var = r18Var.n;
        ArrayList arrayList = r18Var.d;
        m28 m28Var = r18Var.b;
        int i = 0;
        if (l28Var != null || r18Var.g) {
            if (!r18Var.g) {
                x18Var.run();
                return;
            } else {
                m28Var.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(x18Var);
                return;
            }
        }
        m28Var.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(x18Var);
        yn6 yn6Var = new yn6(r18Var);
        r18Var.m = yn6Var;
        r18Var.g = true;
        if (r18Var.a.bindService(r18Var.h, yn6Var, 1)) {
            return;
        }
        m28Var.a("Failed to bind to the service.", new Object[0]);
        r18Var.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((n28) obj).a(new s18("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = o;
        synchronized (map) {
            try {
                String str = this.c;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }
}
