package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface os3 extends a06 {
    public static final fw n = new fw("camerax.core.imageOutput.targetAspectRatio", ft.class, null);
    public static final fw o;
    public static final fw p;
    public static final fw q;
    public static final fw r;
    public static final fw s;
    public static final fw t;
    public static final fw u;
    public static final fw v;
    public static final fw w;

    static {
        Class cls = Integer.TYPE;
        o = new fw("camerax.core.imageOutput.targetRotation", cls, null);
        p = new fw("camerax.core.imageOutput.appTargetRotation", cls, null);
        q = new fw("camerax.core.imageOutput.mirrorMode", cls, null);
        r = new fw("camerax.core.imageOutput.targetResolution", Size.class, null);
        s = new fw("camerax.core.imageOutput.defaultResolution", Size.class, null);
        t = new fw("camerax.core.imageOutput.maxResolution", Size.class, null);
        u = new fw("camerax.core.imageOutput.supportedResolutions", List.class, null);
        v = new fw("camerax.core.imageOutput.resolutionSelector", e56.class, null);
        w = new fw("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void y(os3 os3Var) {
        boolean zA = os3Var.a(n);
        boolean z = ((Size) os3Var.c(r, null)) != null;
        if (zA && z) {
            ev2.o("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (((e56) os3Var.c(v, null)) != null) {
            if (zA || z) {
                ev2.o("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int z(int i) {
        return ((Integer) c(o, Integer.valueOf(i))).intValue();
    }
}
