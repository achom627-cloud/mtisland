package androidx.camera.core.internal.compat.quirk;

import defpackage.es3;
import defpackage.qp7;
import defpackage.sp7;
import defpackage.to7;
import defpackage.yy5;
import defpackage.zs5;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ImageCaptureFailedForSpecificCombinationQuirk implements yy5 {
    public static final HashSet a = new HashSet(Arrays.asList("pixel 4a", "pixel 4a (5g)", "pixel 5", "pixel 5a"));

    public static boolean b(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.size() == 3) {
            Iterator it = linkedHashSet.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (it.hasNext()) {
                to7 to7Var = (to7) it.next();
                if (to7Var instanceof zs5) {
                    z = true;
                } else if (to7Var instanceof es3) {
                    z3 = true;
                } else if (to7Var.h.a(qp7.N)) {
                    z2 = to7Var.h.m() == sp7.X;
                }
            }
            if (z && z2 && z3) {
                return true;
            }
        }
        return false;
    }
}
