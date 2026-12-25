package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class st {
    public static final st a = new st();

    public final boolean a(Object obj, Object obj2) {
        if (this == obj2) {
            return true;
        }
        if (!(obj instanceof ct3) || !(obj2 instanceof ct3)) {
            return oz3.d(obj, obj2);
        }
        ct3 ct3Var = (ct3) obj;
        ct3 ct3Var2 = (ct3) obj2;
        return oz3.d(ct3Var.a, ct3Var2.a) && ct3Var.b.equals(ct3Var2.b) && ct3Var.d.equals(ct3Var2.d) && oz3.d(ct3Var.o, ct3Var2.o) && ct3Var.p == ct3Var2.p && ct3Var.q == ct3Var2.q;
    }

    public final int b(Object obj) {
        if (!(obj instanceof ct3)) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
        ct3 ct3Var = (ct3) obj;
        return ct3Var.q.hashCode() + ((ct3Var.p.hashCode() + ((ct3Var.o.hashCode() + ((ct3Var.d.hashCode() + ((ct3Var.b.hashCode() + (ct3Var.a.hashCode() * 31)) * 961)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        return "AsyncImageModelEqualityDelegate.Default";
    }
}
