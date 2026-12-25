package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class jl5 implements g95 {
    public final Object U;
    public final CopyOnWriteArrayList V;
    public List W;
    public Throwable X;
    public boolean Y;
    public final t13 Z;
    public final lc0 a0;
    public final AtomicBoolean b0;
    public dz6 c0;
    public final CameraManager d0;

    public jl5(e06 e06Var, lc0 lc0Var, List list, Context context) {
        e06Var.getClass();
        this.U = new Object();
        this.V = new CopyOnWriteArrayList();
        this.X = null;
        this.Y = false;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            str.getClass();
            arrayList.add(z9a.a(str, null, null));
        }
        this.W = arrayList;
        this.Z = e06Var;
        this.a0 = lc0Var;
        this.b0 = new AtomicBoolean(false);
        Object systemService = context.getSystemService("camera");
        systemService.getClass();
        this.d0 = (CameraManager) systemService;
    }

    public final le4 a() {
        ie0 ie0Var = new ie0();
        ie0Var.c = new j56();
        le0 le0Var = new le0(ie0Var);
        ie0Var.b = le0Var;
        ie0Var.a = uq1.class;
        try {
            t7a.e(this.a0, null, null, new bb1(this, ie0Var, null, 23), 3);
            ie0Var.a = "FetchData for PipeCameraPresence0";
            return le0Var;
        } catch (Exception e) {
            le0Var.c(e);
            return le0Var;
        }
    }

    public final void b() {
        if (!this.b0.compareAndSet(false, true)) {
            Log.i("PipePresenceSrc", "Monitoring is already active. Ignoring redundant start call.");
            return;
        }
        Log.i("PipePresenceSrc", "Starting to collect camera ID flow.");
        dz6 dz6Var = this.c0;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        f26 f26Var = new f26();
        f26Var.U = true;
        this.c0 = pz9.p(new e23(new g23(new xv0(this.Z, 22), new cz1(this, f26Var, rp1Var, 27), 3), new n5(this, rp1Var, 8), 1), this.a0);
    }

    @Override // defpackage.g95
    public final void c(Executor executor, f95 f95Var) {
        List listUnmodifiableList;
        Throwable th;
        executor.getClass();
        this.V.add(new l(executor, f95Var));
        synchronized (this.U) {
            try {
                if (!this.Y && !this.V.isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.Y = true;
                    b();
                }
                listUnmodifiableList = Collections.unmodifiableList(this.W);
                th = this.X;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executor.execute(new k(0, th, new l(executor, f95Var), listUnmodifiableList));
    }

    public final void d(List list, Throwable th) {
        int i;
        boolean z;
        List listUnmodifiableList;
        Throwable th2;
        synchronized (this.U) {
            i = 0;
            try {
                if (th != null) {
                    z = this.X == null || !this.W.isEmpty();
                    this.X = th;
                    this.W = Collections.EMPTY_LIST;
                } else {
                    list.getClass();
                    boolean z2 = (this.X == null && this.W.equals(list)) ? false : true;
                    this.X = null;
                    this.W = list;
                    z = z2;
                }
                listUnmodifiableList = Collections.unmodifiableList(this.W);
                th2 = this.X;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder("Data changed. Notifying ");
            sb.append(this.V.size());
            sb.append(" observers. Error: ");
            sb.append(th2 != null);
            Log.d("CameraPresenceSrc", sb.toString());
            for (l lVar : this.V) {
                lVar.a.execute(new k(i, th2, lVar, listUnmodifiableList));
            }
        }
    }

    @Override // defpackage.g95
    public final void f(f95 f95Var) {
        l lVar;
        Iterator it = this.V.iterator();
        do {
            if (!it.hasNext()) {
                lVar = null;
                break;
            }
            lVar = (l) it.next();
        } while (!lVar.b.equals(f95Var));
        if (lVar != null) {
            this.V.remove(lVar);
        }
        synchronized (this.U) {
            try {
                if (this.Y && this.V.isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.Y = false;
                    Log.i("PipePresenceSrc", "Stopping camera ID flow collection.");
                    if (this.b0.compareAndSet(true, false)) {
                        dz6 dz6Var = this.c0;
                        if (dz6Var != null) {
                            dz6Var.m(null);
                        }
                        this.c0 = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
