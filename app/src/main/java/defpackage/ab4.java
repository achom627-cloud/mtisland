package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ab4 implements dy7 {
    public x83 a;
    public ji5 b;
    public final ji5 c = a5a.k(Boolean.FALSE);

    public final long a() {
        kc2 kc2Var;
        if (this.b == null) {
            x83 x83Var = this.a;
            if (x83Var == null || (kc2Var = (kc2) x83Var.c()) == null) {
                kc2Var = kc2.c;
            }
            this.b = a5a.k(kc2Var);
            this.a = null;
        }
        ji5 ji5Var = this.b;
        ji5Var.getClass();
        return ((kc2) ji5Var.getValue()).a;
    }

    public final boolean b() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }
}
