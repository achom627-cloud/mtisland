package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xb extends CameraDevice.StateCallback {
    public final String a;
    public final vi0 b;
    public final int c;
    public final long d;
    public final o77 e;
    public final zf0 f;
    public final xf0 g;
    public final dg0 h;
    public final he7 i;
    public final qu j;
    public final CameraDevice.StateCallback k;
    public final fw3 l;
    public final int m;
    public final Object n;
    public boolean o;
    public wb p;
    public final CountDownLatch q;
    public final long r;
    public kf7 s;
    public final tz6 t;

    public xb(String str, vi0 vi0Var, int i, long j, o77 o77Var, zf0 zf0Var, xf0 xf0Var, dg0 dg0Var, he7 he7Var, qu quVar, CameraDevice.StateCallback stateCallback, fw3 fw3Var) {
        str.getClass();
        vi0Var.getClass();
        o77Var.getClass();
        zf0Var.getClass();
        xf0Var.getClass();
        dg0Var.getClass();
        he7Var.getClass();
        quVar.getClass();
        this.a = str;
        this.b = vi0Var;
        this.c = i;
        this.d = j;
        this.e = o77Var;
        this.f = zf0Var;
        this.g = xf0Var;
        this.h = dg0Var;
        this.i = he7Var;
        this.j = quVar;
        this.k = stateCallback;
        this.l = fw3Var;
        lu luVar = bv7.b;
        luVar.getClass();
        this.m = lu.b.incrementAndGet(luVar);
        this.n = new Object();
        this.q = new CountDownLatch(1);
        this.t = ws9.a(lk0.a);
        Log.i("CXCP", "Opening " + ((Object) ii0.b(str)));
        this.r = i != 1 ? SystemClock.elapsedRealtimeNanos() : j;
    }

    public static void d(dg0 dg0Var, String str) {
        dg0Var.getClass();
        str.getClass();
        dg0Var.b.getClass();
    }

    public final void a() {
        zj0 zj0Var = (zj0) this.t.getValue();
        nh0 nh0Var = zj0Var instanceof ek0 ? ((ek0) zj0Var).a : null;
        b(nh0Var != null ? (CameraDevice) nh0Var.r(m26.a(CameraDevice.class)) : null, new wb(de1.U, null, null, 14));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0023  */
    public final void b(CameraDevice cameraDevice, wb wbVar) {
        zj0 zj0Var = (zj0) this.t.getValue();
        nh0 nh0Var = zj0Var instanceof ek0 ? ((ek0) zj0Var).a : null;
        synchronized (this.n) {
            if (this.p == null) {
                this.p = wbVar;
                if (this.o) {
                    wbVar = null;
                }
            } else {
                wbVar = null;
            }
        }
        if (wbVar != null) {
            ph0 ph0Var = wbVar.c;
            if (ph0Var != null && wbVar.a != de1.Z) {
                this.f.a(ph0Var.a, this.a, false);
            }
            tz6 tz6Var = this.t;
            dk0 dk0Var = new dk0(wbVar.c);
            tz6Var.getClass();
            tz6Var.l(null, dk0Var);
            if (wbVar.a != de1.W) {
                d(this.h, this.a);
                xf0 xf0Var = this.g;
                qu quVar = this.j;
                d(this.h, this.a);
                xf0Var.a(nh0Var, cameraDevice, this, quVar);
            }
            tz6 tz6Var2 = this.t;
            ck0 ck0VarC = c(wbVar);
            tz6Var2.getClass();
            tz6Var2.l(null, ck0VarC);
        }
    }

    public final ck0 c(wb wbVar) {
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        kf7 kf7Var = this.s;
        long j = wbVar.b;
        uk2 uk2Var = kf7Var != null ? new uk2(kf7Var.a - this.d) : null;
        uk2 uk2Var2 = kf7Var != null ? new uk2(kf7Var.a - this.r) : null;
        uk2 uk2Var3 = kf7Var == null ? null : new uk2(j - kf7Var.a);
        long j2 = jElapsedRealtimeNanos - j;
        de1 de1Var = wbVar.a;
        int i = this.c - 1;
        return new ck0(this.a, de1Var, Integer.valueOf(i), uk2Var, wbVar.d, uk2Var2, uk2Var3, new uk2(j2), wbVar.c);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        cameraDevice.getClass();
        if (!oz3.d(cameraDevice.getId(), this.a)) {
            ev2.r("Check failed.");
            return;
        }
        Log.d("CXCP", ((Object) ii0.b(this.a)) + ": onClosed");
        this.q.countDown();
        synchronized (this.n) {
        }
        Trace.beginSection(((Object) ii0.b(this.a)) + "#onFinalized");
        Log.d("CXCP", this + ": onFinalized");
        b(cameraDevice, new wb(de1.W, null, null, 14));
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onClosed(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        cameraDevice.getClass();
        String id = cameraDevice.getId();
        String str = this.a;
        if (!oz3.d(id, str)) {
            ev2.r("Check failed.");
            return;
        }
        Trace.beginSection(((Object) ii0.b(str)) + "#onDisconnected");
        Log.d("CXCP", ((Object) ii0.b(str)) + ": onDisconnected");
        this.q.countDown();
        b(cameraDevice, new wb(de1.X, new ph0(6), null, 10));
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onDisconnected(cameraDevice);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        cameraDevice.getClass();
        String id = cameraDevice.getId();
        String str = this.a;
        if (!oz3.d(id, str)) {
            ev2.r("Check failed.");
            return;
        }
        Trace.beginSection(((Object) ii0.b(str)) + "#onError-" + i);
        Log.d("CXCP", ((Object) ii0.b(str)) + ": onError " + i);
        this.q.countDown();
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            ev2.o(kq5.n("Unexpected StateCallback error code: ", i));
                            return;
                        }
                    }
                }
            }
        }
        b(cameraDevice, new wb(de1.Y, new ph0(i2), null, 10));
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onError(cameraDevice, i);
        }
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        String strJ;
        wb wbVar;
        wb wbVar2;
        cameraDevice.getClass();
        if (!oz3.d(cameraDevice.getId(), this.a)) {
            ev2.r("Check failed.");
            return;
        }
        this.e.getClass();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.s = new kf7(jElapsedRealtimeNanos);
        Trace.beginSection(((Object) ii0.b(this.a)) + "#onOpened");
        long j = jElapsedRealtimeNanos - this.r;
        long j2 = jElapsedRealtimeNanos - this.d;
        int i = this.c;
        String str = this.a;
        rp1 rp1Var = null;
        if (i == 1) {
            StringBuilder sb = new StringBuilder("Opened ");
            sb.append((Object) ii0.b(str));
            sb.append(" in ");
            strJ = uq1.l(new Object[]{Double.valueOf(j / 1000000.0d)}, 1, null, "%.3f ms", sb);
        } else {
            StringBuilder sb2 = new StringBuilder("Opened ");
            sb2.append((Object) ii0.b(str));
            sb2.append(" in ");
            sb2.append(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(j / 1000000.0d)}, 1)));
            sb2.append(" (");
            sb2.append(String.format(null, "%.3f ms", Arrays.copyOf(new Object[]{Double.valueOf(j2 / 1000000.0d)}, 1)));
            sb2.append(" total) after ");
            strJ = hi0.j(this.c, " attempts.", sb2);
        }
        Log.i("CXCP", strJ);
        synchronized (this.n) {
            wbVar = this.p;
            if (wbVar == null) {
                this.o = true;
            }
        }
        CameraDevice.StateCallback stateCallback = this.k;
        if (stateCallback != null) {
            stateCallback.onOpened(cameraDevice);
        }
        if (wbVar != null) {
            xf0 xf0Var = this.g;
            qu quVar = this.j;
            d(this.h, this.a);
            d(this.h, this.a);
            xf0Var.a(null, cameraDevice, this, quVar);
            return;
        }
        tb tbVar = new tb(this.b, cameraDevice, this.a, this.f, this.l, this.i);
        qu quVar2 = this.j;
        quVar2.getClass();
        synchronized (quVar2.c) {
            quVar2.e.add(tbVar);
            ru ruVarA = quVar2.a();
            if (ruVarA != null) {
                i36 i36Var = quVar2.b;
                lc0 lc0Var = quVar2.a;
                p5 p5Var = new p5(tbVar, ruVarA, rp1Var, 19);
                i36Var.getClass();
                lc0Var.getClass();
                t7a.e(lc0Var, null, jr1.X, new hf(i36Var, p5Var, rp1Var, 16), 1);
            }
        }
        tz6 tz6Var = this.t;
        ek0 ek0Var = new ek0(tbVar);
        tz6Var.getClass();
        tz6Var.l(null, ek0Var);
        synchronized (this.n) {
            this.o = false;
            wbVar2 = this.p;
        }
        if (wbVar2 != null) {
            tz6 tz6Var2 = this.t;
            dk0 dk0Var = new dk0(wbVar2.c);
            tz6Var2.getClass();
            tz6Var2.l(null, dk0Var);
            xf0 xf0Var2 = this.g;
            qu quVar3 = this.j;
            d(this.h, this.a);
            d(this.h, this.a);
            xf0Var2.a(tbVar, cameraDevice, this, quVar3);
            tz6 tz6Var3 = this.t;
            ck0 ck0VarC = c(wbVar2);
            tz6Var3.getClass();
            tz6Var3.l(null, ck0VarC);
        }
        Trace.endSection();
    }

    public final String toString() {
        return "CameraState-" + this.m;
    }
}
