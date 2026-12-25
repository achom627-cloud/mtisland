package defpackage;

import android.app.job.JobParameters;
import android.bluetooth.BluetoothDevice;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.hardware.camera2.CameraCaptureSession;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.Size;
import android.view.Surface;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kd implements Runnable {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ kd(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    private final void a() {
        ml0 ml0Var = (ml0) this.V;
        ie0 ie0Var = (ie0) this.W;
        gb gbVar = ml0Var.g;
        if (!((AtomicBoolean) gbVar.k).getAndSet(true)) {
            lh0 lh0Var = (lh0) gbVar.f;
            lh0Var.getClass();
            lh0Var.f = false;
            synchronized (lh0Var.b) {
                lh0Var.c = null;
                lh0Var.e = 0;
                lh0Var.d.clear();
            }
            jl5 jl5Var = (jl5) gbVar.g;
            jl5Var.getClass();
            Log.i("PipePresenceSrc", "Stopping camera ID flow collection.");
            if (jl5Var.b0.compareAndSet(true, false)) {
                dz6 dz6Var = jl5Var.c0;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                jl5Var.c0 = null;
            }
            if (((g77) gbVar.b).e()) {
                cj0 cj0Var = (cj0) ((g77) gbVar.b).getValue();
                synchronized (cj0Var.c) {
                    if (cj0Var.d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ((hj0) cj0Var.a.e.get()).b();
                    cj0Var.d = true;
                }
            }
        }
        if (ml0Var.f != null) {
            Executor executor = ml0Var.d;
            if (executor instanceof sh0) {
                sh0 sh0Var = (sh0) executor;
                synchronized (sh0Var.U) {
                    try {
                        if (!sh0Var.V.isShutdown()) {
                            sh0Var.V.shutdown();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            ml0Var.f.quit();
        }
        ie0Var.a(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iIntValue = -1;
        int i = 0;
        int i2 = 1;
        switch (this.U) {
            case 0:
                d2a.a((md) this.V, (LongSparseArray) this.W);
                return;
            case 1:
                ((ws3) this.W).d((x8a) this.V);
                return;
            case 2:
                ho hoVar = (ho) this.V;
                try {
                    ((Runnable) this.W).run();
                    return;
                } finally {
                    hoVar.a();
                }
            case 3:
                u40 u40Var = (u40) this.V;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.W;
                if (bluetoothDevice != null) {
                    try {
                        Object objInvoke = bluetoothDevice.getClass().getMethod("getBatteryLevel", null).invoke(bluetoothDevice, null);
                        Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        break;
                    } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException | Exception unused) {
                    }
                }
                u40Var.a.n(Integer.valueOf(iIntValue));
                return;
            case 4:
                ((bl0) this.V).a.onCaptureSequenceAborted((CameraCaptureSession) this.W, -1);
                return;
            case 5:
                nj0 nj0Var = (nj0) this.V;
                Set<ji0> set = (Set) this.W;
                kk0 kk0Var = nj0Var.a;
                saa.a();
                synchronized (kk0Var.a) {
                    try {
                        for (ji0 ji0Var : set) {
                            Set setKeySet = ((HashMap) kk0Var.g).keySet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : setKeySet) {
                                if (((ji0) obj).a.equals(ji0Var.a)) {
                                    arrayList.add(obj);
                                }
                            }
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                ((HashMap) kk0Var.g).remove((ji0) obj2);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 6:
                ((oi0) this.V).m().c().e((k95) this.W);
                return;
            case 7:
                ((mi0) this.V).c().d((mj0) this.W);
                return;
            case 8:
                uj0 uj0Var = (uj0) this.V;
                oi0 oi0Var = (oi0) this.W;
                synchronized (uj0Var.a) {
                    try {
                        uj0Var.c.remove(oi0Var);
                        if (uj0Var.c.isEmpty()) {
                            uj0Var.e.getClass();
                            uj0Var.e.a(null);
                            uj0Var.e = null;
                            uj0Var.d = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 9:
                ((on1) this.V).accept((aw) this.W);
                return;
            case 10:
                a();
                return;
            case 11:
                ((k46) this.V).R((m46) this.W);
                return;
            case 12:
                ui1 ui1Var = (ui1) this.V;
                ui1Var.U.a(new ni1(i, (eb5) this.W, ui1Var));
                return;
            case 13:
                qa2 qa2Var = (qa2) this.V;
                m57 m57Var = (m57) this.W;
                Surface surfaceH = m57Var.h(qa2Var.c, new zk0(i2, qa2Var, m57Var));
                qa2Var.a.n(surfaceH);
                qa2Var.h.put(m57Var, surfaceH);
                return;
            case 14:
                final qa2 qa2Var2 = (qa2) this.V;
                final t57 t57Var = (t57) this.W;
                qa2Var2.i++;
                dc5 dc5Var = qa2Var2.a;
                ia3.d((AtomicBoolean) dc5Var.W, true);
                ia3.c((Thread) dc5Var.Y);
                final SurfaceTexture surfaceTexture = new SurfaceTexture(dc5Var.U);
                Size size2 = t57Var.b;
                surfaceTexture.setDefaultBufferSize(size2.getWidth(), size2.getHeight());
                final Surface surface = new Surface(surfaceTexture);
                ii3 ii3Var = qa2Var2.c;
                t57Var.b(ii3Var, new d11(i2, qa2Var2, t57Var));
                t57Var.a(surface, ii3Var, new on1() { // from class: pa2
                    @Override // defpackage.on1
                    public final void accept(Object obj3) {
                        qa2 qa2Var3 = qa2Var2;
                        t57 t57Var2 = t57Var;
                        SurfaceTexture surfaceTexture2 = surfaceTexture;
                        Surface surface2 = surface;
                        synchronized (t57Var2.a) {
                            t57Var2.m = null;
                            t57Var2.n = null;
                        }
                        surfaceTexture2.setOnFrameAvailableListener(null);
                        surfaceTexture2.release();
                        surface2.release();
                        qa2Var3.i--;
                        qa2Var3.d();
                    }
                });
                surfaceTexture.setOnFrameAvailableListener(qa2Var2, qa2Var2.d);
                return;
            case 15:
                db2 db2Var = (db2) this.V;
                String str = (String) this.W;
                try {
                    db2Var.e.get();
                    db2Var.e(db2.m.decrementAndGet(), db2.l.get(), "Surface terminated");
                    return;
                } catch (Exception e) {
                    cba.c("DeferrableSurface", "Unexpected surface termination for " + db2Var + "\nStack Trace:\n" + str);
                    synchronized (db2Var.a) {
                        try {
                            throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", db2Var, Boolean.valueOf(db2Var.c), Integer.valueOf(db2Var.b)), e);
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            case 16:
                final nk2 nk2Var = (nk2) this.V;
                t57 t57Var2 = (t57) this.W;
                nk2Var.e++;
                lk2 lk2Var = nk2Var.a;
                boolean z = t57Var2.e;
                Size size3 = t57Var2.b;
                ia3.d((AtomicBoolean) lk2Var.W, true);
                ia3.c((Thread) lk2Var.Y);
                final SurfaceTexture surfaceTexture2 = new SurfaceTexture(z ? lk2Var.h0 : lk2Var.i0);
                surfaceTexture2.setDefaultBufferSize(size3.getWidth(), size3.getHeight());
                final Surface surface2 = new Surface(surfaceTexture2);
                t57Var2.a(surface2, nk2Var.c, new on1() { // from class: mk2
                    @Override // defpackage.on1
                    public final void accept(Object obj3) {
                        SurfaceTexture surfaceTexture3 = surfaceTexture2;
                        surfaceTexture3.setOnFrameAvailableListener(null);
                        surfaceTexture3.release();
                        surface2.release();
                        nk2 nk2Var2 = nk2Var;
                        nk2Var2.e--;
                        nk2Var2.d();
                    }
                });
                if (z) {
                    nk2Var.i = surfaceTexture2;
                    return;
                } else {
                    nk2Var.j = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(nk2Var, nk2Var.d);
                    return;
                }
            case 17:
                nk2 nk2Var2 = (nk2) this.V;
                m57 m57Var2 = (m57) this.W;
                Surface surfaceH2 = m57Var2.h(nk2Var2.c, new zk0(2, nk2Var2, m57Var2));
                nk2Var2.a.n(surfaceH2);
                nk2Var2.h.put(m57Var2, surfaceH2);
                return;
            case 18:
                ((wl0) this.V).I((ei3) this.W, mm7.a);
                return;
            case 19:
                a16 a16Var = (a16) this.V;
                a16 a16Var2 = (a16) this.W;
                a16Var.e();
                if (a16Var2 != null) {
                    a16Var2.e();
                    return;
                }
                return;
            case 20:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.V;
                JobParameters jobParameters = (JobParameters) this.W;
                int i4 = JobInfoSchedulerService.U;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 21:
                i86 i86Var = (i86) this.V;
                ra4 ra4Var = (ra4) this.W;
                HashSet hashSet = new HashSet();
                if (i86Var != null) {
                    hashSet.addAll((LinkedHashSet) i86Var.V);
                }
                ((v01) ra4Var.h).getClass();
                return;
            case 22:
                ic1 ic1Var = (ic1) this.V;
                f95 f95Var = (f95) this.W;
                se4 se4Var = (se4) ((ox4) ic1Var.V).c();
                if (se4Var == null) {
                    return;
                }
                f95Var.a(se4Var.a);
                return;
            case 23:
                Map.Entry entry = (Map.Entry) this.V;
                se4 se4Var2 = (se4) this.W;
                f95 f95Var2 = (f95) entry.getKey();
                se4Var2.getClass();
                f95Var2.a(se4Var2.a);
                return;
            case 24:
                ((ws3) this.W).d((gr4) this.V);
                return;
            case 25:
                Surface surface3 = (Surface) this.V;
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) this.W;
                surface3.release();
                surfaceTexture3.release();
                return;
            case 26:
                ((bh6) ((ch6) this.V)).j((vb5) this.W, mm7.a);
                return;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                ((ys5) this.V).c((t57) this.W);
                return;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((bu5) ((zm4) this.V).U).i0.c((t57) this.W);
                return;
            default:
                ((vp) this.V).m((Typeface) this.W);
                return;
        }
    }
}
