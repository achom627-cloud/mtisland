package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class b28 implements e28 {
    public static final Object W = new Object();
    public volatile d28 U;
    public volatile Object V;

    /* JADX WARN: Multi-variable type inference failed */
    public static b28 b(d28 d28Var) {
        if (d28Var instanceof b28) {
            return (b28) d28Var;
        }
        b28 b28Var = new b28();
        b28Var.V = W;
        b28Var.U = d28Var;
        return b28Var;
    }

    @Override // defpackage.e28
    public final Object a() {
        Object obj = this.V;
        Object obj2 = W;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.V;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objA = this.U.a();
                Object obj4 = this.V;
                if (obj4 != obj2 && obj4 != objA) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objA + ". This is likely due to a circular dependency.");
                }
                this.V = objA;
                this.U = null;
                return objA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
