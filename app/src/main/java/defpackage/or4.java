package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.compat.quirk.RepeatingStreamConstraintForVideoRecordingQuirk;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class or4 extends to7 {
    public final bj0 q;
    public final cf2 r;
    public final Size s;
    public final Object t;
    public gm6 u;
    public tt3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    public or4(bj0 bj0Var, nr4 nr4Var, cf2 cf2Var) {
        Size[] outputSizes;
        Size[] sizeArr;
        super(nr4Var);
        bj0Var.getClass();
        cf2Var.getClass();
        this.q = bj0Var;
        this.r = cf2Var;
        Size size = pr4.a;
        vi0 vi0Var = bj0Var.b;
        CameraCharacteristics.Key key = CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP;
        key.getClass();
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) ((if0) vi0Var).c(key);
        Size size2 = null;
        if (streamConfigurationMap == null) {
            if (cba.f("CXCP", 6)) {
                Log.e("CXCP", "Can not retrieve SCALER_STREAM_CONFIGURATION_MAP.");
            }
            outputSizes = null;
        } else {
            outputSizes = streamConfigurationMap.getOutputSizes(34);
        }
        if (outputSizes != null && outputSizes.length != 0) {
            Size size3 = q47.a;
            if (((RepeatingStreamConstraintForVideoRecordingQuirk) xc2.a().b(RepeatingStreamConstraintForVideoRecordingQuirk.class)) == null) {
                sizeArr = outputSizes;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Size size4 : outputSizes) {
                    if (q47.b.compare(size4, q47.a) >= 0) {
                        arrayList.add(size4);
                    }
                }
                sizeArr = (Size[]) arrayList.toArray(new Size[0]);
            }
            if (sizeArr.length != 0) {
                outputSizes = sizeArr;
            } else if (cba.f("CXCP", 5)) {
                Log.w("CXCP", "No supported output size list, fallback to current list");
            }
            if (outputSizes.length > 1) {
                e53 e53Var = new e53(27);
                if (outputSizes.length > 1) {
                    Arrays.sort(outputSizes, e53Var);
                }
            }
            Size sizeC = cf2Var.c();
            long jMin = Math.min(307200L, ((long) sizeC.getWidth()) * ((long) sizeC.getHeight()));
            int length = outputSizes.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    Size size5 = outputSizes[i];
                    long width = ((long) size5.getWidth()) * ((long) size5.getHeight());
                    if (width == jMin) {
                        size = size5;
                    } else if (width <= jMin) {
                        i++;
                        size2 = size5;
                    } else if (size2 != null) {
                        size = size2;
                    }
                }
                if (size2 == null) {
                    size = outputSizes[0];
                } else {
                    size = size2;
                }
            }
        }
        this.s = size;
        this.t = new Object();
    }

    public final tt3 F(Size size) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        tt3 tt3Var = this.v;
        if (tt3Var != null) {
            tt3Var.a();
        }
        tt3 tt3Var2 = new tt3(surface, size, this.h.t());
        this.v = tt3Var2;
        d89.g(tt3Var2.e).a(new kd(25, surface, surfaceTexture), faa.c());
        return tt3Var2;
    }

    public final fm6 G(Size size) {
        tt3 tt3VarF;
        synchronized (this.t) {
            tt3VarF = F(size);
        }
        gm6 gm6Var = this.u;
        if (gm6Var != null) {
            gm6Var.b();
        }
        gm6 gm6Var2 = new gm6(new mr3(this, size, 1));
        this.u = gm6Var2;
        fm6 fm6VarD = fm6.d(new nr4(), size);
        fm6VarD.b.c = 1;
        fm6VarD.b(tt3VarF, ul2.d, -1);
        fm6VarD.f = gm6Var2;
        return fm6VarD;
    }

    @Override // defpackage.to7
    public final qp7 g(boolean z, tp7 tp7Var) {
        tp7Var.getClass();
        this.q.getClass();
        this.r.getClass();
        return new nr4();
    }

    @Override // defpackage.to7
    public final pp7 l(zl1 zl1Var) {
        zl1Var.getClass();
        this.q.getClass();
        this.r.getClass();
        return new m7a(18);
    }

    @Override // defpackage.to7
    public final gx y(gx gxVar, gx gxVar2) {
        Size size = this.s;
        D(qz8.k(G(size).c()));
        uw uwVarB = gxVar.b();
        uwVarB.c = size;
        return uwVarB.a();
    }

    @Override // defpackage.to7
    public final void z() {
        gm6 gm6Var = this.u;
        if (gm6Var != null) {
            gm6Var.b();
        }
        this.u = null;
        synchronized (this.t) {
            try {
                tt3 tt3Var = this.v;
                if (tt3Var != null) {
                    tt3Var.a();
                }
                this.v = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
