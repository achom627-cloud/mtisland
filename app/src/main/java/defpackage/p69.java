package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p69 {
    public static final p69 b = new p69();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final e79 a(Class cls) {
        e79 e79VarU;
        ConcurrentHashMap concurrentHashMap = this.a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (e79) obj;
        }
        hu4 hu4Var = i79.a;
        if (!n29.class.isAssignableFrom(cls)) {
            int i = my8.a;
        }
        int i2 = my8.a;
        if (!n29.class.isAssignableFrom(cls)) {
            ev2.o("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            a79 a79Var = (a79) n29.m(cls.asSubclass(n29.class)).j(3);
            if ((a79Var.d & 2) == 2) {
                e79VarU = new f69(i79.a, a79Var.a);
            } else {
                e79VarU = b69.u(a79Var, i79.a, a79Var.a() + (-1) != 1 ? zx9.a : null);
            }
            e79 e79Var = (e79) concurrentHashMap.putIfAbsent(cls, e79VarU);
            return e79Var != null ? e79Var : e79VarU;
        } catch (Exception e) {
            e83.p("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
