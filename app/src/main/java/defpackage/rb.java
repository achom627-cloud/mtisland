package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class rb implements yg0 {
    public final nh0 U;
    public final CameraCaptureSession V;
    public final zf0 W;
    public final Handler X;

    public rb(nh0 nh0Var, CameraCaptureSession cameraCaptureSession, zf0 zf0Var, Handler handler) {
        nh0Var.getClass();
        zf0Var.getClass();
        handler.getClass();
        this.U = nh0Var;
        this.V = cameraCaptureSession;
        this.W = zf0Var;
        this.X = handler;
        lu luVar = si0.a;
        luVar.getClass();
        lu.b.incrementAndGet(luVar);
    }

    @Override // defpackage.yg0
    public final Integer A(ArrayList arrayList, nf0 nf0Var) throws Throwable {
        double d;
        Integer numValueOf;
        arrayList.getClass();
        StringBuilder sb = new StringBuilder("CXCP#setRepeatingBurst-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                d = 1000000.0d;
                try {
                    try {
                        numValueOf = Integer.valueOf(this.V.setRepeatingBurst(arrayList, nf0Var, this.X));
                    } catch (Exception e) {
                        e = e;
                        int i = 0;
                        if (e instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            CameraAccessException cameraAccessException = (CameraAccessException) e;
                            int reason = cameraAccessException.getReason();
                            if (reason == 1) {
                                i = 3;
                            } else if (reason == 2) {
                                i = 6;
                            } else if (reason != 3) {
                                if (reason == 4) {
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                            }
                            zf0Var.a(i, strV, true);
                        } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            zf0Var.a(9, strV, false);
                        } else {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        numValueOf = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                d = 1000000.0d;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return numValueOf;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
        }
    }

    @Override // defpackage.yg0
    public final boolean B(List list) throws Throwable {
        double d;
        mm7 mm7Var;
        StringBuilder sb = new StringBuilder("CXCP#finalizeOutputConfigurations-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                try {
                    CameraCaptureSession cameraCaptureSession = this.V;
                    d = 1000000.0d;
                    try {
                        ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add((OutputConfiguration) ((pf) it.next()).r(m26.a(OutputConfiguration.class)));
                        }
                        cameraCaptureSession.finalizeOutputConfigurations(arrayList);
                        mm7Var = mm7.a;
                    } catch (Exception e) {
                        e = e;
                        if (e instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            CameraAccessException cameraAccessException = (CameraAccessException) e;
                            int reason = cameraAccessException.getReason();
                            int i = 3;
                            if (reason != 1) {
                                if (reason == 2) {
                                    i = 6;
                                } else if (reason == 3) {
                                    i = 0;
                                } else if (reason == 4) {
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                            }
                            zf0Var.a(i, strV, true);
                        } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            zf0Var.a(9, strV, false);
                        } else {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        mm7Var = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / 1000000.0d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                d = 1000000.0d;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return mm7Var != null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // defpackage.yg0
    public final boolean C() throws Throwable {
        double d;
        mm7 mm7Var;
        StringBuilder sb = new StringBuilder("CXCP#stopRepeating-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                this.V.stopRepeating();
                mm7Var = mm7.a;
                d = 1000000.0d;
            } catch (Exception e) {
                d = 1000000.0d;
                try {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        int i = 3;
                        if (reason != 1) {
                            if (reason == 2) {
                                i = 6;
                            } else if (reason == 3) {
                                i = 0;
                            } else if (reason == 4) {
                                i = 1;
                            } else if (reason != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                i = 11;
                            } else {
                                i = 2;
                            }
                        }
                        zf0Var.a(i, strV, true);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        zf0Var.a(9, strV, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    mm7Var = null;
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return mm7Var != null;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.V.close();
    }

    @Override // defpackage.yg0
    public final boolean e0() throws Throwable {
        double d;
        mm7 mm7Var;
        StringBuilder sb = new StringBuilder("CXCP#abortCaptures-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                this.V.abortCaptures();
                mm7Var = mm7.a;
                d = 1000000.0d;
            } catch (Exception e) {
                d = 1000000.0d;
                try {
                    if (e instanceof CameraAccessException) {
                        Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                        CameraAccessException cameraAccessException = (CameraAccessException) e;
                        int reason = cameraAccessException.getReason();
                        int i = 3;
                        if (reason != 1) {
                            if (reason == 2) {
                                i = 6;
                            } else if (reason == 3) {
                                i = 0;
                            } else if (reason == 4) {
                                i = 1;
                            } else if (reason != 5) {
                                Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                i = 11;
                            } else {
                                i = 2;
                            }
                        }
                        zf0Var.a(i, strV, true);
                    } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                        Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                        zf0Var.a(9, strV, false);
                    } else {
                        if (!(e instanceof IllegalStateException)) {
                            throw e;
                        }
                        Log.d("CXCP", "Failed to execute call: Camera may be closed");
                    }
                    mm7Var = null;
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return mm7Var != null;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
        }
    }

    @Override // defpackage.yg0
    public final Surface getInputSurface() {
        return this.V.getInputSurface();
    }

    @Override // defpackage.yg0
    public final Integer j0(CaptureRequest captureRequest, nf0 nf0Var) throws Throwable {
        double d;
        Integer numValueOf;
        captureRequest.getClass();
        StringBuilder sb = new StringBuilder("CXCP#capture-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                d = 1000000.0d;
                try {
                    try {
                        numValueOf = Integer.valueOf(this.V.capture(captureRequest, nf0Var, this.X));
                    } catch (Exception e) {
                        e = e;
                        int i = 0;
                        if (e instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            CameraAccessException cameraAccessException = (CameraAccessException) e;
                            int reason = cameraAccessException.getReason();
                            if (reason == 1) {
                                i = 3;
                            } else if (reason == 2) {
                                i = 6;
                            } else if (reason != 3) {
                                if (reason == 4) {
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                            }
                            zf0Var.a(i, strV, true);
                        } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            zf0Var.a(9, strV, false);
                        } else {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        numValueOf = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                d = 1000000.0d;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return numValueOf;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
        }
    }

    @Override // defpackage.yg0
    public final Integer o(CaptureRequest captureRequest, nf0 nf0Var) throws Throwable {
        double d;
        Integer numValueOf;
        captureRequest.getClass();
        StringBuilder sb = new StringBuilder("CXCP#setRepeatingRequest-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                d = 1000000.0d;
                try {
                    try {
                        numValueOf = Integer.valueOf(this.V.setRepeatingRequest(captureRequest, nf0Var, this.X));
                    } catch (Exception e) {
                        e = e;
                        int i = 0;
                        if (e instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            CameraAccessException cameraAccessException = (CameraAccessException) e;
                            int reason = cameraAccessException.getReason();
                            if (reason == 1) {
                                i = 3;
                            } else if (reason == 2) {
                                i = 6;
                            } else if (reason != 3) {
                                if (reason == 4) {
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                            }
                            zf0Var.a(i, strV, true);
                        } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            zf0Var.a(9, strV, false);
                        } else {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        numValueOf = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                d = 1000000.0d;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return numValueOf;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
        }
    }

    @Override // defpackage.yg0
    public final Integer q(ArrayList arrayList, nf0 nf0Var) throws Throwable {
        double d;
        Integer numValueOf;
        arrayList.getClass();
        StringBuilder sb = new StringBuilder("CXCP#captureBurst-");
        nh0 nh0Var = this.U;
        sb.append(nh0Var.v());
        String string = sb.toString();
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            Trace.beginSection(string);
            String strV = nh0Var.v();
            zf0 zf0Var = this.W;
            try {
                d = 1000000.0d;
                try {
                    try {
                        numValueOf = Integer.valueOf(this.V.captureBurst(arrayList, nf0Var, this.X));
                    } catch (Exception e) {
                        e = e;
                        int i = 0;
                        if (e instanceof CameraAccessException) {
                            Log.w("CXCP", "Failed to execute call: Camera encountered an error: " + e.getMessage());
                            CameraAccessException cameraAccessException = (CameraAccessException) e;
                            int reason = cameraAccessException.getReason();
                            if (reason == 1) {
                                i = 3;
                            } else if (reason == 2) {
                                i = 6;
                            } else if (reason != 3) {
                                if (reason == 4) {
                                    i = 1;
                                } else if (reason != 5) {
                                    Log.w("CXCP", "Unexpected CameraAccessException: " + cameraAccessException);
                                    i = 11;
                                } else {
                                    i = 2;
                                }
                            }
                            zf0Var.a(i, strV, true);
                        } else if ((e instanceof IllegalArgumentException) || (e instanceof SecurityException) || (e instanceof UnsupportedOperationException) || (e instanceof NullPointerException)) {
                            Log.w("CXCP", "Failed to execute call: Unexpected exception: " + e.getMessage());
                            zf0Var.a(9, strV, false);
                        } else {
                            if (!(e instanceof IllegalStateException)) {
                                throw e;
                            }
                            Log.d("CXCP", "Failed to execute call: Camera may be closed");
                        }
                        numValueOf = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                d = 1000000.0d;
            }
            Log.d("CXCP", uq1.l(new Object[]{Double.valueOf(uq1.e(jElapsedRealtimeNanos) / d)}, 1, null, "%.3f ms", uq1.m(string, " - ")));
            return numValueOf;
        } catch (Throwable th2) {
            th = th2;
            d = 1000000.0d;
        }
    }

    @Override // defpackage.yg0
    public final nh0 q0() {
        return this.U;
    }

    @Override // defpackage.vn7
    public Object r(pb1 pb1Var) {
        if (pb1Var.equals(m26.a(CameraCaptureSession.class))) {
            return this.V;
        }
        return null;
    }
}
