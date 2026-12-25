package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ff3 implements Handler.Callback {
    public static final Status o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object q = new Object();
    public static ff3 r;
    public long a;
    public boolean b;
    public w87 c;
    public v38 d;
    public final Context e;
    public final bf3 f;
    public final e26 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public final at k;
    public final at l;
    public final z38 m;
    public volatile boolean n;

    public ff3(Context context, Looper looper) {
        bf3 bf3Var = bf3.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = new at(0);
        this.l = new at(0);
        this.n = true;
        this.e = context;
        z38 z38Var = new z38(looper, this);
        Looper.getMainLooper();
        this.m = z38Var;
        this.f = bf3Var;
        this.g = new e26(27);
        PackageManager packageManager = context.getPackageManager();
        if (cb9.f == null) {
            cb9.f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (cb9.f.booleanValue()) {
            this.n = false;
        }
        z38Var.sendMessage(z38Var.obtainMessage(6));
    }

    public static Status c(dn dnVar, nm1 nm1Var) {
        return new Status(17, "API: " + ((String) dnVar.b.W) + " is not available on this device. Connection failed with: " + String.valueOf(nm1Var), nm1Var.W, nm1Var);
    }

    public static ff3 e(Context context) {
        ff3 ff3Var;
        HandlerThread handlerThread;
        synchronized (q) {
            if (r == null) {
                synchronized (au9.g) {
                    try {
                        handlerThread = au9.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            au9.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = au9.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = bf3.c;
                r = new ff3(applicationContext, looper);
            }
            ff3Var = r;
        }
        return ff3Var;
    }

    public final boolean a() {
        if (this.b) {
            return false;
        }
        j86 j86Var = (j86) i86.n().V;
        if (j86Var != null && !j86Var.V) {
            return false;
        }
        int i = ((SparseIntArray) this.g.V).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(nm1 nm1Var, int i) {
        boolean zBooleanValue;
        PendingIntent activity;
        Boolean bool;
        bf3 bf3Var = this.f;
        Context context = this.e;
        bf3Var.getClass();
        synchronized (zw3.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = zw3.a;
            if (context2 == null || (bool = zw3.b) == null || context2 != applicationContext) {
                zw3.b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                zw3.b = Boolean.valueOf(zIsInstantApp);
                zw3.a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (!zBooleanValue) {
            int i2 = nm1Var.V;
            if (i2 == 0 || (activity = nm1Var.W) == null) {
                Intent intentB = bf3Var.b(i2, context, null);
                activity = intentB != null ? PendingIntent.getActivity(context, 0, intentB, 201326592) : null;
            }
            if (activity != null) {
                int i3 = nm1Var.V;
                int i4 = GoogleApiActivity.V;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", activity);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                bf3Var.g(context, i3, PendingIntent.getActivity(context, 0, intent, 167772160));
                return true;
            }
        }
        return false;
    }

    public final w28 d(v38 v38Var) {
        dn dnVar = v38Var.e;
        ConcurrentHashMap concurrentHashMap = this.j;
        w28 w28Var = (w28) concurrentHashMap.get(dnVar);
        if (w28Var == null) {
            w28Var = new w28(this, v38Var);
            concurrentHashMap.put(dnVar, w28Var);
        }
        if (w28Var.e.j()) {
            this.l.add(dnVar);
        }
        w28Var.m();
        return w28Var;
    }

    public final void f(nm1 nm1Var, int i) {
        if (b(nm1Var, i)) {
            return;
        }
        z38 z38Var = this.m;
        z38Var.sendMessage(z38Var.obtainMessage(5, i, 0, nm1Var));
    }

    /* JADX WARN: Code duplicated, block: B:178:0x035b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0361  */
    /* JADX WARN: Code duplicated, block: B:182:0x038d  */
    /* JADX WARN: Code duplicated, block: B:184:0x0397  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v5 w28, still in use, count: 2, list:
          (r2v5 w28) from 0x0353: IGET (r2v5 w28) A[WRAPPED] (LINE:852) w28.j int
          (r2v5 w28) from 0x0359: PHI (r2 I:??) = (r2v2 w28), (r2v5 w28) binds: [B:176:0x0358, B:234:0x0359] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r11) {
        /*
            Method dump skipped, instruction units count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.handleMessage(android.os.Message):boolean");
    }
}
