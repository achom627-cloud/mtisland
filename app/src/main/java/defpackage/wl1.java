package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class wl1 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final Object a(pu puVar, x83 x83Var) {
        puVar.getClass();
        ConcurrentHashMap concurrentHashMap = this.a;
        Object obj = concurrentHashMap.get(puVar);
        if (obj != null) {
            return obj;
        }
        Object objC = x83Var.c();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(puVar, objC);
        if (objPutIfAbsent != null) {
            objC = objPutIfAbsent;
        }
        objC.getClass();
        return objC;
    }

    public final Object b(pu puVar) {
        puVar.getClass();
        Object obj = c().get(puVar);
        if (obj != null) {
            return obj;
        }
        e83.z(puVar, "No instance for key ");
        return null;
    }

    public final Map c() {
        return this.a;
    }

    public final Object d(pu puVar) {
        puVar.getClass();
        return c().get(puVar);
    }

    public final void e(pu puVar, Object obj) {
        puVar.getClass();
        obj.getClass();
        c().put(puVar, obj);
    }
}
