package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aq2 {
    public static final lj7 a;
    public static final lj7 b;
    public static final lj7 c;

    static {
        ns1 ns1Var = new ns1(0.4f, 0.0f, 0.6f, 1.0f);
        a = new lj7(120, nm2.a, 2);
        b = new lj7(150, ns1Var, 2);
        c = new lj7(120, ns1Var, 2);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
      0x0009: PHI (r1v3 lj7) = (r1v0 lj7), (r1v0 lj7), (r1v0 lj7), (r1v4 lj7), (r1v4 lj7), (r1v4 lj7), (r1v4 lj7) binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(lj ljVar, float f, qy3 qy3Var, qy3 qy3Var2, sp1 sp1Var) {
        lj7 lj7Var;
        lj7 lj7Var2 = null;
        if (qy3Var2 != null) {
            boolean z = qy3Var2 instanceof us5;
            lj7Var = a;
            if (z || (qy3Var2 instanceof pi2) || (qy3Var2 instanceof ol3) || (qy3Var2 instanceof c43)) {
                lj7Var2 = lj7Var;
            }
        } else if (qy3Var != null) {
            boolean z2 = qy3Var instanceof us5;
            lj7Var = b;
            if (z2 || (qy3Var instanceof pi2)) {
                lj7Var2 = lj7Var;
            } else if (qy3Var instanceof ol3) {
                lj7Var2 = c;
            } else if (qy3Var instanceof c43) {
                lj7Var2 = lj7Var;
            }
        }
        lj7 lj7Var3 = lj7Var2;
        hr1 hr1Var = hr1.U;
        if (lj7Var3 != null) {
            Object objC = lj.c(ljVar, new ch2(f), lj7Var3, null, null, sp1Var, 12);
            if (objC == hr1Var) {
                return objC;
            }
        } else {
            Object objH = ljVar.h(sp1Var, new ch2(f));
            if (objH == hr1Var) {
                return objH;
            }
        }
        return mm7.a;
    }
}
