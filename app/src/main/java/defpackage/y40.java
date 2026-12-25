package defpackage;

import android.graphics.RenderEffect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y40 extends p00 {
    public final float c;
    public final float d;
    public final int e;

    public y40(float f, float f2, int i) {
        super(5);
        this.c = f;
        this.d = f2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y40)) {
            return false;
        }
        y40 y40Var = (y40) obj;
        return this.c == y40Var.c && this.d == y40Var.d && this.e == y40Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + kq5.d(this.d, Float.hashCode(this.c) * 31, 31);
    }

    @Override // defpackage.p00
    public final RenderEffect o() {
        float f = this.c;
        float f2 = this.d;
        return (f == 0.0f && f2 == 0.0f) ? RenderEffect.createOffsetEffect(0.0f, 0.0f) : RenderEffect.createBlurEffect(f, f2, p2a.b(this.e));
    }

    @Override // defpackage.p00
    public final String toString() {
        return kq5.q(hi0.p("BlurEffect(renderEffect=null, radiusX=", this.c, ", radiusY=", this.d, ", edgeTreatment="), dba.b(this.e), ")");
    }
}
