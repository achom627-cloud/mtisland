package defpackage;

import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ub extends CameraExtensionSession.ExtensionCaptureCallback {
    public final /* synthetic */ int a;
    public final nf0 b;
    public final /* synthetic */ vb c;
    public final Serializable d;

    public ub(vb vbVar, nf0 nf0Var) {
        this.a = 0;
        this.c = vbVar;
        this.b = nf0Var;
        this.d = new ConcurrentLinkedQueue();
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public final void onCaptureFailed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
        int i = this.a;
        nf0 nf0Var = this.b;
        Serializable serializable = this.d;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
        switch (i) {
            case 0:
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) serializable;
                if (concurrentLinkedQueue.isEmpty()) {
                    vb vbVar = this.c;
                    nu nuVar = vbVar.Y;
                    nuVar.getClass();
                    long jIncrementAndGet = nu.b.incrementAndGet(nuVar);
                    vbVar.Z.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet));
                    concurrentLinkedQueue.add(Long.valueOf(jIncrementAndGet));
                }
                Object objRemove = concurrentLinkedQueue.remove();
                objRemove.getClass();
                nf0Var.d(captureRequest, ((Number) objRemove).longValue());
                break;
            default:
                LinkedHashMap linkedHashMap = (LinkedHashMap) serializable;
                Object obj = linkedHashMap.get(captureRequest);
                obj.getClass();
                if (((List) obj).size() != 1) {
                    StringBuilder sb = new StringBuilder("onCaptureFailed is not triggered for repeating requests. Request frame numbers: ");
                    Object obj2 = linkedHashMap.get(captureRequest);
                    obj2.getClass();
                    sb.append(((List) obj2).stream());
                    Log.i("CXCP", sb.toString());
                } else {
                    Object obj3 = linkedHashMap.get(captureRequest);
                    obj3.getClass();
                    nf0Var.d(captureRequest, ((Number) ((List) obj3).get(0)).longValue());
                }
                break;
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public final void onCaptureProcessProgressed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, int i) {
        int i2 = this.a;
        nf0 nf0Var = this.b;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
        switch (i2) {
            case 0:
                nf0Var.e(captureRequest, i);
                break;
            default:
                nf0Var.e(captureRequest, i);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public final void onCaptureProcessStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
        int i = this.a;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public void onCaptureResultAvailable(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        switch (this.a) {
            case 0:
                cameraExtensionSession.getClass();
                captureRequest.getClass();
                totalCaptureResult.getClass();
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.d;
                if (concurrentLinkedQueue.isEmpty()) {
                    vb vbVar = this.c;
                    nu nuVar = vbVar.Y;
                    nuVar.getClass();
                    long jIncrementAndGet = nu.b.incrementAndGet(nuVar);
                    vbVar.Z.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet));
                    concurrentLinkedQueue.add(Long.valueOf(jIncrementAndGet));
                }
                Object objRemove = concurrentLinkedQueue.remove();
                objRemove.getClass();
                this.b.c(captureRequest, totalCaptureResult, ((Number) objRemove).longValue());
                break;
            default:
                super.onCaptureResultAvailable(cameraExtensionSession, captureRequest, totalCaptureResult);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public final void onCaptureSequenceAborted(CameraExtensionSession cameraExtensionSession, int i) {
        int i2 = this.a;
        nf0 nf0Var = this.b;
        cameraExtensionSession.getClass();
        switch (i2) {
            case 0:
                nf0Var.f(i);
                break;
            default:
                nf0Var.f(i);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public final void onCaptureSequenceCompleted(CameraExtensionSession cameraExtensionSession, int i) {
        int i2 = this.a;
        nf0 nf0Var = this.b;
        vb vbVar = this.c;
        cameraExtensionSession.getClass();
        switch (i2) {
            case 0:
                Long l = (Long) vbVar.Z.get(cameraExtensionSession);
                l.getClass();
                nf0Var.g(i, l.longValue());
                break;
            default:
                Long l2 = (Long) vbVar.Z.get(cameraExtensionSession);
                l2.getClass();
                nf0Var.g(i, l2.longValue());
                break;
        }
    }

    @Override // android.hardware.camera2.CameraExtensionSession.ExtensionCaptureCallback
    public final void onCaptureStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, long j) {
        int i = this.a;
        Serializable serializable = this.d;
        vb vbVar = this.c;
        cameraExtensionSession.getClass();
        captureRequest.getClass();
        switch (i) {
            case 0:
                nu nuVar = vbVar.Y;
                nuVar.getClass();
                long jIncrementAndGet = nu.b.incrementAndGet(nuVar);
                vbVar.Z.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet));
                ((ConcurrentLinkedQueue) serializable).add(Long.valueOf(jIncrementAndGet));
                this.b.h(captureRequest, jIncrementAndGet, j);
                break;
            default:
                nu nuVar2 = vbVar.Y;
                nuVar2.getClass();
                long jIncrementAndGet2 = nu.b.incrementAndGet(nuVar2);
                vbVar.Z.put(cameraExtensionSession, Long.valueOf(jIncrementAndGet2));
                LinkedHashMap linkedHashMap = (LinkedHashMap) serializable;
                Object arrayList = linkedHashMap.get(captureRequest);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(captureRequest, arrayList);
                }
                ((List) arrayList).add(Long.valueOf(jIncrementAndGet2));
                this.b.h(captureRequest, jIncrementAndGet2, j);
                break;
        }
    }

    public ub(vb vbVar, nf0 nf0Var, LinkedHashMap linkedHashMap) {
        this.a = 1;
        this.c = vbVar;
        this.b = nf0Var;
        this.d = linkedHashMap;
    }
}
