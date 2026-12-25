package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 {
    public final int a;
    public final db2 b;
    public final ci0 c;

    public fu3(int i, db2 db2Var, ci0 ci0Var) {
        db2Var.getClass();
        this.a = i;
        this.b = db2Var;
        this.c = ci0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fu3) {
            fu3 fu3Var = (fu3) obj;
            return this.a == fu3Var.a && oz3.d(this.b, fu3Var.b) && this.c == fu3Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "ConfiguredOutput(streamId=" + ((Object) u17.a(this.a)) + ", deferrableSurface=" + this.b + ", graph=" + this.c + ')';
    }
}
