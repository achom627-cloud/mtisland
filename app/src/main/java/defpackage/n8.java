package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n8 implements pq1 {
    public final pq1 a;
    public final float b;

    public n8(float f, pq1 pq1Var) {
        while (pq1Var instanceof n8) {
            pq1Var = ((n8) pq1Var).a;
            f += ((n8) pq1Var).b;
        }
        this.a = pq1Var;
        this.b = f;
    }

    @Override // defpackage.pq1
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n8)) {
            return false;
        }
        n8 n8Var = (n8) obj;
        return this.a.equals(n8Var.a) && this.b == n8Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
