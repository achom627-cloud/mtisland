package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tg8 {
    public static final ij1 a = new ij1(-1064831920, false, new z4(29));
    public static final /* synthetic */ int b = 0;

    public static cr4 a(pb1 pb1Var, String str) {
        cr4 cr4Var;
        HashMap map = cr4.c;
        synchronized (map) {
            try {
                Object cr4Var2 = map.get(str);
                if (cr4Var2 == null) {
                    cr4Var2 = new cr4(pb1Var, str);
                    map.put(str, cr4Var2);
                }
                cr4Var = (cr4) cr4Var2;
                if (!cr4Var.b.equals(pb1Var)) {
                    throw new IllegalStateException("Check failed.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cr4Var;
    }

    public static boolean b(byte b2) {
        return b2 > -65;
    }
}
