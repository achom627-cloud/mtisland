package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vs6 implements hx5 {
    public static final Object c = new Object();
    public volatile xu1 a;
    public volatile Object b;

    @Override // defpackage.ix5
    public final Object get() {
        Object obj = this.b;
        if (obj != c) {
            return obj;
        }
        xu1 xu1Var = this.a;
        if (xu1Var == null) {
            return this.b;
        }
        Object obj2 = xu1Var.get();
        this.b = obj2;
        this.a = null;
        return obj2;
    }
}
