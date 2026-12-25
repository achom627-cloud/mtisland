package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ra6 {
    public final LinkedHashMap a;
    public final kf1 b;

    public ra6() {
        this.a = new LinkedHashMap();
        this.b = new kf1(lr2.U);
    }

    public final Object a(String str) {
        Object value;
        kf1 kf1Var = this.b;
        kf1Var.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) kf1Var.V;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) kf1Var.Y;
        try {
            py4 py4Var = (py4) linkedHashMap2.get(str);
            if (py4Var != null && (value = ((tz6) py4Var).getValue()) != null) {
                return value;
            }
            return linkedHashMap.get(str);
        } catch (ClassCastException unused) {
            linkedHashMap.remove(str);
            ((LinkedHashMap) kf1Var.X).remove(str);
            linkedHashMap2.remove(str);
            return null;
        }
    }

    public final Object b(String str) {
        kf1 kf1Var = this.b;
        Object objRemove = ((LinkedHashMap) kf1Var.V).remove(str);
        ((LinkedHashMap) kf1Var.X).remove(str);
        ((LinkedHashMap) kf1Var.Y).remove(str);
        if (this.a.remove(str) == null) {
            return objRemove;
        }
        e83.s();
        return null;
    }

    public final void c(String str, Serializable serializable) {
        if (serializable != null) {
            List list = ta6.a;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!((Class) it.next()).isInstance(serializable));
            }
            b66.m("Can't put value with type ", serializable.getClass(), " into saved state");
            return;
        }
        List list2 = ta6.a;
        Object obj = this.a.get(str);
        ox4 ox4Var = obj instanceof ox4 ? (ox4) obj : null;
        if (ox4Var != null) {
            ox4Var.f(serializable);
        }
        this.b.L(serializable, str);
    }

    public ra6(jl4 jl4Var) {
        this.a = new LinkedHashMap();
        this.b = new kf1(jl4Var);
    }
}
