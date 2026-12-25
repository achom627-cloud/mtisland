package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tn4 {
    public final int a;
    public final n93 b;
    public final ei1 c;

    public tn4(int i, n93 n93Var, ei1 ei1Var) {
        n93Var.getClass();
        this.a = i;
        this.b = n93Var;
        this.c = ei1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof tn4) {
            tn4 tn4Var = (tn4) obj;
            return this.a == tn4Var.a && oz3.d(this.b, tn4Var.b) && this.c == tn4Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "MeasureRequest(widthPx=" + this.a + ", content=" + this.b + ", result=" + this.c + ")";
    }
}
