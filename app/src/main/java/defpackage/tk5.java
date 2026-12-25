package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class tk5 extends AbstractMap implements Map, l34 {
    public rk5 U;
    public sv4 V = new sv4(19);
    public ui7 W;
    public Object X;
    public int Y;
    public int Z;

    public tk5(rk5 rk5Var) {
        this.U = rk5Var;
        this.W = rk5Var.U;
        this.Z = rk5Var.V;
    }

    /* JADX INFO: renamed from: a */
    public rk5 b() {
        ui7 ui7Var = this.W;
        rk5 rk5Var = this.U;
        if (ui7Var != rk5Var.U) {
            this.V = new sv4(19);
            rk5Var = new rk5(this.W, this.Z);
        }
        this.U = rk5Var;
        return rk5Var;
    }

    public /* bridge */ rk5 b() {
        return b();
    }

    public final void c(int i) {
        this.Z = i;
        this.Y++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.W = ui7.e;
        c(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.W.d(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new vk5(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.W.g(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new vk5(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.X = null;
        this.W = this.W.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.X;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        rk5 rk5VarB = null;
        rk5 rk5Var = map instanceof rk5 ? (rk5) map : null;
        if (rk5Var == null) {
            tk5 tk5Var = map instanceof tk5 ? (tk5) map : null;
            if (tk5Var != null) {
                rk5VarB = tk5Var.b();
            }
        } else {
            rk5VarB = rk5Var;
        }
        if (rk5VarB == null) {
            super.putAll(map);
            return;
        }
        cc2 cc2Var = new cc2();
        cc2Var.a = 0;
        int i = this.Z;
        ui7 ui7Var = this.W;
        ui7 ui7Var2 = rk5VarB.U;
        ui7Var2.getClass();
        this.W = ui7Var.m(ui7Var2, 0, cc2Var, this);
        int i2 = (rk5VarB.V + i) - cc2Var.a;
        if (i != i2) {
            c(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.Z;
        ui7 ui7VarO = this.W.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (ui7VarO == null) {
            ui7VarO = ui7.e;
        }
        this.W = ui7VarO;
        return i != this.Z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new y51(2, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.X = null;
        ui7 ui7VarN = this.W.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (ui7VarN == null) {
            ui7VarN = ui7.e;
        }
        this.W = ui7VarN;
        return this.X;
    }
}
