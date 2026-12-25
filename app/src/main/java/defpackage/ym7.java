package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ym7 {
    public static wm7 a(Object obj) {
        ib3 ib3Var = (ib3) obj;
        wm7 wm7Var = ib3Var.unknownFields;
        if (wm7Var != wm7.f) {
            return wm7Var;
        }
        wm7 wm7Var2 = new wm7(0, new int[8], new Object[8], true);
        ib3Var.unknownFields = wm7Var2;
        return wm7Var2;
    }

    public static boolean b(int i, vz vzVar, Object obj) throws wz3, zz3 {
        int i2 = vzVar.b;
        oe1 oe1Var = (oe1) vzVar.e;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            vzVar.V(0);
            ((wm7) obj).c(i3 << 3, Long.valueOf(oe1Var.r()));
            return true;
        }
        if (i4 == 1) {
            vzVar.V(1);
            ((wm7) obj).c((i3 << 3) | 1, Long.valueOf(oe1Var.o()));
            return true;
        }
        if (i4 == 2) {
            ((wm7) obj).c((i3 << 3) | 2, vzVar.o());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw zz3.b();
            }
            vzVar.V(5);
            ((wm7) obj).c(5 | (i3 << 3), Integer.valueOf(oe1Var.n()));
            return true;
        }
        wm7 wm7Var = new wm7(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new zz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (vzVar.d() != Integer.MAX_VALUE && b(i7, vzVar, wm7Var)) {
        }
        if (i6 != vzVar.b) {
            throw new zz3("Protocol message end-group tag did not match expected tag.");
        }
        if (wm7Var.e) {
            wm7Var.e = false;
        }
        ((wm7) obj).c(i5 | 3, wm7Var);
        return true;
    }
}
