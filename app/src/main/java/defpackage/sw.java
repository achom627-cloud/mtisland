package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sw implements js3 {
    public final u77 a;
    public final long b;
    public final int c;
    public final Matrix d;
    public final int e;

    public sw(u77 u77Var, long j, int i, Matrix matrix, int i2) {
        if (u77Var == null) {
            b66.d("Null tagBundle");
            throw null;
        }
        this.a = u77Var;
        this.b = j;
        this.c = i;
        this.d = matrix;
        this.e = i2;
    }

    @Override // defpackage.js3
    public final u77 a() {
        return this.a;
    }

    @Override // defpackage.js3
    public final int b() {
        return this.e;
    }

    @Override // defpackage.js3
    public final long c() {
        return this.b;
    }

    @Override // defpackage.js3
    public final int d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sw)) {
            return false;
        }
        sw swVar = (sw) obj;
        return this.a.equals(swVar.a) && this.b == swVar.b && this.c == swVar.c && this.d.equals(swVar.d) && this.e == swVar.e;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return this.e ^ ((((((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableImageInfo{tagBundle=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", rotationDegrees=");
        sb.append(this.c);
        sb.append(", sensorToBufferTransformMatrix=");
        sb.append(this.d);
        sb.append(", flashState=");
        return hi0.j(this.e, "}", sb);
    }
}
