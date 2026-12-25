package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public interface o27 {
    static {
        int i = n27.a;
    }

    Set a();

    List b(String str);

    boolean c();

    default void d(n93 n93Var) {
        for (Map.Entry entry : a()) {
            n93Var.k((String) entry.getKey(), (List) entry.getValue());
        }
    }

    default String e(String str) {
        List listB = b(str);
        if (listB != null) {
            return (String) df1.H(listB);
        }
        return null;
    }

    boolean isEmpty();

    Set names();
}
