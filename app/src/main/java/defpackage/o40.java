package defpackage;

import android.graphics.BlendModeColorFilter;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o40 {
    public final BlendModeColorFilter a;
    public final long b;
    public final int c;

    public o40(int i, long j) {
        this.a = new BlendModeColorFilter(hw4.j(j), w1a.c(i));
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o40)) {
            return false;
        }
        o40 o40Var = (o40) obj;
        return ef1.d(this.b, o40Var.b) && this.c == o40Var.c;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return j33.o("BlendModeColorFilter(color=", ef1.j(this.b), ", blendMode=", d6a.c(this.c), ")");
    }
}
