package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w78 {
    public static final w78 b = new w78();
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final z78 a(Class cls) {
        z78 z78VarR;
        ConcurrentHashMap concurrentHashMap = this.a;
        Object obj = concurrentHashMap.get(cls);
        if (obj != null) {
            return (z78) obj;
        }
        int i = j68.a;
        if (!f78.class.isAssignableFrom(cls)) {
            ev2.o("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            y78 y78Var = (y78) f78.d(cls.asSubclass(f78.class)).h(3, null);
            if ((y78Var.d & 2) == 2) {
                z78VarR = new v78(y78Var.a);
            } else {
                z78VarR = u78.r(y78Var, y78Var.a() + (-1) != 1 ? gx9.a : null);
            }
            z78 z78Var = (z78) concurrentHashMap.putIfAbsent(cls, z78VarR);
            return z78Var != null ? z78Var : z78VarR;
        } catch (Exception e) {
            e83.p("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
