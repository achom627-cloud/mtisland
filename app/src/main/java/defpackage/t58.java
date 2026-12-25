package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t58 {
    public static kt3 a;

    public static final kt3 a() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.CheckCircle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5VarI.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5VarI.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5VarI.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(12.0f, 20.0f);
        bj5VarI.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        bj5VarI.m(3.59f, -8.0f, 8.0f, -8.0f);
        bj5VarI.m(8.0f, 3.59f, 8.0f, 8.0f);
        bj5VarI.m(-3.59f, 8.0f, -8.0f, 8.0f);
        hi0.y(bj5VarI, 16.59f, 7.58f, 10.0f, 14.17f);
        bj5VarI.i(-2.59f, -2.58f);
        bj5VarI.h(6.0f, 13.0f);
        j33.t(bj5VarI, 4.0f, 4.0f, 8.0f, -8.0f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final ArrayList b(fz3 fz3Var) {
        fz3Var.getClass();
        u64 u64VarL0 = ((ah4) fz3Var).L0();
        boolean zC = c(u64VarL0);
        wx4 wx4Var = (wx4) u64VarL0.o();
        ty4 ty4Var = (ty4) wx4Var.V;
        ArrayList arrayList = new ArrayList(ty4Var.W);
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            u64 u64Var = (u64) wx4Var.get(i2);
            arrayList.add(zC ? u64Var.l() : u64Var.m());
        }
        return arrayList;
    }

    public static final boolean c(u64 u64Var) {
        int iOrdinal = u64Var.A0.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal != 3) {
                        if (iOrdinal != 4) {
                            ev2.m();
                            return false;
                        }
                        u64 u64VarU = u64Var.u();
                        if (u64VarU != null) {
                            return c(u64VarU);
                        }
                        ev2.o("no parent for idle node");
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final void d(ra3 ra3Var) {
        ra3Var.b(new db7(7, (byte) 0), mm7.a);
    }

    public static final void e(n93 n93Var, ra3 ra3Var, Object obj) {
        if (ra3Var.S || !oz3.d(ra3Var.O(), obj)) {
            ra3Var.k0(obj);
            ra3Var.b(n93Var, obj);
        }
    }
}
