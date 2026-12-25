package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class if5 {
    public final long a;
    public final wf5 b;

    public if5() {
        long jC = hw4.c(4284900966L);
        wf5 wf5VarB = ze9.b(3, 0.0f);
        this.a = jC;
        this.b = wf5VarB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!if5.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        if5 if5Var = (if5) obj;
        return ef1.d(this.a, if5Var.a) && oz3.d(this.b, if5Var.b);
    }

    public final int hashCode() {
        int i = ef1.k;
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + ef1.j(this.a) + ", drawPadding=" + this.b + ")";
    }
}
