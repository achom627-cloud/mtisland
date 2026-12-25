package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ng2 implements hx5 {
    public static final Object c = new Object();
    public volatile hx5 a;
    public volatile Object b;

    public static hx5 a(hx5 hx5Var) {
        if (hx5Var instanceof ng2) {
            return hx5Var;
        }
        ng2 ng2Var = new ng2();
        ng2Var.b = c;
        ng2Var.a = hx5Var;
        return ng2Var;
    }

    @Override // defpackage.ix5
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.a = null;
            }
        }
        return obj;
    }
}
