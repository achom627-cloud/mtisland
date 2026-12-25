package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dr6 {
    public static final Map a = Collections.synchronizedMap(new HashMap());

    public static void a(cr6 cr6Var) {
        ArrayList arrayList = new ArrayList();
        Map map = a;
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() == cr6Var) {
                arrayList.add((String) entry.getKey());
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            map.remove((String) obj);
        }
    }
}
