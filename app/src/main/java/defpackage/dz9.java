package defpackage;

import android.database.SQLException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dz9 {
    public static kt3 a;

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ra3Var.c0(1281403572);
        int i2 = 2;
        int i3 = 3;
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            Object objO = ra3Var.O();
            if (objO == wk1.a) {
                objO = new s1(3, x83Var);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1865852809, new t1(i2, x83Var), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, i3, x83Var);
        }
    }

    public static final void b(l96 l96Var, String str) {
        l96Var.getClass();
        s96 s96VarR0 = l96Var.r0(str);
        try {
            s96VarR0.m0();
            q4a.c(s96VarR0, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                q4a.c(s96VarR0, th);
                throw th2;
            }
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.FlashlightOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        long j = ef1.b;
        ex6 ex6Var = new ex6(j);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(6.0f, 4.0f));
        arrayList.add(new xj5(1.0f));
        arrayList.add(new rj5(12.0f));
        arrayList.add(new yj5(4.0f));
        arrayList.add(new qj5(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
        arrayList.add(new jj5(8.0f));
        arrayList.add(new ij5(6.9f, 2.0f, 6.0f, 2.9f, 6.0f, 4.0f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        ex6 ex6Var2 = new ex6(j);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(6.0f, 7.0f);
        bj5Var.o(1.0f);
        bj5Var.i(2.0f, 3.0f);
        bj5Var.o(9.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(4.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.o(-9.0f);
        bj5Var.i(2.0f, -3.0f);
        bj5Var.n(7.0f);
        bj5Var.f(6.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 15.5f);
        bj5Var.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5Var.m(0.67f, -1.5f, 1.5f, -1.5f);
        bj5Var.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5Var.l(12.83f, 15.5f, 12.0f, 15.5f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var2);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void d(String str, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i);
        sb.append(", message: ".concat(str));
        throw new SQLException(sb.toString());
    }
}
