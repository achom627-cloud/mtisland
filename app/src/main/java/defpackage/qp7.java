package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface qp7 extends m87, ks3 {
    public static final fw C = new fw("camerax.core.useCase.defaultSessionConfig", jm6.class, null);
    public static final fw D = new fw("camerax.core.useCase.defaultCaptureConfig", q01.class, null);
    public static final fw E = new fw("camerax.core.useCase.sessionConfigUnpacker", el0.class, null);
    public static final fw F = new fw("camerax.core.useCase.captureConfigUnpacker", dl0.class, null);
    public static final fw G;
    public static final fw H;
    public static final fw I;
    public static final fw J;
    public static final fw K;
    public static final fw L;
    public static final fw M;
    public static final fw N;
    public static final fw O;
    public static final fw P;
    public static final fw Q;
    public static final fw R;
    public static final fw S;

    static {
        Class cls = Integer.TYPE;
        G = new fw("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        H = new fw("camerax.core.useCase.sessionType", cls, null);
        I = new fw("camerax.core.useCase.targetFrameRate", Range.class, null);
        J = new fw("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        K = new fw("camerax.core.useCase.resolutionToMaxFrameRate", Map.class, null);
        Class cls2 = Boolean.TYPE;
        L = new fw("camerax.core.useCase.zslDisabled", cls2, null);
        M = new fw("camerax.core.useCase.highResolutionDisabled", cls2, null);
        N = new fw("camerax.core.useCase.captureType", sp7.class, null);
        O = new fw("camerax.core.useCase.previewStabilizationMode", cls, null);
        P = new fw("camerax.core.useCase.videoStabilizationMode", cls, null);
        Q = new fw("camerax.core.useCase.isVideoQualitySelectorDefault", Boolean.class, null);
        R = new fw("camerax.core.useCase.takePictureManagerProvider", op7.class, null);
        S = new fw("camerax.core.useCase.streamUseCase", b27.class, null);
    }

    default b27 l() {
        b27 b27Var = (b27) c(S, b27.V);
        Objects.requireNonNull(b27Var);
        return b27Var;
    }

    default sp7 m() {
        return (sp7) h(N);
    }

    default int n() {
        return ((Integer) c(P, 0)).intValue();
    }

    default int p(Size size) {
        Map map = (Map) c(K, null);
        if (map == null || !map.containsKey(size)) {
            return Integer.MAX_VALUE;
        }
        Integer num = (Integer) map.get(size);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    default int v() {
        return ((Integer) c(O, 0)).intValue();
    }
}
