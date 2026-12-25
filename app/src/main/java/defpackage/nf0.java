package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nf0 extends CameraCaptureSession.CaptureCallback {
    public final String a;
    public final boolean b;
    public final ArrayList c;
    public final ArrayList d;
    public final List e;
    public final o83 f;
    public final ArrayMap g;
    public final ArrayMap h;
    public final t17 i;
    public final h27 j;
    public final long k;
    public final ei1 l;
    public volatile Integer m;

    public nf0(String str, boolean z, ArrayList arrayList, ArrayList arrayList2, List list, o83 o83Var, ArrayMap arrayMap, ArrayMap arrayMap2, t17 t17Var, h27 h27Var) {
        str.getClass();
        list.getClass();
        o83Var.getClass();
        h27Var.getClass();
        this.a = str;
        this.b = z;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = list;
        this.f = o83Var;
        this.g = arrayMap;
        this.h = arrayMap2;
        this.i = t17Var;
        this.j = h27Var;
        nu nuVar = qf0.b;
        nuVar.getClass();
        this.k = nu.b.incrementAndGet(nuVar);
        this.l = new ei1();
        if (arrayList.size() == arrayList2.size()) {
            return;
        }
        ev2.r("CaptureRequestList and CaptureMetadataList must have a 1:1 mapping.");
        throw null;
    }

    public final int a() {
        int iIntValue;
        if (this.m != null) {
            Integer num = this.m;
            if (num != null) {
                return num.intValue();
            }
            throw new IllegalStateException(("SequenceNumber has not been set for " + this + '!').toString());
        }
        synchronized (this) {
            Integer num2 = this.m;
            if (num2 == null) {
                throw new IllegalStateException(("SequenceNumber has not been set for " + this + '!').toString());
            }
            iIntValue = num2.intValue();
        }
        return iIntValue;
    }

    public final void b(z46 z46Var, long j, y46 y46Var) {
        this.f.s(this);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((k46) list.get(i)).I(z46Var, j, y46Var);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = z46Var.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((k46) z46Var.g().d.get(i2)).I(z46Var, j, y46Var);
        }
        Trace.endSection();
    }

    public final void c(CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult, long j) {
        Trace.beginSection("onCaptureCompleted");
        Trace.beginSection("onCaptureSequenceComplete");
        this.f.s(this);
        Trace.endSection();
        z46 z46VarI = i(captureRequest);
        se seVar = new se(totalCaptureResult, this.a, z46VarI);
        Trace.beginSection("onTotalCaptureResult");
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((k46) list.get(i)).h(z46VarI, j, seVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = z46VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((k46) z46VarI.g().d.get(i2)).h(z46VarI, j, seVar);
        }
        Trace.endSection();
        Trace.endSection();
        Trace.beginSection("onComplete");
        Trace.beginSection("InvokeInternalListeners");
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            ((k46) list.get(i3)).Q(z46VarI, j, seVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size4 = z46VarI.g().d.size();
        for (int i4 = 0; i4 < size4; i4++) {
            ((k46) z46VarI.g().d.get(i4)).Q(z46VarI, j, seVar);
        }
        Trace.endSection();
        Trace.endSection();
        Trace.endSection();
    }

    public final void d(CaptureRequest captureRequest, long j) {
        Trace.beginSection("onCaptureFailed");
        this.l.e0(mm7.a);
        z46 z46VarI = i(captureRequest);
        b(z46VarI, j, new px2(z46VarI, j));
        Trace.endSection();
    }

    public final void e(CaptureRequest captureRequest, int i) {
        Trace.beginSection("onCaptureProcessProgressed");
        z46 z46VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((k46) list.get(i2)).g(z46VarI, i);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = z46VarI.g().d.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((k46) z46VarI.g().d.get(i3)).g(z46VarI, i);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void f(int i) {
        Trace.beginSection("onCaptureSequenceAborted");
        this.l.e0(mm7.a);
        this.f.s(this);
        if (a() != i) {
            String str = "onCaptureSequenceAborted was invoked on " + a() + ", but expected " + i + '!';
            this.j.getClass();
            Log.w("CXCP", str);
        }
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            z46 z46Var = (z46) arrayList.get(i2);
            List list = this.e;
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((k46) list.get(i3)).E(z46Var);
            }
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            z46 z46Var2 = (z46) arrayList.get(i4);
            int size4 = z46Var2.g().d.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((k46) z46Var2.g().d.get(i5)).E(z46Var2);
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void g(int i, long j) {
        Trace.beginSection("onCaptureSequenceCompleted");
        this.l.e0(mm7.a);
        this.f.s(this);
        if (a() != i) {
            String str = "onCaptureSequenceCompleted was invoked on " + a() + ", but expected " + i + '!';
            this.j.getClass();
            Log.w("CXCP", str);
        }
        Trace.beginSection("InvokeInternalListeners");
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            z46 z46Var = (z46) arrayList.get(i2);
            List list = this.e;
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((k46) list.get(i3)).y(z46Var, j);
            }
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = arrayList.size();
        for (int i4 = 0; i4 < size3; i4++) {
            z46 z46Var2 = (z46) arrayList.get(i4);
            int size4 = z46Var2.g().d.size();
            for (int i5 = 0; i5 < size4; i5++) {
                ((k46) z46Var2.g().d.get(i5)).y(z46Var2, j);
            }
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final void h(CaptureRequest captureRequest, long j, long j2) {
        Trace.beginSection("onCaptureStarted");
        this.l.e0(mm7.a);
        z46 z46VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((k46) list.get(i)).F(z46VarI, j, j2);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = z46VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((k46) z46VarI.g().d.get(i2)).F(z46VarI, j, j2);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final z46 i(CaptureRequest captureRequest) {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (arrayList.get(i) == captureRequest) {
                return (z46) this.d.get(i);
            }
        }
        e83.w("Failed to find CaptureRequest ", captureRequest, " in ", arrayList);
        return null;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j) {
        s17 s17Var;
        Object obj;
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        surface.getClass();
        Trace.beginSection("onCaptureBufferLost");
        u17 u17Var = (u17) this.g.get(surface);
        ArrayMap arrayMap = this.h;
        if (u17Var == null) {
            je5 je5Var = (je5) arrayMap.get(surface);
            u17 u17Var2 = null;
            if (je5Var != null) {
                int i = je5Var.a;
                ArrayList arrayList = this.i.b0;
                int size = arrayList.size();
                int i2 = 0;
                do {
                    if (i2 >= size) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList.get(i2);
                        i2++;
                    }
                } while (((s17) obj).a != i);
                s17Var = (s17) obj;
            } else {
                s17Var = null;
            }
            if (s17Var != null) {
                sk0 sk0Var = s17Var.j;
                if (sk0Var == null) {
                    oz3.i("stream");
                    throw null;
                }
                u17Var2 = new u17(sk0Var.a);
            }
            u17Var = u17Var2;
        }
        je5 je5Var2 = (je5) arrayMap.get(surface);
        if (u17Var == null) {
            StringBuilder sb = new StringBuilder("Unable to find the streamId for ");
            sb.append(surface);
            ev2.l(sb, " on ", h83.a(j));
            return;
        }
        if (je5Var2 == null) {
            StringBuilder sb2 = new StringBuilder("Unable to find the outputId for ");
            sb2.append(surface);
            ev2.l(sb2, " on ", h83.a(j));
            return;
        }
        z46 z46VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((k46) list.get(i3)).getClass();
            z46VarI.getClass();
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size3 = z46VarI.g().d.size();
        for (int i4 = 0; i4 < size3; i4++) {
            ((k46) z46VarI.g().d.get(i4)).getClass();
        }
        Trace.endSection();
        Trace.beginSection("InvokeInternalListeners");
        int size4 = list.size();
        for (int i5 = 0; i5 < size4; i5++) {
            ((k46) list.get(i5)).m(z46VarI, j, u17Var.a, je5Var2.a);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size5 = z46VarI.g().d.size();
        for (int i6 = 0; i6 < size5; i6++) {
            ((k46) z46VarI.g().d.get(i6)).m(z46VarI, j, u17Var.a, je5Var2.a);
        }
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        totalCaptureResult.getClass();
        c(captureRequest, totalCaptureResult, totalCaptureResult.getFrameNumber());
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        captureFailure.getClass();
        Trace.beginSection("onCaptureFailed");
        this.l.e0(mm7.a);
        z46 z46VarI = i(captureRequest);
        b(z46VarI, captureFailure.getFrameNumber(), new ac(z46VarI, captureFailure));
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        captureResult.getClass();
        Trace.beginSection("onCaptureProgressed");
        long frameNumber = captureResult.getFrameNumber();
        te teVar = new te(captureResult, this.a);
        z46 z46VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((k46) list.get(i)).G(z46VarI, frameNumber, teVar);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = z46VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((k46) z46VarI.g().d.get(i2)).G(z46VarI, frameNumber, teVar);
        }
        Trace.endSection();
        Trace.endSection();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i) {
        cameraCaptureSession.getClass();
        f(i);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i, long j) {
        cameraCaptureSession.getClass();
        g(i, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        h(captureRequest, j2, j);
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onReadoutStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j, long j2) {
        cameraCaptureSession.getClass();
        captureRequest.getClass();
        Trace.beginSection("onReadoutStarted");
        z46 z46VarI = i(captureRequest);
        Trace.beginSection("InvokeInternalListeners");
        List list = this.e;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((k46) list.get(i)).r(z46VarI, j2, j);
        }
        Trace.endSection();
        Trace.beginSection("InvokeRequestListeners");
        int size2 = z46VarI.g().d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((k46) z46VarI.g().d.get(i2)).r(z46VarI, j2, j);
        }
        Trace.endSection();
        Trace.endSection();
    }

    public final String toString() {
        return "Camera2CaptureSequence-" + this.k;
    }
}
