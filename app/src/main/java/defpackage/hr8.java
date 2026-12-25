package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hr8 extends wp8 {
    public final Object U;
    public int V;
    public final /* synthetic */ or8 W;

    public hr8(or8 or8Var, int i) {
        this.W = or8Var;
        Object obj = or8.d0;
        this.U = or8Var.b()[i];
        this.V = i;
    }

    public final void a() {
        int i = this.V;
        Object obj = this.U;
        or8 or8Var = this.W;
        if (i != -1 && i < or8Var.size()) {
            if (u69.d(obj, or8Var.b()[this.V])) {
                return;
            }
        }
        Object obj2 = or8.d0;
        this.V = or8Var.h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.U;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        or8 or8Var = this.W;
        Map mapD = or8Var.d();
        if (mapD != null) {
            return mapD.get(this.U);
        }
        a();
        int i = this.V;
        if (i == -1) {
            return null;
        }
        return or8Var.c()[i];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        or8 or8Var = this.W;
        Map mapD = or8Var.d();
        Object obj2 = this.U;
        if (mapD != null) {
            return mapD.put(obj2, obj);
        }
        a();
        int i = this.V;
        if (i == -1) {
            or8Var.put(obj2, obj);
            return null;
        }
        Object obj3 = or8Var.c()[i];
        or8Var.c()[this.V] = obj;
        return obj3;
    }
}
