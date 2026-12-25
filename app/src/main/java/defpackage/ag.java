package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag {
    public final PathMeasure a;

    public ag(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final boolean a(float f, float f2, zf zfVar, boolean z) {
        if (zfVar instanceof zf) {
            return this.a.getSegment(f, f2, zfVar.a, z);
        }
        b66.o("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void b(zf zfVar, boolean z) {
        Path path;
        if (zfVar == null) {
            path = null;
        } else {
            if (!(zfVar instanceof zf)) {
                b66.o("Unable to obtain android.graphics.Path");
                return;
            }
            path = zfVar.a;
        }
        this.a.setPath(path, z);
    }
}
