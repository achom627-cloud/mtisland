package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nx2 {
    public static volatile nx2 a;
    public static final nx2 b;

    static {
        nx2 nx2Var = new nx2();
        Map map = Collections.EMPTY_MAP;
        b = nx2Var;
    }

    public static nx2 a() {
        nx2 nx2Var;
        Class cls = mb.a;
        nx2 nx2Var2 = a;
        if (nx2Var2 != null) {
            return nx2Var2;
        }
        synchronized (nx2.class) {
            try {
                nx2Var = a;
                if (nx2Var == null) {
                    Class cls2 = lx2.a;
                    nx2 nx2Var3 = null;
                    if (cls2 != null) {
                        try {
                            nx2Var3 = (nx2) cls2.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    nx2Var = nx2Var3 != null ? nx2Var3 : b;
                    a = nx2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return nx2Var;
    }
}
