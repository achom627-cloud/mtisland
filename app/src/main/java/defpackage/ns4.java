package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ns4 {
    public static final List a = qz8.l(er3.W, er3.M0, er3.K0, er3.G0);
    public static final s86 b = t86.a(50);
    public static final ms4 c = new ms4(true, false);
    public static final ms4 d = new ms4(false, true);
    public static final ms4 e = new ms4(false, false);

    public static final mo6 a(er3 er3Var) {
        er3Var.getClass();
        int iOrdinal = b(er3Var).ordinal();
        if (iOrdinal == 38) {
            return e;
        }
        if (iOrdinal != 42) {
            return iOrdinal != 44 ? b : c;
        }
        return d;
    }

    public static final er3 b(er3 er3Var) {
        er3Var.getClass();
        return a.contains(er3Var) ? er3Var : er3.W;
    }
}
