package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nu5 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(mu5.U, 0);
        map.put(mu5.V, 1);
        map.put(mu5.W, 2);
        for (mu5 mu5Var : map.keySet()) {
            a.append(((Integer) b.get(mu5Var)).intValue(), mu5Var);
        }
    }

    public static int a(mu5 mu5Var) {
        Integer num = (Integer) b.get(mu5Var);
        if (num != null) {
            return num.intValue();
        }
        e83.z(mu5Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static mu5 b(int i) {
        mu5 mu5Var = (mu5) a.get(i);
        if (mu5Var != null) {
            return mu5Var;
        }
        ev2.o(kq5.n("Unknown Priority for value ", i));
        return null;
    }
}
