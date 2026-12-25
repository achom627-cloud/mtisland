package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class he5 {
    public final boolean a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final ge5 f;
    public final ju g;

    public he5(boolean z, long j, long j2, long j3, long j4, ge5 ge5Var) {
        ge5Var.getClass();
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = ge5Var;
        this.g = f4a.a(false);
    }

    public final void a(long j, Object obj) {
        if (this.g.a()) {
            this.f.a(obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Output ");
        sb.append(this.d);
        sb.append(" at ");
        sb.append((Object) h83.a(this.b));
        sb.append(" for ");
        e83.f(j33.p(sb, j, " was completed multiple times!"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof he5) {
            he5 he5Var = (he5) obj;
            if (this.a == he5Var.a && this.b == he5Var.b && this.c == he5Var.c && this.d == he5Var.d && this.e == he5Var.e && oz3.d(this.f, he5Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + uq1.c(uq1.c(uq1.c(uq1.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "StartedOutput(isOutOfOrder=" + this.a + ", cameraFrameNumber=" + ((Object) h83.a(this.b)) + ", cameraTimestamp=" + ((Object) ("CameraTimestamp(value=" + this.c + ')')) + ", cameraOutputSequence=" + this.d + ", cameraOutputNumber=" + this.e + ", outputListener=" + this.f + ')';
    }
}
