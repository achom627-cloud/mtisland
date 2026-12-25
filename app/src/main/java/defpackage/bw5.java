package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bw5 {
    public static final bw5 d = new bw5(0.0f, new be1(0.0f, 0.0f), 0);
    public final float a;
    public final be1 b;
    public final int c;

    public bw5(float f, be1 be1Var, int i) {
        this.a = f;
        this.b = be1Var;
        this.c = i;
        if (Float.isNaN(f)) {
            ev2.o("current must not be NaN");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bw5)) {
            return false;
        }
        bw5 bw5Var = (bw5) obj;
        return this.a == bw5Var.a && oz3.d(this.b, bw5Var.b) && this.c == bw5Var.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return hi0.j(this.c, ")", sb);
    }
}
