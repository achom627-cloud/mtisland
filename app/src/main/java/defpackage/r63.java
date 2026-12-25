package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class r63 implements Comparable {
    public final int U;
    public final int V;
    public final String W;
    public final String X;

    public r63(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.U = i;
        this.V = i2;
        this.W = str;
        this.X = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        r63 r63Var = (r63) obj;
        r63Var.getClass();
        int i = this.U - r63Var.U;
        return i == 0 ? this.V - r63Var.V : i;
    }
}
