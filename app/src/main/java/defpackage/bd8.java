package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bd8 {
    public static final Logger c = Logger.getLogger(bd8.class.getName());
    public static bd8 d;
    public final LinkedHashSet a = new LinkedHashSet();
    public final LinkedHashMap b = new LinkedHashMap();

    public final synchronized void a() {
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.clear();
        for (yc8 yc8Var : this.a) {
            String strB = yc8Var.b();
            if (((yc8) linkedHashMap.get(strB)) == null) {
                linkedHashMap.put(strB, yc8Var);
            }
        }
    }
}
