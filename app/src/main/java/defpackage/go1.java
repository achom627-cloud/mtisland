package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class go1 {
    public final ez0 a;
    public final wl0 b;

    public go1(ez0 ez0Var, wl0 wl0Var) {
        this.a = ez0Var;
        this.b = wl0Var;
    }

    public final String toString() {
        wl0 wl0Var = this.b;
        cr1 cr1Var = (cr1) wl0Var.Y.Q(cr1.W);
        String str = cr1Var != null ? cr1Var.V : null;
        int iHashCode = hashCode();
        n58.b(16);
        String string = Integer.toString(iHashCode, 16);
        string.getClass();
        return "Request@" + string + (str != null ? kq5.o("[", str, "](") : "(") + "currentBounds()=" + this.a.c() + ", continuation=" + wl0Var + ")";
    }
}
