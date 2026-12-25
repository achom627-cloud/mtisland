package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cg6 {
    public long a;
    public hs7 b;
    public boolean c;
    public float d;
    public final dm e = new dm(0.0f);
    public dm f;
    public long g;
    public long h;

    public final String toString() {
        long j = this.a;
        hs7 hs7Var = this.b;
        boolean z = this.c;
        float f = this.d;
        dm dmVar = this.f;
        long j2 = this.g;
        long j3 = this.h;
        StringBuilder sb = new StringBuilder("progress nanos: ");
        sb.append(j);
        sb.append(", animationSpec: ");
        sb.append(hs7Var);
        sb.append(", isComplete: ");
        sb.append(z);
        sb.append(", value: ");
        sb.append(f);
        sb.append(", start: ");
        sb.append(this.e);
        sb.append(", initialVelocity: ");
        sb.append(dmVar);
        kq5.A(sb, ", durationNanos: ", j2, ", animationSpecDuration: ");
        sb.append(j3);
        return sb.toString();
    }
}
