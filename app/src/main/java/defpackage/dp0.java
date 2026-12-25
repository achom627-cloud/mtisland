package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dp0 {
    public static final /* synthetic */ int c = 0;
    public final gp0 a;
    public final gp0 b;

    static {
        fp0 fp0Var = gp0.Companion;
    }

    public /* synthetic */ dp0() {
        this(new gp0(0L, false, 0.0f, false, false, false, 262143), new gp0(0L, false, 0.0f, false, false, false, 262143));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp0)) {
            return false;
        }
        dp0 dp0Var = (dp0) obj;
        return oz3.d(this.a, dp0Var.a) && oz3.d(this.b, dp0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CapsuleCardAppearance(day=" + this.a + ", night=" + this.b + ")";
    }

    public dp0(gp0 gp0Var, gp0 gp0Var2) {
        this.a = gp0Var;
        this.b = gp0Var2;
    }
}
