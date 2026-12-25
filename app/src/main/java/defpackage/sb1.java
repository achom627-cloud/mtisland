package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sb1 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public sb1(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            rb4 rb4Var = (rb4) entry.getValue();
            List arrayList = (List) this.a.get(rb4Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(rb4Var, arrayList);
            }
            arrayList.add((tb1) entry.getKey());
        }
    }

    public static void a(List list, fc4 fc4Var, rb4 rb4Var, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                tb1 tb1Var = (tb1) list.get(size);
                Method method = tb1Var.b;
                try {
                    int i = tb1Var.a;
                    if (i == 0) {
                        method.invoke(obj, null);
                    } else if (i == 1) {
                        method.invoke(obj, fc4Var);
                    } else if (i == 2) {
                        method.invoke(obj, fc4Var, rb4Var);
                    }
                } catch (IllegalAccessException e) {
                    e83.r(e);
                    return;
                } catch (InvocationTargetException e2) {
                    e83.p("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
