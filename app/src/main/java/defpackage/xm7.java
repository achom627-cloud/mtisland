package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xm7 {
    public static vm7 a(Object obj) {
        hb3 hb3Var = (hb3) obj;
        vm7 vm7Var = hb3Var.unknownFields;
        if (vm7Var != vm7.f) {
            return vm7Var;
        }
        vm7 vm7VarC = vm7.c();
        hb3Var.unknownFields = vm7VarC;
        return vm7VarC;
    }

    public static boolean b(int i, vz vzVar, Object obj) throws xz3, yz3 {
        oe1 oe1Var = (oe1) vzVar.e;
        int i2 = vzVar.b;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            vzVar.V(0);
            ((vm7) obj).d(i3 << 3, Long.valueOf(oe1Var.r()));
            return true;
        }
        if (i4 == 1) {
            vzVar.V(1);
            ((vm7) obj).d((i3 << 3) | 1, Long.valueOf(oe1Var.o()));
            return true;
        }
        if (i4 == 2) {
            ((vm7) obj).d((i3 << 3) | 2, vzVar.n());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new yz3("Protocol message end-group tag did not match expected tag.");
            }
            if (i4 != 5) {
                throw yz3.c();
            }
            vzVar.V(5);
            ((vm7) obj).d(5 | (i3 << 3), Integer.valueOf(oe1Var.n()));
            return true;
        }
        vm7 vm7VarC = vm7.c();
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new yz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (vzVar.d() != Integer.MAX_VALUE && b(i7, vzVar, vm7VarC)) {
        }
        if (i6 != vzVar.b) {
            throw new yz3("Protocol message end-group tag did not match expected tag.");
        }
        if (vm7VarC.e) {
            vm7VarC.e = false;
        }
        ((vm7) obj).d(i5 | 3, vm7VarC);
        return true;
    }
}
