package defpackage;

import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hj0 {
    public final t04 a;
    public final Object b;
    public final ArrayList c;
    public final Object d;
    public final ArrayList e;
    public final Object f;
    public final ArrayList g;

    public hj0(t04 t04Var) {
        t04Var.getClass();
        this.a = t04Var;
        this.b = new Object();
        this.c = new ArrayList();
        this.d = new Object();
        this.e = new ArrayList();
        this.f = new Object();
        this.g = new ArrayList();
    }

    public final void a(fj0 fj0Var, Runnable runnable) {
        boolean zAdd;
        int iOrdinal = fj0Var.ordinal();
        if (iOrdinal == 0) {
            synchronized (this.b) {
                zAdd = this.c.add(runnable);
            }
        } else if (iOrdinal == 1) {
            synchronized (this.d) {
                zAdd = this.e.add(runnable);
            }
        } else if (iOrdinal != 2) {
            ev2.m();
            return;
        } else {
            synchronized (this.f) {
                zAdd = this.g.add(runnable);
            }
        }
        if (zAdd) {
            return;
        }
        Log.e("CXCP", "CameraPipeLifetime already shut down. This is unexpected. Executing " + fj0Var + " shutdown action immediately...");
        runnable.run();
    }

    public final void b() {
        int i;
        synchronized (this.b) {
            Log.d("CXCP", "Shutting down cameras...");
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
        }
        synchronized (this.d) {
            try {
                Log.d("CXCP", "Shutting down scopes...");
                ArrayList arrayList2 = this.e;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ((Runnable) obj2).run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f) {
            Log.d("CXCP", "Shutting down threads...");
            ArrayList arrayList3 = this.g;
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                ((Runnable) obj3).run();
            }
        }
    }
}
