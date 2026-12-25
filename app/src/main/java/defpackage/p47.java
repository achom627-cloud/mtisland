package defpackage;

import android.util.Rational;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p47 {
    public final int a;
    public final int b;
    public final Rational c;
    public final boolean d;

    public p47(mi0 mi0Var, Rational rational) {
        this.a = mi0Var.d();
        this.b = mi0Var.e();
        this.c = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.d = z;
    }

    public final Size a(os3 os3Var) {
        int iZ = os3Var.z(0);
        Size size = (Size) os3Var.c(os3.r, null);
        if (size != null) {
            int iB = caa.b(caa.d(iZ), this.a, 1 == this.b);
            if (iB == 90 || iB == 270) {
                return new Size(size.getHeight(), size.getWidth());
            }
        }
        return size;
    }
}
