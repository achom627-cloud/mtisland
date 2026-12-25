package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class db3 implements Cloneable {
    public final hb3 U;
    public hb3 V;

    public db3(hb3 hb3Var) {
        this.U = hb3Var;
        if (hb3Var.k()) {
            ev2.o("Default instance must be immutable.");
            throw null;
        }
        this.V = hb3Var.m();
    }

    public static void d(Object obj, Object obj2) {
        ww5 ww5Var = ww5.c;
        ww5Var.getClass();
        ww5Var.a(obj.getClass()).a(obj, obj2);
    }

    public static void e(int i, List list) {
        String str = "Element at index " + (list.size() - i) + " is null.";
        for (int size = list.size() - 1; size >= i; size--) {
            list.remove(size);
        }
        throw new NullPointerException(str);
    }

    public final hb3 a() {
        hb3 hb3VarB = b();
        hb3VarB.getClass();
        if (hb3.j(hb3VarB, true)) {
            return hb3VarB;
        }
        throw new hm7();
    }

    public final hb3 b() {
        boolean zK = this.V.k();
        hb3 hb3Var = this.V;
        if (!zK) {
            return hb3Var;
        }
        hb3Var.getClass();
        ww5 ww5Var = ww5.c;
        ww5Var.getClass();
        ww5Var.a(hb3Var.getClass()).b(hb3Var);
        hb3Var.l();
        return this.V;
    }

    public final void c() {
        if (this.V.k()) {
            return;
        }
        hb3 hb3VarM = this.U.m();
        d(hb3VarM, this.V);
        this.V = hb3VarM;
    }

    public final Object clone() {
        db3 db3Var = (db3) this.U.g(5);
        db3Var.V = b();
        return db3Var;
    }
}
