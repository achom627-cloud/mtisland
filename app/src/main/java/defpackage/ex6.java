package defpackage;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ex6 extends x80 {
    public final long a;

    public ex6(long j) {
        this.a = j;
    }

    @Override // defpackage.x80
    public final void a(float f, long j, sf sfVar) {
        sfVar.f(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = ef1.b(ef1.e(jB) * f, jB);
        }
        sfVar.h(jB);
        if (((Shader) sfVar.d) != null) {
            sfVar.k(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ex6) {
            return ef1.d(this.a, ((ex6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = ef1.k;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return kq5.o("SolidColor(value=", ef1.j(this.a), ")");
    }
}
