package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vo7 {
    public final z83 a;
    public final qg3 b;
    public final lm6 c;
    public final m74 d;

    public vo7(z83 z83Var, qg3 qg3Var, lm6 lm6Var, m74 m74Var) {
        z83Var.getClass();
        this.a = z83Var;
        this.b = qg3Var;
        this.c = lm6Var;
        this.d = m74Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!vo7.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        vo7 vo7Var = (vo7) obj;
        return this.c == vo7Var.c && this.b == vo7Var.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.c.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "UseCaseCameraConfig(cameraGraphFactory=" + this.a + ", graphStateToCameraStateAdapter=" + this.b + ", sessionConfigAdapter=" + this.c + ", sessionProcessor=null, lazyCreationResult=" + this.d + ')';
    }
}
