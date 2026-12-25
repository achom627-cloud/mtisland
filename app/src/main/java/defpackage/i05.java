package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class i05 implements Comparable {
    public final j05 U;
    public final Bundle V;
    public final boolean W;
    public final int X;
    public final boolean Y;

    public i05(j05 j05Var, Bundle bundle, boolean z, int i, boolean z2) {
        this.U = j05Var;
        this.V = bundle;
        this.W = z;
        this.X = i;
        this.Y = z2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(i05 i05Var) {
        i05Var.getClass();
        boolean z = i05Var.Y;
        boolean z2 = i05Var.W;
        Bundle bundle = i05Var.V;
        boolean z3 = this.W;
        if (z3 && !z2) {
            return 1;
        }
        if (!z3 && z2) {
            return -1;
        }
        int i = this.X - i05Var.X;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle2 = this.V;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            bundle.getClass();
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z4 = this.Y;
        if (!z4 || z) {
            return (z4 || !z) ? 0 : -1;
        }
        return 1;
    }
}
