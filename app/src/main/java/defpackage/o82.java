package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o82 {
    public static final g1 a = new g1(11);
    public static final q82 b = new q82(new m7a(9));
    public static kt3 c;
    public static final /* synthetic */ int d = 0;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(x83 x83Var, n93 n93Var, sp1 sp1Var) {
        ka kaVar;
        if (sp1Var instanceof ka) {
            kaVar = (ka) sp1Var;
            int i = kaVar.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                kaVar.Y = i - Integer.MIN_VALUE;
            } else {
                kaVar = new ka(sp1Var);
            }
        } else {
            kaVar = new ka(sp1Var);
        }
        Object obj = kaVar.X;
        int i2 = kaVar.Y;
        rp1 rp1Var = null;
        int i3 = 1;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                pa paVar = new pa(x83Var, n93Var, rp1Var, i3);
                kaVar.Y = 1;
                Object objD = l69.d(paVar, kaVar);
                hr1 hr1Var = hr1.U;
                if (objD == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
            }
        } catch (ba unused) {
        }
        return mm7.a;
    }

    public static List b(x31 x31Var) {
        int iOrdinal = x31Var.ordinal();
        gr3 gr3Var = gr3.U;
        er3 er3Var = er3.K0;
        er3 er3Var2 = er3.M0;
        if (iOrdinal == 5) {
            return qz8.k(new m21(new es4(er3Var2, er3Var, gr3Var, gr3Var, 12L, 12L), null, 7L));
        }
        switch (iOrdinal) {
            case 9:
                return qz8.k(new m21(new es4(er3Var2, er3Var, gr3Var, gr3Var, 9L, 9L), null, 6L));
            case 10:
            case 11:
                return qz8.k(new m21(new es4(er3Var2, er3Var, gr3Var, gr3Var, 1L, 1L), 1L, 1L));
            default:
                return kr2.U;
        }
    }

    public static final String c(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final kt3 d() {
        kt3 kt3Var = c;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Looks3", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(19.0f, 3.0f, 5.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(14.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(14.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarK.h(21.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 19.0f, 19.0f, 5.0f, 19.0f);
        uq1.A(bj5VarK, 5.0f, 5.0f, 14.0f, 14.0f);
        bj5VarK.j(15.0f, 15.0f);
        bj5VarK.o(-1.5f);
        bj5VarK.e(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
        bj5VarK.e(0.83f, 0.0f, 1.5f, -0.67f, 1.5f, -1.5f);
        bj5VarK.h(15.0f, 9.0f);
        bj5VarK.e(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        kq5.B(bj5VarK, 9.0f, 7.0f, 2.0f, 4.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(-2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(2.0f);
        bj5VarK.o(2.0f);
        bj5VarK.h(9.0f, 15.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(4.0f);
        bj5VarK.e(1.1f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        c = kt3VarB;
        return kt3VarB;
    }

    public static final String e(rp1 rp1Var) {
        Object g66Var;
        if (rp1Var instanceof ue2) {
            return ((ue2) rp1Var).toString();
        }
        try {
            g66Var = rp1Var + '@' + c(rp1Var);
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        if (j66.a(g66Var) != null) {
            g66Var = rp1Var.getClass().getName() + '@' + c(rp1Var);
        }
        return (String) g66Var;
    }
}
