package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sx4 extends ml4 implements k34 {
    public final wk5 X;
    public Object Y;

    public sx4(wk5 wk5Var, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.X = wk5Var;
        this.Y = obj2;
    }

    @Override // defpackage.ml4, java.util.Map.Entry
    public final Object getValue() {
        return this.Y;
    }

    @Override // defpackage.ml4, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.Y;
        this.Y = obj;
        uk5 uk5Var = (uk5) this.X.V;
        tk5 tk5Var = uk5Var.X;
        Object obj3 = this.V;
        if (!tk5Var.containsKey(obj3)) {
            return obj2;
        }
        boolean z = uk5Var.W;
        if (!z) {
            tk5Var.put(obj3, obj);
        } else {
            if (!z) {
                e83.b();
                return null;
            }
            vi7 vi7Var = uk5Var.U[uk5Var.V];
            Object obj4 = vi7Var.U[vi7Var.W];
            tk5Var.put(obj3, obj);
            uk5Var.c(obj4 != null ? obj4.hashCode() : 0, tk5Var.W, obj4, 0);
        }
        uk5Var.a0 = tk5Var.Y;
        return obj2;
    }
}
