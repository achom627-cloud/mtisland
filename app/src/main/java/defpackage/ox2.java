package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ox2 {
    public static volatile ox2 a;
    public static final ox2 b;

    static {
        ox2 ox2Var = new ox2();
        Map map = Collections.EMPTY_MAP;
        b = ox2Var;
    }

    public static ox2 a() {
        ox2 ox2Var;
        xw5 xw5Var = xw5.c;
        ox2 ox2Var2 = a;
        if (ox2Var2 != null) {
            return ox2Var2;
        }
        synchronized (ox2.class) {
            try {
                ox2Var = a;
                if (ox2Var == null) {
                    Class cls = mx2.a;
                    ox2 ox2Var3 = null;
                    if (cls != null) {
                        try {
                            ox2Var3 = (ox2) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    ox2Var = ox2Var3 != null ? ox2Var3 : b;
                    a = ox2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ox2Var;
    }
}
